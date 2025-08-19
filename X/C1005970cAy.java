package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cAy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1005970cAy {

    @SerializedName("loc")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1005970cAy) && Intrinsics.areEqual(this.LIZ, ((C1005970cAy) obj).LIZ);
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
        sb.append("Scene(loc=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C1005970cAy() {
        this(null);
    }

    public C1005970cAy(String str) {
        this.LIZ = str;
    }
}
