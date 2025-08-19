package X;

import android.os.Debug;
import android.os.SystemClock;
import com.bytedance.locallife.aweme.groupon.basic.utils.ThreadUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedMemoryDetailUploadExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2MultiTabOptExperiment;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.memory.MemoryStateRig;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0bdZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C985260bdZ {
    public static TransmitHandler LIZ;
    public static volatile C0UVZ LIZIZ;
    public static volatile C0UVZ LIZJ;
    public static volatile C985290bdc LIZLLL;
    public static InterfaceC980900bWX LJ;
    public static InterfaceC973680bKt LJFF;
    public static NearbyPageType LJII;
    public static boolean LJI = true;
    public static final RunnableC985320bdf LJIIIIZZ = RunnableC985320bdf.a;

    public static void LJI() {
        CrashlyticsWrapper.log(4, "NearbyC2TabMemoryDetail", "stopTimer");
        TransmitHandler transmitHandler = LIZ;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacks2(transmitHandler, LJIIIIZZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF() {
        /*
            X.0Udo r0 = com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedMemoryDetailUploadExp.LIZ
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = X.C985260bdZ.LJII
            boolean r0 = com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedMemoryDetailUploadExp.LIZIZ(r0)
            if (r0 != 0) goto Lb
            return
        Lb:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedMemoryDetailUploadExp.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0Udo r0 = (X.C781130Udo) r0
            long r4 = r0.LIZJ()
            r10 = 0
            int r0 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r0 > 0) goto L1e
            return
        L1e:
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = X.C985260bdZ.LIZ
            if (r1 == 0) goto L27
            X.0bdf r0 = X.C985260bdZ.LJIIIIZZ
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r1, r0)
        L27:
            long r6 = android.os.SystemClock.elapsedRealtime()
            X.0UVZ r0 = X.C985260bdZ.LIZIZ
            if (r0 == 0) goto L77
            long r8 = r0.LIZIZ
            int r0 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r0 <= 0) goto L79
            long r0 = r6 - r8
            long r0 = r0 % r4
            long r2 = r4 - r0
        L3a:
            int r0 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r0 >= 0) goto L3f
            r2 = r4
        L3f:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "startTimer, delay: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ", initElapsedTime: "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = ", currentElapsedTime: "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = ", interval: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r1 = 4
            java.lang.String r0 = "NearbyC2TabMemoryDetail"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0, r4)
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = X.C985260bdZ.LIZ
            if (r1 == 0) goto L76
            X.0bdf r0 = X.C985260bdZ.LJIIIIZZ
            r1.postDelayed(r0, r2)
        L76:
            return
        L77:
            r8 = 0
        L79:
            r2 = r4
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C985260bdZ.LJFF():void");
    }

    public static Map LIZ() {
        boolean z;
        List<InterfaceC983900bbN> listHa;
        C985290bdc c985290bdc;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC973680bKt interfaceC973680bKt = LJFF;
        if (interfaceC973680bKt != null) {
            boolean z2 = true;
            if (C975920bOV.LIZ(interfaceC973680bKt.getPageType()) && NearbyC2MultiTabOptExperiment.LIZLLL()) {
                z = true;
            } else {
                z = false;
            }
            if (!C975920bOV.LIZ(interfaceC973680bKt.getPageType()) || !NearbyC2MultiTabOptExperiment.LIZJ().LJI()) {
                z2 = false;
            }
            InterfaceC980900bWX interfaceC980900bWX = LJ;
            if (interfaceC980900bWX != null) {
                listHa = interfaceC980900bWX.ha();
            } else {
                listHa = null;
            }
            C985290bdc current = C985230bdW.LIZLLL(interfaceC973680bKt, listHa, z, z2);
            C985290bdc c985290bdc2 = LIZLLL;
            Intrinsics.checkNotNullParameter(current, "current");
            if (c985290bdc2 == null) {
                c985290bdc = current;
            } else {
                int iLIZIZ = C985230bdW.LIZIZ(current.LIZ, c985290bdc2.LIZ);
                int iLIZIZ2 = C985230bdW.LIZIZ(current.LIZIZ, c985290bdc2.LIZIZ);
                int iLIZIZ3 = C985230bdW.LIZIZ(current.LIZJ, c985290bdc2.LIZJ);
                int iLIZIZ4 = C985230bdW.LIZIZ(current.LJFF, c985290bdc2.LJFF);
                int iLIZIZ5 = C985230bdW.LIZIZ(current.LJI, c985290bdc2.LJI);
                int iLIZIZ6 = C985230bdW.LIZIZ(current.LJII, c985290bdc2.LJII);
                int iLIZIZ7 = C985230bdW.LIZIZ(current.LJIIIIZZ, c985290bdc2.LJIIIIZZ);
                int iLIZIZ8 = C985230bdW.LIZIZ(current.LJIIIZ, c985290bdc2.LJIIIZ);
                int iLIZIZ9 = C985230bdW.LIZIZ(current.LJIIJ, c985290bdc2.LJIIJ);
                int iLIZIZ10 = C985230bdW.LIZIZ(current.LJIIJJI, c985290bdc2.LJIIJJI);
                int iLIZIZ11 = C985230bdW.LIZIZ(current.LJIIL, c985290bdc2.LJIIL);
                c985290bdc = new C985290bdc(iLIZIZ, iLIZIZ2, iLIZIZ3, C985230bdW.LIZIZ(current.LIZLLL, c985290bdc2.LIZLLL), current.LJ, iLIZIZ4, iLIZIZ5, iLIZIZ6, iLIZIZ7, iLIZIZ8, iLIZIZ9, iLIZIZ10, iLIZIZ11);
            }
            linkedHashMap.put("current_memory_count_info", C021T.LIZJ(C985230bdW.LJFF(current)));
            linkedHashMap.put("diff_memory_count_info", C021T.LIZJ(C985230bdW.LJFF(c985290bdc)));
            LIZLLL = current;
        }
        return linkedHashMap;
    }

    public static void LJ(NearbyPageType nearbyPageType) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("nearby_c2_tab_memory_detail_info");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "NearbyC2TabMemoryDetailInfoManager_init_handler");
        LIZ = transmitHandler;
        LJII = nearbyPageType;
    }

    public static void LJII(final String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (Intrinsics.areEqual(scene, "after_scroll")) {
            if (!LJI) {
                return;
            } else {
                LJI = false;
            }
        }
        ThreadUtils.LIZ(new Runnable() { // from class: X.0bdd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final Map mapLIZ = C985260bdZ.LIZ();
                TransmitHandler transmitHandler = C985260bdZ.LIZ;
                if (transmitHandler != null) {
                    final String str = scene;
                    transmitHandler.post(new Runnable() { // from class: X.0bde
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C985260bdZ.LIZIZ(C985260bdZ.LIZLLL(str), mapLIZ);
                        }
                    });
                }
            }
        });
    }

    public static C0UVZ LIZLLL(String str) {
        long jLongValue;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        List<Integer> listLIZLLL = ((C781130Udo) NearbyC2FeedMemoryDetailUploadExp.LIZIZ.getValue()).LIZLLL();
        if (listLIZLLL == null) {
            listLIZLLL = CollectionsKt__CollectionsKt.emptyList();
        }
        Iterator<T> it = listLIZLLL.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            String strValueOf = String.valueOf(iIntValue);
            Long lLIZIZ = MemoryStateRig.LIZIZ(iIntValue, memoryInfo, null);
            if (lLIZIZ != null) {
                jLongValue = lLIZIZ.longValue();
            } else {
                jLongValue = 0;
            }
            linkedHashMap.put(strValueOf, Long.valueOf(jLongValue));
        }
        return new C0UVZ(str, System.currentTimeMillis(), SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - jElapsedRealtime, linkedHashMap);
    }

    public static Map LIZJ(Map map, Map map2) {
        Long l;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            long jLongValue = ((Number) entry.getValue()).longValue();
            if (jLongValue > 0 && (l = (Long) map2.get(key)) != null && l.longValue() > 0) {
                linkedHashMap.put(key, Long.valueOf(jLongValue - l.longValue()));
            }
        }
        return linkedHashMap;
    }

    public static void LIZIZ(C0UVZ c0uvz, Map map) {
        Map mapLIZJ;
        long jCoerceAtLeast;
        String str;
        long j;
        long j2;
        C0UVZ c0uvz2 = LIZJ;
        Map mapLIZJ2 = null;
        long jCoerceAtLeast2 = 0;
        if (c0uvz2 != null) {
            mapLIZJ = LIZJ(c0uvz.LJ, c0uvz2.LJ);
            long j3 = c0uvz.LIZIZ;
            C0UVZ c0uvz3 = LIZJ;
            if (c0uvz3 != null) {
                j2 = c0uvz3.LIZIZ;
            } else {
                j2 = 0;
            }
            jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(j3 - j2, 0L);
        } else {
            mapLIZJ = null;
            jCoerceAtLeast = 0;
        }
        C0UVZ c0uvz4 = LIZIZ;
        if (c0uvz4 != null) {
            mapLIZJ2 = LIZJ(c0uvz.LJ, c0uvz4.LJ);
            long j4 = c0uvz.LIZIZ;
            C0UVZ c0uvz5 = LIZIZ;
            if (c0uvz5 != null) {
                j = c0uvz5.LIZIZ;
            } else {
                j = 0;
            }
            jCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(j4 - j, 0L);
        }
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("page_type", String.valueOf(NearbyPageType.TAB_GROUP_BUY.getServerCode()));
        pairArr[1] = TuplesKt.to(Scene.SCENE_SERVICE, c0uvz.LIZJ);
        C0UVZ c0uvz6 = LIZJ;
        if (c0uvz6 == null || (str = c0uvz6.LIZJ) == null) {
            str = "";
        }
        pairArr[2] = TuplesKt.to("last_scene", str);
        pairArr[3] = TuplesKt.to("current_memory_info", C021T.LIZJ(c0uvz.LJ));
        pairArr[4] = TuplesKt.to("dump_memory_info_cost", String.valueOf(c0uvz.LIZLLL));
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (mapLIZJ != null) {
            String strLIZJ = C021T.LIZJ(mapLIZJ);
            Intrinsics.checkNotNullExpressionValue(strLIZJ, "toJson(...)");
            mapMutableMapOf.put("diff_memory_info", strLIZJ);
            mapMutableMapOf.put("diff_duration", String.valueOf(jCoerceAtLeast));
        }
        if (mapLIZJ2 != null) {
            String strLIZJ2 = C021T.LIZJ(mapLIZJ2);
            Intrinsics.checkNotNullExpressionValue(strLIZJ2, "toJson(...)");
            mapMutableMapOf.put("init_diff_memory_info", strLIZJ2);
            mapMutableMapOf.put("init_diff_duration", String.valueOf(jCoerceAtLeast2));
        }
        if (map != null) {
            mapMutableMapOf.putAll(map);
        }
        LIZJ = c0uvz;
        C1002310c54.LIZJ("nearby_c2_tab_memory_detail_info", mapMutableMapOf);
    }
}
