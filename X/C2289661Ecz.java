package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ecz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2289661Ecz implements Comparable<C2289661Ecz> {
    public int a;
    public int b;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Order{order=");
        sb.append(this.b);
        sb.append(", index=");
        sb.append(this.a);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // java.lang.Comparable
    public final int compareTo(C2289661Ecz c2289661Ecz) {
        C2289661Ecz other = c2289661Ecz;
        Intrinsics.checkNotNullParameter(other, "other");
        int i = this.b;
        int i2 = other.b;
        if (i != i2) {
            return i - i2;
        }
        return this.a - other.a;
    }
}
