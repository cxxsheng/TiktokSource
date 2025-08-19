package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01OB, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01OB {

    @SerializedName("log_id")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01OB) && Intrinsics.areEqual(this.LIZ, ((C01OB) obj).LIZ);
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
        sb.append("Extra(log_id=");
        sb.append((Object) this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01OB(String str) {
        this.LIZ = str;
    }
}
