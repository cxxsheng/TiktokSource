package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01d8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C417901d8 {

    @SerializedName("serverTimestamp")
    public final Long LIZ;

    @SerializedName("expire_time")
    public final Long LIZIZ;

    @SerializedName("sign_data")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C417901d8)) {
            return false;
        }
        C417901d8 c417901d8 = (C417901d8) obj;
        return Intrinsics.areEqual(this.LIZ, c417901d8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c417901d8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c417901d8.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SignPopupData(serverTime=");
        sb.append(this.LIZ);
        sb.append(", expireTime=");
        sb.append(this.LIZIZ);
        sb.append(", signData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C417901d8() {
        this(null, null, null);
    }

    public C417901d8(Long l, Long l2, String str) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = str;
    }
}
