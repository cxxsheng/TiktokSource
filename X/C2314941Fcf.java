package X;

import bytekn.foundation.io.file.FileManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.EpABConfig;
import com.ss.ugc.effectplatform.util.EffectUtilsKt;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.1Fcf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314941Fcf extends C2315241Fd9 {
    public static final C2317631Fh0<InterfaceC2314781FcP> LJIIL = new C2317631Fh0<>(null);
    public static final C2317631Fh0<String> LJIILIIL = new C2317631Fh0<>(null);
    public static final C2317631Fh0<List<String>> LJIILJJIL = new C2317631Fh0<>(null);
    public static final C2317631Fh0<List<String>> LJIILL = new C2317631Fh0<>(null);
    public static final C2314981Fcj LJIILLIIL = new InterfaceC2316331Feu() { // from class: X.1Fcj
        public final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"52310", "42494", "22435", "52308", "22428", "29412", "23202", "85256", "51522", "51092", "45973", "40781"});
        public final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"52352", "42504", "50593", "249501", "22146", "166469", "221655", "234650", "240739", "203226"});

        public static boolean LIZ(String code) {
            Intrinsics.checkNotNullParameter(code, "code");
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cleaneffect: isCountry:");
            sb.append(code);
            sb.append(" now:");
            C2317631Fh0<String> c2317631Fh0 = C2314941Fcf.LJIILIIL;
            sb.append(c2317631Fh0);
            String strRelease = StringBuilderCache.release(sb);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZ("EffectDiskLruCache", strRelease);
            if (!C1020003s3.LIZIZ(code) && Intrinsics.areEqual(code, c2317631Fh0.LIZ)) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC2316331Feu
        public final boolean isAllowed(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            if (C1020003s3.LIZIZ(key)) {
                return false;
            }
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            String strStringPlus = Intrinsics.stringPlus("cleaneffect: allowlist：", key);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZ("EffectDiskLruCache", strStringPlus);
            InterfaceC2314781FcP interfaceC2314781FcP = C2314941Fcf.LJIIL.LIZ;
            if (interfaceC2314781FcP != null) {
                String string = interfaceC2314781FcP.getString(key, "");
                if (LIZ("BR") && this.LIZ.contains(string)) {
                    C2318031Fhe.LIZ("EffectDiskLruCache", Intrinsics.stringPlus("cleaneffect: allowlist：BR, key: ", key));
                    return true;
                }
                if (LIZ("RU") && this.LIZIZ.contains(string)) {
                    C2318031Fhe.LIZ("EffectDiskLruCache", Intrinsics.stringPlus("cleaneffect: allowlist：RU, key: ", key));
                    return true;
                }
                List<String> list = C2314941Fcf.LJIILJJIL.LIZ;
                if (list != null && list.contains(key)) {
                    C2318031Fhe.LIZ("EffectDiskLruCache", Intrinsics.stringPlus("cleaneffect: allowlist：draft, key: ", key));
                    return true;
                }
            }
            List<String> list2 = C2314941Fcf.LJIILL.LIZ;
            if (list2 != null) {
                Iterator<T> it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (new Regex((String) next).containsMatchIn(key)) {
                        if (next != null) {
                            C2318031Fhe.LIZ.getClass();
                            C2318031Fhe.LIZ("EffectDiskLruCache", "cleaneffect: allowlist：customAllowList, key: " + key + " , regex: " + next);
                            return true;
                        }
                    }
                }
            }
            return false;
        }
    };
    public final EffectConfig LJIIJJI;

    /* JADX WARN: Type inference failed for: r0v6, types: [V, X.0BHx] */
    @Override // X.C2315241Fd9, X.InterfaceC2315181Fd3
    public final void clear() {
        super.clear();
        C2317631Fh0<InterfaceC2314781FcP> c2317631Fh0 = LJIIL;
        InterfaceC2314781FcP interfaceC2314781FcP = c2317631Fh0.LIZ;
        if (interfaceC2314781FcP != null) {
            interfaceC2314781FcP.clear();
        }
        EffectUtilsKt.LIZJ(this.LJIIJJI);
        String strRelease = "effectid_map";
        if (!C1020003s3.LIZIZ("")) {
            StringBuilder sb = StringBuilderCache.get();
            EffectUtilsKt.LIZJ(this.LJIIJJI);
            sb.append("");
            FileManager.LIZ.getClass();
            sb.append(FileManager.LJFF);
            sb.append("effectid_map");
            strRelease = StringBuilderCache.release(sb);
        }
        c2317631Fh0.LIZ = C289950BHy.LIZ(this.LJIIJJI.LJJIJIIJI, strRelease);
    }

    @Override // X.C2315241Fd9, X.InterfaceC2315181Fd3
    public final void LIZJ() {
        C2315251FdA c2315251FdALJII = LJII();
        if (c2315251FdALJII != null) {
            C2315981FeL c2315981FeL = new C2315981FeL(this.LJIIJJI);
            String dirPath = this.LJIIJJI.LJIIIZ;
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
                            if (file2.getName().length() == c2315981FeL.LIZIZ) {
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
                            } else {
                                String name2 = file2.getName();
                                Intrinsics.checkNotNullExpressionValue(name2, "it.name");
                                arrayList.add(name2);
                            }
                        }
                    }
                    if (i2 != 0 || i3 != 0) {
                        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("lost_clean_match_rule", 1), TuplesKt.to("clean_type", "effect"), TuplesKt.to("lost_clean_count", Integer.valueOf(i2)), TuplesKt.to("lost_clean_unexpired_count", Integer.valueOf(i3)));
                        EffectConfig effectConfig = c2315981FeL.LIZ;
                        InterfaceC965670b7y interfaceC965670b7y = effectConfig.LJJ.LIZ;
                        if (interfaceC965670b7y != null) {
                            C2314631FcA.LJI(interfaceC965670b7y, effectConfig, mapMapOf);
                        }
                    }
                    arrayList.remove("algorithm");
                    arrayList.remove("journal");
                    if (!arrayList.isEmpty()) {
                        Map mapMapOf2 = MapsKt__MapsKt.mapOf(TuplesKt.to("lost_clean_match_rule", 0), TuplesKt.to("clean_type", "effect"), TuplesKt.to("lost_clean_unexpect_path", arrayList.toString()));
                        EffectConfig effectConfig2 = c2315981FeL.LIZ;
                        InterfaceC965670b7y interfaceC965670b7y2 = effectConfig2.LJJ.LIZ;
                        if (interfaceC965670b7y2 != null) {
                            C2314631FcA.LJI(interfaceC965670b7y2, effectConfig2, mapMapOf2);
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.u.eff1.ca.LRULostCleaner", "removeEffectNotInLRU", "java/lang/Throwable", ProfileManager.VERSION);
                C2318031Fhe.LIZ.getClass();
                C2318031Fhe.LIZIZ("JKL", "[RemoveUnused][Effect][Error]", th);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C2315241Fd9, X.InterfaceC2315181Fd3
    public final void LIZ(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        LJIILL.LIZ = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C2315241Fd9, X.InterfaceC2315181Fd3
    public final void LJ(List<String> draftList) {
        Intrinsics.checkNotNullParameter(draftList, "draftList");
        LJIILJJIL.LIZ = draftList;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v5, types: [V, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v6, types: [V, java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r1v0, types: [V, X.0BHx] */
    public C2314941Fcf(EffectConfig effectConfiguration) {
        Intrinsics.checkNotNullParameter(effectConfiguration, "effectConfiguration");
        String str = effectConfiguration.LJIIIZ;
        long j = effectConfiguration.LJJIL;
        C2314981Fcj c2314981Fcj = LJIILLIIL;
        boolean z = effectConfiguration.LJJJLIIL;
        boolean z2 = effectConfiguration.LJJJLL;
        EpABConfig.INSTANCE.getClass();
        super(str, 0, j, c2314981Fcj, z, z2, false, EpABConfig.LJIILIIL, 134);
        this.LJIIJJI = effectConfiguration;
        String strRelease = "effectid_map";
        if (!C1020003s3.LIZIZ("")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            FileManager.LIZ.getClass();
            sb.append(FileManager.LJFF);
            sb.append("effectid_map");
            strRelease = StringBuilderCache.release(sb);
        }
        LJIIL.LIZ = C289950BHy.LIZ(effectConfiguration.LJJIJIIJI, strRelease);
        LJIILIIL.LIZ = effectConfiguration.LJIILIIL;
        C2317631Fh0<List<String>> c2317631Fh0 = LJIILJJIL;
        c2317631Fh0.LIZ = effectConfiguration.LJJIJ;
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this);
        sb2.append(" draftDIRAllowList:");
        sb2.append(c2317631Fh0.LIZ);
        String strRelease2 = StringBuilderCache.release(sb2);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZ("EffectDiskLruCache", strRelease2);
    }

    public final void LJIIJ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        remove(Intrinsics.stringPlus(effect.getId(), ".zip"));
        String unzipPath = effect.getUnzipPath();
        if (unzipPath == null) {
            return;
        }
        try {
            FileManager.LIZ.getClass();
            String strLJ = FileManager.LJ(unzipPath);
            if (strLJ != null) {
                remove(strLJ);
            }
            FileManager.LJIILJJIL(unzipPath);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.eff1.ca.EffectDiskLruCache", "removeEffect", "java/lang/Exception", ProfileManager.VERSION);
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            String strStringPlus = Intrinsics.stringPlus("remove effect failed! ", e.getMessage());
            c2318031Fhe.getClass();
            C2318031Fhe.LIZIZ("EffectDiskLruCache", strStringPlus, null);
        }
    }
}
