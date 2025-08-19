package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Mla, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C582110Mla {

    @SerializedName("min_ratio")
    public final float LIZ;

    @SerializedName("max_ratio")
    public final float LIZIZ;

    @SerializedName("target_width")
    public final float LIZJ;

    @SerializedName("min_height")
    public final float LIZLLL;

    @SerializedName("max_height")
    public final float LJ;

    public final Object[] LJ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C582110Mla) {
            return CheckNpe.checkEqual(((C582110Mla) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SettingsMediaMessageCoverConfig$CoverConfig:%s,%s,%s,%s,%s", LJ());
    }

    public final float LIZ() {
        return this.LJ;
    }

    public final float LIZIZ() {
        return this.LIZIZ;
    }

    public final float LIZJ() {
        return this.LIZLLL;
    }

    public final float LIZLLL() {
        return this.LIZ;
    }

    public final float LJFF() {
        return this.LIZJ;
    }

    public C582110Mla(float f, float f2, float f3, float f4, float f5) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = f5;
    }
}
