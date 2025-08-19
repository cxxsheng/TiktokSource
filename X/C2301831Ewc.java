package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ewc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301831Ewc {

    @SerializedName("switch_card_operate_type")
    public final Integer LIZ;

    @SerializedName("send_msg_timestamp")
    public final Long LIZIZ;

    @SerializedName("cancel_request_type")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2301831Ewc)) {
            return false;
        }
        C2301831Ewc c2301831Ewc = (C2301831Ewc) obj;
        return Intrinsics.areEqual(this.LIZ, c2301831Ewc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2301831Ewc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2301831Ewc.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupPurchaseCardSwitchStrategy(switchCardOperateType=");
        sb.append(this.LIZ);
        sb.append(", sendMsgTimestamp=");
        sb.append(this.LIZIZ);
        sb.append(", cancelRequestType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final Long LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public C2301831Ewc() {
        this(null, null, null);
    }

    public C2301831Ewc(Integer num, Long l, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = l;
        this.LIZJ = num2;
    }
}
