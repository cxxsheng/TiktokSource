package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Fsq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408250Fsq {

    @SerializedName("sender_uid")
    public final long LIZ;

    @SerializedName("message_id")
    public final long LIZIZ;

    @SerializedName("last_msg_send_time")
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C408250Fsq) {
            return CheckNpe.checkEqual(((C408250Fsq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnterChatRequest$LastMessageInfo:%s,%s,%s", LIZ());
    }

    public C408250Fsq() {
        this(0L, 0L, 0L);
    }

    public C408250Fsq(long j, long j2, long j3) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
    }
}
