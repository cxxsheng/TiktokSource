package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0849, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0849 {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("can_show")
    public final Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0849)) {
            return false;
        }
        AnonymousClass0849 anonymousClass0849 = (AnonymousClass0849) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass0849.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass0849.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass0849.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiKeyUserGuideResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", canShow=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZJ;
    }

    public AnonymousClass0849() {
        this(null, null, null);
    }

    public AnonymousClass0849(Integer num, String str, Boolean bool) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = bool;
    }
}
