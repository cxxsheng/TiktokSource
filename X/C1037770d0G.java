package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d0G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1037770d0G implements InterfaceC374110Ees {
    public final C1063160dfD<Boolean> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1037770d0G) && Intrinsics.areEqual(this.LIZ, ((C1037770d0G) obj).LIZ);
    }

    public final int hashCode() {
        C1063160dfD<Boolean> c1063160dfD = this.LIZ;
        if (c1063160dfD == null) {
            return 0;
        }
        return c1063160dfD.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentBlockLoadState(hideLoading=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1037770d0G() {
        this(null);
    }

    public C1037770d0G(C1063160dfD<Boolean> c1063160dfD) {
        this.LIZ = c1063160dfD;
    }
}
