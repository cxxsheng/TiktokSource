package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CVv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319040CVv {

    @SerializedName("fragment_name")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C319040CVv) && Intrinsics.areEqual(this.LIZ, ((C319040CVv) obj).LIZ);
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
        sb.append("SpecialFragmentItem(fragmentName=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C319040CVv() {
        this(null);
    }

    public C319040CVv(String str) {
        this.LIZ = str;
    }
}
