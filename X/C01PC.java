package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01PC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01PC {

    @SerializedName("teen_pad_orientation_black_list")
    public final List<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01PC) && Intrinsics.areEqual(this.LIZ, ((C01PC) obj).LIZ);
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
        sb.append("TeenPadOtherConfig(orientationBlackList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C01PC() {
        this(null);
    }

    public C01PC(List<String> list) {
        this.LIZ = list;
    }
}
