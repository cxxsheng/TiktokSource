package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UYi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778330UYi {

    @SerializedName("enable_pause_live_engine")
    public final boolean LIZ;

    @SerializedName("enable_pause_listen_feed")
    public final boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C778330UYi) {
            return CheckNpe.checkEqual(((C778330UYi) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TimingClosePlayActionConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C778330UYi() {
        this(true, true);
    }

    public C778330UYi(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
