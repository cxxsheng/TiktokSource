package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.common.live_data.NextLiveData;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.AbsOpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.payment.IsShowLimitedFreeNotice;
import com.ss.android.ugc.aweme.payment.autounlock.IAPAutoUnlockViewModel;
import com.ss.android.ugc.aweme.payment.experiment.PlayletSpringFestivalSetting;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.OrderType;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance;
import com.ss.android.ugc.aweme.payment.popup.CouponPageErrorCode;
import com.ss.android.ugc.aweme.payment.popup.CouponPageEvent;
import com.ss.android.ugc.aweme.payment.popup.PopupInfoManager;
import com.ss.android.ugc.aweme.payment.repurchase.RePurchaseVM;
import com.ss.android.ugc.aweme.payment.request.ApplyCouponScene;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.MixChargeStruct;
import com.ss.ugc.aweme.PreviewConfig;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0u5H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694360u5H implements InterfaceC1297420jl3 {
    public final Context LIZ;
    public final Aweme LIZIZ;
    public final FeedParam LIZJ;
    public final SharedPrefHelper LIZLLL;
    public final TransmitHandler LJ;
    public final RePurchaseVM LJFF;
    public ApplyCouponScene LJI;
    public String LJII;
    public ApplyCouponScene LJIIIIZZ;
    public ApplyCouponScene LJIIIZ;
    public boolean LJIIJ;
    public InterfaceC1694430u5O LJIIJJI;
    public final IAPAutoUnlockViewModel LJIIL;
    public boolean LJIILIIL;
    public long LJIILJJIL;
    public long LJIILL;
    public final C1694370u5I LJIILLIIL;
    public final C1694380u5J LJIIZILJ;
    public final RunnableC780540Ucr LJIJ;
    public final RunnableC780530Ucq LJIJI;
    public boolean LJIJJ;
    public InterfaceC1694420u5N LJIJJLI;

    @Override // X.InterfaceC1297420jl3
    public final void onPause() {
    }

    @Override // X.InterfaceC1297420jl3
    public final void onResume() {
    }

    @Override // X.InterfaceC1297420jl3
    public final void LIZ() {
        ALog.i("Popup_Controller", "cancelPopup");
        PopupInfoManager.LJ = 1;
        EventCenter.unregisterJsEventSubscriber("entertainment_coupon_page_event", this.LJIILLIIL);
        EventCenter.unregisterJsEventSubscriber("red_envelope_page_status", this.LJIIZILJ);
        this.LJIIJJI = null;
    }

    public final void LJ() {
        SeriesStructV2 seriesStructV2;
        NextLiveData<String> nextLiveData;
        Integer num;
        ALog.i("Popup_Controller", "try openPayPageByAuto");
        if (this.LJIIIIZZ != ApplyCouponScene.SeriesAwemeEnter) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openEntBill return because realScene is ");
            sb.append(this.LJI);
            ALog.i("Popup_Controller", StringBuilderCache.release(sb));
            return;
        }
        Aweme aweme = this.LIZIZ;
        if (aweme == null || this.LIZJ == null || ((seriesStructV2 = aweme.seriesInfo) != null && (num = seriesStructV2.isChargeSeries) != null && num.intValue() == 0)) {
            ALog.i("Popup_Controller", "shouldOpenPayPage return false because series is not chargement ");
            return;
        }
        if (this.LJIJJ) {
            ALog.i("Popup_Controller", "shouldOpenPayPage return false because isPayPageOpened ");
            return;
        }
        if (C1693080u3D.LIZLLL(this.LIZIZ) && !C1693090u3E.LJIIJ(this.LIZIZ)) {
            ALog.i("Popup_Controller", "shouldOpenPayPage return false because aweme not paid no need open again");
            IAPAutoUnlockViewModel iAPAutoUnlockViewModel = this.LJIIL;
            if (iAPAutoUnlockViewModel != null && (nextLiveData = iAPAutoUnlockViewModel.h) != null) {
                C094Z.LJFF(nextLiveData, String.valueOf(this.LIZ.hashCode()));
            }
        }
    }

    public final void LJFF() throws JSONException {
        SeriesStructV2 seriesStructV2;
        MixChargeStruct mixChargeStruct;
        String str;
        SeriesStructV2 seriesStructV22;
        Integer num;
        ALog.i("Popup_Controller", "try openPayPageDirect");
        if (this.LJIIIIZZ != ApplyCouponScene.SeriesAwemeEnter) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openEntBill return because realScene is ");
            sb.append(this.LJI);
            ALog.i("Popup_Controller", StringBuilderCache.release(sb));
            return;
        }
        Aweme aweme = this.LIZIZ;
        if (aweme == null || this.LIZJ == null || ((seriesStructV2 = aweme.seriesInfo) != null && (num = seriesStructV2.isChargeSeries) != null && num.intValue() == 0)) {
            ALog.i("Popup_Controller", "shouldOpenPayPage return false because series is not chargement ");
            return;
        }
        if (this.LJIJJ) {
            ALog.i("Popup_Controller", "shouldOpenPayPage return false because isPayPageOpened ");
            return;
        }
        if (this.LJI == ApplyCouponScene.SeriesAwemeLeave || ((!C1693080u3D.LIZLLL(this.LIZIZ) || C1693090u3E.LJIIJ(this.LIZIZ) || C1693080u3D.LJIIIZ(this.LIZIZ)) && (seriesStructV22 = this.LIZIZ.seriesInfo) != null && !C1694940u6D.LJ(seriesStructV22))) {
            ALog.i("Popup_Controller", "shouldOpenPayPage true because aweme paid but series is not all paid");
            String playletFromGroupId = this.LIZIZ.getPlayletFromGroupId();
            if (playletFromGroupId == null) {
                playletFromGroupId = this.LIZJ.getAid();
            }
            Aweme aweme2 = this.LIZIZ;
            SeriesStructV2 seriesStructV23 = aweme2.seriesInfo;
            if (seriesStructV23 != null && (mixChargeStruct = seriesStructV23.chargeInfo) != null && (str = mixChargeStruct.buySchema) != null) {
                Context context = this.LIZ;
                Pair[] pairArr = new Pair[7];
                pairArr[0] = TuplesKt.to("content_id", String.valueOf(aweme2.getAid()));
                pairArr[1] = TuplesKt.to("order_type", String.valueOf(OrderType.ALL_CONTENT.getType()));
                pairArr[2] = TuplesKt.to("enter_from", this.LIZJ.getEventType());
                String previousPage = this.LIZJ.getPreviousPage();
                String str2 = "";
                if (previousPage == null) {
                    previousPage = "";
                }
                pairArr[3] = TuplesKt.to("previous_page", previousPage);
                pairArr[4] = TuplesKt.to("ticket_entrance", TicketEntrance.PLAYLET_COUPON_CLICK.getType());
                if (playletFromGroupId == null) {
                    playletFromGroupId = "";
                }
                pairArr[5] = TuplesKt.to("from_group_id", playletFromGroupId);
                C1694610u5g c1694610u5g = C1694610u5g.LIZIZ;
                JSONObject jSONObjectLIZJ = c1694610u5g.LIZJ(Boolean.FALSE, null, null, null, "click", null, null, false, null, null);
                C1691440u0Z.LIZ(jSONObjectLIZJ);
                pairArr[6] = TuplesKt.to("track_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ));
                HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                mapHashMapOf.putAll(c1694610u5g.LJIJI(this.LIZJ));
                mapHashMapOf.putAll(c1694610u5g.LJJIFFI(this.LIZJ, this.LIZIZ.getSeriesId()));
                mapHashMapOf.putAll(c1694610u5g.LJIJ(this.LIZJ));
                MixStruct mixInfo = this.LIZIZ.getMixInfo();
                if (mixInfo != null) {
                    JSONObject jSONObject = new JSONObject();
                    String str3 = mixInfo.mixId;
                    if (str3 == null) {
                        str3 = "";
                    }
                    jSONObject.put("compilation_id", str3);
                    jSONObject.put("is_playlet_compilation", String.valueOf(C1693080u3D.LJIILLIIL(this.LIZIZ) ? 1 : 0));
                    mapHashMapOf.put("extra_log", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
                PlayletCenterSourceHolder.INSTANCE.getClass();
                HashMap mapLIZIZ = PlayletCenterSourceHolder.LIZIZ();
                if (mapLIZIZ != null) {
                    String str4 = (String) mapLIZIZ.get("first_page");
                    if (str4 != null) {
                        str2 = str4;
                    }
                    if (str2.length() > 0) {
                        mapHashMapOf.put("enter_method", str2);
                    }
                }
                C1694440u5P.LIZJ(context, str, mapHashMapOf, MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", this.LIZJ.getEventType())), this.LIZIZ, null, null);
            }
        }
        this.LJIJJ = true;
    }

    @Override // X.InterfaceC1297420jl3
    public final boolean LIZJ(InterfaceC1694430u5O callback) {
        com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<C1694410u5M> nextLiveData;
        C1694410u5M value;
        String str;
        SeriesStructV2 seriesStructV2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        ALog.i("Popup_Controller", "try to exitRetain");
        C1693240u3T c1693240u3T = (C1693240u3T) PlayletSpringFestivalSetting.LIZIZ.getValue();
        if (c1693240u3T != null && !c1693240u3T.LIZIZ()) {
            ALog.i("Popup_Controller", "try to exitRetain return because enableExitRetian = false");
            callback.LIZIZ();
            return false;
        }
        if (this.LJIIJ) {
            ALog.i("Popup_Controller", "exitRetain return because already tried");
            callback.LIZIZ();
            return false;
        }
        this.LJIIJ = true;
        if (!this.LJIILIIL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exitRetain return because needRetainPop:");
            sb.append(this.LJIILIIL);
            ALog.i("Popup_Controller", StringBuilderCache.release(sb));
            callback.LIZIZ();
            return false;
        }
        this.LJIIJJI = callback;
        RePurchaseVM rePurchaseVM = this.LJFF;
        if (rePurchaseVM != null && (nextLiveData = rePurchaseVM.e) != null && (value = nextLiveData.getValue()) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("exitRetain ready to openPop ");
            sb2.append(value.LIZ);
            ALog.i("Popup_Controller", StringBuilderCache.release(sb2));
            Aweme aweme = this.LIZIZ;
            if (aweme == null || (seriesStructV2 = aweme.seriesInfo) == null || (str = seriesStructV2.seriesId) == null) {
                str = "";
            }
            if (PopupInfoManager.LIZIZ(str) == null) {
                ALog.i("Popup_Controller", "openPopup fail because all coupons are expire of time");
                LJII("ce_coupon_page_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("error_code", CouponPageErrorCode.CE_COUPON_PAGE_SHOW_EXPIRE.getCode())));
                callback.LIZIZ();
                return false;
            }
            LJI(value);
            return true;
        }
        ALog.i("Popup_Controller", "exitRetain return because no popinfo now");
        return false;
    }

    public final void LJI(C1694410u5M c1694410u5M) {
        String eventType;
        Integer numValueOf;
        String str;
        String aid;
        Long lValueOf;
        Long lValueOf2;
        String strValueOf;
        EntertainmentProductStruct entertainmentProductStruct;
        PreviewConfig previewConfigLIZIZ;
        PreviewConfig previewConfigLIZIZ2;
        SeriesStructV2 seriesStructV2;
        ALog.i("Popup_Controller", "openPopup");
        if (c1694410u5M == null) {
            ALog.i("Popup_Controller", "openPopup fail because popupinfo is null");
            PopupInfoManager.LJ = 2;
            LJ();
            return;
        }
        PopupInfoManager.LJ = 1;
        String str2 = c1694410u5M.LIZ;
        if (str2 != null && str2.length() > 0) {
            MobTracker mobTracker = MobTracker.INSTANCE;
            FeedParam feedParam = this.LIZJ;
            if (feedParam != null) {
                eventType = feedParam.getEventType();
            } else {
                eventType = null;
            }
            Aweme aweme = this.LIZIZ;
            mobTracker.getClass();
            Map<? extends String, ? extends String> mapLJII = MobTracker.LJII(aweme, eventType, false);
            C281320Atb c281320AtbLIZ = C281310Ata.LIZ(str2);
            c281320AtbLIZ.LIZ("ce_spu_id", this.LJII);
            ApplyCouponScene applyCouponScene = this.LJI;
            if (applyCouponScene != null) {
                numValueOf = Integer.valueOf(applyCouponScene.getSceneType());
            } else {
                numValueOf = null;
            }
            c281320AtbLIZ.LIZ(Scene.SCENE_SERVICE, String.valueOf(numValueOf));
            c281320AtbLIZ.LIZ("container_id", String.valueOf(this.LIZ.hashCode()));
            Aweme aweme2 = this.LIZIZ;
            if (aweme2 != null && (seriesStructV2 = aweme2.seriesInfo) != null) {
                str = seriesStructV2.seriesId;
            } else {
                str = null;
            }
            c281320AtbLIZ.LIZ("coupon_content_id", str);
            String string = c281320AtbLIZ.LIZLLL().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (this.LIZJ != null) {
                Aweme aweme3 = this.LIZIZ;
                if (aweme3 == null || (aid = aweme3.getPlayletFromGroupId()) == null) {
                    aid = this.LIZJ.getAid();
                }
                Pair[] pairArr = new Pair[6];
                pairArr[0] = TuplesKt.to("enter_from", this.LIZJ.getEventType());
                String previousPage = this.LIZJ.getPreviousPage();
                if (previousPage == null) {
                    previousPage = "";
                }
                pairArr[1] = TuplesKt.to("previous_page", previousPage);
                pairArr[2] = TuplesKt.to("from_group_id", aid);
                pairArr[3] = TuplesKt.to("ticket_entrance", TicketEntrance.PLAYLET_COUPON_CLICK.getType());
                C1694610u5g c1694610u5g = C1694610u5g.LIZIZ;
                Boolean boolValueOf = Boolean.valueOf(this.LIZJ.isFromBarFirstVideo());
                String enterBarFrom = this.LIZJ.getEnterBarFrom();
                String strLJIIIIZZ = C1695730u7U.LJIIIIZZ(this.LIZIZ);
                Aweme aweme4 = this.LIZIZ;
                if (aweme4 != null && (previewConfigLIZIZ2 = C1693090u3E.LIZIZ(aweme4)) != null) {
                    lValueOf = Long.valueOf(previewConfigLIZIZ2.startTime);
                } else {
                    lValueOf = null;
                }
                Aweme aweme5 = this.LIZIZ;
                if (aweme5 != null && (previewConfigLIZIZ = C1693090u3E.LIZIZ(aweme5)) != null) {
                    lValueOf2 = Long.valueOf(previewConfigLIZIZ.endTime);
                } else {
                    lValueOf2 = null;
                }
                String seriesId = null;
                JSONObject jSONObjectLIZJ = c1694610u5g.LIZJ(boolValueOf, enterBarFrom, aid, strLJIIIIZZ, "draw", lValueOf, lValueOf2, false, null, this.LIZJ.getEventType());
                C1691440u0Z.LIZIZ(jSONObjectLIZJ, this.LIZIZ);
                ExtensionsKt.putAll(jSONObjectLIZJ, c1694610u5g.LJIILIIL(null, this.LIZJ, true));
                pairArr[4] = TuplesKt.to("track_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ));
                Aweme aweme6 = this.LIZIZ;
                if (aweme6 != null && (entertainmentProductStruct = aweme6.entertainmentProductInfo) != null && C1692800u2l.LIZIZ(entertainmentProductStruct)) {
                    strValueOf = String.valueOf(IsShowLimitedFreeNotice.SHOW.getType());
                } else {
                    strValueOf = String.valueOf(IsShowLimitedFreeNotice.NOT_SHOW.getType());
                }
                pairArr[5] = TuplesKt.to("is_show_limited_free_notice", strValueOf);
                HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                c1694610u5g.LJIILJJIL(this.LIZJ, mapHashMapOf, this.LIZIZ, false);
                mapHashMapOf.putAll(c1694610u5g.LJIJI(this.LIZJ));
                FeedParam feedParam2 = this.LIZJ;
                Aweme aweme7 = this.LIZIZ;
                if (aweme7 != null) {
                    seriesId = aweme7.getSeriesId();
                }
                mapHashMapOf.putAll(c1694610u5g.LJJIFFI(feedParam2, seriesId));
                mapHashMapOf.putAll(c1694610u5g.LJIJ(this.LIZJ));
                c1694610u5g.LJIIZILJ(this.LIZIZ, mapHashMapOf);
                c1694610u5g.LJIL(this.LIZIZ, mapHashMapOf);
                if (mapLJII != null) {
                    mapHashMapOf.putAll(mapLJII);
                }
                for (Map.Entry<String, String> entry : mapHashMapOf.entrySet()) {
                    c281320AtbLIZ.LIZ(entry.getKey(), entry.getValue());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("append pramas key=");
                    sb.append(entry.getKey());
                    sb.append(" value=");
                    sb.append(entry.getValue());
                    Log.i("Popup_Controller", StringBuilderCache.release(sb));
                }
                String eventType2 = this.LIZJ.getEventType();
                if (eventType2 == null) {
                    eventType2 = "";
                }
                string = C1697090u9g.LJJIFFI(string, eventType2, this.LIZIZ, mapHashMapOf, 28);
                if (string == null) {
                    string = "";
                }
            }
            try {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.LIZ, string);
                smartRouteBuildRoute.withCallback(new AbsOpenResultCallback() { // from class: X.0u5L
                    @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                    public final void onSuccess() {
                        super.onSuccess();
                        EventCenter.registerJsEventSubscriber("entertainment_coupon_page_event", this.LIZ.LJIILLIIL);
                    }

                    @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                    public final void onActionResult(Object obj) {
                        super.onActionResult(obj);
                    }

                    @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                    public final void onMissed(String str3) {
                        super.onMissed(str3);
                        PopupInfoManager.LJ = 2;
                    }

                    @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                    public final void onFail(String str3, String str4) {
                    }
                });
                smartRouteBuildRoute.open();
                this.LJIILJJIL = System.currentTimeMillis();
                LJII("ce_open_coupon_page", new LinkedHashMap());
                this.LJ.postDelayed(this.LJIJ, 6000L);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.po.pop8", "oppop", "java/lang/Exception", ProfileManager.VERSION);
                PopupInfoManager.LJ = 2;
                LJ();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(java.lang.String r17, java.util.Map<java.lang.String, java.lang.String> r18) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1694360u5H.LJII(java.lang.String, java.util.Map):void");
    }

    @Override // X.InterfaceC1297420jl3
    public final void LIZLLL(String shareTicketUrl, final C1299790jos callback) {
        boolean z;
        String aid;
        String aid2;
        Long lValueOf;
        Long lValueOf2;
        String strValueOf;
        EntertainmentProductStruct entertainmentProductStruct;
        PreviewConfig previewConfigLIZIZ;
        PreviewConfig previewConfigLIZIZ2;
        Intrinsics.checkNotNullParameter(shareTicketUrl, "shareTicketUrl");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJIJJLI = callback;
        try {
            ALog.e("Popup_Controller", "initShareTickPage start ");
            C281320Atb c281320AtbLIZ = C281310Ata.LIZ(shareTicketUrl);
            Aweme aweme = this.LIZIZ;
            if (aweme == null || !C1693080u3D.LIZLLL(aweme) || C1693090u3E.LJIIJ(aweme)) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                aid = "";
            } else {
                aid = this.LIZIZ.getAid();
            }
            c281320AtbLIZ.LIZ("a_id", aid);
            c281320AtbLIZ.LIZ("container_id", String.valueOf(this.LIZ.hashCode()));
            FeedParam feedParam = this.LIZJ;
            if (feedParam == null) {
                ALog.e("Popup_Controller", "initShareTickPage return because mParam is null ");
                return;
            }
            MobTracker mobTracker = MobTracker.INSTANCE;
            String eventType = feedParam.getEventType();
            Aweme aweme2 = this.LIZIZ;
            mobTracker.getClass();
            Map<? extends String, ? extends String> mapLJII = MobTracker.LJII(aweme2, eventType, false);
            Aweme aweme3 = this.LIZIZ;
            if (aweme3 == null || (aid2 = aweme3.getPlayletFromGroupId()) == null) {
                aid2 = this.LIZJ.getAid();
            }
            Pair[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("enter_from", this.LIZJ.getEventType());
            String previousPage = this.LIZJ.getPreviousPage();
            if (previousPage == null) {
                previousPage = "";
            }
            pairArr[1] = TuplesKt.to("previous_page", previousPage);
            pairArr[2] = TuplesKt.to("from_group_id", aid2);
            C1694610u5g c1694610u5g = C1694610u5g.LIZIZ;
            Boolean boolValueOf = Boolean.valueOf(this.LIZJ.isFromBarFirstVideo());
            String enterBarFrom = this.LIZJ.getEnterBarFrom();
            String strLJIIIIZZ = C1695730u7U.LJIIIIZZ(this.LIZIZ);
            Aweme aweme4 = this.LIZIZ;
            String seriesId = null;
            if (aweme4 != null && (previewConfigLIZIZ2 = C1693090u3E.LIZIZ(aweme4)) != null) {
                lValueOf = Long.valueOf(previewConfigLIZIZ2.startTime);
            } else {
                lValueOf = null;
            }
            Aweme aweme5 = this.LIZIZ;
            if (aweme5 != null && (previewConfigLIZIZ = C1693090u3E.LIZIZ(aweme5)) != null) {
                lValueOf2 = Long.valueOf(previewConfigLIZIZ.endTime);
            } else {
                lValueOf2 = null;
            }
            try {
                JSONObject jSONObjectLIZJ = c1694610u5g.LIZJ(boolValueOf, enterBarFrom, aid2, strLJIIIIZZ, "draw", lValueOf, lValueOf2, false, null, this.LIZJ.getEventType());
                C1691440u0Z.LIZIZ(jSONObjectLIZJ, this.LIZIZ);
                ExtensionsKt.putAll(jSONObjectLIZJ, c1694610u5g.LJIILIIL(null, this.LIZJ, true));
                pairArr[3] = TuplesKt.to("track_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ));
                Aweme aweme6 = this.LIZIZ;
                if (aweme6 != null && (entertainmentProductStruct = aweme6.entertainmentProductInfo) != null && C1692800u2l.LIZIZ(entertainmentProductStruct)) {
                    strValueOf = String.valueOf(IsShowLimitedFreeNotice.SHOW.getType());
                } else {
                    strValueOf = String.valueOf(IsShowLimitedFreeNotice.NOT_SHOW.getType());
                }
                pairArr[4] = TuplesKt.to("is_show_limited_free_notice", strValueOf);
                HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                c1694610u5g.LJIILJJIL(this.LIZJ, mapHashMapOf, this.LIZIZ, false);
                mapHashMapOf.putAll(c1694610u5g.LJIJI(this.LIZJ));
                FeedParam feedParam2 = this.LIZJ;
                Aweme aweme7 = this.LIZIZ;
                if (aweme7 != null) {
                    seriesId = aweme7.getSeriesId();
                }
                mapHashMapOf.putAll(c1694610u5g.LJJIFFI(feedParam2, seriesId));
                mapHashMapOf.putAll(c1694610u5g.LJIJ(this.LIZJ));
                c1694610u5g.LJIIZILJ(this.LIZIZ, mapHashMapOf);
                c1694610u5g.LJIL(this.LIZIZ, mapHashMapOf);
                if (mapLJII != null) {
                    mapHashMapOf.putAll(mapLJII);
                }
                for (Map.Entry<String, String> entry : mapHashMapOf.entrySet()) {
                    c281320AtbLIZ.LIZ(entry.getKey(), entry.getValue());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("append pramas key=");
                    sb.append(entry.getKey());
                    sb.append(" value=");
                    sb.append(entry.getValue());
                    Log.i("Popup_Controller", StringBuilderCache.release(sb));
                }
                String string = c281320AtbLIZ.LIZLLL().toString();
                String eventType2 = this.LIZJ.getEventType();
                if (eventType2 == null) {
                    eventType2 = "";
                }
                String strLJJIFFI = C1697090u9g.LJJIFFI(string, eventType2, this.LIZIZ, mapHashMapOf, 28);
                if (strLJJIFFI == null) {
                    strLJJIFFI = "";
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.LIZ, strLJJIFFI);
                smartRouteBuildRoute.withCallback(new AbsOpenResultCallback() { // from class: X.0u5K
                    @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                    public final void onSuccess() {
                        super.onSuccess();
                        EventCenter.registerJsEventSubscriber("red_envelope_page_status", this.LIZ.LJIIZILJ);
                    }

                    @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                    public final void onActionResult(Object obj) {
                        super.onActionResult(obj);
                    }

                    @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                    public final void onMissed(String str) {
                        super.onMissed(str);
                        callback.onClose();
                    }

                    @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                    public final void onFail(String str, String str2) {
                    }
                });
                smartRouteBuildRoute.open();
                this.LJIILL = System.currentTimeMillis();
                Pair[] pairArr2 = new Pair[2];
                try {
                    pairArr2[0] = TuplesKt.to("share_type", ProfileManager.VERSION);
                    pairArr2[1] = TuplesKt.to("page_type", "");
                    LJII("ce_open_gift_ticket_page", MapsKt__MapsKt.mutableMapOf(pairArr2));
                    this.LJ.postDelayed(this.LJIJI, 6000L);
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.po.pop8", "inshtic2pag", "java/lang/Exception", ProfileManager.VERSION);
                    callback.onClose();
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0u5I] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0u5J] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0Ucr] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0Ucq] */
    public C1694360u5H(Aweme aweme, FeedParam feedParam, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = aweme;
        this.LIZJ = feedParam;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PopupController_<init>_mainHandler");
        this.LJ = transmitHandler;
        this.LIZLLL = SharedPrefHelper.LIZJ(context, "Popup_Controller");
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        this.LJFF = (RePurchaseVM) ViewModelProviders.of(fragmentActivity).get(RePurchaseVM.class);
        this.LJIIL = (IAPAutoUnlockViewModel) ViewModelProviders.of(fragmentActivity).get(IAPAutoUnlockViewModel.class);
        this.LJIILLIIL = new JsEventSubscriber() { // from class: X.0u5I
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) throws JSONException {
                int iAsInt;
                C1694360u5H c1694360u5H;
                ApplyCouponScene applyCouponScene;
                Aweme aweme2;
                SeriesStructV2 seriesStructV2;
                XDynamic xDynamic;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null && (xDynamic = params.get("type")) != null) {
                    iAsInt = xDynamic.asInt();
                } else {
                    iAsInt = 0;
                }
                if (iAsInt == CouponPageEvent.COUPON_PAGE_OPEN_EVENT.getType()) {
                    C1694360u5H c1694360u5H2 = this.a;
                    if (c1694360u5H2.LJIILJJIL != 0) {
                        QmiHandler.removeCallbacks2(c1694360u5H2.LJ, c1694360u5H2.LJIJ);
                        this.a.LJII("ce_coupon_page_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("error_code", CouponPageErrorCode.CE_COUPON_PAGE_SHOW_SUCCESS.getCode()), TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - this.a.LJIILJJIL))));
                        this.a.LJIILJJIL = 0L;
                        return;
                    }
                }
                if (iAsInt > 0 && this.a.LJI == ApplyCouponScene.SeriesAwemeEnter) {
                    PopupInfoManager.LJ = 2;
                    if (iAsInt == CouponPageEvent.COUPON_PAGE_USE_EVENT.getType()) {
                        C1694360u5H c1694360u5H3 = this.a;
                        if ((!C1693080u3D.LIZLLL(c1694360u5H3.LIZIZ) || C1693090u3E.LJIIJ(c1694360u5H3.LIZIZ) || C1693080u3D.LJIIIZ(c1694360u5H3.LIZIZ)) && (aweme2 = c1694360u5H3.LIZIZ) != null && (seriesStructV2 = aweme2.seriesInfo) != null && !C1694940u6D.LJ(seriesStructV2)) {
                            this.a.LJFF();
                            return;
                        }
                    }
                    this.a.LJ();
                    return;
                }
                if (iAsInt == CouponPageEvent.COUPON_PAGE_LEAVE_EVENT.getType() && ((applyCouponScene = (c1694360u5H = this.a).LJI) == ApplyCouponScene.SeriesAwemeLeave || applyCouponScene == ApplyCouponScene.SeriesCenterLeave || applyCouponScene == ApplyCouponScene.SeriesTabLeave)) {
                    InterfaceC1694430u5O interfaceC1694430u5O = c1694360u5H.LJIIJJI;
                    if (interfaceC1694430u5O != null) {
                        interfaceC1694430u5O.LIZIZ();
                        return;
                    }
                    return;
                }
                if (iAsInt == CouponPageEvent.COUPON_PAGE_USE_EVENT.getType()) {
                    C1694360u5H c1694360u5H4 = this.a;
                    if (c1694360u5H4.LJI == ApplyCouponScene.SeriesAwemeLeave) {
                        PopupInfoManager.LJ = 2;
                        c1694360u5H4.LJFF();
                    }
                }
            }
        };
        this.LJIIZILJ = new JsEventSubscriber() { // from class: X.0u5J
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String strAsString;
                InterfaceC1694420u5N interfaceC1694420u5N;
                XDynamic xDynamic;
                XDynamic xDynamic2;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params == null || (xDynamic2 = params.get("type")) == null || (strAsString = xDynamic2.asString()) == null) {
                    strAsString = "open";
                }
                int iAsInt = 0;
                if (Intrinsics.areEqual(strAsString, "open")) {
                    C1694360u5H c1694360u5H = this.a;
                    if (c1694360u5H.LJIILL != 0) {
                        QmiHandler.removeCallbacks2(c1694360u5H.LJ, c1694360u5H.LJIJI);
                        this.a.LJII("ce_gift_ticket_page_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("share_type", ProfileManager.VERSION), TuplesKt.to("page_type", ""), TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - this.a.LJIILL)), TuplesKt.to("error_code", CouponPageErrorCode.CE_COUPON_PAGE_SHOW_SUCCESS.getCode())));
                        this.a.LJIILL = 0L;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("redPageSubscriber ");
                    sb.append(jsEvent);
                    sb.append(" 开红包");
                    ALog.i("Popup_Controller", StringBuilderCache.release(sb));
                    return;
                }
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null && (xDynamic = params2.get("status")) != null) {
                    iAsInt = xDynamic.asInt();
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("redPageSubscriber ");
                sb2.append(jsEvent);
                sb2.append(' ');
                sb2.append(iAsInt);
                sb2.append(" 关红包");
                ALog.i("Popup_Controller", StringBuilderCache.release(sb2));
                if (iAsInt != 2 && (interfaceC1694420u5N = this.a.LJIJJLI) != null) {
                    interfaceC1694420u5N.onClose();
                }
            }
        };
        this.LJIJ = new Runnable() { // from class: X.0Ucr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJII("ce_coupon_page_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("error_code", CouponPageErrorCode.CE_COUPON_PAGE_SHOW_TIME_OUT.getCode()), TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - this.a.LJIILJJIL))));
            }
        };
        this.LJIJI = new Runnable() { // from class: X.0Ucq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJII("ce_gift_ticket_page_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("error_code", CouponPageErrorCode.CE_COUPON_PAGE_SHOW_TIME_OUT.getCode()), TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - this.a.LJIILJJIL))));
            }
        };
    }

    @Override // X.InterfaceC1297420jl3
    public final void LIZIZ(ApplyCouponScene scene, Boolean bool, ApplyCouponScene applyCouponScene) {
        String strName;
        String str;
        Boolean boolValueOf;
        com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<C1694410u5M> nextLiveData;
        C1693240u3T c1693240u3T;
        EntertainmentProductStruct entertainmentProductStruct;
        SeriesStructV2 seriesStructV2;
        SeriesStructV2 seriesStructV22;
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start fetchPopupInfo scene:");
        sb.append(scene.name());
        sb.append(" needRetain:");
        sb.append(bool);
        sb.append(" retainScene:");
        if (applyCouponScene != null) {
            strName = applyCouponScene.name();
        } else {
            strName = null;
        }
        sb.append(strName);
        ALog.i("Popup_Controller", StringBuilderCache.release(sb));
        this.LJIIIIZZ = scene;
        this.LJIIIZ = applyCouponScene;
        if (scene == ApplyCouponScene.SeriesAwemeEnter) {
            Aweme aweme = this.LIZIZ;
            if (aweme != null && (seriesStructV22 = aweme.seriesInfo) != null && Intrinsics.areEqual(C1694940u6D.LJI(seriesStructV22), Boolean.FALSE)) {
                ALog.i("Popup_Controller", "fetchPopupInfo return 非付费短剧不请求");
                return;
            }
            Aweme aweme2 = this.LIZIZ;
            if (aweme2 == null || (seriesStructV2 = aweme2.seriesInfo) == null || C1694940u6D.LJ(seriesStructV2)) {
                ALog.i("Popup_Controller", "fetchPopupInfo return 当前剧已完全解锁");
                return;
            }
        }
        ALog.i("Popup_Controller", "fetchPopupInfo ready to fetch");
        long jLJI = -1;
        try {
            SharedPrefHelper sharedPrefHelper = this.LIZLLL;
            if (sharedPrefHelper != null) {
                jLJI = sharedPrefHelper.LJI(scene.name(), -1L);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fetchPopupInfo nextPopupTime:");
            sb2.append(jLJI);
            ALog.i("Popup_Controller", StringBuilderCache.release(sb2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.po.pop8", "fetpopi", "java/lang/Exception", ProfileManager.VERSION);
        }
        Aweme aweme3 = this.LIZIZ;
        if (aweme3 != null && (entertainmentProductStruct = aweme3.entertainmentProductInfo) != null) {
            str = entertainmentProductStruct.productIdStr;
        } else {
            str = null;
        }
        this.LJII = str;
        if (jLJI < System.currentTimeMillis() / 1000 || ((c1693240u3T = (C1693240u3T) PlayletSpringFestivalSetting.LIZIZ.getValue()) != null && c1693240u3T.LIZJ())) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("fetchPopupInfo ready to open because nextPopupTime:");
            sb3.append(jLJI);
            sb3.append(" || loadPopupCouponNoTimeCheck：");
            C1693240u3T c1693240u3T2 = (C1693240u3T) PlayletSpringFestivalSetting.LIZIZ.getValue();
            if (c1693240u3T2 != null) {
                boolValueOf = Boolean.valueOf(c1693240u3T2.LIZJ());
            } else {
                boolValueOf = null;
            }
            sb3.append(boolValueOf);
            ALog.i("Popup_Controller", StringBuilderCache.release(sb3));
            if (StringsKt__StringsKt.contains$default((CharSequence) scene.name(), (CharSequence) "SeriesAweme", false, 2, (Object) null)) {
                scene = ApplyCouponScene.SeriesAweme;
            } else if (StringsKt__StringsKt.contains$default((CharSequence) scene.name(), (CharSequence) "SeriesCenter", false, 2, (Object) null)) {
                scene = ApplyCouponScene.SeriesCenter;
            }
            RePurchaseVM rePurchaseVM = this.LJFF;
            if (rePurchaseVM != null) {
                rePurchaseVM.Yk1(this.LIZIZ, scene, this.LJII);
            }
            RePurchaseVM rePurchaseVM2 = this.LJFF;
            if (rePurchaseVM2 != null && (nextLiveData = rePurchaseVM2.e) != null) {
                nextLiveData.observe(CommonUtilsKt.LJIIJ(this.LIZ), new C510520JtP(new ALambdaS917S0100000_33(this, 516)), true);
            }
        }
    }
}
