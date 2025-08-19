package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wGS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1778170wGS {
    public final boolean LIZ;
    public final InterfaceC1774060w9p LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1778170wGS)) {
            return false;
        }
        C1778170wGS c1778170wGS = (C1778170wGS) obj;
        return this.LIZ == c1778170wGS.LIZ && Intrinsics.areEqual(this.LIZIZ, c1778170wGS.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        InterfaceC1774060w9p interfaceC1774060w9p = this.LIZIZ;
        return i + (interfaceC1774060w9p == null ? 0 : interfaceC1774060w9p.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MomentCameraDialogData(fromMomentCamera=");
        sb.append(this.LIZ);
        sb.append(", momentPublishWidget=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1778170wGS() {
        this(false, null);
    }

    public C1778170wGS(boolean z, InterfaceC1774060w9p interfaceC1774060w9p) {
        this.LIZ = z;
        this.LIZIZ = interfaceC1774060w9p;
    }
}
