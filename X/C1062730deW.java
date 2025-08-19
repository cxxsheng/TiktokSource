package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0deW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1062730deW implements InterfaceC374110Ees {
    public final C1063160dfD<AbstractC1049740dJZ> LIZ;

    public C1062730deW() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1062730deW) && Intrinsics.areEqual(this.LIZ, ((C1062730deW) obj).LIZ);
    }

    public final int hashCode() {
        C1063160dfD<AbstractC1049740dJZ> c1063160dfD = this.LIZ;
        if (c1063160dfD == null) {
            return 0;
        }
        return c1063160dfD.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AtState(pageEvent=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1062730deW(Object obj) {
        this.LIZ = null;
    }
}
