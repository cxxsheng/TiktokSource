package X;

import bytekn.foundation.io.file.FileManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.EpABConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1Fcd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314921Fcd extends C2315241Fd9 {
    public static final C2317631Fh0<List<String>> LJIILJJIL = new C2317631Fh0<>(null);
    public static final C2315011Fcm LJIILL = new InterfaceC2316331Feu() { // from class: X.1Fcm
        @Override // X.InterfaceC2316331Feu
        public final boolean isAllowed(String key) {
            List<String> list;
            Intrinsics.checkNotNullParameter(key, "key");
            if (!C1020003s3.LIZIZ(key) && (list = C2314921Fcd.LJIILJJIL.LIZ) != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (new Regex((String) next).containsMatchIn(key)) {
                        if (next != null) {
                            C2318031Fhe.LIZ.getClass();
                            C2318031Fhe.LIZ("AlgorithmModelCache", "cleaneffect: allowlist：customAllowList, key: " + key + " , regex: " + next);
                            return true;
                        }
                    }
                }
            }
            return false;
        }
    };
    public final EffectConfig LJIIJJI;
    public final String LJIIL;
    public final C2315271FdC LJIILIIL;

    @Override // X.C2315241Fd9
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        C2315081Fct.LIZ();
    }

    @Override // X.C2315241Fd9, X.InterfaceC2315181Fd3
    public final void LIZJ() {
        C2315251FdA c2315251FdALJII = LJII();
        if (c2315251FdALJII != null) {
            C2315981FeL c2315981FeL = new C2315981FeL(this.LJIIJJI);
            String dirPath = this.LJIIJJI.LJJIJLIJ;
            Intrinsics.checkNotNullParameter(dirPath, "dirPath");
            ArrayList arrayList = new ArrayList();
            try {
                File file = new File(dirPath);
                if (file.isDirectory()) {
                    File[] fileArrListFiles = file.listFiles();
                    Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "folder.listFiles()");
                    int length = fileArrListFiles.length;
                    int i = 0;
                    int i2 = 0;
                    int i3 = 0;
                    while (i < length) {
                        File file2 = fileArrListFiles[i];
                        i++;
                        String name = file2.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "it.name");
                        try {
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.u.eff1.ca.LRULostCleaner", "checkLURHas", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        if (!c2315251FdALJII.LIZIZ(name)) {
                            if (file2.getName().length() > c2315981FeL.LIZIZ) {
                                String name2 = file2.getName();
                                Intrinsics.checkNotNullExpressionValue(name2, "it.name");
                                if (StringsKt__StringsJVMKt.endsWith$default(name2, "_model", false, 2, null)) {
                                    if (System.currentTimeMillis() - file2.lastModified() > 3 * c2315981FeL.LIZJ) {
                                        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("[RemoveUnused][File not in LRU][");
                                        sb.append((Object) file2.getName());
                                        sb.append(']');
                                        String strRelease = StringBuilderCache.release(sb);
                                        c2318031Fhe.getClass();
                                        C2318031Fhe.LIZLLL("JKL", strRelease);
                                        FileManager fileManager = FileManager.LIZ;
                                        String path = file2.getPath();
                                        Intrinsics.checkNotNullExpressionValue(path, "it.path");
                                        fileManager.getClass();
                                        FileManager.LJIILJJIL(path);
                                        i2++;
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                            String name3 = file2.getName();
                            Intrinsics.checkNotNullExpressionValue(name3, "it.name");
                            arrayList.add(name3);
                        }
                    }
                    if (i2 != 0 || i3 != 0) {
                        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("lost_clean_match_rule", 1), TuplesKt.to("clean_type", "model"), TuplesKt.to("lost_clean_count", Integer.valueOf(i2)), TuplesKt.to("lost_clean_unexpired_count", Integer.valueOf(i3)));
                        EffectConfig effectConfig = c2315981FeL.LIZ;
                        InterfaceC965670b7y interfaceC965670b7y = effectConfig.LJJ.LIZ;
                        if (interfaceC965670b7y != null) {
                            C2314631FcA.LJI(interfaceC965670b7y, effectConfig, mapMapOf);
                        }
                    }
                    arrayList.remove("journal");
                    arrayList.remove("model_mapping.txt");
                    if (!arrayList.isEmpty()) {
                        Map mapMapOf2 = MapsKt__MapsKt.mapOf(TuplesKt.to("lost_clean_match_rule", 0), TuplesKt.to("clean_type", "model"), TuplesKt.to("lost_clean_unexpect_path", arrayList.toString()));
                        EffectConfig effectConfig2 = c2315981FeL.LIZ;
                        InterfaceC965670b7y interfaceC965670b7y2 = effectConfig2.LJJ.LIZ;
                        if (interfaceC965670b7y2 != null) {
                            C2314631FcA.LJI(interfaceC965670b7y2, effectConfig2, mapMapOf2);
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.u.eff1.ca.LRULostCleaner", "removeModelNotInLRU", "java/lang/Throwable", ProfileManager.VERSION);
                C2318031Fhe.LIZ.getClass();
                C2318031Fhe.LIZIZ("JKL", "[RemoveUnused][Model][Error]", th);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C2315241Fd9, X.InterfaceC2315181Fd3
    public final void LIZ(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        LJIILJJIL.LIZ = list;
    }

    public final String LJIIJJI(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (this.LJIIJJI.LJJJJZ) {
            return C028C.LIZ(name);
        }
        return name;
    }

    @Override // X.C2315241Fd9, X.InterfaceC2315181Fd3
    public final void LJFF(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        EpABConfig.INSTANCE.getClass();
        if (EpABConfig.LJIIIZ) {
            try {
                LJIILIIL(key);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.eff1.ca.AlgorithmModelCache", "markUsed", "java/lang/Exception", ProfileManager.VERSION);
                C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                String strStringPlus = Intrinsics.stringPlus("markUsed error! Invalid key: ", e.getMessage());
                c2318031Fhe.getClass();
                C2318031Fhe.LIZIZ("AlgorithmModelCache", strStringPlus, null);
                return;
            }
        }
        LJIILIIL(key);
    }

    public final void LJIILIIL(String str) {
        Set<String> setLJII;
        Object next;
        C2315251FdA c2315251FdALJII = LJII();
        if (c2315251FdALJII != null && (setLJII = c2315251FdALJII.LJII()) != null) {
            Iterator<T> it = setLJII.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    String strLIZLLL = C2314831FcU.LIZLLL((String) next);
                    Regex regex = C2315251FdA.LJIJJLI;
                    if (Intrinsics.areEqual(strLIZLLL, C2315291FdE.LIZJ(str))) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            String str2 = (String) next;
            if (str2 != null) {
                Regex regex2 = C2315251FdA.LJIJJLI;
                if (Intrinsics.areEqual(str2, C2315291FdE.LIZJ(str2))) {
                    C2315251FdA c2315251FdALJII2 = LJII();
                    if (c2315251FdALJII2 != null) {
                        c2315251FdALJII2.LJIIL(str2);
                        return;
                    }
                    return;
                }
                C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                String strStringPlus = Intrinsics.stringPlus("markUsed error! Invalid key: ", str2);
                c2318031Fhe.getClass();
                C2318031Fhe.LIZIZ("AlgorithmModelCache", strStringPlus, null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0265 A[PHI: r3
      0x0265: PHI (r3v1 X.1FcY) = (r3v0 X.1FcY), (r3v2 X.1FcY) binds: [B:118:0x0263, B:111:0x020b] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0266 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x013c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0190  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C2314871FcY LJIIL(java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2314921Fcd.LJIIL(java.lang.String):X.1FcY");
    }

    public static void LJIIJ(Map map, String str, C2314871FcY c2314871FcY) {
        HashMap map2 = (HashMap) map;
        List list = (List) map2.get(str);
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(c2314871FcY);
            map2.put(str, arrayList);
            return;
        }
        list.add(c2314871FcY);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2314921Fcd(EffectConfig effectConfig, String cacheDir, String preloadDir, int i, C2315271FdC builtInResourceManager) {
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
        Intrinsics.checkNotNullParameter(preloadDir, "preloadDir");
        Intrinsics.checkNotNullParameter(builtInResourceManager, "builtInResourceManager");
        C2315011Fcm c2315011Fcm = LJIILL;
        boolean z = effectConfig.LJJJLIIL;
        boolean z2 = effectConfig.LJJJLL;
        boolean z3 = effectConfig.LJJJZ;
        EpABConfig.INSTANCE.getClass();
        super(cacheDir, i, Long.MAX_VALUE, c2315011Fcm, z, z2, z3, EpABConfig.LJIILIIL, 4);
        this.LJIIJJI = effectConfig;
        this.LJIIL = preloadDir;
        this.LJIILIIL = builtInResourceManager;
    }
}
