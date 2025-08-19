package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G1g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C413010G1g {

    @SerializedName("robot_reply_scene")
    public final String LIZ;

    @SerializedName("from_user_id")
    public final Long LIZIZ;

    @SerializedName("to_user_id")
    public final Long LIZJ;

    @SerializedName("conv_short_id")
    public final Long LIZLLL;

    @SerializedName("user_retry_message")
    public final C413020G1h LJ;

    @SerializedName("retry_message")
    public final List<C967170bAO> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C413010G1g)) {
            return false;
        }
        C413010G1g c413010G1g = (C413010G1g) obj;
        return Intrinsics.areEqual(this.LIZ, c413010G1g.LIZ) && Intrinsics.areEqual(this.LIZIZ, c413010G1g.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c413010G1g.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c413010G1g.LIZLLL) && Intrinsics.areEqual(this.LJ, c413010G1g.LJ) && Intrinsics.areEqual(this.LJFF, c413010G1g.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        C413020G1h c413020G1h = this.LJ;
        int iHashCode5 = (iHashCode4 + (c413020G1h == null ? 0 : c413020G1h.hashCode())) * 31;
        List<C967170bAO> list = this.LJFF;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIReplyRetryRequest(robotReplyScene=");
        sb.append(this.LIZ);
        sb.append(", fromUserId=");
        sb.append(this.LIZIZ);
        sb.append(", toUserId=");
        sb.append(this.LIZJ);
        sb.append(", conversationShortId=");
        sb.append(this.LIZLLL);
        sb.append(", userRetryMessage=");
        sb.append(this.LJ);
        sb.append(", retryMessage=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C413010G1g() {
        this(null, null, null, null, null, null);
    }

    public C413010G1g(String str, Long l, Long l2, Long l3, C413020G1h c413020G1h, List<C967170bAO> list) {
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = l2;
        this.LIZLLL = l3;
        this.LJ = c413020G1h;
        this.LJFF = list;
    }
}
