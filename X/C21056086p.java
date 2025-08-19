package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.086p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21056086p {

    @SerializedName("sms_code_key")
    public final String LIZ;

    @SerializedName("account")
    public final List<C0VA1> LIZIZ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LIZJ;

    @SerializedName("error_code")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21056086p)) {
            return false;
        }
        C21056086p c21056086p = (C21056086p) obj;
        return Intrinsics.areEqual(this.LIZ, c21056086p.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21056086p.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21056086p.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21056086p.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C0VA1> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TwiceResponseData(smsCodeKey=");
        sb.append(this.LIZ);
        sb.append(", accounts=");
        sb.append(this.LIZIZ);
        sb.append(", description=");
        sb.append(this.LIZJ);
        sb.append(", errorCode=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C0VA1> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C21056086p() {
        this(null, null, null, null);
    }

    public C21056086p(String str, List<C0VA1> list, String str2, Integer num) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = str2;
        this.LIZLLL = num;
    }
}
