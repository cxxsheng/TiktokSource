package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vDY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737930vDY {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("open_chat_fps_rate")
    public final int LIZIZ;

    @SerializedName("open_session_fps_rate")
    public final int LIZJ;

    @SerializedName("open_chat_entry_rate")
    public final int LIZLLL;

    @SerializedName("open_session_entry_rate")
    public final int LJ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1737930vDY) {
            return CheckNpe.checkEqual(((C1737930vDY) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("JarvisReportConfig:%s,%s,%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LJ;
    }

    public final int LJFF() {
        return this.LIZJ;
    }

    public C1737930vDY() {
        this(false, 0, 0, 0, 0);
    }

    public C1737930vDY(boolean z, int i, int i2, int i3, int i4) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
    }
}
