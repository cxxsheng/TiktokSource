package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vNq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744310vNq {

    @SerializedName("im_text_max_length_android")
    public final int LIZ;

    @SerializedName("im_text_max_length_check_android")
    public final int LIZIZ;

    @SerializedName("emoji_check_length")
    public final int LIZJ;

    @SerializedName("enable_url_limit")
    public final boolean LIZLLL;

    @SerializedName("enable_email_limit")
    public final boolean LJ;

    @SerializedName("disable_reset_searchable_state")
    public final boolean LJFF;

    public final Object[] LJI() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1744310vNq) {
            return CheckNpe.checkEqual(((C1744310vNq) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImMaxMsgTextLengthTo16KOptConfig:%s,%s,%s,%s,%s,%s", LJI());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public final int LJFF() {
        return this.LIZ;
    }

    public C1744310vNq() {
        this(LivePhotoEditExperiments.DEFAULT, 1024, 16000, true, true, false);
    }

    public C1744310vNq(int i, int i2, int i3, boolean z, boolean z2, boolean z3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = z3;
    }
}
