package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yre, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C891630Yre {
    public final a0 LIZ;
    public final InterfaceC872300Y3t LIZIZ;
    public final C0Y11 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C891630Yre)) {
            return false;
        }
        C891630Yre c891630Yre = (C891630Yre) obj;
        return Intrinsics.areEqual(this.LIZ, c891630Yre.LIZ) && Intrinsics.areEqual(this.LIZIZ, c891630Yre.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c891630Yre.LIZJ);
    }

    public final int hashCode() {
        a0 a0Var = this.LIZ;
        int iHashCode = (a0Var == null ? 0 : a0Var.hashCode()) * 31;
        InterfaceC872300Y3t interfaceC872300Y3t = this.LIZIZ;
        int iHashCode2 = (iHashCode + (interfaceC872300Y3t == null ? 0 : interfaceC872300Y3t.hashCode())) * 31;
        C0Y11 c0y11 = this.LIZJ;
        return iHashCode2 + (c0y11 != null ? c0y11.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AutoPlayConfig(scrollStateManager=");
        sb.append(this.LIZ);
        sb.append(", containerStatusProvider=");
        sb.append(this.LIZIZ);
        sb.append(", playVideoObserver=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C891630Yre() {
        this(null, null, null);
    }

    public C891630Yre(a0 a0Var, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11) {
        this.LIZ = a0Var;
        this.LIZIZ = interfaceC872300Y3t;
        this.LIZJ = c0y11;
    }
}
