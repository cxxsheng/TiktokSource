package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0KNe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C520630KNe {

    @SerializedName("disable_video_compress")
    public final int LIZ;

    @SerializedName("enable_compile_with_upload")
    public final int LIZIZ;

    @SerializedName("compile_with_upload_size_threshold")
    public final int LIZJ;

    @SerializedName("resolution")
    public final int LIZLLL;

    @SerializedName("frame_rate")
    public final int LJ;

    @SerializedName("crf")
    public final int LJFF;

    public final Object[] LJFF() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C520630KNe) {
            return CheckNpe.checkEqual(((C520630KNe) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiCommentVideoCompressEntity:%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LJ;
    }

    public final int LJI() {
        return this.LIZLLL;
    }

    public C520630KNe() {
        this(0, 0, 0, 960, 30, 28);
    }

    public C520630KNe(int i, int i2, int i3, int i4, int i5, int i6) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
    }
}
