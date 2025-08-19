package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0b2R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962240b2R {
    public final Map<String, Object> LIZ = new LinkedHashMap();
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C962240b2R) {
            return CheckNpe.checkEqual(((C962240b2R) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OHRPredictResult:%s,%s,%s,%s", LIZ());
    }

    public C962240b2R(float f, float f2, float f3, float f4) {
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = f3;
        this.LJ = f4;
    }
}
