package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CW1, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CW1 {

    @SerializedName("btn_limit")
    public final String LIZ;

    @SerializedName("label_limit")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CW1)) {
            return false;
        }
        C0CW1 c0cw1 = (C0CW1) obj;
        return Intrinsics.areEqual(this.LIZ, c0cw1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cw1.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabGuideLimitList(btnLimit=");
        sb.append(this.LIZ);
        sb.append(", labelLimit=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CW1() {
        this(null, null);
    }

    public C0CW1(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
