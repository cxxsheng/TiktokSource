package X;

import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.143d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202446143d implements InterfaceC19936012sd {
    public static final C202446143d a = new C202446143d();
    public static volatile ConcurrentHashMap<String, Long> b;

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(final String type, final C19948512ue c19948512ue) {
        String strLJIIIZ;
        InterfaceC912590ZkM featureManager;
        Intrinsics.checkNotNullParameter(type, "type");
        String strLJIIIZ2 = null;
        if (c19948512ue != null) {
            strLJIIIZ = c19948512ue.LJIIIZ("enterType");
        } else {
            strLJIIIZ = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(strLJIIIZ)) {
            Lazy lazy = ServiceCache.LIZ;
            IFeatureService iFeatureService = (IFeatureService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IFeatureService.class);
            if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                if (c19948512ue != null) {
                    strLJIIIZ2 = c19948512ue.LJIIIZ("enterType");
                }
                featureManager.LJIILL("cur_enter_from_merge", strLJIIIZ2, FeatureType.DYNAMIC);
            }
        }
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0IRs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Long l;
                if (C202446143d.b == null) {
                    C202446143d.b = new ConcurrentHashMap<>();
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                ConcurrentHashMap<String, Long> concurrentHashMap = C202446143d.b;
                if (concurrentHashMap != null && (l = concurrentHashMap.get(type)) != null) {
                    String str = type;
                    C19948512ue c19948512ue2 = c19948512ue;
                    if (jCurrentTimeMillis - l.longValue() >= 1000) {
                        ConcurrentHashMap<String, Long> concurrentHashMap2 = C202446143d.b;
                        if (concurrentHashMap2 != null) {
                            concurrentHashMap2.put(str, Long.valueOf(jCurrentTimeMillis));
                        }
                        C202446143d.LIZ(jCurrentTimeMillis, str, c19948512ue2);
                        return;
                    }
                    return;
                }
                String str2 = type;
                C19948512ue c19948512ue3 = c19948512ue;
                ConcurrentHashMap<String, Long> concurrentHashMap3 = C202446143d.b;
                if (concurrentHashMap3 != null) {
                    concurrentHashMap3.put(str2, Long.valueOf(jCurrentTimeMillis));
                }
                C202446143d.LIZ(jCurrentTimeMillis, str2, c19948512ue3);
            }
        });
    }

    public static void LIZ(long j, String str, C19948512ue c19948512ue) {
        InterfaceC912590ZkM featureManager;
        String aid;
        Boolean boolLIZLLL;
        String strLJIIIZ;
        Aweme awemeLIZ;
        Lazy lazy = ServiceCache.LIZ;
        boolean zBooleanValue = false;
        IFeatureService iFeatureService = (IFeatureService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ml_common_event_");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            Pair[] pairArr = new Pair[4];
            String str2 = "";
            if (c19948512ue == null || (awemeLIZ = C19947612uV.LIZ(c19948512ue)) == null || (aid = awemeLIZ.getAid()) == null) {
                aid = "";
            }
            pairArr[0] = TuplesKt.to("aweme_id", aid);
            if (c19948512ue != null && (strLJIIIZ = c19948512ue.LJIIIZ("enterType")) != null) {
                str2 = strLJIIIZ;
            }
            pairArr[1] = TuplesKt.to("aweme_enter_type", str2);
            pairArr[2] = TuplesKt.to("time", String.valueOf(j));
            if (c19948512ue != null && (boolLIZLLL = c19948512ue.LIZLLL("pauseEventIsPagePaused")) != null) {
                zBooleanValue = boolLIZLLL.booleanValue();
            }
            pairArr[3] = TuplesKt.to("pause_event_is_page_paused", String.valueOf(zBooleanValue));
            featureManager.LJII(MapsKt__MapsKt.mapOf(pairArr), strRelease);
        }
    }
}
