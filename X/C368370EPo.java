package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0EPo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C368370EPo {

    @SerializedName("message_id")
    public final long LIZ;

    @SerializedName("conversation_short_id")
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C368370EPo) {
            return CheckNpe.checkEqual(((C368370EPo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RefreshUrlCardRequestBody:%s,%s", LIZ());
    }

    public C368370EPo() {
        this(0L, 0L);
    }

    public C368370EPo(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
