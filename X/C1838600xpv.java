package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xpv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1838600xpv {
    public final boolean LIZ;
    public final C1838590xpu LIZIZ;
    public final C1838590xpu LIZJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1838600xpv() {
        C1838590xpu c1838590xpu = null;
        this(false, c1838590xpu, c1838590xpu, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1838600xpv)) {
            return false;
        }
        C1838600xpv c1838600xpv = (C1838600xpv) obj;
        return this.LIZ == c1838600xpv.LIZ && Intrinsics.areEqual(this.LIZIZ, c1838600xpv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1838600xpv.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        C1838590xpu c1838590xpu = this.LIZIZ;
        int iHashCode = (i + (c1838590xpu == null ? 0 : c1838590xpu.hashCode())) * 31;
        C1838590xpu c1838590xpu2 = this.LIZJ;
        return iHashCode + (c1838590xpu2 != null ? c1838590xpu2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HighlightInfo(highlightCell=");
        sb.append(this.LIZ);
        sb.append(", titleHighlight=");
        sb.append(this.LIZIZ);
        sb.append(", subtitleHighlight=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1838600xpv(boolean z, C1838590xpu c1838590xpu, C1838590xpu c1838590xpu2) {
        this.LIZ = z;
        this.LIZIZ = c1838590xpu;
        this.LIZJ = c1838590xpu2;
    }

    public /* synthetic */ C1838600xpv(boolean z, C1838590xpu c1838590xpu, C1838590xpu c1838590xpu2, int i) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : c1838590xpu, (i & 4) != 0 ? null : c1838590xpu2);
    }
}
