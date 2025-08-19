package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01N3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01N3 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("send_delay")
    public final long LIZIZ;

    @SerializedName("msg_delay_disable_lsit")
    public final List<Integer> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01N3)) {
            return false;
        }
        C01N3 c01n3 = (C01N3) obj;
        return this.LIZ == c01n3.LIZ && this.LIZIZ == c01n3.LIZIZ && Intrinsics.areEqual(this.LIZJ, c01n3.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ ? 1231 : 1237;
        long j = this.LIZIZ;
        int i2 = ((i * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        List<Integer> list = this.LIZJ;
        return i2 + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImSendMsgStateUpOptimize(enable=");
        sb.append(this.LIZ);
        sb.append(", animationDelay=");
        sb.append(this.LIZIZ);
        sb.append(", immediateAnimationMsgType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final List<Integer> LIZIZ() {
        return this.LIZJ;
    }

    public C01N3() {
        this(true, 430L, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{27, 30}));
    }

    public C01N3(boolean z, long j, List<Integer> list) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = list;
    }
}
