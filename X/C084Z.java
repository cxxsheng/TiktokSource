package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.084Z, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C084Z {
    public static final /* synthetic */ int LIZIZ = 0;

    @SerializedName("timestamp")
    public final Long LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C084Z) && Intrinsics.areEqual(this.LIZ, ((C084Z) obj).LIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PdpCountDownActionParams(timestamp=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public C084Z() {
        this(null);
    }

    public C084Z(Long l) {
        this.LIZ = l;
    }
}
