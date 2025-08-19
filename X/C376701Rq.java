package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Rq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C376701Rq {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("freq_android")
    public final List<C963850b52> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C376701Rq)) {
            return false;
        }
        C376701Rq c376701Rq = (C376701Rq) obj;
        return this.LIZ == c376701Rq.LIZ && Intrinsics.areEqual(this.LIZIZ, c376701Rq.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<C963850b52> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgReachFrameConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", freq=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<C963850b52> LIZIZ() {
        return this.LIZIZ;
    }

    public C376701Rq() {
        this(false, null);
    }

    public C376701Rq(boolean z, List<C963850b52> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
