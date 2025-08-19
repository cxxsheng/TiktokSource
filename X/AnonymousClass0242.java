package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0242, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0242 {

    @SerializedName("message_id")
    public final String LIZ;

    @SerializedName("link_days")
    public final Long LIZIZ;

    @SerializedName("link_seconds")
    public final Long LIZJ;

    @SerializedName("room_active")
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0242)) {
            return false;
        }
        AnonymousClass0242 anonymousClass0242 = (AnonymousClass0242) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass0242.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass0242.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass0242.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anonymousClass0242.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FriendRoomCardResponse(messageId=");
        sb.append(this.LIZ);
        sb.append(", linkDays=");
        sb.append(this.LIZIZ);
        sb.append(", linkSeconds=");
        sb.append(this.LIZJ);
        sb.append(", roomActive=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public final Long LIZIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZJ() {
        return this.LIZLLL;
    }

    public AnonymousClass0242() {
        this("", 0L, 0L, Boolean.FALSE);
    }

    public AnonymousClass0242(String str, Long l, Long l2, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = l2;
        this.LIZLLL = bool;
    }
}
