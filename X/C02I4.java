package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02I4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02I4 {

    @SerializedName("height")
    public final int LIZ;

    @SerializedName("url")
    public final String LIZIZ;

    @SerializedName("width")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02I4)) {
            return false;
        }
        C02I4 c02i4 = (C02I4) obj;
        return this.LIZ == c02i4.LIZ && Intrinsics.areEqual(this.LIZIZ, c02i4.LIZIZ) && this.LIZJ == c02i4.LIZJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BubbleIcon(height=");
        sb.append(this.LIZ);
        sb.append(", url=");
        sb.append(this.LIZIZ);
        sb.append(", width=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C02I4() {
        this(0, null, 0);
    }

    public C02I4(int i, String str, int i2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = i2;
    }
}
