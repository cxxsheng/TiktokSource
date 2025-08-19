package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G0G, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G0G {

    @SerializedName("notice_id")
    public long LIZ;

    @SerializedName("type")
    public int LIZIZ;

    @Expose(deserialize = false, serialize = true)
    public final transient Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0G0G)) {
            return false;
        }
        C0G0G c0g0g = (C0G0G) obj;
        return this.LIZ == c0g0g.LIZ && this.LIZIZ == c0g0g.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0g0g.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31;
        Integer num = this.LIZJ;
        return i + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoticeDetailReqModel(nid=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", group=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0G0G() {
        this(0L, 0, null);
    }

    public C0G0G(long j, int i, Integer num) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = num;
    }
}
