package X;

import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.UrlBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.entertainment.ab.FixErrorExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.payment.experiment.FeedEntBillPreloadPersonalStrategyEnable;
import com.ss.android.ugc.aweme.payment.experiment.FeedPaymentEntBillCardUrl;
import com.ss.android.ugc.aweme.payment.experiment.OtherPaymentEntBillCardExperiment;
import com.ss.android.ugc.aweme.payment.experiment.PlayletPaymentEntBillCardExperiment;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.VideoType;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.PreviewConfig;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0u5c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694570u5c implements InterfaceC1694710u5q {
    public static final String[] LJFF = {"homepage_hot", "homepage_follow", "homepage_playlet_stream"};
    public final String LIZLLL;
    public final Map<String, String> LJ;

    @Override // X.InterfaceC1694710u5q
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1694710u5q
    public final void getBid() {
    }

    @Override // X.InterfaceC1694710u5q
    public final String LIZIZ(Aweme aweme) {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("iap_ent_bill_");
        sb.append(this.LIZLLL);
        sb.append('_');
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        return StringBuilderCache.release(sb);
    }

    public C1694570u5c(String mEventType, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        this.LIZLLL = mEventType;
        this.LJ = map;
    }

    public final boolean LIZLLL(Aweme aweme, VideoItemParams videoItemParams, String eventType) {
        IPaymentService iPaymentServiceLJIILJJIL;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (aweme.isSeriesAweme()) {
            C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
            if (c1697760uAl.LJIIZILJ(aweme) && !c1697760uAl.LJIILLIIL(aweme) && (iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL()) != null && iPaymentServiceLJIILJJIL.LJII(videoItemParams)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1694710u5q
    public final Uri LIZ(Context activity, String eventType, VideoItemParams videoItemParams, Aweme aweme, String clientSessionId) throws JSONException {
        String str;
        boolean z;
        String previousPage;
        Boolean boolValueOf;
        String enterBarFrom;
        Long lValueOf;
        Long lValueOf2;
        FeedParam feedParam;
        FeedParam feedParam2;
        FeedParam feedParam3;
        FeedParam feedParam4;
        String str2;
        String str3;
        String str4;
        boolean z2;
        boolean z3;
        boolean z4;
        FeedParam feedParamLJJ;
        FeedParam feedParamLJJ2;
        FeedParam feedParamLJJ3;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(clientSessionId, "clientSessionId");
        if (aweme == null) {
            return null;
        }
        ALog.i("EntBillCardPreloaderFactory", "generateUri, processUrl-> start");
        MobTracker.INSTANCE.getClass();
        Map<? extends String, ? extends String> mapLJII = MobTracker.LJII(aweme, eventType, false);
        if (mapLJII != null) {
            str = mapLJII.get("from_group_id");
        } else {
            str = null;
        }
        TicketEntrance ticketEntrance = TicketEntrance.AUTO_SHOW;
        new LinkedHashMap();
        boolean zLIZIZ = PlayletPaymentEntBillCardExperiment.LIZIZ();
        String[] strArr = LJFF;
        if ((zLIZIZ && ArraysKt___ArraysKt.contains(strArr, eventType)) || (PlayletPaymentEntBillCardExperiment.LIZJ() && !ArraysKt___ArraysKt.contains(strArr, eventType))) {
            z = true;
        } else {
            z = false;
        }
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("enter_from", eventType);
        if (videoItemParams != null && (feedParamLJJ3 = videoItemParams.LJJ()) != null) {
            previousPage = feedParamLJJ3.getPreviousPage();
        } else {
            previousPage = null;
        }
        String strLIZ = "";
        if (previousPage == null) {
            previousPage = "";
        }
        pairArr[1] = TuplesKt.to("previous_page", previousPage);
        pairArr[2] = TuplesKt.to("ticket_entrance", ticketEntrance.getType());
        C1694610u5g c1694610u5g = C1694610u5g.LIZIZ;
        if (videoItemParams != null && (feedParamLJJ2 = videoItemParams.LJJ()) != null) {
            boolValueOf = Boolean.valueOf(feedParamLJJ2.isFromBarFirstVideo());
        } else {
            boolValueOf = null;
        }
        if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null) {
            enterBarFrom = feedParamLJJ.getEnterBarFrom();
        } else {
            enterBarFrom = null;
        }
        String strLJIIIIZZ = C1695730u7U.LJIIIIZZ(aweme);
        PreviewConfig previewConfigLIZIZ = C1693090u3E.LIZIZ(aweme);
        if (previewConfigLIZIZ != null) {
            lValueOf = Long.valueOf(previewConfigLIZIZ.startTime);
        } else {
            lValueOf = null;
        }
        PreviewConfig previewConfigLIZIZ2 = C1693090u3E.LIZIZ(aweme);
        if (previewConfigLIZIZ2 != null) {
            lValueOf2 = Long.valueOf(previewConfigLIZIZ2.endTime);
        } else {
            lValueOf2 = null;
        }
        boolean z5 = false;
        JSONObject jSONObjectLIZJ = c1694610u5g.LIZJ(boolValueOf, enterBarFrom, str, strLJIIIIZZ, "click", lValueOf, lValueOf2, aweme.isSeriesAweme(), aweme.getPlaySlideMethod(), eventType);
        C1691440u0Z.LIZIZ(jSONObjectLIZJ, aweme);
        pairArr[3] = TuplesKt.to("track_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ));
        HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        if (videoItemParams == null || (feedParam = videoItemParams.LJJ()) == null) {
            feedParam = new FeedParam();
        }
        c1694610u5g.LJIILJJIL(feedParam, mapHashMapOf, aweme, true);
        if (videoItemParams == null || (feedParam2 = videoItemParams.LJJ()) == null) {
            feedParam2 = new FeedParam();
        }
        mapHashMapOf.putAll(c1694610u5g.LJIJI(feedParam2));
        if (videoItemParams == null || (feedParam3 = videoItemParams.LJJ()) == null) {
            feedParam3 = new FeedParam();
        }
        mapHashMapOf.putAll(c1694610u5g.LJJIFFI(feedParam3, aweme.getSeriesId()));
        if (videoItemParams == null || (feedParam4 = videoItemParams.LJJ()) == null) {
            feedParam4 = new FeedParam();
        }
        mapHashMapOf.putAll(c1694610u5g.LJIJ(feedParam4));
        if (mapLJII != null) {
            mapHashMapOf.putAll(mapLJII);
        }
        MixStruct mixInfo = aweme.getMixInfo();
        if (mixInfo != null) {
            JSONObject jSONObject = new JSONObject();
            String str5 = mixInfo.mixId;
            if (str5 == null) {
                str5 = "";
            }
            jSONObject.put("compilation_id", str5);
            jSONObject.put("is_playlet_compilation", C1699130uCy.LJIJ(mixInfo) ? 1 : 0);
            mapHashMapOf.put("extra_log", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        c1694610u5g.LJIIZILJ(aweme, mapHashMapOf);
        c1694610u5g.LJIL(aweme, mapHashMapOf);
        mapHashMapOf.put("block_ui_ab", "4");
        mapHashMapOf.put("collection_block_ab", String.valueOf(OtherPaymentEntBillCardExperiment.LIZIZ()));
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        mapHashMapOf.put("block_ui_need_show_preview", str2);
        EntertainmentProductStruct entertainmentProductStruct = aweme.entertainmentProductInfo;
        if (entertainmentProductStruct == null || (str3 = entertainmentProductStruct.productIdStr) == null) {
            str3 = "";
        }
        mapHashMapOf.put("product_id", str3);
        String seriesId = aweme.getSeriesId();
        if (seriesId == null) {
            seriesId = "";
        }
        String strValueOf = String.valueOf(VideoType.SERIES.getType());
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(C1695870u7i.LIZLLL(aweme), "短剧 · ", "", false, 4, (Object) null);
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        mapHashMapOf.put("a_id", aid);
        mapHashMapOf.put("content_id", seriesId);
        mapHashMapOf.put("video_type", strValueOf);
        mapHashMapOf.put("current_episode", String.valueOf(aweme.getSeriesCurrentEpisode()));
        mapHashMapOf.put("product_title", strReplace$default);
        mapHashMapOf.put("enable_preload", "all");
        mapHashMapOf.put("is_preload_scene", ProfileManager.VERSION);
        Pair[] pairArr2 = new Pair[2];
        pairArr2[0] = TuplesKt.to("enter_from", eventType);
        String strLIZIZ = C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme));
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        pairArr2[1] = TuplesKt.to("logid", strLIZIZ);
        HashMap mapHashMapOf2 = MapsKt__MapsKt.hashMapOf(pairArr2);
        C1694470u5S c1694470u5S = C1694470u5S.LIZIZ;
        if (FeedEntBillPreloadPersonalStrategyEnable.LIZ()) {
            EntertainmentProductStruct entertainmentProductStruct2 = aweme.entertainmentProductInfo;
            if (entertainmentProductStruct2 != null) {
                str4 = entertainmentProductStruct2.feedBuySchema;
            } else {
                str4 = null;
            }
        } else {
            str4 = (String) FeedPaymentEntBillCardUrl.LIZ.getValue();
        }
        HashMap map = new HashMap(mapHashMapOf);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (((Boolean) FixErrorExp.LIZ.getValue()).booleanValue()) {
            InterfaceC1697150u9m interfaceC1697150u9mLIZLLL = C1697140u9l.LIZLLL();
            if (interfaceC1697150u9mLIZLLL != null && interfaceC1697150u9mLIZLLL.LJIILLIIL()) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4) {
                String playletFromGroupId = aweme.getPlayletFromGroupId();
                if (playletFromGroupId == null && (playletFromGroupId = aweme.getAid()) == null) {
                    playletFromGroupId = "";
                }
                linkedHashMap.put("from_group_id", playletFromGroupId);
            }
        }
        Map<String, String> map2 = this.LJ;
        if (map2 != null) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (value != null) {
                    if (value.length() > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        linkedHashMap.put(key, value);
                    }
                }
            }
        }
        String strLIZIZ2 = c1694470u5S.LIZIZ(activity, null, aweme, str4, clientSessionId, map, mapHashMapOf2, linkedHashMap);
        Uri uri = Uri.parse(new UrlBuilder(strLIZIZ2).build());
        String host = uri.getHost();
        if (host != null && host.equals("webcast_redirect")) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            ALog.i("EntBillCardPreloaderFactory", "generateUri, processUrl start short url redirect");
            try {
                strLIZ = C1484010oc0.LIZ(strLIZIZ2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.per1.fac.EntBillCardPreloadFactory", "generateUri", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("generateUri, processUrl error:");
                sb.append(e);
                ALog.e("EntBillCardPreloaderFactory", StringBuilderCache.release(sb));
            }
            if (strLIZ.length() > 0) {
                z5 = true;
            }
            if (!z5 || !(!StringsKt__StringsKt.isBlank(strLIZ))) {
                return null;
            }
            Uri uri2 = Uri.parse(strLIZ);
            ALog.i("EntBillCardPreloaderFactory", "generateUri, processUrl short url redirect process success, uri = " + uri2);
            return uri2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("generateUri, processUrl, not short link, direct, uri = ");
        sb2.append(uri);
        ALog.i("EntBillCardPreloaderFactory", StringBuilderCache.release(sb2));
        return uri;
    }
}
