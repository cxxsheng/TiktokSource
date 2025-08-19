package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MZ6, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MZ6 {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("detail")
    public final String LIZIZ;

    @SerializedName("logo")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MZ6)) {
            return false;
        }
        C0MZ6 c0mz6 = (C0MZ6) obj;
        return Intrinsics.areEqual(this.LIZ, c0mz6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0mz6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0mz6.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideInfo(title=");
        sb.append(this.LIZ);
        sb.append(", detail=");
        sb.append(this.LIZIZ);
        sb.append(", logo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0MZ6() {
        this("", "", "");
    }

    public C0MZ6(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
