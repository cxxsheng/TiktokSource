package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gG2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1162870gG2 {

    @SerializedName("new_photo_storage_time_gap")
    public final int LIZ;

    @SerializedName("guide_text")
    public final String LIZIZ;

    @SerializedName("auto_dismiss_time")
    public final int LIZJ;

    @SerializedName("no_click_exit_time")
    public final int LIZLLL;

    @SerializedName("guide_image_size")
    public final int LJ;

    @SerializedName("guide_outer_corner")
    public final int LJFF;

    @SerializedName("max_show_exit_time")
    public final int LJI;
    public transient boolean LJII;

    public final Object[] LJII() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Boolean.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1162870gG2) {
            return CheckNpe.checkEqual(((C1162870gG2) obj).LJII(), LJII());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJII());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Config:%s,%s,%s,%s,%s,%s,%s,%s", LJII());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LJI;
    }

    public final int LJFF() {
        return this.LIZ;
    }

    public final int LJI() {
        return this.LIZLLL;
    }

    public C1162870gG2() {
        this(300, "点击搜索图片", 7, 10000, 76, 8, 10000, true);
    }

    public C1162870gG2(int i, String guideText, int i2, int i3, int i4, int i5, int i6, boolean z) {
        Intrinsics.checkNotNullParameter(guideText, "guideText");
        this.LIZ = i;
        this.LIZIZ = guideText;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = i5;
        this.LJI = i6;
        this.LJII = z;
    }
}
