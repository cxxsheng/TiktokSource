package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fl2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C403410Fl2 {

    @SerializedName("ticket_list")
    public final List<C408160Fsh> LIZ;

    @SerializedName("last_update_time")
    public final long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C403410Fl2)) {
            return false;
        }
        C403410Fl2 c403410Fl2 = (C403410Fl2) obj;
        return Intrinsics.areEqual(this.LIZ, c403410Fl2.LIZ) && this.LIZIZ == c403410Fl2.LIZIZ;
    }

    public final int hashCode() {
        List<C408160Fsh> list = this.LIZ;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j = this.LIZIZ;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TicketDetail(ticketList=");
        sb.append(this.LIZ);
        sb.append(", lastUpdateTime=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C408160Fsh> LIZ() {
        return this.LIZ;
    }

    public C403410Fl2() {
        this(null, 0L);
    }

    public C403410Fl2(List<C408160Fsh> list, long j) {
        this.LIZ = list;
        this.LIZIZ = j;
    }
}
