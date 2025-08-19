package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m3V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1385740m3V {

    @SerializedName("enable_beauty_entrance")
    public final boolean LIZ;

    @SerializedName("beauty_panel_style")
    public final int LIZIZ;

    @SerializedName("min_face_area_ratio")
    public final float LIZJ;

    @SerializedName("min_face_area_ratio_toast_text")
    public final String LIZLLL;

    @SerializedName("lokie_panel_ab_group")
    public final int LJ;

    @SerializedName("need_clear_effect_when_beauty_not_available")
    public final boolean LJFF;

    @SerializedName("disable_beauty_for_video")
    public final boolean LJI;

    public final Object[] LJI() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), this.LIZLLL, Integer.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1385740m3V) {
            return CheckNpe.checkEqual(((C1385740m3V) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EditPageAddBeautyConfig:%s,%s,%s,%s,%s,%s,%s", LJI());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LJI;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final float LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LJFF;
    }

    public C1385740m3V() {
        this(false, 1, 0.01f, "未识别到人脸或人脸过小", 2, true, false);
    }

    public C1385740m3V(boolean z, int i, float f, String minFaceAreaRatioToastText, int i2, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(minFaceAreaRatioToastText, "minFaceAreaRatioToastText");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = f;
        this.LIZLLL = minFaceAreaRatioToastText;
        this.LJ = i2;
        this.LJFF = z2;
        this.LJI = z3;
    }
}
