package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.11eF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19592011eF {

    @SerializedName("failed_resume_max_count")
    public final int LIZ;

    @SerializedName("failed_resume_min_hours")
    public final int LIZIZ;

    @SerializedName("failed_resume_max_hours")
    public final int LIZJ;

    @SerializedName("failed_resume_need_wifi")
    public final int LIZLLL;

    @SerializedName("auto_install_when_resume")
    public final int LJ;

    @SerializedName("auto_resume")
    public final int LJFF;

    @SerializedName("failed_resume_need_wait_wifi")
    public final int LJI;

    @SerializedName("uninstall_resume_min_hours")
    public final int LJII;

    @SerializedName("uninstall_resume_max_hours")
    public final int LJIIIIZZ;

    @SerializedName("uninstall_resume_max_count")
    public final int LJIIIZ;

    @SerializedName("paused_resume_max_count")
    public final int LJIIJ;

    @SerializedName("paused_resume_max_hours")
    public final int LJIIJJI;

    public final Object[] LJII() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ), Integer.valueOf(this.LJIIJJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19592011eF) {
            return CheckNpe.checkEqual(((C19592011eF) obj).LJII(), LJII());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJII());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("JingxuanAnchorDownloadOptConfig$AutoResumeSettings:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJII());
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final int LJFF() {
        return this.LJI;
    }

    public final int LJI() {
        return this.LIZLLL;
    }

    public final int LJIIIIZZ() {
        return this.LJIIJ;
    }

    public final int LJIIIZ() {
        return this.LJIIJJI;
    }

    public final int LJIIJ() {
        return this.LJIIIZ;
    }

    public final int LJIIJJI() {
        return this.LJIIIIZZ;
    }

    public final int LJIIL() {
        return this.LJII;
    }

    public C19592011eF() {
        this(0, 0, 72, 1, 1, 0, 0, 0, 72, 0, 0, 0);
    }

    public C19592011eF(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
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
    }
}
