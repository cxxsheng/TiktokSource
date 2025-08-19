package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DbY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C346570DbY {

    @SerializedName("commit")
    public final String LIZ;

    @SerializedName("error_msg")
    public final String LIZIZ;

    @SerializedName("create_time")
    public final Long LIZJ;

    @SerializedName(PushMessageHelper.ERROR_TYPE)
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C346570DbY)) {
            return false;
        }
        C346570DbY c346570DbY = (C346570DbY) obj;
        return Intrinsics.areEqual(this.LIZ, c346570DbY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c346570DbY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c346570DbY.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c346570DbY.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PolarisEventInfo(commit=");
        sb.append(this.LIZ);
        sb.append(", errorMsg=");
        sb.append(this.LIZIZ);
        sb.append(", createTime=");
        sb.append(this.LIZJ);
        sb.append(", errorType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C346570DbY() {
        this(null, null, null, null);
    }

    public C346570DbY(String str, String str2, Long l, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = l;
        this.LIZLLL = str3;
    }
}
