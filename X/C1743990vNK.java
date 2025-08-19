package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vNK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743990vNK {

    @SerializedName("im_ai_emoji_enable_status")
    public final boolean LIZ;

    @SerializedName("generate_poll_timeout")
    public final int LIZIZ;

    @SerializedName("generate_poll_interval")
    public final int LIZJ;

    @SerializedName("retry_count_download_image")
    public final int LIZLLL;

    @SerializedName("retry_count_upload_aimoji")
    public final int LJ;

    @SerializedName("retry_upload_delay")
    public final int LJFF;

    @SerializedName("upload_max_pixel")
    public final int LJI;

    @SerializedName("generate_poll_delay")
    public final int LJII;

    @SerializedName("max_edit_length")
    public final int LJIIIIZZ;

    @SerializedName("generate_error_count")
    public final int LJIIIZ;

    @SerializedName("fake_progress_max_time")
    public final int LJIIJ;

    @SerializedName("fake_progress_update_interval")
    public final float LJIIJJI;

    @SerializedName("placeholder_count")
    public final int LJIIL;

    @SerializedName("max_fake_progress")
    public final float LJIILIIL;

    @SerializedName("max_emoticon_count")
    public final int LJIILJJIL;

    public final Object[] LJIIIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ), Float.valueOf(this.LJIIJJI), Integer.valueOf(this.LJIIL), Float.valueOf(this.LJIILIIL), Integer.valueOf(this.LJIILJJIL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1743990vNK) {
            return CheckNpe.checkEqual(((C1743990vNK) obj).LJIIIZ(), LJIIIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIIIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIEmojiSettingData:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJIIIZ());
    }

    public final int LIZ() {
        return this.LJIIJ;
    }

    public final int LIZIZ() {
        return this.LJIIIZ;
    }

    public final int LIZJ() {
        return this.LJII;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }

    public final int LJI() {
        return this.LJIILJJIL;
    }

    public final int LJII() {
        return this.LJIIIIZZ;
    }

    public final float LJIIIIZZ() {
        return this.LJIILIIL;
    }

    public final int LJIIJ() {
        return this.LJIIL;
    }

    public final float LJIIJJI() {
        return this.LJIIJJI;
    }

    public final int LJIIL() {
        return this.LIZLLL;
    }

    public final int LJIILIIL() {
        return this.LJ;
    }

    public final int LJIILJJIL() {
        return this.LJFF;
    }

    public final int LJIILL() {
        return this.LJI;
    }

    public C1743990vNK() {
        this(true, 30, 1, 2, 2, 2, 832, 2, 12, 3, 30, 0.3f, 8, 0.9f, 199);
    }

    public C1743990vNK(boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, float f, int i11, float f2, int i12) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = i5;
        this.LJI = i6;
        this.LJII = i7;
        this.LJIIIIZZ = i8;
        this.LJIIIZ = i9;
        this.LJIIJ = i10;
        this.LJIIJJI = f;
        this.LJIIL = i11;
        this.LJIILIIL = f2;
        this.LJIILJJIL = i12;
    }
}
