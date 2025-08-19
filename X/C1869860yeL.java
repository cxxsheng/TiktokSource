package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.expr.api.parser.TempoExprParser;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yeL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869860yeL {
    public final InterfaceC1869930yeS LIZ;
    public final ConcurrentHashMap<Object, Object> LIZIZ;
    public final HashMap<String, InterfaceC1878470ysE> LIZJ;
    public final C1895990zKU LIZLLL;
    public final TempoExprParser LJ;
    public final C1869910yeQ LJFF;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0zKU] */
    public C1869860yeL() {
        C1874160ylH cacheManager = C1874160ylH.LIZ;
        Intrinsics.checkNotNullParameter(cacheManager, "cacheManager");
        this.LIZ = cacheManager;
        final ConcurrentHashMap<Object, Object> concurrentHashMap = new ConcurrentHashMap<>();
        this.LIZIZ = concurrentHashMap;
        final HashMap<String, InterfaceC1878470ysE> map = new HashMap<>();
        this.LIZJ = map;
        this.LIZLLL = new InterfaceC1878290yrw(map, concurrentHashMap) { // from class: X.0zKU
            public static final /* synthetic */ int LJIIIZ = 0;
            public final Map<String, InterfaceC1878470ysE> LIZ;
            public final Map<Object, Object> LIZIZ;
            public C1896000zKV LIZJ;
            public C1896030zKY LIZLLL;
            public C1896040zKZ LJ;
            public C1896050zKa LJFF;
            public C1896060zKb LJI;
            public C1896010zKW LJII;
            public C1896020zKX LJIIIIZZ;

            @Override // X.InterfaceC1878290yrw
            public final Object getService(Object serviceKey) {
                Intrinsics.checkNotNullParameter(serviceKey, "serviceKey");
                return this.LIZIZ.get(serviceKey);
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Type inference failed for: r0v13, types: [X.0ysE, X.0zKX] */
            /* JADX WARN: Type inference failed for: r0v17, types: [X.0ysE, X.0zKW] */
            /* JADX WARN: Type inference failed for: r0v21, types: [X.0ysE, X.0zKY] */
            /* JADX WARN: Type inference failed for: r0v25, types: [X.0ysE, X.0zKV] */
            /* JADX WARN: Type inference failed for: r0v29, types: [X.0ysE, X.0zKZ] */
            /* JADX WARN: Type inference failed for: r0v5, types: [X.0ysE, X.0zKa] */
            /* JADX WARN: Type inference failed for: r0v9, types: [X.0ysE, X.0zKb] */
            @Override // X.InterfaceC1878290yrw
            public final InterfaceC1878470ysE getFunc(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                switch (key.hashCode()) {
                    case -1733354757:
                        if (key.equals("hoursWithoutDayUntil")) {
                            C1896050zKa c1896050zKa = this.LJFF;
                            if (c1896050zKa != null) {
                                return c1896050zKa;
                            }
                            ?? r0 = new InterfaceC1878470ysE() { // from class: X.0zKa
                                @Override // X.InterfaceC1878470ysE
                                public final Object LIZ(InterfaceC1878290yrw interfaceC1878290yrw, List<? extends Object> list) {
                                    boolean z;
                                    if (list != null && !list.isEmpty()) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z) {
                                        return C0ZMP.LIZ(2, 0L);
                                    }
                                    long jLIZJ = C02HQ.LIZJ(list.get(0));
                                    boolean zLIZ = C02HQ.LIZ(CollectionsKt___CollectionsKt.getOrNull(list, 1));
                                    int iLIZIZ = C02HQ.LIZIZ(CollectionsKt___CollectionsKt.getOrNull(list, 2), 2);
                                    long jLJFF = jLIZJ - C02HQ.LJFF();
                                    if (jLJFF <= 0) {
                                        return C0ZMP.LIZ(iLIZIZ, 0L);
                                    }
                                    long j = jLJFF / 3600;
                                    if (zLIZ && jLJFF % 3600 > 0) {
                                        j++;
                                    }
                                    return C0ZMP.LIZ(iLIZIZ, j);
                                }
                            };
                            this.LJFF = r0;
                            return r0;
                        }
                        break;
                    case -851270209:
                        if (key.equals("minutesUntil")) {
                            C1896060zKb c1896060zKb = this.LJI;
                            if (c1896060zKb != null) {
                                return c1896060zKb;
                            }
                            ?? r02 = new InterfaceC1878470ysE() { // from class: X.0zKb
                                @Override // X.InterfaceC1878470ysE
                                public final Object LIZ(InterfaceC1878290yrw interfaceC1878290yrw, List<? extends Object> list) {
                                    boolean z;
                                    if (list != null && !list.isEmpty()) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z) {
                                        return C0ZMP.LIZ(2, 0L);
                                    }
                                    long jLIZJ = C02HQ.LIZJ(list.get(0));
                                    boolean zLIZ = C02HQ.LIZ(CollectionsKt___CollectionsKt.getOrNull(list, 1));
                                    int iLIZIZ = C02HQ.LIZIZ(CollectionsKt___CollectionsKt.getOrNull(list, 2), 2);
                                    long jLJFF = jLIZJ - C02HQ.LJFF();
                                    if (jLJFF <= 0) {
                                        return C0ZMP.LIZ(iLIZIZ, 0L);
                                    }
                                    long j = (jLJFF % 3600) / 60;
                                    if (zLIZ && jLJFF % 60 > 0) {
                                        j++;
                                    }
                                    return C0ZMP.LIZ(iLIZIZ, j);
                                }
                            };
                            this.LJI = r02;
                            return r02;
                        }
                        break;
                    case -302968724:
                        if (key.equals("millisecondsUntil")) {
                            C1896020zKX c1896020zKX = this.LJIIIIZZ;
                            if (c1896020zKX != null) {
                                return c1896020zKX;
                            }
                            ?? r03 = new InterfaceC1878470ysE() { // from class: X.0zKX
                                @Override // X.InterfaceC1878470ysE
                                public final Object LIZ(InterfaceC1878290yrw interfaceC1878290yrw, List<? extends Object> list) {
                                    boolean z;
                                    if (list != null && !list.isEmpty()) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z) {
                                        return C0ZMP.LIZ(1, 0L);
                                    }
                                    long jLIZJ = C02HQ.LIZJ(list.get(0));
                                    int iLIZIZ = C02HQ.LIZIZ(CollectionsKt___CollectionsKt.getOrNull(list, 1), 0);
                                    if (iLIZIZ <= 0 || iLIZIZ > 3) {
                                        iLIZIZ = 1;
                                    }
                                    long j = 1000;
                                    long jCurrentTimeMillis = (jLIZJ * j) - System.currentTimeMillis();
                                    if (jCurrentTimeMillis <= 0) {
                                        return C0ZMP.LIZ(iLIZIZ, 0L);
                                    }
                                    if (iLIZIZ != 1) {
                                        if (iLIZIZ != 2) {
                                            return C0ZMP.LIZ(iLIZIZ, jCurrentTimeMillis % j);
                                        }
                                        return C0ZMP.LIZ(iLIZIZ, (jCurrentTimeMillis % j) / 10);
                                    }
                                    return String.valueOf((jCurrentTimeMillis % j) / 100);
                                }
                            };
                            this.LJIIIIZZ = r03;
                            return r03;
                        }
                        break;
                    case 183106591:
                        if (key.equals("secondsUntil")) {
                            C1896010zKW c1896010zKW = this.LJII;
                            if (c1896010zKW != null) {
                                return c1896010zKW;
                            }
                            ?? r04 = new InterfaceC1878470ysE() { // from class: X.0zKW
                                @Override // X.InterfaceC1878470ysE
                                public final Object LIZ(InterfaceC1878290yrw interfaceC1878290yrw, List<? extends Object> list) {
                                    boolean z;
                                    if (list != null && !list.isEmpty()) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z) {
                                        return C0ZMP.LIZ(2, 0L);
                                    }
                                    long jLIZJ = C02HQ.LIZJ(list.get(0));
                                    int iLIZIZ = C02HQ.LIZIZ(CollectionsKt___CollectionsKt.getOrNull(list, 2), 2);
                                    long jLJFF = jLIZJ - C02HQ.LJFF();
                                    if (jLJFF <= 0) {
                                        return C0ZMP.LIZ(iLIZIZ, 0L);
                                    }
                                    return C0ZMP.LIZ(iLIZIZ, (jLJFF % 60) / 1);
                                }
                            };
                            this.LJII = r04;
                            return r04;
                        }
                        break;
                    case 285097287:
                        if (key.equals("daysUntil")) {
                            C1896030zKY c1896030zKY = this.LIZLLL;
                            if (c1896030zKY != null) {
                                return c1896030zKY;
                            }
                            ?? r05 = new InterfaceC1878470ysE() { // from class: X.0zKY
                                @Override // X.InterfaceC1878470ysE
                                public final Object LIZ(InterfaceC1878290yrw interfaceC1878290yrw, List<? extends Object> list) {
                                    boolean z;
                                    if (list != null && !list.isEmpty()) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z) {
                                        return C0ZMP.LIZ(0, 0L);
                                    }
                                    long jLIZJ = C02HQ.LIZJ(list.get(0));
                                    boolean zLIZ = C02HQ.LIZ(CollectionsKt___CollectionsKt.getOrNull(list, 1));
                                    int iLIZIZ = C02HQ.LIZIZ(CollectionsKt___CollectionsKt.getOrNull(list, 2), 0);
                                    long jLJFF = jLIZJ - C02HQ.LJFF();
                                    if (jLJFF <= 0) {
                                        return C0ZMP.LIZ(iLIZIZ, 0L);
                                    }
                                    long j = jLJFF / 86400;
                                    if (zLIZ && jLJFF % 86400 > 0) {
                                        j++;
                                    }
                                    return C0ZMP.LIZ(iLIZIZ, j);
                                }
                            };
                            this.LIZLLL = r05;
                            return r05;
                        }
                        break;
                    case 1126050093:
                        if (key.equals("curTime")) {
                            C1896000zKV c1896000zKV = this.LIZJ;
                            if (c1896000zKV != null) {
                                return c1896000zKV;
                            }
                            ?? r06 = new InterfaceC1878470ysE() { // from class: X.0zKV
                                @Override // X.InterfaceC1878470ysE
                                public final Object LIZ(InterfaceC1878290yrw interfaceC1878290yrw, List<? extends Object> list) {
                                    return Long.valueOf(C02HQ.LJFF());
                                }
                            };
                            this.LIZJ = r06;
                            return r06;
                        }
                        break;
                    case 1494276495:
                        if (key.equals("hoursUntil")) {
                            C1896040zKZ c1896040zKZ = this.LJ;
                            if (c1896040zKZ != null) {
                                return c1896040zKZ;
                            }
                            ?? r07 = new InterfaceC1878470ysE() { // from class: X.0zKZ
                                @Override // X.InterfaceC1878470ysE
                                public final Object LIZ(InterfaceC1878290yrw interfaceC1878290yrw, List<? extends Object> list) {
                                    boolean z;
                                    if (list != null && !list.isEmpty()) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z) {
                                        return C0ZMP.LIZ(2, 0L);
                                    }
                                    long jLIZJ = C02HQ.LIZJ(list.get(0));
                                    boolean zLIZ = C02HQ.LIZ(CollectionsKt___CollectionsKt.getOrNull(list, 1));
                                    int iLIZIZ = C02HQ.LIZIZ(CollectionsKt___CollectionsKt.getOrNull(list, 2), 2);
                                    long jLJFF = jLIZJ - C02HQ.LJFF();
                                    if (jLJFF <= 0) {
                                        return C0ZMP.LIZ(iLIZIZ, 0L);
                                    }
                                    long j = (jLJFF % 86400) / 3600;
                                    if (zLIZ && jLJFF % 3600 > 0) {
                                        j++;
                                    }
                                    return C0ZMP.LIZ(iLIZIZ, j);
                                }
                            };
                            this.LJ = r07;
                            return r07;
                        }
                        break;
                }
                return this.LIZ.get(key);
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(map, "functions");
                Intrinsics.checkNotNullParameter(concurrentHashMap, "services");
                this.LIZ = map;
                this.LIZIZ = concurrentHashMap;
            }
        };
        this.LJ = new TempoExprParser();
        this.LJFF = new C1869910yeQ(map);
    }

    public static void LIZ(C1869860yeL c1869860yeL, String expr) {
        c1869860yeL.getClass();
        Intrinsics.checkNotNullParameter(expr, "expr");
        try {
            InterfaceC1869930yeS interfaceC1869930yeS = c1869860yeL.LIZ;
            if (interfaceC1869930yeS.find(expr) == null) {
                TempoExprParser tempoExprParser = c1869860yeL.LJ;
                C1869910yeQ c1869910yeQ = c1869860yeL.LJFF;
                tempoExprParser.getClass();
                interfaceC1869930yeS.LIZ(expr, TempoExprParser.LIZIZ(expr, c1869910yeQ));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.expr.im.TempoExprContext", "preExecute", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
