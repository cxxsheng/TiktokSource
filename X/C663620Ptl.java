package X;

import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ptl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C663620Ptl extends AbstractC664820Pvh {
    public final int LJIIJ;
    public final int LJIIJJI;
    public final LinkmicPositionItem LJIIL;
    public final boolean LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C663620Ptl)) {
            return false;
        }
        C663620Ptl c663620Ptl = (C663620Ptl) obj;
        return this.LJIIJ == c663620Ptl.LJIIJ && this.LJIIJJI == c663620Ptl.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c663620Ptl.LJIIL) && this.LJIILIIL == c663620Ptl.LJIILIIL;
    }

    public final int hashCode() {
        int i = ((this.LJIIJ * 31) + this.LJIIJJI) * 31;
        LinkmicPositionItem linkmicPositionItem = this.LJIIL;
        return ((i + (linkmicPositionItem == null ? 0 : linkmicPositionItem.hashCode())) * 31) + (this.LJIILIIL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpecialItemData(position=");
        sb.append(this.LJIIJ);
        sb.append(", lockStatus=");
        sb.append(this.LJIIJJI);
        sb.append(", positionNameItem=");
        sb.append(this.LJIIL);
        sb.append(", isSelfInteracting=");
        sb.append(this.LJIILIIL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C663620Ptl(int i, int i2, LinkmicPositionItem linkmicPositionItem, boolean z) {
        this.LJIIJ = i;
        this.LJIIJJI = i2;
        this.LJIIL = linkmicPositionItem;
        this.LJIILIIL = z;
    }
}
