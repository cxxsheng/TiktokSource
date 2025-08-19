package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02I6, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02I6 {

    @SerializedName("height")
    public final int LIZ;

    @SerializedName("width")
    public final int LIZIZ;

    @SerializedName("url")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02I6)) {
            return false;
        }
        C02I6 c02i6 = (C02I6) obj;
        return this.LIZ == c02i6.LIZ && this.LIZIZ == c02i6.LIZIZ && Intrinsics.areEqual(this.LIZJ, c02i6.LIZJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponTagUrl(height=");
        sb.append(this.LIZ);
        sb.append(", width=");
        sb.append(this.LIZIZ);
        sb.append(", url=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C02I6() {
        this(0, 0, null);
    }

    public C02I6(int i, int i2, String str) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
    }
}
