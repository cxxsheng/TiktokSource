package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0bVt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C980500bVt {

    @SerializedName("enable_pre_inflate")
    public final int LIZ;

    @SerializedName("pre_inflate_count")
    public final int LIZIZ;

    @SerializedName("enable_preload_textview")
    public final int LIZJ;

    @SerializedName("enable_preload_liveplayerview")
    public final int LIZLLL;

    @SerializedName("preload_textview_count")
    public final int LJ;

    @SerializedName("preload_textview_min_count")
    public final int LJFF;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C980500bVt) {
            return CheckNpe.checkEqual(((C980500bVt) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NativePreloadConfig:%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final int LJFF() {
        return this.LJ;
    }

    public final int LJI() {
        return this.LJFF;
    }

    public C980500bVt() {
        this(0, 0, 0, 1, 0, 0);
    }

    public C980500bVt(int i, int i2, int i3, int i4, int i5, int i6) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
    }
}
