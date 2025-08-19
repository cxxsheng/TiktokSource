package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ROV, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0ROV {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("make_up_f")
    public final int LIZIZ;

    @SerializedName("make_up_m")
    public final int LIZJ;

    @SerializedName("filter_all")
    public final int LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0ROV) {
            return CheckNpe.checkEqual(((C0ROV) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StickerBeautyFilterIntensityConfig:%s,%s,%s,%s", LJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public C0ROV() {
        this(false, 100, 100, 100);
    }

    public C0ROV(boolean z, int i, int i2, int i3) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
    }
}
