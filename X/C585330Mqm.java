package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mqm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C585330Mqm {
    public final Number LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C585330Mqm) && Intrinsics.areEqual(this.LIZ, ((C585330Mqm) obj).LIZ);
    }

    public final int hashCode() {
        Number number = this.LIZ;
        if (number == null) {
            return 0;
        }
        return number.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallBackTopStyle(bottom=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C585330Mqm(Number number) {
        this.LIZ = number;
    }
}
