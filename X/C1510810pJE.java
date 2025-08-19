package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pJE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1510810pJE {
    public final boolean LIZ;
    public final String LIZIZ;

    public C1510810pJE() {
        this(3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1510810pJE)) {
            return false;
        }
        C1510810pJE c1510810pJE = (C1510810pJE) obj;
        return this.LIZ == c1510810pJE.LIZ && Intrinsics.areEqual(this.LIZIZ, c1510810pJE.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloseShelfData(isClose=");
        sb.append(this.LIZ);
        sb.append(", fromPosition=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1510810pJE(int i) {
        this(false, null);
    }

    public C1510810pJE(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
