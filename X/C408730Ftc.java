package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Ftc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408730Ftc {

    @SerializedName("scale_max")
    public final float LIZ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C408730Ftc) {
            return CheckNpe.checkEqual(((C408730Ftc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FontConfig:%s", LIZ());
    }

    public final float LIZIZ() {
        return this.LIZ;
    }

    public C408730Ftc() {
        this(1.0f);
    }

    public C408730Ftc(float f) {
        this.LIZ = f;
    }
}
