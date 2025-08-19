package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0877, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0877 {

    @SerializedName("unmark_cnt")
    public final Integer LIZ;

    @SerializedName("degraded")
    public final Boolean LIZIZ;

    @SerializedName("unconsume_cnt")
    public final Integer LIZJ;

    @SerializedName("last_nid_time")
    public final Long LIZLLL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0877)) {
            return false;
        }
        AnonymousClass0877 anonymousClass0877 = (AnonymousClass0877) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass0877.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass0877.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass0877.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anonymousClass0877.LIZLLL) && Intrinsics.areEqual(this.LJ, anonymousClass0877.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LJ;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestTemplateNoticeEntity(unreadCount=");
        sb.append(this.LIZ);
        sb.append(", degraded=");
        sb.append(this.LIZIZ);
        sb.append(", unConsumeCount=");
        sb.append(this.LIZJ);
        sb.append(", latestTime=");
        sb.append(this.LIZLLL);
        sb.append(", extra=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AnonymousClass0877() {
        this(null, Boolean.FALSE, null, null, null);
    }

    public AnonymousClass0877(Integer num, Boolean bool, Integer num2, Long l, String str) {
        this.LIZ = num;
        this.LIZIZ = bool;
        this.LIZJ = num2;
        this.LIZLLL = l;
        this.LJ = str;
    }
}
