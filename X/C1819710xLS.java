package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0xLS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1819710xLS {

    @SerializedName("room_id")
    public long LIZ;

    @SerializedName("last_call_time")
    public long LIZIZ;

    @SerializedName("remind_time")
    public long LIZJ;

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MissCallRemindInfo(roomId: ");
        sb.append(this.LIZ);
        sb.append(", lastCallTime: ");
        sb.append(this.LIZIZ);
        sb.append(", remindTime: ");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZLLL(long j) {
        this.LIZIZ = j;
    }

    public final void LJ(long j) {
        this.LIZJ = j;
    }

    public final void LJFF(long j) {
        this.LIZ = j;
    }
}
