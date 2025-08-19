package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0v1q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1730670v1q {

    @SerializedName("min_distance")
    public final float LIZ;

    @SerializedName("min_velocity")
    public final float LIZIZ;

    @SerializedName("max_scroll_time")
    public final int LIZJ;

    @SerializedName("max_angle")
    public final int LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1730670v1q) {
            return CheckNpe.checkEqual(((C1730670v1q) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlideLeftConfig:%s,%s,%s,%s", LJ());
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final float LIZJ() {
        return this.LIZ;
    }

    public final float LIZLLL() {
        return this.LIZIZ;
    }

    public C1730670v1q() {
        this(25.0f, 50.0f, LivePhotoEditExperiments.DEFAULT, 30);
    }

    public C1730670v1q(float f, float f2, int i, int i2) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
