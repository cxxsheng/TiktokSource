package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Msq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C586610Msq {

    @SerializedName("subscribed_extra_live")
    public final Integer LIZ;

    @SerializedName("subscribed_only_extra")
    public final Boolean LIZIZ;

    @SerializedName("subscribed_page_name")
    public final List<String> LIZJ;

    @SerializedName("subscribed_visible_card_not_disappear")
    public final Boolean LIZLLL;

    @SerializedName("unsubscribed_page_name")
    public final List<String> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C586610Msq)) {
            return false;
        }
        C586610Msq c586610Msq = (C586610Msq) obj;
        return Intrinsics.areEqual(this.LIZ, c586610Msq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c586610Msq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c586610Msq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c586610Msq.LIZLLL) && Intrinsics.areEqual(this.LJ, c586610Msq.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        List<String> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<String> list2 = this.LJ;
        return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallSubscribedLiveStatusConfig(subscribedExtraLive=");
        sb.append(this.LIZ);
        sb.append(", subscribedOnlyExtra=");
        sb.append(this.LIZIZ);
        sb.append(", subscribedPageName=");
        sb.append(this.LIZJ);
        sb.append(", subscribedVisibleCardNotDisappear=");
        sb.append(this.LIZLLL);
        sb.append(", unsubscribedPageName=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public final Boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final List<String> LJ() {
        return this.LJ;
    }

    public C586610Msq() {
        this(null, null, null, null, null);
    }

    public C586610Msq(Integer num, Boolean bool, List<String> list, Boolean bool2, List<String> list2) {
        this.LIZ = num;
        this.LIZIZ = bool;
        this.LIZJ = list;
        this.LIZLLL = bool2;
        this.LJ = list2;
    }
}
