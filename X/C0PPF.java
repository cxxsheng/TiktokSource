package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0PPF, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PPF {

    @SerializedName("x")
    public float LIZ;

    @SerializedName("y")
    public float LIZIZ;

    @SerializedName("z")
    public float LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0PPF) {
            return CheckNpe.checkEqual(((C0PPF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RevSpatialOrientation:%s,%s,%s", LIZ());
    }

    public final float LIZIZ() {
        return this.LIZ;
    }

    public final float LIZJ() {
        return this.LIZIZ;
    }

    public final float LIZLLL() {
        return this.LIZJ;
    }

    public C0PPF() {
        this(0.0f, 0.0f, 0.0f);
    }

    public C0PPF(float f, float f2, float f3) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
    }
}
