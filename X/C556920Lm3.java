package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Lm3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C556920Lm3 {

    @SerializedName("message_create_time")
    public final long LIZ;

    @SerializedName("message_sender_uid")
    public final long LIZIZ;

    @SerializedName("server_message_id")
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C556920Lm3) {
            return CheckNpe.checkEqual(((C556920Lm3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MediaSourceInfo:%s,%s,%s", LIZ());
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public C556920Lm3() {
        this(0L, 0L, 0L);
    }

    public C556920Lm3(long j, long j2, long j3) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
    }
}
