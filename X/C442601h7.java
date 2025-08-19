package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01h7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C442601h7 {

    @SerializedName("enter_from")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C442601h7) && Intrinsics.areEqual(this.LIZ, ((C442601h7) obj).LIZ);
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
        sb.append("TeenAwemeListPageParam(enterFrom=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C442601h7() {
        this(null);
    }

    public C442601h7(String str) {
        this.LIZ = str;
    }
}
