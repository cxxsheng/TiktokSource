package X;

import com.ss.android.ugc.aweme.search.utils.SearchTools;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0Xl2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C862050Xl2 {
    public static final /* synthetic */ int LIZ = 0;

    public static float LIZ(float f) {
        Lazy lazy = SearchTools.LIZ;
        float fLJIIL = SearchTools.LJIIL();
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(Float.valueOf(C850710XIs.LIZIZ(13)), new Pair(Float.valueOf(C850710XIs.LIZIZ(14)), Float.valueOf(C850710XIs.LIZIZ(15)))), TuplesKt.to(Float.valueOf(C850710XIs.LIZIZ(14)), new Pair(Float.valueOf(C850710XIs.LIZIZ(15)), Float.valueOf(C850710XIs.LIZIZ(16)))), TuplesKt.to(Float.valueOf(C850710XIs.LIZIZ(15)), new Pair(Float.valueOf(C850710XIs.LIZIZ(16)), Float.valueOf(C850710XIs.LIZIZ(17)))), TuplesKt.to(Float.valueOf(C850710XIs.LIZIZ(16)), new Pair(Float.valueOf(C850710XIs.LIZIZ(17)), Float.valueOf(C850710XIs.LIZIZ(18)))), TuplesKt.to(Float.valueOf(C850710XIs.LIZIZ(18)), new Pair(Float.valueOf(C850710XIs.LIZIZ(19)), Float.valueOf(C850710XIs.LIZIZ(20)))), TuplesKt.to(Float.valueOf(24.0f), new Pair(Float.valueOf(25.0f), Float.valueOf(26.0f))), TuplesKt.to(Float.valueOf(18.0f), new Pair(Float.valueOf(19.0f), Float.valueOf(20.0f))));
        if (fLJIIL > 1.0f) {
            if (fLJIIL <= 1.15f) {
                Pair pair = (Pair) mapMapOf.get(Float.valueOf(f));
                if (pair != null) {
                    return ((Number) pair.getFirst()).floatValue();
                }
                return f;
            }
            Pair pair2 = (Pair) mapMapOf.get(Float.valueOf(f));
            if (pair2 == null) {
                return f;
            }
            return ((Number) pair2.getSecond()).floatValue();
        }
        return f;
    }

    public static int LIZIZ(int i) {
        Lazy lazy = SearchTools.LIZ;
        float fLJIIL = SearchTools.LJIIL();
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(C850710XIs.LIZJ(13)), new Pair(Integer.valueOf(C850710XIs.LIZJ(14)), Integer.valueOf(C850710XIs.LIZJ(15)))), TuplesKt.to(Integer.valueOf(C850710XIs.LIZJ(14)), new Pair(Integer.valueOf(C850710XIs.LIZJ(15)), Integer.valueOf(C850710XIs.LIZJ(16)))), TuplesKt.to(Integer.valueOf(C850710XIs.LIZJ(15)), new Pair(Integer.valueOf(C850710XIs.LIZJ(16)), Integer.valueOf(C850710XIs.LIZJ(17)))), TuplesKt.to(Integer.valueOf(C850710XIs.LIZJ(16)), new Pair(Integer.valueOf(C850710XIs.LIZJ(17)), Integer.valueOf(C850710XIs.LIZJ(18)))), TuplesKt.to(Integer.valueOf(C850710XIs.LIZJ(17)), new Pair(Integer.valueOf(C850710XIs.LIZJ(18)), Integer.valueOf(C850710XIs.LIZJ(19)))), TuplesKt.to(Integer.valueOf(C850710XIs.LIZJ(18)), new Pair(Integer.valueOf(C850710XIs.LIZJ(19)), Integer.valueOf(C850710XIs.LIZJ(20)))), TuplesKt.to(Integer.valueOf(C850710XIs.LIZJ(24)), new Pair(Integer.valueOf(C850710XIs.LIZJ(25)), Integer.valueOf(C850710XIs.LIZJ(26)))));
        if (fLJIIL > 1.0f) {
            if (fLJIIL <= 1.15f) {
                Pair pair = (Pair) mapMapOf.get(Integer.valueOf(i));
                if (pair != null) {
                    return ((Number) pair.getFirst()).intValue();
                }
                return i;
            }
            Pair pair2 = (Pair) mapMapOf.get(Integer.valueOf(i));
            if (pair2 == null) {
                return i;
            }
            return ((Number) pair2.getSecond()).intValue();
        }
        return i;
    }
}
