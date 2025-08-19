package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xuH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1841300xuH {
    public String LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;

    public C1841300xuH() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1841300xuH)) {
            return false;
        }
        C1841300xuH c1841300xuH = (C1841300xuH) obj;
        return Intrinsics.areEqual(this.LIZ, c1841300xuH.LIZ) && this.LIZIZ == c1841300xuH.LIZIZ && this.LIZJ == c1841300xuH.LIZJ;
    }

    public final int hashCode() {
        return (((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("State(desc='");
        sb.append(this.LIZ);
        sb.append("', showIcon=");
        sb.append(this.LIZIZ);
        sb.append(", available=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1841300xuH(int i) {
        this.LIZ = "发起聊天";
        this.LIZIZ = false;
        this.LIZJ = false;
    }
}
