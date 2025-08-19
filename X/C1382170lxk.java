package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lxk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1382170lxk {
    public final boolean LIZ;
    public final String LIZIZ;

    public C1382170lxk() {
        this(false, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1382170lxk)) {
            return false;
        }
        C1382170lxk c1382170lxk = (C1382170lxk) obj;
        return this.LIZ == c1382170lxk.LIZ && Intrinsics.areEqual(this.LIZIZ, c1382170lxk.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Frequency(isLimitFreq=");
        sb.append(this.LIZ);
        sb.append(", limitKey=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1382170lxk(boolean z, int i) {
        this((i & 1) != 0 ? false : z, (String) null);
    }

    public C1382170lxk(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
