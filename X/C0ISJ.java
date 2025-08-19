package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ISJ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0ISJ {

    @SerializedName("version")
    public final long LIZ;

    @SerializedName("msgs")
    public final List<C852660XQf> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ISJ)) {
            return false;
        }
        C0ISJ c0isj = (C0ISJ) obj;
        return this.LIZ == c0isj.LIZ && Intrinsics.areEqual(this.LIZIZ, c0isj.LIZIZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        List<C852660XQf> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomeSyncMsgData(version=");
        sb.append(this.LIZ);
        sb.append(", msgs=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C852660XQf> LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public C0ISJ(long j, List<C852660XQf> list) {
        this.LIZ = j;
        this.LIZIZ = list;
    }
}
