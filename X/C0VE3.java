package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VE3, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VE3 {

    @SerializedName("trust_users")
    public final List<C0VE0> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0VE3) && Intrinsics.areEqual(this.LIZ, ((C0VE3) obj).LIZ);
    }

    public final int hashCode() {
        List<C0VE0> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Data(records=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C0VE0> LIZ() {
        return this.LIZ;
    }

    public C0VE3() {
        this(null);
    }

    public C0VE3(List<C0VE0> list) {
        this.LIZ = list;
    }
}
