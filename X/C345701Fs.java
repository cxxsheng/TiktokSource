package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Fs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C345701Fs {

    @SerializedName("award_flow_status")
    public final int LIZ;

    @SerializedName("flow_count")
    public final long LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C345701Fs) {
            return CheckNpe.checkEqual(((C345701Fs) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FansToolUserFlowInfoResponse:%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public C345701Fs() {
        this(0, 0L);
    }

    public C345701Fs(int i, long j) {
        this.LIZ = i;
        this.LIZIZ = j;
    }
}
