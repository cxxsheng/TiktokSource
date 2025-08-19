package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.livesdk.config.AnchorRoomLoadOptConfig;
import com.bytedance.android.livesdk.config.setting.AnchorPerformanceConfig;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.perf.WidgetCostModule;
import com.bytedance.ies.sdk.widgets.perf.WidgetPerfManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oUF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1479200oUF implements C0Q42 {
    public static boolean LIZIZ;
    public static final C1479200oUF LIZ = new C1479200oUF();
    public static final HashMap<String, C1479220oUH> LIZJ = new HashMap<>();
    public static final PriorityQueue<C1479230oUI> LIZLLL = new PriorityQueue<>(100, new Comparator() { // from class: X.0oUG
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((C1479230oUI) obj2).LIZIZ - ((C1479230oUI) obj).LIZIZ;
        }
    });

    public static void LIZLLL() {
        if (!AnchorPerformanceConfig.open()) {
            return;
        }
        C944720aaB c944720aaB = new C944720aaB("ttlive_anchor_inter_biz_cost_monitor", LiveTracingMonitor.EventModule.OPEN_LIVE);
        c944720aaB.LJIILIIL(0);
        c944720aaB.LJFF = true;
        LIZIZ(c944720aaB);
        for (Map.Entry<String, C1479220oUH> entry : LIZJ.entrySet()) {
            if (entry.getValue().LIZJ > 0) {
                c944720aaB.LJI(entry.getValue().LIZJ, entry.getKey());
            }
        }
        c944720aaB.LIZ().LIZ();
        LIZJ.clear();
    }

    public static void LIZJ() {
        if (!AnchorPerformanceConfig.open()) {
            return;
        }
        Map<String, WidgetCostModule> widgetMap = WidgetPerfManager.getInstance().getWidgetMap();
        LIZLLL.clear();
        Intrinsics.checkNotNull(widgetMap);
        for (Map.Entry<String, WidgetCostModule> entry : widgetMap.entrySet()) {
            String key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
            WidgetCostModule value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            C1479230oUI c1479230oUI = new C1479230oUI(key, value);
            if (c1479230oUI.LIZIZ < 9999) {
                LIZLLL.offer(c1479230oUI);
            }
        }
        int iMin = Math.min(LIZLLL.size(), 10);
        for (int i = 0; i < iMin; i++) {
            C1479230oUI c1479230oUIPoll = LIZLLL.poll();
            if (c1479230oUIPoll == null) {
                return;
            }
            HashMap<String, C1479220oUH> map = LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("widget_main_cost_");
            sb.append(c1479230oUIPoll.LIZ);
            String strRelease = StringBuilderCache.release(sb);
            C1479220oUH c1479220oUH = new C1479220oUH();
            c1479220oUH.LIZJ = c1479230oUIPoll.LIZIZ;
            map.put(strRelease, c1479220oUH);
        }
        LIZLLL.clear();
    }

    @Override // X.C0Q42
    public final void startRecord(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!AnchorPerformanceConfig.open()) {
            return;
        }
        if (C0Q40.LIZIZ == null) {
            C0Q40.LIZIZ = this;
        }
        LIZJ.put(name, new C1479220oUH());
    }

    @Override // X.C0Q42
    public final void LIZ(String name) {
        C1479220oUH c1479220oUH;
        Intrinsics.checkNotNullParameter(name, "name");
        if (AnchorPerformanceConfig.open() && (c1479220oUH = LIZJ.get(name)) != null && c1479220oUH.LIZ != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            c1479220oUH.LIZIZ = jCurrentTimeMillis;
            c1479220oUH.LIZJ = jCurrentTimeMillis - c1479220oUH.LIZ;
        }
    }

    public static void LIZIZ(C944720aaB c944720aaB) {
        String str;
        c944720aaB.LIZJ("live");
        float score = DeviceScoreHelper.getScore(true);
        if (score >= 8.0d) {
            str = ProfileManager.VERSION;
        } else if (score >= 6.0f) {
            str = "2";
        } else if (score > 0.0f) {
            str = "3";
        } else {
            str = "0";
        }
        c944720aaB.LJ("is_continue_room", C279740Ar3.LIZIZ(LIZIZ));
        c944720aaB.LJ("device_score", str);
        c944720aaB.LJ("load_opt_config", C279740Ar3.LIZIZ(AnchorRoomLoadOptConfig.openOpt()));
    }

    public static void LJ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ALogger.i("RoomContextInitError", name);
        if (!AnchorPerformanceConfig.open() || !AnchorRoomLoadOptConfig.openOpt()) {
            return;
        }
        C944720aaB c944720aaB = new C944720aaB("ttlive_anchor_inter_biz_error_monitor", LiveTracingMonitor.EventModule.OPEN_LIVE);
        c944720aaB.LJIILIIL(0);
        c944720aaB.LJFF = true;
        c944720aaB.LJ("is_anchor", C279740Ar3.LIZIZ(AnchorRoomLoadOptConfig.INSTANCE.isAnchor()));
        c944720aaB.LJ(PushMessageHelper.ERROR_TYPE, name);
        c944720aaB.LJIIIIZZ(name, "error_reason");
        LIZIZ(c944720aaB);
        c944720aaB.LIZ().LIZ();
        Exception exc = new Exception("RoomContextInitError");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomContextInitError ");
        sb.append(name);
        SafetyGuard.ensureNotReachHere(exc, StringBuilderCache.release(sb));
    }

    public static long LJFF(String name) {
        HashMap<String, C1479220oUH> map;
        C1479220oUH c1479220oUH;
        Intrinsics.checkNotNullParameter(name, "name");
        if (!AnchorPerformanceConfig.open() || (c1479220oUH = (map = LIZJ).get("inter_load_total")) == null || c1479220oUH.LIZ <= 0 || c1479220oUH.LIZIZ != 0) {
            return -1L;
        }
        if (map.get(name) == null) {
            map.put(name, new C1479220oUH());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1479220oUH c1479220oUH2 = map.get(name);
        if (c1479220oUH2 != null) {
            c1479220oUH2.LIZ = jCurrentTimeMillis;
        }
        C1479220oUH c1479220oUH3 = map.get(name);
        if (c1479220oUH3 != null) {
            c1479220oUH3.LIZLLL = jCurrentTimeMillis;
        }
        return jCurrentTimeMillis;
    }

    public static void LJI(long j, String name) {
        HashMap<String, C1479220oUH> map;
        C1479220oUH c1479220oUH;
        C1479220oUH c1479220oUH2;
        Intrinsics.checkNotNullParameter(name, "name");
        if (AnchorPerformanceConfig.open() && j != -1 && (c1479220oUH = (map = LIZJ).get("inter_load_total")) != null && c1479220oUH.LIZ > 0 && c1479220oUH.LIZIZ == 0 && (c1479220oUH2 = map.get(name)) != null && c1479220oUH2.LIZLLL == j) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            c1479220oUH2.LIZIZ = jCurrentTimeMillis;
            c1479220oUH2.LIZJ += jCurrentTimeMillis - c1479220oUH2.LIZ;
        }
    }
}
