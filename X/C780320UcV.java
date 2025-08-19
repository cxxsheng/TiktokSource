package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UcV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780320UcV {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("interval")
    public final long LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C780320UcV) {
            return CheckNpe.checkEqual(((C780320UcV) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedLiveCardAutoRefreshTagExp$Config:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public C780320UcV() {
        this(0, 30L);
    }

    public C780320UcV(int i, long j) {
        this.LIZ = i;
        this.LIZIZ = j;
    }
}
