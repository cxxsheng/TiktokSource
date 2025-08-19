package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02zF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C809802zF {

    @SerializedName("tab")
    public final List<C320780Cb3> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C809802zF) && Intrinsics.areEqual(this.LIZ, ((C809802zF) obj).LIZ);
    }

    public final int hashCode() {
        List<C320780Cb3> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(tabs=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C320780Cb3> LIZ() {
        return this.LIZ;
    }

    public C809802zF() {
        this(null);
    }

    public C809802zF(List<C320780Cb3> list) {
        this.LIZ = list;
    }
}
