package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b3u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963150b3u {

    @SerializedName("delay")
    public final long LIZ;

    @SerializedName("period")
    public long LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C963150b3u) {
            return CheckNpe.checkEqual(((C963150b3u) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UnConsumedFeedCacheFrontSaveConfigBean:%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public C963150b3u() {
        this(10L, 60L);
    }

    public C963150b3u(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
