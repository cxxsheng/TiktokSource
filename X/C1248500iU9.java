package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.binder.impl.BinderMonitor;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iU9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248500iU9 {
    public static final C1248540iUD LIZ = new C1248540iUD(null);
    public static final HashMap<String, Map<String, C776140UPx>> LIZIZ = new HashMap<>();
    public static final HashMap<String, C776150UPy> LIZJ = new HashMap<>();
    public static final HashMap<String, List<String>> LIZLLL = new HashMap<>();
    public static AnonymousClass0391 LJ = new AnonymousClass0391(false, new ArrayList());
    public static C083J LJFF = new C083J(false, MapsKt__MapsKt.emptyMap());

    public static void LIZIZ(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1248560iUF c1248560iUF = (C1248560iUF) it.next();
            HashMap<String, C776150UPy> map = LIZJ;
            String strLIZ = c1248560iUF.LIZ();
            C1247690iSq c1247690iSq = C1247690iSq.LJ;
            map.put(strLIZ, new C776150UPy(c1247690iSq.LIZLLL(c1248560iUF.LIZJ()), c1247690iSq.LIZLLL(c1248560iUF.LIZIZ())));
        }
    }

    public static void LIZ(C1248490iU8 c1248490iU8) throws Exception {
        Throwable th;
        double dLJ;
        double dLIZLLL;
        if (!c1248490iU8.LIZ()) {
            return;
        }
        C1248360iTv c1248360iTv = new C1248360iTv("BinderConfigManager.update");
        try {
            HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
            Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
            heliosEnvImpl.LJIILLIIL.clear();
            for (C1248550iUE c1248550iUE : c1248490iU8.LIZIZ()) {
                try {
                    HashMap map = new HashMap();
                    for (C1248530iUC c1248530iUC : c1248550iUE.LIZJ()) {
                        double d = 0;
                        if (c1248530iUC.LIZLLL() >= d) {
                            dLJ = c1248530iUC.LIZLLL();
                        } else {
                            dLJ = c1248550iUE.LJ();
                        }
                        if (c1248530iUC.LIZJ() >= d) {
                            dLIZLLL = c1248530iUC.LIZJ();
                        } else {
                            dLIZLLL = c1248550iUE.LIZLLL();
                        }
                        String strLJ = c1248530iUC.LJ();
                        List<String> listLIZIZ = c1248530iUC.LIZIZ();
                        List<String> listLIZ = c1248550iUE.LIZ();
                        if (listLIZIZ == null || listLIZIZ.isEmpty()) {
                            listLIZIZ = listLIZ;
                        }
                        List<Integer> listLIZ2 = c1248530iUC.LIZ();
                        C1247690iSq c1247690iSq = C1247690iSq.LJ;
                        map.put(strLJ, new C776140UPx(c1247690iSq.LIZLLL(dLJ), listLIZIZ, listLIZ2, c1247690iSq.LIZLLL(dLIZLLL)));
                        if (!c1248530iUC.LJI().isEmpty()) {
                            HashMap<String, List<String>> map2 = LIZLLL;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(c1248550iUE.LIZIZ());
                            sb.append('#');
                            sb.append(c1248530iUC.LJ());
                            map2.put(StringBuilderCache.release(sb), c1248530iUC.LJI());
                        }
                        HeliosEnvImpl heliosEnvImpl2 = HeliosEnvImpl.get();
                        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl2, "HeliosEnvImpl.get()");
                        heliosEnvImpl2.LJIILLIIL.addAll(c1248530iUC.LIZ());
                    }
                    LIZIZ.put(c1248550iUE.LIZIZ(), map);
                } catch (Throwable th2) {
                    th = th2;
                    th = null;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.hel2.bin.im.BinderConfigManager", "u", "java/lang/Throwable", ProfileManager.VERSION);
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        th = th4;
                        th = th;
                        AutoCloseableKt.closeFinally(c1248360iTv, th);
                        throw th;
                    }
                }
            }
            C1248540iUD c1248540iUD = LIZ;
            List<String> listLJFF = c1248490iU8.LJFF().LJFF();
            c1248540iUD.LJFF.clear();
            c1248540iUD.LJFF.addAll(listLJFF);
            List<String> listLJI = c1248490iU8.LJFF().LJI();
            c1248540iUD.LJI.clear();
            c1248540iUD.LJI.addAll(listLJI);
            C1247690iSq c1247690iSq2 = C1247690iSq.LJ;
            c1248540iUD.LIZ = c1247690iSq2.LIZLLL(c1248490iU8.LJFF().LIZJ());
            c1248540iUD.LIZIZ = c1247690iSq2.LIZLLL(c1248490iU8.LJFF().LIZ());
            c1248540iUD.LIZJ = c1247690iSq2.LIZLLL(c1248490iU8.LJFF().LIZLLL());
            c1248540iUD.LIZLLL = c1248490iU8.LJFF().LJII();
            if (c1248540iUD.LIZ) {
                for (C20965083c c20965083c : c1248490iU8.LJFF().LIZIZ()) {
                    Map<String, C776140UPx> linkedHashMap = LIZIZ.get(c20965083c.LIZ());
                    if (linkedHashMap == null) {
                        linkedHashMap = new LinkedHashMap<>();
                    }
                    HashSet hashSet = new HashSet();
                    for (String str : c20965083c.LIZIZ()) {
                        hashSet.add(str);
                        boolean z = LIZ.LIZ;
                        linkedHashMap.put(str, new C776140UPx(z, z, 3));
                    }
                    LIZ.LJ.put(c20965083c.LIZ(), hashSet);
                    LIZIZ.put(c20965083c.LIZ(), linkedHashMap);
                }
            }
            for (Map.Entry<String, Map<String, C776140UPx>> entry : LIZIZ.entrySet()) {
                BinderMonitor binderMonitor = BinderMonitor.LJFF.get();
                String key = entry.getKey();
                Set<String> setKeySet = entry.getValue().keySet();
                binderMonitor.getClass();
                binderMonitor.LIZIZ.put(key, new C02VW(key, setKeySet));
            }
            LIZIZ(c1248490iU8.LIZJ());
            LJ = c1248490iU8.LJII();
            LJFF = c1248490iU8.LJ();
            AutoCloseableKt.closeFinally(c1248360iTv, null);
        } catch (Throwable th5) {
            th = th5;
            th = null;
        }
    }
}
