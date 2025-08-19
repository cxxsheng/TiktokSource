package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YSS, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YSS {
    public final a0 LIZ;
    public final InterfaceC872300Y3t LIZIZ;
    public final C0Y11 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0YSS)) {
            return false;
        }
        C0YSS c0yss = (C0YSS) obj;
        return Intrinsics.areEqual(this.LIZ, c0yss.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0yss.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0yss.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C0Y11 c0y11 = this.LIZJ;
        return iHashCode + (c0y11 == null ? 0 : c0y11.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AutoPlayBean(manager=");
        sb.append(this.LIZ);
        sb.append(", containerStatusProvider=");
        sb.append(this.LIZIZ);
        sb.append(", playVideoObserver=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0YSS(a0 manager, InterfaceC872300Y3t containerStatusProvider, C0Y11 c0y11) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(containerStatusProvider, "containerStatusProvider");
        this.LIZ = manager;
        this.LIZIZ = containerStatusProvider;
        this.LIZJ = c0y11;
    }
}
