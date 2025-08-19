package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0LRx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547340LRx {

    @SerializedName("opt_smart_chapter")
    public final boolean LIZ;

    @SerializedName("opt_smart_chapter_with_server")
    public final boolean LIZIZ;

    @SerializedName("timeOut")
    public final int LIZJ;

    @SerializedName("exportFrameScale")
    public final float LIZLLL;

    @SerializedName("exportAudioScale")
    public final float LJ;

    @SerializedName("uploadFrameScale")
    public final float LJFF;

    @SerializedName("uploadAudioScale")
    public final float LJI;

    @SerializedName("uploadUriScale")
    public final float LJII;

    @SerializedName("getResultScale")
    public final float LJIIIIZZ;

    @SerializedName("progress_auto_update_interval")
    public final long LJIIIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Float.valueOf(this.LJFF), Float.valueOf(this.LJI), Float.valueOf(this.LJII), Float.valueOf(this.LJIIIIZZ), Long.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C547340LRx) {
            return CheckNpe.checkEqual(((C547340LRx) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SmartChapterOptExperiment$Config:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZJ());
    }

    public final float LIZ() {
        return this.LJ;
    }

    public final float LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }

    public final long LJFF() {
        return this.LJIIIZ;
    }

    public final float LJI() {
        return this.LJI;
    }

    public final float LJII() {
        return this.LJFF;
    }

    public final float LJIIIIZZ() {
        return this.LJII;
    }

    public C547340LRx() {
        this(false, false, 120, 0.3f, 0.1f, 0.2f, 0.05f, 0.05f, 0.4f, 1000L);
    }

    public C547340LRx(boolean z, boolean z2, int i, float f, float f2, float f3, float f4, float f5, float f6, long j) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = f;
        this.LJ = f2;
        this.LJFF = f3;
        this.LJI = f4;
        this.LJII = f5;
        this.LJIIIIZZ = f6;
        this.LJIIIZ = j;
    }
}
