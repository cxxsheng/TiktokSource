package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0v8X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1734820v8X {

    @SerializedName("base_content_version")
    public final int LIZ;

    @SerializedName("audio_content_version")
    public final int LIZIZ;

    @SerializedName("emoji_content_version")
    public final int LIZJ;

    @SerializedName("light_interactive_reply_content_version")
    public final int LIZLLL;

    @SerializedName("comment_page_reply_content_version")
    public final int LJ;

    @SerializedName("ref_content_version")
    public final int LJFF;

    @SerializedName("share_aweme_content_version")
    public final int LJI;

    @SerializedName("share_live_content_version")
    public final int LJII;

    @SerializedName("share_photos_content_version")
    public final int LJIIIIZZ;

    @SerializedName("share_picture_content_version")
    public final int LJIIIZ;

    @SerializedName("share_vslive_content_version")
    public final int LJIIJ;

    @SerializedName("system_content_version")
    public final int LJIIJJI;

    @SerializedName("text_content_version")
    public final int LJIIL;

    @SerializedName("comment_share_content_version")
    public final int LJIILIIL;

    @SerializedName("chapter_share_content_version")
    public final int LJIILJJIL;

    @SerializedName("exchange_media_content_version")
    public final int LJIILL;

    @SerializedName("story_picture_content_version")
    public final int LJIILLIIL;

    public final Object[] LJII() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ), Integer.valueOf(this.LJIIJJI), Integer.valueOf(this.LJIIL), Integer.valueOf(this.LJIILIIL), Integer.valueOf(this.LJIILJJIL), Integer.valueOf(this.LJIILL), Integer.valueOf(this.LJIILLIIL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1734820v8X) {
            return CheckNpe.checkEqual(((C1734820v8X) obj).LJII(), LJII());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJII());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ContentVersion:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJII());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LJIILJJIL;
    }

    public final int LIZLLL() {
        return this.LJIILIIL;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public final int LJFF() {
        return this.LJIILL;
    }

    public final int LJI() {
        return this.LIZLLL;
    }

    public final int LJIIIIZZ() {
        return this.LJFF;
    }

    public final int LJIIIZ() {
        return this.LJI;
    }

    public final int LJIIJ() {
        return this.LJII;
    }

    public final int LJIIJJI() {
        return this.LJIIIIZZ;
    }

    public final int LJIIL() {
        return this.LJIIIZ;
    }

    public final int LJIILIIL() {
        return this.LJIIJ;
    }

    public final int LJIILJJIL() {
        return this.LJIILLIIL;
    }

    public final int LJIILL() {
        return this.LJIIJJI;
    }

    public final int LJIILLIIL() {
        return this.LJIIL;
    }

    public C1734820v8X() {
        this(5, 2, 7, 2, 1, 2, 5, 2, 4, 2, 1, 3, 6, 1, 1, 3, 4);
    }

    public C1734820v8X(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = i7;
        this.LJII = i8;
        this.LJIIIIZZ = i9;
        this.LJIIIZ = i10;
        this.LJIIJ = i11;
        this.LJIIJJI = i12;
        this.LJIIL = i13;
        this.LJIILIIL = i14;
        this.LJIILJJIL = i15;
        this.LJIILL = i16;
        this.LJIILLIIL = i17;
    }
}
