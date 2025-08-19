package com.bytedance.android.ec.core.monitor.fps;

import X.C0E24;
import X.C362260E2b;
import com.bytedance.android.ec.core.monitor.MonitorSceneWrapper;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class FpsMonitorFactory {
    public static final Companion Companion = new Companion();
    public static final HashMap<String, C362260E2b> LIZ = new HashMap<>();
    public static final HashMap<String, C0E24> LIZIZ = new HashMap<>();

    public static final class Companion {
        public static void LIZ(String sceneName) {
            Intrinsics.checkNotNullParameter(sceneName, "sceneName");
            FpsMonitorFactory.LIZ.remove(sceneName);
        }

        @JvmStatic
        public static C0E24 LIZLLL(MonitorScenes monitorScene) {
            Intrinsics.checkNotNullParameter(monitorScene, "monitorScene");
            return LIZJ(new MonitorSceneWrapper(monitorScene, null, null));
        }

        @JvmStatic
        public final FpsMonitor get(MonitorScenes monitorScene) {
            Intrinsics.checkNotNullParameter(monitorScene, "monitorScene");
            return LIZIZ(new MonitorSceneWrapper(monitorScene, null, null));
        }

        @JvmStatic
        public static C362260E2b LIZIZ(MonitorSceneWrapper monitorSceneWrapper) {
            Intrinsics.checkNotNullParameter(monitorSceneWrapper, "monitorSceneWrapper");
            HashMap<String, C362260E2b> map = FpsMonitorFactory.LIZ;
            C362260E2b c362260E2b = map.get(monitorSceneWrapper.getSceneName());
            if (c362260E2b != null) {
                return c362260E2b;
            }
            C362260E2b c362260E2b2 = new C362260E2b(monitorSceneWrapper);
            map.put(monitorSceneWrapper.getSceneName(), c362260E2b2);
            return c362260E2b2;
        }

        @JvmStatic
        public static C0E24 LIZJ(MonitorSceneWrapper monitorSceneWrapper) {
            Intrinsics.checkNotNullParameter(monitorSceneWrapper, "monitorSceneWrapper");
            HashMap<String, C0E24> map = FpsMonitorFactory.LIZIZ;
            C0E24 c0e24 = map.get(monitorSceneWrapper.getSceneName());
            if (c0e24 != null) {
                return c0e24;
            }
            C0E24 c0e242 = new C0E24(monitorSceneWrapper);
            map.put(monitorSceneWrapper.getSceneName(), c0e242);
            return c0e242;
        }
    }
}
