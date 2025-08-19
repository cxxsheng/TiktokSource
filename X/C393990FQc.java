package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* renamed from: X.0FQc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C393990FQc {
    public int LIZ;

    public C393990FQc() {
        this(0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IntRef(element = ");
        sb.append(this.LIZ);
        sb.append(")@");
        int iHashCode = hashCode();
        CharsKt.checkRadix(16);
        String string = Integer.toString(iHashCode, 16);
        Intrinsics.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
        sb.append(string);
        return StringBuilderCache.release(sb);
    }

    public C393990FQc(int i) {
        this.LIZ = i;
    }
}
