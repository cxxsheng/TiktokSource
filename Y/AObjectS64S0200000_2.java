package Y;

import X.C04I8;
import X.C04IU;
import X.C04IW;
import X.C04IX;
import X.C04JG;
import X.C04L1;
import X.C04O6;
import X.C04W4;
import X.C0ZUS;
import X.C1115004Hp;
import X.C1115104Hq;
import X.C1115204Hr;
import X.C1115604Hv;
import X.C1116204Ib;
import X.C1116504Ie;
import X.C1120204Jp;
import X.C1122704Ko;
import X.C1148870ftS;
import X.C1494105mK;
import X.C1494905mS;
import X.C1498605n3;
import X.C2359291HGy;
import X.C289910BHu;
import X.C902200ZKt;
import X.InterfaceC1122804Kp;
import X.InterfaceC1162204Zt;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.widget.liveboxview.HybridLiveBoxView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.newfollow.ui.AutoWarpView;
import com.ss.android.ugc.aweme.poi.bean.PoiCommentData;
import com.ss.android.ugc.aweme.poi.bean.PoiCommentGetResponse;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateGradeStruct;
import com.ss.android.ugc.aweme.poi.ui.comment.CommentGradeAutoWarpAdapter;
import com.ss.android.ugc.aweme.poi.ui.comment.PoiCommentActivity;
import com.ss.android.ugc.aweme.poi.ui.comment.PoiCommentDialogFragment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public class AObjectS64S0200000_2 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
        }
    }

    public static final void onChanged$10(AObjectS64S0200000_2 aObjectS64S0200000_2, Object obj) {
        C04I8 c04i8 = (C04I8) aObjectS64S0200000_2.l1;
        C1116204Ib c1116204Ib = (C1116204Ib) aObjectS64S0200000_2.l0;
        c04i8.getClass();
        C04I8.LJIILL(c1116204Ib, (String) obj);
    }

    public static final void onChanged$11(AObjectS64S0200000_2 aObjectS64S0200000_2, Object obj) {
        C1115604Hv c1115604Hv = (C1115604Hv) aObjectS64S0200000_2.l1;
        C1116204Ib c1116204Ib = (C1116204Ib) aObjectS64S0200000_2.l0;
        c1115604Hv.getClass();
        C1115604Hv.LJIIZILJ(c1116204Ib, (String) obj);
    }

    public static final void onChanged$2(AObjectS64S0200000_2 aObjectS64S0200000_2, Object obj) {
        Function2 function2 = (Function2) aObjectS64S0200000_2.l0;
        ObservableEmitter observableEmitter = (ObservableEmitter) aObjectS64S0200000_2.l1;
        Intrinsics.checkNotNull(observableEmitter);
        function2.invoke(observableEmitter, ((KVData) obj).getData());
    }

    public static final void onChanged$1(AObjectS64S0200000_2 aObjectS64S0200000_2, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((Function2) aObjectS64S0200000_2.l0).invoke("play", null);
            ((HybridLiveBoxView) aObjectS64S0200000_2.l1).handlePoster(true);
        } else {
            ((Function2) aObjectS64S0200000_2.l0).invoke("pause", null);
        }
    }

    public static final void onChanged$14(AObjectS64S0200000_2 aObjectS64S0200000_2, Object obj) {
        KVData kVData = (KVData) obj;
        C1115004Hp c1115004Hp = (C1115004Hp) aObjectS64S0200000_2.l1;
        C1116204Ib c1116204Ib = (C1116204Ib) aObjectS64S0200000_2.l0;
        c1115004Hp.getClass();
        if (((InterfaceC1122804Kp) c1116204Ib.LIZ(InterfaceC1122804Kp.class)).Rp0() && kVData != null && kVData.getKey() == "cmd_live_end_countdown_to_next_room") {
            ((InterfaceC1122804Kp) c1116204Ib.LIZ(InterfaceC1122804Kp.class)).Ct().tN(c1115004Hp.d.LIZLLL.LJLLLLLL);
        }
    }

    public static final void onChanged$3(AObjectS64S0200000_2 aObjectS64S0200000_2, Object obj) {
        MutableLiveData<Boolean> firstFrame;
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(obj, bool)) {
            IRoomEventHub eventHub = ((ILivePlayerClient) aObjectS64S0200000_2.l0).getEventHub();
            if (eventHub != null && (firstFrame = eventHub.getFirstFrame()) != null) {
                firstFrame.setValue(bool);
            }
            final C0ZUS c0zus = (C0ZUS) aObjectS64S0200000_2.l1;
            ViewGroup viewGroup = c0zus.containerView;
            if (viewGroup != null) {
                TimonTransmit.android_view_View_postDelayed(viewGroup, new Runnable() { // from class: X.04RI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewGroup viewGroup2;
                        C0ZUS c0zus2 = c0zus;
                        ImageView imageView = c0zus2.v2;
                        if (imageView != null) {
                            ViewParent parent = imageView.getParent();
                            if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, imageView);
                            }
                            imageView.setImageBitmap(null);
                            c0zus2.v2 = null;
                            Bitmap bitmap = c0zus2.x2;
                            if (bitmap != null) {
                                bitmap.recycle();
                            }
                        }
                    }
                }, 300L);
            }
        }
    }

    public static final void onChanged$0(AObjectS64S0200000_2 aObjectS64S0200000_2, Object obj) {
        RoomSession roomSession;
        ILivePlayerClient iLivePlayerClientCurPlayer;
        C04JG c04jg = (C04JG) aObjectS64S0200000_2.l1;
        C04IW c04iw = (C04IW) aObjectS64S0200000_2.l0;
        int iIntValue = ((Integer) ((KVData) obj).getData()).intValue();
        c04jg.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Current state");
        sb.append(iIntValue);
        ALogger.i("FoldDevice", StringBuilderCache.release(sb));
        if (C04L1.LIZ.getValue().booleanValue() && (roomSession = c04iw.LIZLLL) != null && (iLivePlayerClientCurPlayer = LivePlatformPlayerManager.curPlayer(Long.valueOf(roomSession.LJIIL).longValue())) != null) {
            iLivePlayerClientCurPlayer.extraRenderController().LJIIIIZZ();
        }
    }

    public static final void onChanged$7(AObjectS64S0200000_2 aObjectS64S0200000_2, Object obj) {
        C1115104Hq c1115104Hq = (C1115104Hq) aObjectS64S0200000_2.l0;
        final C1116204Ib c1116204Ib = (C1116204Ib) aObjectS64S0200000_2.l1;
        final C1116504Ie c1116504Ie = c1115104Hq.b;
        if (c1116204Ib.LJIIZILJ != null) {
            if (C04O6.LIZJ()) {
                ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
                if (currentClient != null) {
                    currentClient.getBitmap(new Function1() { // from class: X.04Is
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            C1116504Ie c1116504Ie2 = c1116504Ie;
                            C1116204Ib c1116204Ib2 = c1116204Ib;
                            C1122704Ko c1122704Ko = new C1122704Ko();
                            c1122704Ko.LIZ = (Bitmap) obj2;
                            c1122704Ko.LIZIZ = c1116504Ie2.LIZJ.getPlayerView().getRenderView().getWidth();
                            c1122704Ko.LIZJ = c1116504Ie2.LIZJ.getPlayerView().getRenderView().getHeight();
                            c1116204Ib2.LJIIZILJ.lambda$put$1("data_save_back_record_preview_info", c1122704Ko);
                            return null;
                        }
                    });
                    return;
                }
                return;
            }
            C1122704Ko c1122704Ko = new C1122704Ko();
            c1122704Ko.LIZ = c1116504Ie.LIZJ.getPlayerView().getRenderView().getBitmap();
            c1122704Ko.LIZIZ = c1116504Ie.LIZJ.getPlayerView().getRenderView().getWidth();
            c1122704Ko.LIZJ = c1116504Ie.LIZJ.getPlayerView().getRenderView().getHeight();
            c1116204Ib.LJIIZILJ.lambda$put$1("data_save_back_record_preview_info", c1122704Ko);
        }
    }

    public static final void onChanged$8(AObjectS64S0200000_2 aObjectS64S0200000_2, Object obj) {
        C04IX c04ix = (C04IX) aObjectS64S0200000_2.l0;
        C1116204Ib c1116204Ib = (C1116204Ib) aObjectS64S0200000_2.l1;
        c04ix.getClass();
        if (((InterfaceC1122804Kp) c1116204Ib.LIZ(InterfaceC1122804Kp.class)).Rp0()) {
            Pair<Integer, Integer> videoSize = c04ix.d.LIZLLL.getVideoSize();
            if (videoSize.getFirst().intValue() > 0 && videoSize.getSecond().intValue() > 0 && c1116204Ib.LJII.getView().getWidth() > 0 && c1116204Ib.LJII.getView().getHeight() > 0 && c04ix.f) {
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtYm1 = C04IU.LIZLLL(c1116204Ib).ym1();
                Boolean bool = Boolean.FALSE;
                interfaceC1162204ZtYm1.setValue(bool);
                c04ix.f = false;
                c04ix.LJIILLIIL(c1116204Ib, bool);
            }
        }
    }

    public static final void onChanged$9(AObjectS64S0200000_2 aObjectS64S0200000_2, Object obj) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show((LiveDialog) aObjectS64S0200000_2.l0);
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_SCREENSHOT_NOT_SHOW_SECURITY_DIALOG;
        Boolean bool = Boolean.TRUE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        HashMap map = new HashMap();
        map.put("anchor_id", ((C1148870ftS) aObjectS64S0200000_2.l1).LIZ.getOwnerUserIdString());
        map.put("room_id", ((C1148870ftS) aObjectS64S0200000_2.l1).LIZ.getIdStr());
        C2359291HGy.LIZLLL().sendLog("livesdk_screencap_guide_panel_show", map, new Object[0]);
    }

    public static final void onChanged$12(AObjectS64S0200000_2 aObjectS64S0200000_2, Object obj) {
        C1115204Hr c1115204Hr = (C1115204Hr) aObjectS64S0200000_2.l1;
        C1116204Ib c1116204Ib = (C1116204Ib) aObjectS64S0200000_2.l0;
        c1115204Hr.getClass();
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        int iIntValue = 1;
        int iIntValue2 = 0;
        if (iFeatureService != null) {
            iFeatureService.getFeatureManager().LJIILL("player_stall_count", Integer.valueOf(((Integer) iFeatureService.getFeatureManager().getFeature("player_stall_count", 0)).intValue() + 1), FeatureType.MONITOR);
        }
        if (c1115204Hr.i == null) {
            IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
            if (C04IU.LIZLLL(c1116204Ib).Bn1().hasValue() && iStrategyService != null) {
                Map map = (Map) iStrategyService.getFactor("long_loading_info", (String) new HashMap(), false, false).getValue();
                if (map.get("loading_inteval") != null && (map.get("loading_inteval") instanceof Double)) {
                    iIntValue2 = ((Double) map.get("loading_inteval")).intValue();
                }
                if (map.get("count_interval") != null && (map.get("count_interval") instanceof Double)) {
                    iIntValue = ((Double) map.get("count_interval")).intValue();
                }
                if (iIntValue2 > 0 && iIntValue > c1115204Hr.j) {
                    c1115204Hr.i = Observable.timer(iIntValue2, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS268S0200000_2(c1115204Hr, iStrategyService, 25));
                }
            }
        }
    }

    public static final void onChanged$13(AObjectS64S0200000_2 aObjectS64S0200000_2, Object obj) {
        String str = (String) obj;
        C1115204Hr c1115204Hr = (C1115204Hr) aObjectS64S0200000_2.l1;
        C1116204Ib c1116204Ib = (C1116204Ib) aObjectS64S0200000_2.l0;
        C1116504Ie c1116504Ie = (C1116504Ie) c1115204Hr.a;
        if (!c1116504Ie.LJIIJ) {
            C902200ZKt c902200ZKt = c1116504Ie.LJI;
            String str2 = c1116504Ie.LJIIL;
            c902200ZKt.getClass();
            if (C902200ZKt.LIZ(str)) {
                str2 = str;
            }
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            c1116504Ie.LJIIL = str2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("multi_linker_sei record first sei: ");
            sb.append(((C1116504Ie) c1115204Hr.a).LJIIL);
            ALogger.e("RoomPlayerBusiness", StringBuilderCache.release(sb));
            if (!TextUtils.isEmpty(((C1116504Ie) c1115204Hr.a).LJIIL) && ((C1116504Ie) c1115204Hr.a).LIZJ != null) {
                ALogger.e("RoomPlayerBusiness", "multi_linker_sei record first sei and set to player widget");
                C1116504Ie c1116504Ie2 = (C1116504Ie) c1115204Hr.a;
                c1116504Ie2.LIZJ.setFirstSei(c1116504Ie2.LJIIL);
            }
            if (!((C1116504Ie) c1115204Hr.a).LJIIJJI) {
                ((C1120204Jp) c1116204Ib.LIZIZ("RoomDataConst_live_room_rev_container_context")).LIZJ.LIZLLL(c1116204Ib.LJIIJ, c1116204Ib.LJIIZILJ, ((C1116504Ie) c1115204Hr.a).LJIIL, c1115204Hr.k.LIZLLL);
                ((C1116504Ie) c1115204Hr.a).LJIIJJI = true;
            }
        }
        ((C1116504Ie) c1115204Hr.a).LJIIJ = true;
        try {
            JSONObject rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(str);
            if (rawSeiJsonObject.has("ts")) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C04IU.LIZLLL(c1116204Ib).Km1().setValue(new C04W4(rawSeiJsonObject.optLong("ts", jCurrentTimeMillis), jCurrentTimeMillis));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.pl.r.roo31", "oseiu", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("parse sei ts error");
            sb2.append(e.getMessage());
            ALogger.e("RoomPlayerBusiness", StringBuilderCache.release(sb2));
        }
    }

    public static final void onChanged$4(AObjectS64S0200000_2 aObjectS64S0200000_2, Object obj) {
        String poiId;
        PoiCommentGetResponse poiCommentGetResponse = (PoiCommentGetResponse) obj;
        if (poiCommentGetResponse == null) {
            ((DmtStatusView) ((PoiCommentDialogFragment) aObjectS64S0200000_2.l0)._$_findCachedViewById(R.id.ec4)).showError();
            return;
        }
        Integer statusCode = poiCommentGetResponse.getStatusCode();
        if (statusCode != null && statusCode.intValue() == 0 && Intrinsics.areEqual(poiCommentGetResponse.getHasRate(), Boolean.TRUE)) {
            ((PoiCommentDialogFragment) aObjectS64S0200000_2.l0)._$_findCachedViewById(R.id.rhb).setVisibility(0);
            PoiCommentData poiCommentData = ((PoiCommentDialogFragment) aObjectS64S0200000_2.l0).mPoiCommentData;
            if (poiCommentData != null) {
                poiId = poiCommentData.getPoiId();
            } else {
                poiId = null;
            }
            EventBusWrapper.post(new C1494905mS(poiId));
            ((PoiCommentDialogFragment) aObjectS64S0200000_2.l0)._$_findCachedViewById(R.id.container).setVisibility(8);
            ((PoiCommentDialogFragment) aObjectS64S0200000_2.l0)._$_findCachedViewById(R.id.ec4).setVisibility(8);
            return;
        }
        Integer statusCode2 = poiCommentGetResponse.getStatusCode();
        if (statusCode2 != null && statusCode2.intValue() == 0 && Intrinsics.areEqual(poiCommentGetResponse.getHasRate(), Boolean.FALSE)) {
            ((PoiCommentDialogFragment) aObjectS64S0200000_2.l0)._$_findCachedViewById(R.id.container).setVisibility(0);
            ((PoiCommentDialogFragment) aObjectS64S0200000_2.l0)._$_findCachedViewById(R.id.ec4).setVisibility(8);
            ((PoiCommentDialogFragment) aObjectS64S0200000_2.l0).adjustViewByExperiment(poiCommentGetResponse);
            ((PoiCommentDialogFragment) aObjectS64S0200000_2.l0).configCommonView((PoiCommentData) aObjectS64S0200000_2.l1, poiCommentGetResponse);
            return;
        }
        Context contextRequireContext = ((PoiCommentDialogFragment) aObjectS64S0200000_2.l0).requireContext();
        String statusMsg = poiCommentGetResponse.getStatusMsg();
        if (statusMsg == null) {
            statusMsg = "";
        }
        DmtToast.makeNeutralToast(contextRequireContext, statusMsg, 0).show();
    }

    public static final void onChanged$6(AObjectS64S0200000_2 aObjectS64S0200000_2, Object obj) {
        AppCompatImageView appCompatImageView;
        if (((Boolean) obj).booleanValue()) {
            DuxCheckBox duxCheckBox = ((C1498605n3) aObjectS64S0200000_2.l0).k;
            if (duxCheckBox != null) {
                ViewExtensionsKt.LJIIIIZZ(duxCheckBox);
            }
            AppCompatImageView appCompatImageView2 = ((C1498605n3) aObjectS64S0200000_2.l0).n;
            if (appCompatImageView2 != null) {
                ViewExtensionsKt.makeGone(appCompatImageView2);
            }
            DuxTextView duxTextView = ((C1498605n3) aObjectS64S0200000_2.l0).l;
            if (duxTextView != null) {
                duxTextView.setMaxWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 71, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            if (((C1498605n3) aObjectS64S0200000_2.l0).j2()) {
                ((View) aObjectS64S0200000_2.l1).setBackgroundColor(0);
                return;
            } else {
                ((View) aObjectS64S0200000_2.l1).setBackgroundResource(R.color.__res_0x7f060040);
                return;
            }
        }
        DuxCheckBox duxCheckBox2 = ((C1498605n3) aObjectS64S0200000_2.l0).k;
        if (duxCheckBox2 != null) {
            ViewExtensionsKt.makeGone(duxCheckBox2);
        }
        if (Intrinsics.areEqual(((C1498605n3) aObjectS64S0200000_2.l0).j, "watch_later_list") && (appCompatImageView = ((C1498605n3) aObjectS64S0200000_2.l0).n) != null) {
            ViewExtensionsKt.LJIIIIZZ(appCompatImageView);
        }
        DuxTextView duxTextView2 = ((C1498605n3) aObjectS64S0200000_2.l0).l;
        if (duxTextView2 != null) {
            duxTextView2.setMaxWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 82, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        ((View) aObjectS64S0200000_2.l1).setBackgroundColor(0);
    }

    public static final void onChanged$5(AObjectS64S0200000_2 aObjectS64S0200000_2, Object obj) {
        String str;
        String backendTypeCode;
        PoiCommentGetResponse poiCommentGetResponse = (PoiCommentGetResponse) obj;
        if (poiCommentGetResponse == null) {
            ((DmtStatusView) ((PoiCommentActivity) aObjectS64S0200000_2.l0)._$_findCachedViewById(R.id.ec4)).showError();
            return;
        }
        Integer statusCode = poiCommentGetResponse.getStatusCode();
        if (statusCode != null && statusCode.intValue() == 0 && Intrinsics.areEqual(poiCommentGetResponse.getHasRate(), Boolean.TRUE)) {
            ((PoiCommentActivity) aObjectS64S0200000_2.l0).X3();
            return;
        }
        Integer statusCode2 = poiCommentGetResponse.getStatusCode();
        String str2 = "";
        if (statusCode2 != null && statusCode2.intValue() == 0 && Intrinsics.areEqual(poiCommentGetResponse.getHasRate(), Boolean.FALSE)) {
            C1494105mK c1494105mK = ((PoiCommentActivity) aObjectS64S0200000_2.l0).b;
            if (c1494105mK == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c1494105mK = null;
            }
            PoiCommentData poiCommentData = c1494105mK.h;
            if (poiCommentData != null) {
                PoiStruct poiInfo = poiCommentGetResponse.getPoiInfo();
                if (poiInfo != null) {
                    backendTypeCode = poiInfo.getBackendTypeCode();
                } else {
                    backendTypeCode = null;
                }
                poiCommentData.setPoiBackendType(String.valueOf(backendTypeCode));
            }
            ((PoiCommentActivity) aObjectS64S0200000_2.l0).getClass();
            ((PoiCommentActivity) aObjectS64S0200000_2.l0)._$_findCachedViewById(R.id.container).setVisibility(0);
            ((PoiCommentActivity) aObjectS64S0200000_2.l0)._$_findCachedViewById(R.id.ec4).setVisibility(8);
            List<PoiTagRateGradeStruct> rateGrade = poiCommentGetResponse.getRateGrade();
            if (rateGrade != null) {
                PoiCommentActivity poiCommentActivity = (PoiCommentActivity) aObjectS64S0200000_2.l0;
                CommentGradeAutoWarpAdapter commentGradeAutoWarpAdapter = new CommentGradeAutoWarpAdapter(2, rateGrade, (AutoWarpView) poiCommentActivity._$_findCachedViewById(R.id.zxg), ((PoiCommentData) aObjectS64S0200000_2.l1).getSelectType(), null, null, true, true);
                poiCommentActivity.c = commentGradeAutoWarpAdapter;
                commentGradeAutoWarpAdapter.LJIIIIZZ = new ALambdaS886S0100000_2(poiCommentActivity, 318);
                CommentGradeAutoWarpAdapter commentGradeAutoWarpAdapter2 = poiCommentActivity.c;
                if (commentGradeAutoWarpAdapter2 != null) {
                    commentGradeAutoWarpAdapter2.LJIIIZ = new ALambdaS833S0100000_2(poiCommentActivity, 358);
                }
                ((AutoWarpView) poiCommentActivity._$_findCachedViewById(R.id.j71)).setAdapter(poiCommentActivity.c);
            }
            TextView textView = (TextView) ((PoiCommentActivity) aObjectS64S0200000_2.l0)._$_findCachedViewById(R.id.t63);
            PoiStruct poiInfo2 = poiCommentGetResponse.getPoiInfo();
            if (poiInfo2 == null || (str = poiInfo2.poiName) == null) {
                str = "";
            }
            textView.setText(str);
            TextView textView2 = (TextView) ((PoiCommentActivity) aObjectS64S0200000_2.l0)._$_findCachedViewById(R.id.hx2);
            String contentPrompt = poiCommentGetResponse.getContentPrompt();
            if (contentPrompt != null) {
                str2 = contentPrompt;
            }
            textView2.setHint(str2);
            C1494105mK c1494105mK2 = ((PoiCommentActivity) aObjectS64S0200000_2.l0).b;
            if (c1494105mK2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c1494105mK2 = null;
            }
            c1494105mK2.Yk1("show_comment_bar_detail", null);
            return;
        }
        PoiCommentActivity poiCommentActivity2 = (PoiCommentActivity) aObjectS64S0200000_2.l0;
        String statusMsg = poiCommentGetResponse.getStatusMsg();
        if (statusMsg != null) {
            str2 = statusMsg;
        }
        DmtToast.makeNeutralToast(poiCommentActivity2, str2, 0).show();
    }

    public AObjectS64S0200000_2(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
