package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dZ4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1059350dZ4 implements InterfaceC374110Ees {
    public final C1063160dfD<AbstractC1049740dJZ> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1059350dZ4) && Intrinsics.areEqual(this.LIZ, ((C1059350dZ4) obj).LIZ);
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
        sb.append("WordCountState(pageEvent=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1059350dZ4() {
        this(null);
    }

    public C1059350dZ4(C1063160dfD<AbstractC1049740dJZ> c1063160dfD) {
        this.LIZ = c1063160dfD;
    }
}
