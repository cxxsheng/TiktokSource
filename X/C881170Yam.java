package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Yam, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881170Yam {

    @SerializedName("active_region_top")
    public final float LIZ;

    @SerializedName("active_region_bottom")
    public final float LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C881170Yam) {
            return CheckNpe.checkEqual(((C881170Yam) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScrollPlayConfig:%s,%s", LIZ());
    }

    public final float LIZIZ() {
        return this.LIZIZ;
    }

    public final float LIZJ() {
        return this.LIZ;
    }

    public C881170Yam() {
        this(0.0f, 1.0f);
    }

    public C881170Yam(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }
}
