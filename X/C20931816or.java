package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16or, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20931816or {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final InterfaceC20938716py LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20931816or)) {
            return false;
        }
        C20931816or c20931816or = (C20931816or) obj;
        return this.LIZ == c20931816or.LIZ && this.LIZIZ == c20931816or.LIZIZ && Intrinsics.areEqual(this.LIZJ, c20931816or.LIZJ);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        InterfaceC20938716py interfaceC20938716py = this.LIZJ;
        return i + (interfaceC20938716py == null ? 0 : interfaceC20938716py.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PKAdvanceEvent(isTurnOn=");
        sb.append(this.LIZ);
        sb.append(", isStarter=");
        sb.append(this.LIZIZ);
        sb.append(", liveVideoClientFactory=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C20931816or(boolean z) {
        this(false, z, null);
    }

    public C20931816or(boolean z, boolean z2, InterfaceC20938716py interfaceC20938716py) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = interfaceC20938716py;
    }
}
