package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fuv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409540Fuv {

    @SerializedName("color")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C409540Fuv) && Intrinsics.areEqual(this.LIZ, ((C409540Fuv) obj).LIZ);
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

    public final String LIZ() {
        return this.LIZ;
    }

    public C409540Fuv() {
        this(null);
    }

    public C409540Fuv(String str) {
        this.LIZ = str;
    }
}
