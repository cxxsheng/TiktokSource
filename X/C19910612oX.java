package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.12oX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19910612oX {

    @SerializedName("valid_shake_count")
    public final int LIZ;

    @SerializedName("shake_callback_interval")
    public final int LIZIZ;

    @SerializedName("sample_life")
    public final int LIZJ;

    @SerializedName("sample_interval_mills")
    public final int LIZLLL;

    @SerializedName("acc_threshold")
    public final float LJ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Float.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19910612oX) {
            return CheckNpe.checkEqual(((C19910612oX) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RewardAdShakeConfig:%s,%s,%s,%s,%s", LIZIZ());
    }

    public final float LIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final int LJFF() {
        return this.LIZ;
    }

    public C19910612oX() {
        this(2, 1, 3, 100, 15.0f);
    }

    public C19910612oX(int i, int i2, int i3, int i4, float f) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = f;
    }
}
