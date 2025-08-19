package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CVt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319020CVt {

    @SerializedName("name")
    public String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C319020CVt) && Intrinsics.areEqual(this.LIZ, ((C319020CVt) obj).LIZ);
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
        sb.append("ImpressionBlock(name=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C319020CVt() {
        this(null);
    }

    public C319020CVt(String str) {
        this.LIZ = str;
    }
}
