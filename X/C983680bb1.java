package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.GrouponRedDotStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.experiment.setting.NearbyGrouponTabIdToBtmcConfig;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bb1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983680bb1 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(NearbyPageType nearbyPageType) {
        C990460blx lifecycleOwner;
        HashMap map = (HashMap) NearbyGrouponTabIdToBtmcConfig.LIZIZ.getValue();
        InterfaceC983780bbB interfaceC983780bbBLIZ = C981170bWy.LIZ(nearbyPageType);
        if (interfaceC983780bbBLIZ != null) {
            lifecycleOwner = interfaceC983780bbBLIZ.getLifecycleOwner();
        } else {
            lifecycleOwner = null;
        }
        if (!map.isEmpty() && lifecycleOwner != null) {
            InterfaceC980900bWX interfaceC980900bWXLIZIZ = C984700bcf.LIZIZ.LIZIZ(lifecycleOwner);
            if (interfaceC980900bWXLIZIZ == null) {
                return C983810bbE.LIZ(nearbyPageType, "d124904");
            }
            String strLIZ = C983690bb2.LIZ(interfaceC980900bWXLIZIZ);
            if (strLIZ != null && strLIZ.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZ);
                sb.append(".d124904");
                return StringBuilderCache.release(sb);
            }
            return C983810bbE.LIZ(nearbyPageType, "d124904");
        }
        return C983810bbE.LIZ(nearbyPageType, "d124904");
    }

    public static void LIZJ(C983670bb0 params, NearbyPageType pageType) {
        C1B2O fragment;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Map mapLIZIZ = LIZIZ(params, pageType);
        InterfaceC983780bbB interfaceC983780bbBLIZ = C981170bWy.LIZ(pageType);
        if (interfaceC983780bbBLIZ != null && (fragment = interfaceC983780bbBLIZ.getFragment()) != null) {
            C1008860cFd.LJIIJJI(fragment, LIZ(pageType), mapLIZIZ);
        }
        C1002310c54.LIZJ("tab_bottom_notice_click", mapLIZIZ);
    }

    public static void LIZLLL(C983670bb0 params, NearbyPageType pageType) {
        C1B2O fragment;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Map mapLIZIZ = LIZIZ(params, pageType);
        InterfaceC983780bbB interfaceC983780bbBLIZ = C981170bWy.LIZ(pageType);
        if (interfaceC983780bbBLIZ != null && (fragment = interfaceC983780bbBLIZ.getFragment()) != null) {
            C1008860cFd.LJIIJJI(fragment, LIZ(pageType), mapLIZIZ);
        }
        C1002310c54.LIZJ("tab_bottom_notice_show", mapLIZIZ);
    }

    public static Map LIZIZ(C983670bb0 c983670bb0, NearbyPageType nearbyPageType) {
        Map<String, Object> trackParams;
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("homepage_life_tab_name", c983670bb0.LIZ), TuplesKt.to("homepage_life_tab_rank", String.valueOf(c983670bb0.LIZJ)), TuplesKt.to("homepage_life_tab_id", String.valueOf(c983670bb0.LIZIZ)), TuplesKt.to("life_homepage_fresh_type", C997300bwz.LIZIZ(nearbyPageType)));
        C975230bNO.LIZ(mapMutableMapOf, nearbyPageType);
        mapMutableMapOf.put("life_extra_info", C987290bgq.LIZIZ(nearbyPageType));
        try {
            GrouponRedDotStruct grouponRedDotStruct = c983670bb0.LIZLLL;
            if (grouponRedDotStruct != null && grouponRedDotStruct.isShowing() && (trackParams = c983670bb0.LIZLLL.getTrackParams()) != null) {
                for (Map.Entry<String, Object> entry : trackParams.entrySet()) {
                    mapMutableMapOf.put(entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.mul.mob.gro51", "getabp", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return mapMutableMapOf;
    }

    public static void LJ(int i, long j, long j2) {
        if (j2 > 0 && j > 0) {
            C1002310c54.LIZJ("homepage_life_tab_click_fmp", MapsKt__MapsKt.mapOf(TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - j)), TuplesKt.to("update_time", String.valueOf(j2 - j)), TuplesKt.to("homepage_life_tab_id", String.valueOf(i))));
        }
    }
}
