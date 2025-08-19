package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.06c0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1684906c0 {

    @SerializedName("gift_id")
    public long LIZ;

    @SerializedName("count")
    public long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1684906c0) {
            return CheckNpe.checkEqual(((C1684906c0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TopRightBannerWidget$SendGiftData:%s,%s", LIZ());
    }

    public C1684906c0() {
        this(0L, 0L);
    }

    public C1684906c0(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
