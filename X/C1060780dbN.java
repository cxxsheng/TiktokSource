package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dbN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1060780dbN extends AbstractC1060810dbQ {
    public final InterfaceC1060840dbT LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1060780dbN) && Intrinsics.areEqual(this.LIZ, ((C1060780dbN) obj).LIZ);
    }

    public final int hashCode() {
        InterfaceC1060840dbT interfaceC1060840dbT = this.LIZ;
        if (interfaceC1060840dbT == null) {
            return 0;
        }
        return interfaceC1060840dbT.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InitViewEvent(anchorAction=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1060780dbN(InterfaceC1060840dbT interfaceC1060840dbT) {
        this.LIZ = interfaceC1060840dbT;
    }
}
