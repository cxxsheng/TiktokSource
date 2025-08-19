package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.199R, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C199R {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final InterfaceC1899660zQP LJ;

    public C199R() {
        this(null, null, null, null, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C199R)) {
            return false;
        }
        C199R c199r = (C199R) obj;
        return Intrinsics.areEqual(this.LIZ, c199r.LIZ) && Intrinsics.areEqual(this.LIZIZ, c199r.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c199r.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c199r.LIZLLL) && Intrinsics.areEqual(this.LJ, c199r.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        InterfaceC1899660zQP interfaceC1899660zQP = this.LJ;
        return iHashCode + (interfaceC1899660zQP == null ? 0 : interfaceC1899660zQP.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommerceEggShowParam(eggType=");
        sb.append(this.LIZ);
        sb.append(", commentText=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", awemeId=");
        sb.append(this.LIZLLL);
        sb.append(", eventCallback=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C199R(String eggType, String commentText, String enterFrom, String awemeId, InterfaceC1899660zQP interfaceC1899660zQP, int i) {
        eggType = (i & 1) != 0 ? "" : eggType;
        commentText = (i & 2) != 0 ? "" : commentText;
        enterFrom = (i & 4) != 0 ? "" : enterFrom;
        awemeId = (i & 8) != 0 ? "" : awemeId;
        interfaceC1899660zQP = (i & 16) != 0 ? null : interfaceC1899660zQP;
        Intrinsics.checkNotNullParameter(eggType, "eggType");
        Intrinsics.checkNotNullParameter(commentText, "commentText");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        this.LIZ = eggType;
        this.LIZIZ = commentText;
        this.LIZJ = enterFrom;
        this.LIZLLL = awemeId;
        this.LJ = interfaceC1899660zQP;
    }
}
