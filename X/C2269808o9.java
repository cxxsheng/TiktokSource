package X;

import android.graphics.Rect;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08o9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2269808o9 {
    public final int LIZ;
    public final Rect LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaintInfo(color=");
        sb.append(this.LIZ);
        sb.append(", rect=");
        sb.append(this.LIZIZ);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return this.LIZIZ.hashCode();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2269808o9) {
            return Intrinsics.areEqual(((C2269808o9) obj).LIZIZ, this.LIZIZ);
        }
        return false;
    }

    public C2269808o9(int i, Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.LIZ = i;
        this.LIZIZ = rect;
    }
}
