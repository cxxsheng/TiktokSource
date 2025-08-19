package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0axm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959350axm {

    @SerializedName("enable")
    public int LIZ;

    @SerializedName("only_for_ad")
    public boolean LIZIZ;

    @SerializedName("video_view_obtain_opt")
    public boolean LIZJ;

    @SerializedName("video_brightness_threshold")
    public float LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959350axm) {
            return CheckNpe.checkEqual(((C959350axm) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoBottomMaskExp$BottomMaskConfig:%s,%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public final float LJ() {
        return this.LIZLLL;
    }

    public C959350axm() {
        this(0, false, false, -1.0f);
    }

    public C959350axm(int i, boolean z, boolean z2, float f) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = f;
    }
}
