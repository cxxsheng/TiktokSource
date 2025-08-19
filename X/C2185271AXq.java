package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AXq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2185271AXq {

    @SerializedName("sec_uid")
    public final String LIZ;

    @SerializedName("nickname")
    public String LIZIZ;

    @SerializedName("avatar")
    public final String LIZJ;

    @SerializedName("is_fans")
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2185271AXq)) {
            return false;
        }
        C2185271AXq c2185271AXq = (C2185271AXq) obj;
        return Intrinsics.areEqual(this.LIZ, c2185271AXq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2185271AXq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2185271AXq.LIZJ) && this.LIZLLL == c2185271AXq.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketUserInfo(secUid=");
        sb.append(this.LIZ);
        sb.append(", nickname=");
        sb.append(this.LIZIZ);
        sb.append(", avatar=");
        sb.append(this.LIZJ);
        sb.append(", isFans=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public C2185271AXq() {
        this(null, null, null, 1);
    }

    public C2185271AXq(String str, String str2, String str3, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = i;
    }
}
