package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zk5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C912420Zk5 {
    public final boolean LIZ;
    public final String LIZIZ;
    public final float LIZJ;

    public C912420Zk5() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C912420Zk5)) {
            return false;
        }
        C912420Zk5 c912420Zk5 = (C912420Zk5) obj;
        return this.LIZ == c912420Zk5.LIZ && Intrinsics.areEqual(this.LIZIZ, c912420Zk5.LIZIZ) && Float.compare(this.LIZJ, c912420Zk5.LIZJ) == 0;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + Float.floatToIntBits(this.LIZJ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InferTaskConfig(sync=");
        sb.append(this.LIZ);
        sb.append(", entrance=");
        sb.append(this.LIZIZ);
        sb.append(", pendingTimeout=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C912420Zk5(int i) {
        this(false, null, -1.0f);
    }

    public C912420Zk5(boolean z, String str, float f) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = f;
    }
}
