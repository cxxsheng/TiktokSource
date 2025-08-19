package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Q8, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01Q8 {
    public static final /* synthetic */ int LIZIZ = 0;

    @SerializedName("share_tasks")
    public final List<C01X1> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01Q8) && Intrinsics.areEqual(this.LIZ, ((C01Q8) obj).LIZ);
    }

    public final int hashCode() {
        List<C01X1> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncentiveShareTasksExt(shareTasks=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01Q8() {
        this(null);
    }

    public C01Q8(List<C01X1> list) {
        this.LIZ = list;
    }
}
