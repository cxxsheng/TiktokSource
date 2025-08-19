package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d0V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1037920d0V implements InterfaceC374110Ees {
    public final int LIZ;
    public final C1063160dfD<Integer> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1037920d0V)) {
            return false;
        }
        C1037920d0V c1037920d0V = (C1037920d0V) obj;
        return this.LIZ == c1037920d0V.LIZ && Intrinsics.areEqual(this.LIZIZ, c1037920d0V.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C1063160dfD<Integer> c1063160dfD = this.LIZIZ;
        return i + (c1063160dfD == null ? 0 : c1063160dfD.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentScrollToFirstState(height=");
        sb.append(this.LIZ);
        sb.append(", visibility=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1037920d0V() {
        this(null);
    }

    public C1037920d0V(C1063160dfD c1063160dfD) {
        this.LIZ = 0;
        this.LIZIZ = c1063160dfD;
    }
}
