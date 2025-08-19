package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02vY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C786902vY {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("type")
    public int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C786902vY) {
            return CheckNpe.checkEqual(((C786902vY) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveFeedBackupConfig:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C786902vY() {
        this(false, 1);
    }

    public C786902vY(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
