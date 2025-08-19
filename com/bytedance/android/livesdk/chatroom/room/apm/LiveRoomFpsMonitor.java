package com.bytedance.android.livesdk.chatroom.room.apm;

import X.C2370441Hjz;
import X.InterfaceC935650aLY;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.apm.ILiveRoomFpsMonitor;
import com.bytedance.android.livesdk.chatroom.room.apm.LiveRoomFpsMonitor;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public final class LiveRoomFpsMonitor implements ILiveRoomFpsMonitor {
    public static Double LIZJ;
    public static Long LIZLLL;
    public static final LiveRoomFpsMonitor LIZ = new LiveRoomFpsMonitor();
    public static final C2370441Hjz LIZIZ = new C2370441Hjz();
    public static final Lazy LJ = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS349S0000000_51.get$arr$(17));

    public static String LIZ(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 4 ? i != 5 ? "" : "live_long_time_watch_fps" : "live_enter_room_all_widget_load_fps" : "live_enter_room_P2_widget_load_fps" : "live_enter_room_P1_widget_load_fps" : "live_enter_room_P0_widget_load_fps";
    }

    public static void LIZIZ(int i, long j) {
        if (j > 0) {
            String strLIZ = LIZ(i);
            Lazy lazy = LJ;
            IPerformanceManager iPerformanceManager = (IPerformanceManager) lazy.getValue();
            if (iPerformanceManager != null) {
                iPerformanceManager.releaseFpsMonitor(strLIZ);
            }
            IPerformanceManager iPerformanceManager2 = (IPerformanceManager) lazy.getValue();
            if (iPerformanceManager2 != null) {
                iPerformanceManager2.startMonitorFps(strLIZ);
            }
        }
    }

    @Override // com.bytedance.android.live.room.apm.ILiveRoomFpsMonitor
    public final void stopWidgetFpsMonitor(final int i, final long j) {
        if (i == 5) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopWidgetFpsMonitor roomId =");
            sb.append(j);
            ALogger.i("LiveRoomFpsMonitor", StringBuilderCache.release(sb));
        }
        if (j <= 0) {
            return;
        }
        final String strLIZ = LIZ(i);
        Lazy lazy = LJ;
        IPerformanceManager iPerformanceManager = (IPerformanceManager) lazy.getValue();
        if (iPerformanceManager != null) {
            iPerformanceManager.stopMonitorFps(strLIZ, new InterfaceC935650aLY() { // from class: X.1Hk0
                @Override // X.InterfaceC935650aLY
                public final void LIZIZ(double d, JSONObject jSONObject) {
                    C2370441Hjz c2370441Hjz;
                    C2370441Hjz c2370441Hjz2;
                    if (d < 0.0d) {
                        return;
                    }
                    if (i == 5) {
                        LiveRoomFpsMonitor liveRoomFpsMonitor = LiveRoomFpsMonitor.LIZ;
                        LiveRoomFpsMonitor.LIZJ = Double.valueOf(d);
                        LiveRoomFpsMonitor.LIZLLL = Long.valueOf(j);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("stopWidgetFpsMonitor PreLongTimeFps =");
                        sb2.append(LiveRoomFpsMonitor.LIZJ);
                        ALogger.i("LiveRoomFpsMonitor", StringBuilderCache.release(sb2));
                    } else {
                        C2370441Hjz c2370441Hjz3 = LiveRoomFpsMonitor.LIZIZ;
                        if (c2370441Hjz3 != null) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(j);
                            sb3.append(strLIZ);
                            String key = StringBuilderCache.release(sb3);
                            Intrinsics.checkNotNullParameter(key, "key");
                            c2370441Hjz3.LIZ.put(key, Double.valueOf(d));
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("update fps key=");
                            sb4.append(key);
                            sb4.append(", fps=");
                            sb4.append(d);
                            ALogger.i("LiveRoomFpsMonitor", StringBuilderCache.release(sb4));
                        }
                    }
                    if (i == 4) {
                        long j2 = j;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("start report log roomId=");
                        sb5.append(j2);
                        ALogger.i("LiveRoomFpsMonitor", StringBuilderCache.release(sb5));
                        if (j2 > 0 && (c2370441Hjz = LiveRoomFpsMonitor.LIZIZ) != null) {
                            Double d2 = LiveRoomFpsMonitor.LIZJ;
                            Map<String, Double> map = c2370441Hjz.LIZ;
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append(j2);
                            sb6.append("live_enter_room_all_widget_load_fps");
                            if ((map.containsKey(StringBuilderCache.release(sb6)) || d2 != null) && (c2370441Hjz2 = LiveRoomFpsMonitor.LIZIZ) != null) {
                                HashMap map2 = new HashMap();
                                Map<String, Double> map3 = c2370441Hjz2.LIZ;
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append(j2);
                                LiveRoomFpsMonitor liveRoomFpsMonitor2 = LiveRoomFpsMonitor.LIZ;
                                sb7.append(LiveRoomFpsMonitor.LIZ(0));
                                LinkedHashMap linkedHashMap = (LinkedHashMap) map3;
                                map2.put("p0_widget_fps", String.valueOf(linkedHashMap.get(StringBuilderCache.release(sb7))));
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append(j2);
                                sb8.append(LiveRoomFpsMonitor.LIZ(1));
                                map2.put("p1_widget_fps", String.valueOf(linkedHashMap.get(StringBuilderCache.release(sb8))));
                                StringBuilder sb9 = StringBuilderCache.get();
                                sb9.append(j2);
                                sb9.append(LiveRoomFpsMonitor.LIZ(2));
                                map2.put("p2_widget_fps", String.valueOf(linkedHashMap.get(StringBuilderCache.release(sb9))));
                                StringBuilder sb10 = StringBuilderCache.get();
                                sb10.append(j2);
                                sb10.append(LiveRoomFpsMonitor.LIZ(4));
                                map2.put("all_widget_fps", String.valueOf(linkedHashMap.get(StringBuilderCache.release(sb10))));
                                Double d3 = LiveRoomFpsMonitor.LIZJ;
                                if (d3 != null) {
                                    map2.put("long_time_watch_fps", String.valueOf(d3.doubleValue()));
                                }
                                map2.put("current_room_id", String.valueOf(j2));
                                C2366111Hd0 c2366111Hd0 = c2370441Hjz2.LIZIZ;
                                if (c2366111Hd0 != null) {
                                    map2.put("device_rate", c2366111Hd0.LIZJ);
                                    map2.put("is_first_room", c2366111Hd0.LIZ);
                                    map2.put("has_preload_data", c2366111Hd0.LIZIZ);
                                    map2.put("live_model", c2366111Hd0.LIZLLL);
                                    map2.put(Scene.SCENE_SERVICE, c2366111Hd0.LJ);
                                }
                                Long l = LiveRoomFpsMonitor.LIZLLL;
                                if (l != null) {
                                    map2.put("pre_room_id", String.valueOf(l.longValue()));
                                }
                                MiddlewareLiveLogger.inst().sendLog("livesdk_enter_room_fps", map2, new Object[0]);
                                LiveRoomFpsMonitor.LIZJ = null;
                                LiveRoomFpsMonitor.LIZLLL = null;
                                ((LinkedHashMap) c2370441Hjz2.LIZ).clear();
                                c2370441Hjz2.LIZIZ = null;
                                ALogger.i("LiveRoomFpsMonitor", "cleatData");
                                ALogger.i("LiveRoomFpsMonitor", "==========end send log success==========");
                            }
                        }
                    }
                }

                @Override // X.InterfaceC935650aLY
                public final void LIZ(int i2, long j2, long j3) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onBlockReady level =");
                    sb2.append(i);
                    ALogger.i("LiveRoomFpsMonitor", StringBuilderCache.release(sb2));
                }
            });
        }
        IPerformanceManager iPerformanceManager2 = (IPerformanceManager) lazy.getValue();
        if (iPerformanceManager2 != null) {
            iPerformanceManager2.releaseFpsMonitor(strLIZ);
        }
    }
}
