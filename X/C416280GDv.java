package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GDv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416280GDv {

    @SerializedName("rp_order_no")
    public final String LIZ;

    @SerializedName("pay_url")
    public final String LIZIZ;

    @SerializedName("status")
    public final int LIZJ;

    @SerializedName("rp_create_time")
    public final long LIZLLL;

    @SerializedName("prompts")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C416280GDv)) {
            return false;
        }
        C416280GDv c416280GDv = (C416280GDv) obj;
        return Intrinsics.areEqual(this.LIZ, c416280GDv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c416280GDv.LIZIZ) && this.LIZJ == c416280GDv.LIZJ && this.LIZLLL == c416280GDv.LIZLLL && Intrinsics.areEqual(this.LJ, c416280GDv.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ) * 31;
        long j = this.LIZLLL;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        String str3 = this.LJ;
        return i + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RpSendResultInfo(redPacketId=");
        sb.append(this.LIZ);
        sb.append(", payUrl=");
        sb.append(this.LIZIZ);
        sb.append(", status=");
        sb.append(this.LIZJ);
        sb.append(", createTime=");
        sb.append(this.LIZLLL);
        sb.append(", prompts=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C416280GDv() {
        this(null, null, -1, -1L, null);
    }

    public C416280GDv(String str, String str2, int i, long j, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = j;
        this.LJ = str3;
    }
}
