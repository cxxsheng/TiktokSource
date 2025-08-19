package X;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("enable_dtrait")
/* renamed from: X.14W3, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14W3 {

    @Group
    public static final C14W4 LIZ = new C14W4(true, true, true, 0, 10, null, null, 100, null, null, null, null, null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01Qk
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            C14W4 c14w4 = C14W3.LIZ;
            Object objLJII = c385001UvLJ.LJII("enable_dtrait", "com/ss/android/ugc/aweme/experiment/DTraitExperimentConfig", C14W4.class, c14w4, "ExpGroup2");
            if (objLJII != null) {
                return objLJII;
            }
            return c14w4;
        }
    });
    public static final boolean LIZJ;
    public static final int LIZLLL;
    public static final List<String> LJ;
    public static final List<String> LJFF;
    public static final int LJI;
    public static final List<String> LJII;
    public static final List<String> LJIIIIZZ;
    public static final List<String> LJIIIZ;
    public static final List<String> LJIIJ;
    public static final HashMap<String, Integer> LJIIJJI;
    public static final HashMap<String, Integer> LJIIL;

    public static C14W4 LIZ() {
        return (C14W4) LIZIZ.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v75, types: [T, java.lang.Boolean] */
    static {
        boolean z;
        List<String> listLIZ;
        boolean z2;
        List<String> listLIZJ;
        boolean z3;
        List<String> listLJII;
        List<String> listListOf;
        List<String> listListOf2;
        List<String> listLJIIJ;
        HashMap<String, Integer> mapLJFF = null;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        ((Boolean) callScope.getCallResult().value).booleanValue();
        LIZJ = LIZ().LJ();
        LIZ().getClass();
        LIZLLL = LIZ().LJIIJJI();
        LIZ().getClass();
        List<String> listLIZ2 = LIZ().LIZ();
        if (listLIZ2 != null && !listLIZ2.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            listLIZ = CollectionsKt__CollectionsJVMKt.listOf("/passport/");
        } else {
            listLIZ = LIZ().LIZ();
        }
        LJ = listLIZ;
        List<String> listLIZJ2 = LIZ().LIZJ();
        if (listLIZJ2 != null && !listLIZJ2.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            listLIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/passport/token/beat/v2/", "/passport/mobile/send_code/v1/"});
        } else {
            listLIZJ = LIZ().LIZJ();
        }
        LJFF = listLIZJ;
        LJI = LIZ().LIZIZ();
        List<String> listLJII2 = LIZ().LJII();
        if (listLJII2 != null && !listLJII2.isEmpty()) {
            z3 = false;
        } else {
            z3 = true;
        }
        HashMap<String, Integer> mapLJI = null;
        if (z3) {
            listLJII = null;
        } else {
            listLJII = LIZ().LJII();
        }
        LJII = listLJII;
        List<String> listLJIIIZ = LIZ().LJIIIZ();
        if (listLJIIIZ != null && !listLJIIIZ.isEmpty()) {
            listListOf = LIZ().LJIIIZ();
        } else {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf("/passport/token/beat/v2/");
        }
        LJIIIIZZ = listListOf;
        List<String> listLJIIIIZZ = LIZ().LJIIIIZZ();
        if (listLJIIIIZZ != null && !listLJIIIIZZ.isEmpty()) {
            listListOf2 = LIZ().LJIIIIZZ();
        } else {
            listListOf2 = CollectionsKt__CollectionsJVMKt.listOf("/passport/");
        }
        LJIIIZ = listListOf2;
        List<String> listLJIIJ2 = LIZ().LJIIJ();
        if (listLJIIJ2 != null && !listLJIIJ2.isEmpty()) {
            listLJIIJ = LIZ().LJIIJ();
        } else {
            listLJIIJ = null;
        }
        LJIIJ = listLJIIJ;
        if (LIZ().LJFF() != null) {
            mapLJFF = LIZ().LJFF();
        }
        LJIIJJI = mapLJFF;
        if (LIZ().LJI() != null) {
            mapLJI = LIZ().LJI();
        }
        LJIIL = mapLJI;
    }
}
