package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.keva.Keva;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13T3, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13T3 {
    public static int LIZ;
    public static int LIZIZ;
    public static final HashSet<String> LIZJ = new HashSet<>();
    public static final HashSet<String> LIZLLL = new HashSet<>();
    public static long LJ;
    public static long LJFF;
    public static Boolean LJI;

    static {
        if (!PlayerSettingCenter.isEnableOppLazyOpt().booleanValue()) {
            LIZJ();
        }
    }

    public static boolean LIZJ() {
        Boolean bool = LJI;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = Keva.getRepo("offline_mode").getBoolean("is_first", true);
        LJI = Boolean.valueOf(z);
        return z;
    }

    public static int LIZLLL() {
        Context context;
        WeakReference<Context> weakReference = C20187213s3.LJFF;
        if (weakReference != null) {
            context = weakReference.get();
        } else {
            context = null;
        }
        NetworkUtils.NetworkType networkTypeFast = NetworkUtils.getNetworkTypeFast(context);
        if (!networkTypeFast.isAvailable()) {
            return 4;
        }
        if (networkTypeFast == NetworkUtils.NetworkType.MOBILE_5G) {
            return 3;
        }
        if (networkTypeFast.is4GOrHigher() || !networkTypeFast.isWifi()) {
            return 2;
        }
        return 1;
    }

    public static void LJI(Aweme aweme) {
        if (aweme == null || aweme.getOfflineType() <= 0) {
            return;
        }
        HashSet<String> hashSet = LIZLLL;
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        hashSet.add(aid);
    }

    public static void LJIIJJI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.getOfflineType() <= 0) {
            return;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_active_mode_render_first_frame", (Map<String, String>) LIZIZ(aweme), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeMobHelper", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeMobHelper", "reportRenderFirstFrame", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    public static void LJIIIIZZ(Aweme aweme) {
        if (aweme == null || aweme.getOfflineType() <= 0) {
            return;
        }
        LIZIZ++;
        HashSet<String> hashSet = LIZJ;
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        hashSet.add(aid);
        if (aweme.getOfflineType() > 0) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_active_mode_play_start", (Map<String, String>) LIZIZ(aweme), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeMobHelper", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeMobHelper", "reportPlayStart", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
        }
    }

    public static void LJIIIZ(int i) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("has_cache", 1);
        eventMapBuilderNewBuilder.appendParam("network_status", LIZLLL());
        eventMapBuilderNewBuilder.appendParam("order", LIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_mode_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeMobHelper", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeMobHelper", "reportOfflineModeStatus", "(I)V", "0");
    }

    public static void LJ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        LJFF = System.currentTimeMillis();
        LIZ++;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("had_download", 1);
        eventMapBuilderNewBuilder.appendParam("has_cache", 1);
        eventMapBuilderNewBuilder.appendParam("network_status", LIZLLL());
        eventMapBuilderNewBuilder.appendParam("order", LIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_mode_enter", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeMobHelper", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeMobHelper", "reportOfflineModeEnter", "(Ljava/lang/String;)V", "0");
        if (LIZJ()) {
            LJI = Boolean.FALSE;
            Keva.getRepo("offline_mode").storeBoolean("is_first", false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r7) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13T3.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme):java.util.Map");
    }

    public static void LJII(long j, Aweme aweme) {
        if (aweme == null || aweme.getOfflineType() <= 0) {
            return;
        }
        LJ += j;
    }

    public static HashMap LIZ(Aweme aweme, String str) {
        HashMap map = new HashMap();
        if (aweme.getOfflineType() <= 0) {
            if (Intrinsics.areEqual(str, "offline_mode")) {
                map.put("offline_mode_video_type", ProfileManager.VERSION);
                map.put("data_from", "2");
            }
            return map;
        }
        int i = 2;
        if (aweme.getOfflineType() == 1) {
            if (aweme.getMixInfo() != null) {
                i = 3;
            }
        } else if (aweme.getOfflineType() == 2) {
            i = 1;
        } else {
            i = -1;
        }
        map.put("offline_mode_video_type", String.valueOf(i));
        map.put("data_from", "2");
        return map;
    }

    public static void LJIIJ(Aweme aweme, MediaError mediaError) {
        if (aweme == null || aweme.getOfflineType() <= 0) {
            return;
        }
        Map mapLIZIZ = LIZIZ(aweme);
        if (mapLIZIZ != null && mediaError != null) {
            mapLIZIZ.put("error_code", String.valueOf(mediaError.errorCode));
            mapLIZIZ.put("error_extra", String.valueOf(mediaError.errorExtra));
            String string = mediaError.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            mapLIZIZ.put("error", string);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_active_mode_play_failed", (Map<String, String>) mapLIZIZ, "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeMobHelper", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeMobHelper", "reportPlayFailed", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/playerkit/model/MediaError;)V", "0");
    }

    public static void LJIIL(Aweme aweme, String type, String reason) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (aweme == null) {
            return;
        }
        Map mapLIZIZ = LIZIZ(aweme);
        if (mapLIZIZ != null) {
            mapLIZIZ.put("type", type);
            mapLIZIZ.put(MiPushCommandMessage.KEY_REASON, reason);
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            mapLIZIZ.put("aid", aid);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_active_mode_store_failed", (Map<String, String>) mapLIZIZ, "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeMobHelper", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeMobHelper", "reportStoreFailed", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    public static void LJFF(int i, String enterFrom, String exitMethod) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        HashSet<String> hashSet = LIZLLL;
        eventMapBuilderNewBuilder.appendParam("finish_count", hashSet.size());
        eventMapBuilderNewBuilder.appendParam("had_download", 1);
        eventMapBuilderNewBuilder.appendParam("has_cache", 1);
        eventMapBuilderNewBuilder.appendParam("is_first", LIZJ() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("network_level", TTNetInit.getEffectiveConnectionType());
        eventMapBuilderNewBuilder.appendParam("network_speed", Double.valueOf(C13Q2.LIZ().LIZ));
        eventMapBuilderNewBuilder.appendParam("network_status", LIZLLL());
        eventMapBuilderNewBuilder.appendParam("order", LIZ);
        eventMapBuilderNewBuilder.appendParam("play_duration", LJ);
        eventMapBuilderNewBuilder.appendParam("stay_duration", System.currentTimeMillis() - LJFF);
        eventMapBuilderNewBuilder.appendParam("unique_finish_count", hashSet.size());
        HashSet<String> hashSet2 = LIZJ;
        eventMapBuilderNewBuilder.appendParam("uvv_count", hashSet2.size());
        eventMapBuilderNewBuilder.appendParam("vv_count", LIZIZ);
        eventMapBuilderNewBuilder.appendParam("cache_status", i);
        eventMapBuilderNewBuilder.appendParam("exit_by_panel", 0);
        eventMapBuilderNewBuilder.appendParam("exit_method", exitMethod);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_mode_consumption", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeMobHelper", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeMobHelper", "reportOfflineModeConsumption", "(Ljava/lang/String;ILjava/lang/String;)V", "0");
        LJ = 0L;
        LIZIZ = 0;
        hashSet2.clear();
        hashSet.clear();
    }
}
