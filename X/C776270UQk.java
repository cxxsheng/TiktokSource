package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UQk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776270UQk {

    @SerializedName("use_weekly_billboard_two_arrange")
    public final int LIZ;

    @SerializedName("billboard_popup_banner_enhance")
    public final int LIZIZ;

    @SerializedName("billboard_popup_btn_enhance")
    public final int LIZJ;

    @SerializedName("weekly_billboard_popup_to_feed")
    public final int LIZLLL;

    @SerializedName("use_offline_landing_page")
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776270UQk) {
            return CheckNpe.checkEqual(((C776270UQk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("YummeWeeklyBillboardOptConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public C776270UQk() {
        this(0, 0, 0, 0, 0);
    }

    public C776270UQk(int i, int i2, int i3, int i4, int i5) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
    }
}
