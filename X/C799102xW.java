package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02xW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C799102xW {

    @SerializedName("exceptions")
    public final List<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C799102xW) && Intrinsics.areEqual(this.LIZ, ((C799102xW) obj).LIZ);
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
        sb.append("FeedErrorMonitorConfig(exceptions=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C799102xW() {
        this(new ArrayList());
    }

    public C799102xW(List<String> list) {
        this.LIZ = list;
    }
}
