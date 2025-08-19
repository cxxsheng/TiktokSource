package X;

import com.bytedance.squirtle.security.node.HybridRouteGuard;
import com.bytedance.squirtle.security.node.RouteSceneDetector;
import com.bytedance.squirtle.security.route.impl.RulerEngineExecute;
import com.bytedance.squirtle.security.sfw.SFWManager;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS117S0201000_27;
import kotlin.jvm.internal.ALambdaS301S0300000_27;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i9K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1235590i9K {
    public static C1235810i9g LIZ;
    public static C1235600i9L LIZIZ;
    public static C1235790i9e LIZJ;
    public static HybridRouteGuard LIZLLL;
    public static RouteSceneDetector LJ;
    public static RulerEngineExecute LJFF;
    public static C1235610i9M LJI;
    public static boolean LJIIIZ;
    public static String LJIIJ;
    public static final C1235590i9K LJIIJJI = new C1235590i9K();
    public static C1235670i9S LJII = new C1235670i9S(false, false, false, new C1235510i9C(10000, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), 10, false), new C1235690i9U(false, new C1235880i9n(CollectionsKt__CollectionsJVMKt.listOf("none"), CollectionsKt__CollectionsJVMKt.listOf("none"))), new C1235880i9n(CollectionsKt__CollectionsJVMKt.listOf("none"), CollectionsKt__CollectionsJVMKt.listOf("none")));
    public static final AtomicBoolean LJIIIIZZ = new AtomicBoolean(false);

    public static void LIZIZ(C1235720i9X c1235720i9X) {
        if (!LJIIIZ && !LJII.LJI()) {
            return;
        }
        HybridRouteGuard hybridRouteGuard = LIZLLL;
        if (hybridRouteGuard == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hybridRoute");
        }
        hybridRouteGuard.getClass();
        C1233800i6R c1233800i6R = SFWManager.LIZ;
        SFWManager.LIZ("container", "lynx_load", "lynx_load", MapsKt__MapsKt.mapOf(TuplesKt.to("url", c1235720i9X.LIZ), TuplesKt.to("schema", c1235720i9X.LIZLLL), TuplesKt.to("bid", c1235720i9X.LIZJ)));
    }

    public static C1235460i97 LIZ(C1235360i8x c1235360i8x, int i) {
        RulerEngineExecute rulerEngineExecute = LJFF;
        if (rulerEngineExecute == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rulerEngineExecute");
        }
        rulerEngineExecute.getClass();
        Pair pairLIZIZ = C1235390i90.LIZIZ(new ALambdaS117S0201000_27(rulerEngineExecute, c1235360i8x, i, 0));
        C1235460i97 c1235460i97 = (C1235460i97) pairLIZIZ.getFirst();
        c1235460i97.LIZLLL = ((Number) pairLIZIZ.getSecond()).longValue();
        return c1235460i97;
    }

    public static C1235450i96 LIZLLL(C1235360i8x c1235360i8x, int i) {
        RulerEngineExecute rulerEngineExecute = LJFF;
        if (rulerEngineExecute == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rulerEngineExecute");
        }
        rulerEngineExecute.getClass();
        Pair pairLIZIZ = C1235390i90.LIZIZ(new ALambdaS117S0201000_27(rulerEngineExecute, c1235360i8x, i, 1));
        C1235450i96 c1235450i96 = (C1235450i96) pairLIZIZ.getFirst();
        c1235450i96.LJI = ((Number) pairLIZIZ.getSecond()).longValue();
        return c1235450i96;
    }

    public static C1235440i95 LJ(C1235380i8z c1235380i8z, C1235360i8x c1235360i8x) {
        RulerEngineExecute rulerEngineExecute = LJFF;
        if (rulerEngineExecute == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rulerEngineExecute");
        }
        rulerEngineExecute.getClass();
        Pair pairLIZIZ = C1235390i90.LIZIZ(new ALambdaS301S0300000_27(rulerEngineExecute, c1235380i8z, c1235360i8x, 2));
        C1235440i95 c1235440i95 = (C1235440i95) pairLIZIZ.getFirst();
        c1235440i95.LIZLLL = ((Number) pairLIZIZ.getSecond()).longValue();
        return c1235440i95;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(java.lang.String r22, java.lang.String r23, java.lang.String r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1235590i9K.LIZJ(java.lang.String, java.lang.String, java.lang.String, boolean):boolean");
    }
}
