package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VN5, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VN5 {

    @SerializedName("mobile")
    public final String LIZ;

    @SerializedName("retry_time")
    public final Integer LIZIZ;

    @SerializedName("captcha")
    public final String LIZJ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LIZLLL;

    @SerializedName("error_code")
    public final Integer LJ;

    @SerializedName("next_url")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VN5)) {
            return false;
        }
        C0VN5 c0vn5 = (C0VN5) obj;
        return Intrinsics.areEqual(this.LIZ, c0vn5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0vn5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0vn5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0vn5.LIZLLL) && Intrinsics.areEqual(this.LJ, c0vn5.LJ) && Intrinsics.areEqual(this.LJFF, c0vn5.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.LJFF;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Data(mobile=");
        sb.append(this.LIZ);
        sb.append(", retryTime=");
        sb.append(this.LIZIZ);
        sb.append(", captcha=");
        sb.append(this.LIZJ);
        sb.append(", errorDescription=");
        sb.append(this.LIZLLL);
        sb.append(", errorCode=");
        sb.append(this.LJ);
        sb.append(", nextUrl=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C0VN5() {
        this(null, null, null, null, null, null);
    }

    public C0VN5(String str, Integer num, String str2, String str3, Integer num2, String str4) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = num2;
        this.LJFF = str4;
    }
}
