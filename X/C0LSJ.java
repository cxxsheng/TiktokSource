package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LSJ, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LSJ {
    public final String LIZ;
    public final boolean LIZIZ;

    public C0LSJ() {
        this(3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0LSJ)) {
            return false;
        }
        C0LSJ c0lsj = (C0LSJ) obj;
        return Intrinsics.areEqual(this.LIZ, c0lsj.LIZ) && this.LIZIZ == c0lsj.LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        boolean z = this.LIZIZ;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode + i;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NextRewardContext(nextRewardTaskKey=");
        sb.append(this.LIZ);
        sb.append(", disablePreControlNextReward=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0LSJ(int i) {
        this.LIZ = null;
        this.LIZIZ = false;
    }
}
