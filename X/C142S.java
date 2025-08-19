package X;

import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.142S, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C142S {
    public static Map<String, String> LIZIZ;
    public static int LIZJ;
    public static long LIZLLL;
    public static boolean LJFF;
    public static int LJI;
    public static boolean LJII;
    public static boolean LJIIIIZZ;
    public static String LJIIJ;
    public static String LIZ = "";
    public static String LJ = "";
    public static int LJIIIZ = -1;

    public static int LIZ() {
        return LIZJ;
    }

    public static String LIZIZ() {
        return LJ;
    }

    public static String LIZJ() {
        return LIZ;
    }

    public static void LIZLLL() {
        LJFF("");
        LIZJ = 0;
        LJI = 0;
        LJ = "";
        LJFF = false;
        LJII = false;
        LJIIIIZZ = false;
        LIZIZ = null;
    }

    public static void LJFF(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        LJFF = false;
        LJII = false;
        LJIIIIZZ = false;
        LIZ = value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJ(String typeKey, String typeValue, String componentIdKey, String componentIdValue, Pair... args) {
        Intrinsics.checkNotNullParameter(typeKey, "typeKey");
        Intrinsics.checkNotNullParameter(typeValue, "typeValue");
        Intrinsics.checkNotNullParameter(componentIdKey, "componentIdKey");
        Intrinsics.checkNotNullParameter(componentIdValue, "componentIdValue");
        Intrinsics.checkNotNullParameter(args, "args");
        Pair pair = TuplesKt.to(typeKey, typeValue);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pair, TuplesKt.to(componentIdKey, componentIdValue));
        for (Pair pair2 : args) {
            mapMutableMapOf.put(pair2.getFirst(), pair2.getSecond());
        }
        LIZIZ = mapMutableMapOf;
    }
}
