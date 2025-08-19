package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01NR, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01NR {

    @SerializedName("abtest_keys")
    public final List<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01NR) && Intrinsics.areEqual(this.LIZ, ((C01NR) obj).LIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreciseExposureRequest(abKeys=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01NR() {
        this(null);
    }

    public C01NR(List<String> list) {
        this.LIZ = list;
    }
}
