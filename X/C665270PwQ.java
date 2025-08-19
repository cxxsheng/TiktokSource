package X;

import com.bytedance.android.live.liveinteract.linkbase.api.SeatItemId;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PwQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C665270PwQ {

    @SerializedName("item_id")
    public SeatItemId LIZ;

    @SerializedName("visible")
    public int LIZIZ;

    @SerializedName("user_id")
    public String LIZJ;

    @SerializedName("position")
    public int LIZLLL;

    public final SeatItemId LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public C665270PwQ() {
        this(SeatItemId.UNKNOWN, 0, "", -1);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{itemId = ");
        sb.append(this.LIZ.name());
        sb.append(", visible = ");
        sb.append(this.LIZIZ);
        sb.append(", userId = ");
        sb.append(this.LIZJ);
        sb.append(", position = ");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LJFF(SeatItemId seatItemId) {
        Intrinsics.checkNotNullParameter(seatItemId, "<set-?>");
        this.LIZ = seatItemId;
    }

    public boolean LJ(C665270PwQ c665270PwQ) {
        if (this == c665270PwQ) {
            return true;
        }
        if (c665270PwQ != null && Intrinsics.areEqual(getClass(), c665270PwQ.getClass()) && this.LIZ == c665270PwQ.LIZ && this.LIZIZ == c665270PwQ.LIZIZ && Intrinsics.areEqual(this.LIZJ, c665270PwQ.LIZJ) && this.LIZLLL == c665270PwQ.LIZLLL) {
            return true;
        }
        return false;
    }

    public C665270PwQ(SeatItemId itemId, int i, String userId, int i2) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.LIZ = itemId;
        this.LIZIZ = i;
        this.LIZJ = userId;
        this.LIZLLL = i2;
    }
}
