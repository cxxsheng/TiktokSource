package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b6Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964710b6Q {

    @SerializedName("width")
    public final int LIZ;

    @SerializedName("fps")
    public final int LIZIZ;

    @SerializedName("bps_ratio")
    public final float LIZJ;

    @SerializedName("gop_ratio")
    public final float LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C964710b6Q) {
            return CheckNpe.checkEqual(((C964710b6Q) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PastMemoryThemeVideoCompileConfig$ThemeVideoCompileModel:%s,%s,%s,%s", LIZLLL());
    }

    public final float LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final float LIZJ() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public C964710b6Q() {
        this(OpenOptimizeTakePhotoMaxW.OPTION_W, 25, 16.0f, 1.0f);
    }

    public C964710b6Q(int i, int i2, float f, float f2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = f;
        this.LIZLLL = f2;
    }
}
