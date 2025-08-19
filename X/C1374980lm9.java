package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lm9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1374980lm9 {
    public boolean LIZ;
    public C736770SoS LIZIZ;

    public C1374980lm9() {
        this(3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1374980lm9)) {
            return false;
        }
        C1374980lm9 c1374980lm9 = (C1374980lm9) obj;
        return this.LIZ == c1374980lm9.LIZ && Intrinsics.areEqual(this.LIZIZ, c1374980lm9.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        C736770SoS c736770SoS = this.LIZIZ;
        return i + (c736770SoS == null ? 0 : c736770SoS.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MomentImportGuideStates(importGuideVisible=");
        sb.append(this.LIZ);
        sb.append(", fullScreenResult=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1374980lm9(int i) {
        this(false, null);
    }

    public C1374980lm9(boolean z, C736770SoS c736770SoS) {
        this.LIZ = z;
        this.LIZIZ = c736770SoS;
    }

    public static C1374980lm9 LIZ(C1374980lm9 c1374980lm9, C736770SoS c736770SoS, int i) {
        boolean z;
        if ((i & 1) != 0) {
            z = c1374980lm9.LIZ;
        } else {
            z = false;
        }
        if ((i & 2) != 0) {
            c736770SoS = c1374980lm9.LIZIZ;
        }
        c1374980lm9.getClass();
        return new C1374980lm9(z, c736770SoS);
    }
}
