package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01NH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01NH {

    @SerializedName("f_plan.share_video.action")
    public final C01NI LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01NH) && Intrinsics.areEqual(this.LIZ, ((C01NH) obj).LIZ);
    }

    public final int hashCode() {
        C01NI c01ni = this.LIZ;
        if (c01ni == null) {
            return 0;
        }
        return c01ni.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionStatusMap(action=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01NH() {
        this(null);
    }

    public C01NH(C01NI c01ni) {
        this.LIZ = c01ni;
    }
}
