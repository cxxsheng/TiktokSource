package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EYq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C370730EYq {
    public final C370820EYz LIZ;
    public final boolean LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SlideIndexEntityChange(current=");
        sb.append(this.LIZ);
        sb.append(", isFromInner=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return this.LIZ.LIZ;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C370730EYq) {
            C370730EYq c370730EYq = (C370730EYq) obj;
            if (Intrinsics.areEqual(this.LIZ, c370730EYq.LIZ) && !this.LIZIZ && !c370730EYq.LIZIZ) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C370730EYq(C370820EYz current, boolean z) {
        Intrinsics.checkNotNullParameter(current, "current");
        this.LIZ = current;
        this.LIZIZ = z;
    }
}
