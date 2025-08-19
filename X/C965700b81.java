package X;

import com.bytedance.android.xr.group.api.model.RoomType;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b81, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965700b81 {

    @SerializedName("call_id")
    public final Long LIZ;

    @SerializedName("im_user_id")
    public final long LIZIZ;

    @SerializedName("call_type")
    public final Integer LIZJ;

    @SerializedName("room_type")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965700b81)) {
            return false;
        }
        C965700b81 c965700b81 = (C965700b81) obj;
        return Intrinsics.areEqual(this.LIZ, c965700b81.LIZ) && this.LIZIZ == c965700b81.LIZIZ && Intrinsics.areEqual(this.LIZJ, c965700b81.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c965700b81.LIZLLL);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = l == null ? 0 : l.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (i + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PullVoipRequestV3(callId=");
        sb.append(this.LIZ);
        sb.append(", imUserId=");
        sb.append(this.LIZIZ);
        sb.append(", callType=");
        sb.append(this.LIZJ);
        sb.append(", roomType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C965700b81() {
        this(0L, 0L, 0, Integer.valueOf(RoomType.ROOM_TYPE_CALL.getVALUE()));
    }

    public C965700b81(Long l, long j, Integer num, Integer num2) {
        this.LIZ = l;
        this.LIZIZ = j;
        this.LIZJ = num;
        this.LIZLLL = num2;
    }
}
