package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dfQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1063290dfQ implements InterfaceC374110Ees {
    public final C964500b65 LIZ;
    public final C1063430dfe LIZIZ;
    public final C1060320dad LIZJ;
    public final C1063390dfa LIZLLL;
    public final boolean LJ;
    public final int LJFF;

    public C1063290dfQ() {
        this(null, null, null, null, false, 0, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1063290dfQ)) {
            return false;
        }
        C1063290dfQ c1063290dfQ = (C1063290dfQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1063290dfQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1063290dfQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1063290dfQ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1063290dfQ.LIZLLL) && this.LJ == c1063290dfQ.LJ && this.LJFF == c1063290dfQ.LJFF;
    }

    public final int hashCode() {
        C964500b65 c964500b65 = this.LIZ;
        int iHashCode = (c964500b65 == null ? 0 : c964500b65.hashCode()) * 31;
        C1063430dfe c1063430dfe = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1063430dfe == null ? 0 : c1063430dfe.hashCode())) * 31;
        C1060320dad c1060320dad = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1060320dad == null ? 0 : c1060320dad.hashCode())) * 31;
        C1063390dfa c1063390dfa = this.LIZLLL;
        return ((((iHashCode3 + (c1063390dfa != null ? c1063390dfa.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InputAnimState(publishAnim=");
        sb.append(this.LIZ);
        sb.append(", fullPageAnim=");
        sb.append(this.LIZIZ);
        sb.append(", panelHolderAnim=");
        sb.append(this.LIZJ);
        sb.append(", updateAtSpaceHeightParam=");
        sb.append(this.LIZLLL);
        sb.append(", setStatusBar=");
        sb.append(this.LJ);
        sb.append(", modCount=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1063290dfQ(C964500b65 c964500b65, C1063430dfe c1063430dfe, C1060320dad c1060320dad, C1063390dfa c1063390dfa, boolean z, int i, int i2) {
        c964500b65 = (i2 & 1) != 0 ? null : c964500b65;
        c1063430dfe = (i2 & 2) != 0 ? null : c1063430dfe;
        c1060320dad = (i2 & 4) != 0 ? null : c1060320dad;
        c1063390dfa = (i2 & 8) != 0 ? null : c1063390dfa;
        z = (i2 & 16) != 0 ? false : z;
        i = (i2 & 32) != 0 ? 0 : i;
        this.LIZ = c964500b65;
        this.LIZIZ = c1063430dfe;
        this.LIZJ = c1060320dad;
        this.LIZLLL = c1063390dfa;
        this.LJ = z;
        this.LJFF = i;
    }
}
