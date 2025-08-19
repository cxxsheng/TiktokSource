package X;

import com.bytedance.ies.seclink.Mode;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UiG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783890UiG {

    @SerializedName("mode")
    public final int LIZ;

    @SerializedName("allow_middle")
    public final boolean LIZIZ;

    @SerializedName("threshold")
    public final int LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C783890UiG) {
            return CheckNpe.checkEqual(((C783890UiG) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SeclinkFlexibleOption:%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public C783890UiG() {
        this(Mode.TYPE_FULLY_ASYNC.getValue(), false, 9);
    }

    public C783890UiG(int i, boolean z, int i2) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = i2;
    }
}
