package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0azY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960450azY {

    @SerializedName("enterprise_verify_reason")
    public String LIZ;

    @SerializedName("account_cert_info")
    public String LIZIZ;

    @SerializedName("weibo_verify")
    public String LIZJ;

    @SerializedName("custom_verify")
    public String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C960450azY)) {
            return false;
        }
        C960450azY c960450azY = (C960450azY) obj;
        return Intrinsics.areEqual(this.LIZ, c960450azY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c960450azY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c960450azY.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c960450azY.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserAuth(enterpriseVerifyReason=");
        sb.append(this.LIZ);
        sb.append(", accountCertInfo=");
        sb.append(this.LIZIZ);
        sb.append(", weiboVerify=");
        sb.append(this.LIZJ);
        sb.append(", customVerify=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C960450azY() {
        this(null, null, null, null);
    }

    public C960450azY(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
