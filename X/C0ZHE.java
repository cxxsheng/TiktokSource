package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZHE, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZHE {
    public final C1216750hew LIZ;
    public final C1216750hew LIZIZ;

    public C0ZHE() {
        this(null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ZHE)) {
            return false;
        }
        C0ZHE c0zhe = (C0ZHE) obj;
        return Intrinsics.areEqual(this.LIZ, c0zhe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0zhe.LIZIZ);
    }

    public final int hashCode() {
        C1216750hew c1216750hew = this.LIZ;
        int iHashCode = (c1216750hew == null ? 0 : c1216750hew.hashCode()) * 31;
        C1216750hew c1216750hew2 = this.LIZIZ;
        return iHashCode + (c1216750hew2 != null ? c1216750hew2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DoubleColumnDecorationModuleConfig(backgroundConfig=");
        sb.append(this.LIZ);
        sb.append(", foregroundConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0ZHE(C1216750hew c1216750hew, int i) {
        this.LIZ = (i & 1) != 0 ? null : c1216750hew;
        this.LIZIZ = null;
    }
}
