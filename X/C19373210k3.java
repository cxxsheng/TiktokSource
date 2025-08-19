package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10k3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19373210k3 implements InterfaceC19374810kJ<InterfaceC19373110k2> {
    public final InterfaceC19373110k2 LIZ;
    public final C19373310k4 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19373210k3)) {
            return false;
        }
        C19373210k3 c19373210k3 = (C19373210k3) obj;
        return Intrinsics.areEqual(this.LIZ, c19373210k3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19373210k3.LIZIZ);
    }

    public final int hashCode() {
        InterfaceC19373110k2 interfaceC19373110k2 = this.LIZ;
        int iHashCode = (interfaceC19373110k2 == null ? 0 : interfaceC19373110k2.hashCode()) * 31;
        C19373310k4 c19373310k4 = this.LIZIZ;
        return iHashCode + (c19373310k4 != null ? c19373310k4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserAvatarState(data=");
        sb.append(this.LIZ);
        sb.append(", activeStatus=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC19374810kJ
    public final InterfaceC1406270mac getData() {
        return this.LIZ;
    }

    public C19373210k3() {
        this(null, null);
    }

    public C19373210k3(InterfaceC19373110k2 interfaceC19373110k2, C19373310k4 c19373310k4) {
        this.LIZ = interfaceC19373110k2;
        this.LIZIZ = c19373310k4;
    }
}
