package X;

import com.bytedance.android.live.base.model.user.HonorWallElement;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0apD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C954040apD {
    public final int LIZ;
    public final InterfaceC954050apE LIZIZ;
    public final InterfaceC954060apF LIZJ;
    public final HonorWallElement LIZLLL;
    public final C954070apG LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C954040apD)) {
            return false;
        }
        C954040apD c954040apD = (C954040apD) obj;
        return this.LIZ == c954040apD.LIZ && Intrinsics.areEqual(this.LIZIZ, c954040apD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c954040apD.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c954040apD.LIZLLL) && Intrinsics.areEqual(this.LJ, c954040apD.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        C954070apG c954070apG = this.LJ;
        return iHashCode + (c954070apG == null ? 0 : c954070apG.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HonourCardCache(id=");
        sb.append(this.LIZ);
        sb.append(", item=");
        sb.append(this.LIZIZ);
        sb.append(", cardView=");
        sb.append(this.LIZJ);
        sb.append(", elementInfo=");
        sb.append(this.LIZLLL);
        sb.append(", spreadInfo=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C954040apD(int i, InterfaceC954050apE item, InterfaceC954060apF cardView, HonorWallElement elementInfo, C954070apG c954070apG) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        Intrinsics.checkNotNullParameter(elementInfo, "elementInfo");
        this.LIZ = i;
        this.LIZIZ = item;
        this.LIZJ = cardView;
        this.LIZLLL = elementInfo;
        this.LJ = c954070apG;
    }
}
