package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fuu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409530Fuu {

    @SerializedName("color")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C409530Fuu) && Intrinsics.areEqual(this.LIZ, ((C409530Fuu) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductDividerLineConfig(color=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C409530Fuu() {
        this(null);
    }

    public C409530Fuu(String str) {
        this.LIZ = str;
    }
}
