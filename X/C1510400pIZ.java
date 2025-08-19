package X;

import com.bytedance.keva.Keva;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0pIZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1510400pIZ {
    public static final float LIZ;

    static {
        Keva repo = Keva.getRepo("poi_repo");
        float f = Float.NEGATIVE_INFINITY;
        if (repo != null) {
            f = repo.getFloat("keva_key_poi_density", Float.NEGATIVE_INFINITY);
        }
        LIZ = f;
    }

    @JvmStatic
    public static final Float LIZ() {
        Float fValueOf = Float.valueOf(LIZ);
        if (fValueOf.floatValue() <= 0.0f) {
            return null;
        }
        return fValueOf;
    }
}
