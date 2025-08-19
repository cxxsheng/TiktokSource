package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.101M, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C101M {
    public final InterfaceC1095190eUs LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C101M) && Intrinsics.areEqual(this.LIZ, ((C101M) obj).LIZ);
    }

    public final int hashCode() {
        InterfaceC1095190eUs interfaceC1095190eUs = this.LIZ;
        if (interfaceC1095190eUs == null) {
            return 0;
        }
        return interfaceC1095190eUs.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExternalCapabilities(dataLoader=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C101M() {
        this(null);
    }

    public C101M(InterfaceC1095190eUs interfaceC1095190eUs) {
        this.LIZ = interfaceC1095190eUs;
    }
}
