package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0awZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958600awZ {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("max_ratio")
    public final float LIZIZ;

    @SerializedName("min_ratio")
    public final float LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C958600awZ) {
            return CheckNpe.checkEqual(((C958600awZ) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImageAdjustSizeConfig$Config:%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final float LIZIZ() {
        return this.LIZIZ;
    }

    public final float LIZJ() {
        return this.LIZJ;
    }

    public C958600awZ() {
        this(true, 2.78f, 0.36f);
    }

    public C958600awZ(boolean z, float f, float f2) {
        this.LIZ = z;
        this.LIZIZ = f;
        this.LIZJ = f2;
    }
}
