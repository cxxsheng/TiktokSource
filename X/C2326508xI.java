package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08xI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2326508xI {

    @SerializedName("guide_status")
    public final Integer LIZ;

    @SerializedName("conversation_short_id")
    public final Long LIZIZ;

    @SerializedName("to_sec_uid")
    public final String LIZJ;

    @SerializedName("ext")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2326508xI)) {
            return false;
        }
        C2326508xI c2326508xI = (C2326508xI) obj;
        return Intrinsics.areEqual(this.LIZ, c2326508xI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2326508xI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2326508xI.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2326508xI.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MasterRequest(status=");
        sb.append(this.LIZ);
        sb.append(", shortId=");
        sb.append(this.LIZIZ);
        sb.append(", toSecUid=");
        sb.append(this.LIZJ);
        sb.append(", ext=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2326508xI() {
        this(null, null, null, null);
    }

    public C2326508xI(Integer num, Long l, String str, String str2) {
        this.LIZ = num;
        this.LIZIZ = l;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
