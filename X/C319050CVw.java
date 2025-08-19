package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CVw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319050CVw {

    @SerializedName("email")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C319050CVw) && Intrinsics.areEqual(this.LIZ, ((C319050CVw) obj).LIZ);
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
        sb.append("PolarisUser(user=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C319050CVw() {
        this(null);
    }

    public C319050CVw(String str) {
        this.LIZ = str;
    }
}
