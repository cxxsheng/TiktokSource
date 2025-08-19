package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0xNd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1821060xNd {

    @SerializedName("float_window_enable_camera_capture_threshold")
    public int LIZ;

    @SerializedName("float_window_enable_beauty_downgrade_threshold")
    public int LIZIZ;

    @SerializedName("float_window_enable_camera_output_downgrade_threshold")
    public int LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1821060xNd) {
            return CheckNpe.checkEqual(((C1821060xNd) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XrtcAndroidFloatWindowConfig:%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public C1821060xNd() {
        this(0, 15, 15);
    }

    public C1821060xNd(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
