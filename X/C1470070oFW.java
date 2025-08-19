package X;

import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.scene.Scene;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0oFW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1470070oFW extends AbstractC1465370o7w implements InterfaceC1469240oEB {
    @Override // X.InterfaceC1469240oEB
    public final void LJ(PerformanceScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    public final void LJIIJ() {
        C1470080oFX c1470080oFXLIZIZ = C1473370oKq.LIZIZ(PerformanceScene.SHELF_MANAGEMENT_PAGE);
        c1470080oFXLIZIZ.LIZIZ();
        C1470080oFX.LIZ(c1470080oFXLIZIZ, new InterfaceC1470130oFc<C1470080oFX>() { // from class: X.0oFY
            @Override // X.InterfaceC1470130oFc
            public final void onFailure() {
            }

            @Override // X.InterfaceC1470130oFc
            public final void LIZ(C1470080oFX timeline) {
                String str;
                Intrinsics.checkNotNullParameter(timeline, "timeline");
                long jLIZLLL = timeline.LIZLLL("finish", "start");
                long jLIZLLL2 = timeline.LIZLLL("view_created", "start");
                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                Pair[] pairArr = new Pair[5];
                pairArr[0] = TuplesKt.to("_param_for_special", "micro_app");
                if (this.LIZ.getOpenPlatformContext().LJ()) {
                    str = "in_live";
                } else {
                    str = "before_live";
                }
                pairArr[1] = TuplesKt.to("live_status", str);
                pairArr[2] = TuplesKt.to("click_source", timeline.LJIIIIZZ(""));
                pairArr[3] = TuplesKt.to("duration", String.valueOf(jLIZLLL));
                pairArr[4] = TuplesKt.to("ui_init_duration", String.valueOf(jLIZLLL2));
                iLiveLoggerLIZLLL.sendLogWithPrefixCheck("mp_entrance_shelf_page_fp_cost", false, MapsKt__MapsKt.mutableMapOf(pairArr), Room.class);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1470070oFW(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
    }

    public static void LJIIIZ(boolean z) {
        final String str;
        if (z) {
            str = "mp_entrance_anchor_shelf_popup_fp_cost";
        } else {
            str = "mp_entrance_audience_shelf_popup_fp_cost";
        }
        C1470080oFX c1470080oFXLIZIZ = C1473370oKq.LIZIZ(PerformanceScene.SHELF_DIALOG);
        c1470080oFXLIZIZ.LIZIZ();
        C1470080oFX.LIZ(c1470080oFXLIZIZ, new InterfaceC1470130oFc<C1470080oFX>() { // from class: X.0oFa
            @Override // X.InterfaceC1470130oFc
            public final void onFailure() {
            }

            @Override // X.InterfaceC1470130oFc
            public final void LIZ(C1470080oFX timeline) {
                Intrinsics.checkNotNullParameter(timeline, "timeline");
                C2359291HGy.LIZLLL().sendLogWithPrefixCheck(str, false, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("_param_for_special", "micro_app"), TuplesKt.to("click_source", timeline.LJIIIIZZ("")), TuplesKt.to("duration", String.valueOf(timeline.LIZLLL("finish", "start"))), TuplesKt.to("ui_init_duration", String.valueOf(timeline.LIZLLL("view_created", "start")))), Room.class);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LJII(boolean r10) {
        /*
            r9 = 1
            r8 = 0
            if (r10 == 0) goto L70
            com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene r0 = com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene.SHELF_REQUEST
            X.0oFX r1 = X.C1473370oKq.LIZIZ(r0)
            java.lang.String r0 = "audience_is_backend_sucess"
            boolean r0 = r1.LIZJ(r0)
            if (r0 == 0) goto L70
            r7 = 1
        L13:
            com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene r0 = com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene.SHELF_REQUEST
            X.0oFX r1 = X.C1473370oKq.LIZIZ(r0)
            java.lang.String r0 = "audience_backend_end"
            X.0joH r0 = r1.LJIIIZ(r0)
        L1f:
            r5 = 0
            if (r0 == 0) goto L6d
            long r3 = r0.LIZIZ
            com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene r0 = com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene.SHELF_REQUEST
            X.0oFX r0 = X.C1473370oKq.LIZIZ(r0)
            long r0 = r0.LJII()
            long r3 = r3 - r0
        L30:
            if (r7 != 0) goto L40
            com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene r0 = com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene.SHELF_REQUEST
            X.0oFX r2 = X.C1473370oKq.LIZIZ(r0)
            java.lang.String r1 = "finish"
            java.lang.String r0 = "audience_request_start"
            long r5 = r2.LIZLLL(r1, r0)
        L40:
            r0 = 3
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r1 = "request_duration"
            java.lang.String r0 = java.lang.String.valueOf(r5)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2[r8] = r0
            java.lang.String r1 = "backend_duration"
            java.lang.String r0 = java.lang.String.valueOf(r3)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2[r9] = r0
            java.lang.String r1 = "is_backend_success"
            java.lang.String r0 = java.lang.String.valueOf(r7)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 2
            r2[r0] = r1
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r2)
            return r0
        L6d:
            r3 = 0
            goto L30
        L70:
            r7 = 0
            if (r10 != 0) goto L13
            r0 = 0
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1470070oFW.LJII(boolean):java.util.Map");
    }

    public final void LJIIJJI(boolean z) {
        long jLJFF;
        long jLJII;
        long j;
        String str;
        String strValueOf;
        int i;
        long jLIZLLL;
        boolean z2;
        long jLIZLLL2;
        String str2;
        String str3;
        PerformanceScene performanceScene = PerformanceScene.SNOW_FLAKE;
        C1473370oKq.LIZIZ(performanceScene).LIZIZ();
        boolean zLIZJ = C1473370oKq.LIZIZ(performanceScene).LIZJ("is_from_enter");
        PerformanceScene performanceScene2 = PerformanceScene.MINI_APP_CONTEXT;
        long jLIZLLL3 = C1473370oKq.LIZIZ(performanceScene2).LIZLLL("context_initialized", "start");
        long jLIZLLL4 = C1473370oKq.LIZIZ(performanceScene).LIZLLL("finish", "start");
        if (z) {
            PerformanceScene performanceScene3 = PerformanceScene.SHELF_REQUEST;
            C1470080oFX c1470080oFXLIZIZ = C1473370oKq.LIZIZ(performanceScene3);
            synchronized (c1470080oFXLIZIZ) {
                i = c1470080oFXLIZIZ.LIZJ.getInt("anchor_request_source", 0);
            }
            C1470080oFX c1470080oFXLIZIZ2 = C1473370oKq.LIZIZ(performanceScene3);
            C1299420joH c1299420joH = (C1299420joH) CollectionsKt___CollectionsKt.lastOrNull((List) c1470080oFXLIZIZ2.LIZIZ);
            String str4 = null;
            if (c1299420joH != null) {
                str4 = c1299420joH.LIZ;
            }
            if (Intrinsics.areEqual(str4, "finish")) {
                jLIZLLL = c1470080oFXLIZIZ2.LIZLLL("finish", "start");
            } else {
                jLIZLLL = -1;
            }
            if (!zLIZJ && i != 1 && i != 2) {
                z2 = false;
            } else {
                z2 = true;
            }
            long jLJI = C1473370oKq.LIZIZ(performanceScene).LJI("anchor_data_source");
            if (z2) {
                jLIZLLL2 = C1473370oKq.LIZIZ(performanceScene).LJFF() - C1473370oKq.LIZIZ(performanceScene2).LJII();
            } else if (jLJI == 0) {
                jLIZLLL2 = C1473370oKq.LIZIZ(performanceScene).LJFF() - C1473370oKq.LIZIZ(performanceScene3).LJII();
            } else {
                jLIZLLL2 = C1473370oKq.LIZIZ(performanceScene).LIZLLL("finish", "start");
            }
            Map<? extends String, ? extends String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("duration", String.valueOf(jLIZLLL2)), TuplesKt.to("context_init_duration", String.valueOf(jLIZLLL3)), TuplesKt.to("request_duration", String.valueOf(jLIZLLL)), TuplesKt.to("draw_duration", String.valueOf(jLIZLLL4)));
            Pair[] pairArr = new Pair[3];
            if (zLIZJ) {
                str2 = "enter";
            } else {
                str2 = "msg";
            }
            pairArr[0] = TuplesKt.to("toolbar_im_source", str2);
            pairArr[1] = TuplesKt.to("request_source", String.valueOf(i));
            pairArr[2] = TuplesKt.to("data_source", String.valueOf(jLJI));
            MapsKt__MapsKt.mutableMapOf(pairArr);
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            Pair[] pairArr2 = new Pair[2];
            pairArr2[0] = TuplesKt.to("_param_for_special", "micro_app");
            if (z2) {
                str3 = "mount_before_start";
            } else if (jLJI == 0) {
                str3 = "mount_in_live";
            } else {
                str3 = "mount_in_live_with_pc";
            }
            pairArr2[1] = TuplesKt.to("mount_data_source", str3);
            Map<String, String> mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(pairArr2);
            mapMutableMapOf2.putAll(mapMutableMapOf);
            iLiveLoggerLIZLLL.sendLogWithPrefixCheck("mp_entrance_anchor_snow_icon_fp_cost", false, mapMutableMapOf2, Room.class);
            return;
        }
        long jLJI2 = C1473370oKq.LIZIZ(performanceScene2).LJI("audience_enter_room_duration");
        if (zLIZJ) {
            jLJFF = C1473370oKq.LIZIZ(performanceScene).LJFF();
            jLJII = C1473370oKq.LIZIZ(performanceScene2).LJII();
        } else {
            jLJFF = C1473370oKq.LIZIZ(performanceScene).LJFF();
            jLJII = C1473370oKq.LIZIZ(PerformanceScene.SHELF_REQUEST).LJII();
        }
        long j2 = jLJFF - jLJII;
        if (zLIZJ) {
            j = jLJI2 + j2;
        } else {
            j = j2;
        }
        Pair[] pairArr3 = new Pair[6];
        if (zLIZJ) {
            str = "enter";
        } else {
            str = "msg";
        }
        pairArr3[0] = TuplesKt.to("toolbar_im_source", str);
        pairArr3[1] = TuplesKt.to("duration", String.valueOf(j2));
        pairArr3[2] = TuplesKt.to("total_duration", String.valueOf(j));
        if (zLIZJ) {
            strValueOf = String.valueOf(jLJI2);
        } else {
            strValueOf = "0";
        }
        pairArr3[3] = TuplesKt.to("enter_room_duration", strValueOf);
        pairArr3[4] = TuplesKt.to("context_init_duration", String.valueOf(jLIZLLL3));
        pairArr3[5] = TuplesKt.to("draw_duration", String.valueOf(jLIZLLL4));
        Map<? extends String, ? extends String> mapMutableMapOf3 = MapsKt__MapsKt.mutableMapOf(pairArr3);
        mapMutableMapOf3.putAll(LJII(zLIZJ));
        MapsKt__MapsKt.emptyMap();
        ILiveLogger iLiveLoggerLIZLLL2 = C2359291HGy.LIZLLL();
        Map<String, String> mapMutableMapOf4 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("_param_for_special", "micro_app"), TuplesKt.to("room_id", String.valueOf(getOpenPlatformContext().f)));
        mapMutableMapOf4.putAll(mapMutableMapOf3);
        iLiveLoggerLIZLLL2.sendLogWithPrefixCheck("mp_entrance_audience_snow_icon_fp_cost", false, mapMutableMapOf4, new Object[0]);
    }

    @Override // X.InterfaceC1469240oEB
    public final void LJFF(PerformanceScene scene, long j, double d, JSONObject jSONObject) throws NumberFormatException {
        String strValueOf;
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("_param_for_special", "micro_app");
        pairArr[1] = TuplesKt.to(Scene.SCENE_SERVICE, scene.getValue());
        if (d > 60.0d) {
            strValueOf = "60";
        } else {
            strValueOf = String.valueOf(((int) (100 * d)) / 100.0d);
        }
        pairArr[2] = TuplesKt.to("fps", strValueOf);
        pairArr[3] = TuplesKt.to("duration", String.valueOf(j));
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
            float fLIZ = C0BSE.LIZ();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNull(next);
                int i8 = Integer.parseInt(next);
                int iOptInt = jSONObject.optInt(next);
                if (iOptInt > 0) {
                    if (i6 < i8) {
                        i6 = i8;
                    }
                    if (i8 >= 3) {
                        i7 += (int) (iOptInt * i8 * fLIZ);
                    } else {
                        if (i8 != 0) {
                            if (i8 < 3) {
                                i2 += iOptInt;
                            }
                        }
                        i += iOptInt;
                    }
                    if (i8 < 7) {
                        i3 += iOptInt;
                    } else if (i8 < 14) {
                        i4 += iOptInt;
                    } else {
                        i5 += iOptInt;
                    }
                    i += iOptInt;
                }
            }
            mapMutableMapOf.put("total_frames", String.valueOf(i));
            mapMutableMapOf.put("level_1", String.valueOf(i2));
            mapMutableMapOf.put("level_2", String.valueOf(i3));
            mapMutableMapOf.put("level_3", String.valueOf(i4));
            mapMutableMapOf.put("level_4", String.valueOf(i5));
            mapMutableMapOf.put("drop_count", String.valueOf(i2 + i3 + i4 + i5));
            mapMutableMapOf.put("drop_max", String.valueOf(i6));
            mapMutableMapOf.put("block_duration", String.valueOf(i7));
        }
        C2359291HGy.LIZLLL().sendLogWithPrefixCheck("mp_entrance_performance_fluency", false, mapMutableMapOf, Room.class);
    }

    public final void LJI(long j, long j2, long j3, String str, String str2) {
        String str3;
        long jLIZLLL = C1473370oKq.LIZIZ(PerformanceScene.CHOOSE_PAGE).LIZLLL("finish", "start");
        if (jLIZLLL <= 0) {
            return;
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("_param_for_special", "micro_app");
        if (getOpenPlatformContext().LJ()) {
            str3 = "in_live";
        } else {
            str3 = "before_live";
        }
        pairArr[1] = TuplesKt.to("live_status", str3);
        pairArr[2] = TuplesKt.to("click_source", str2);
        pairArr[3] = TuplesKt.to("type", str);
        pairArr[4] = TuplesKt.to("context_init_duration", String.valueOf(jLIZLLL));
        pairArr[5] = TuplesKt.to("ui_init_duration", String.valueOf(j));
        pairArr[6] = TuplesKt.to("request_duration", String.valueOf(j2));
        pairArr[7] = TuplesKt.to("duration", String.valueOf(jLIZLLL + j3));
        iLiveLoggerLIZLLL.sendLogWithPrefixCheck("mp_entrance_choose_list_fp_cost", false, MapsKt__MapsKt.mutableMapOf(pairArr), Room.class);
    }

    public static void LJIIIIZZ(int i, long j, long j2, long j3, String desc, String str) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("_param_for_special", "micro_app");
        pairArr[1] = TuplesKt.to("room_id", String.valueOf(j));
        pairArr[2] = TuplesKt.to("state", String.valueOf(i));
        pairArr[3] = TuplesKt.to("desc", desc);
        pairArr[4] = TuplesKt.to("err_code", String.valueOf(j2));
        if (str == null) {
            str = "";
        }
        pairArr[5] = TuplesKt.to("err_msg", str);
        pairArr[6] = TuplesKt.to("duration", String.valueOf(j3));
        iLiveLoggerLIZLLL.sendLogWithPrefixCheck("mp_audience_backend_monitor", false, MapsKt__MapsKt.mutableMapOf(pairArr), new Object[0]);
    }
}
