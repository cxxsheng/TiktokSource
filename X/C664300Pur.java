package X;

import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pur, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664300Pur extends C664550PvG {
    public final C0CI6 LJIILLIIL;
    public final LinkmicPositionItem LJIIZILJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C664300Pur)) {
            return false;
        }
        C664300Pur c664300Pur = (C664300Pur) obj;
        return Intrinsics.areEqual(this.LJIILLIIL, c664300Pur.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c664300Pur.LJIIZILJ);
    }

    public final int hashCode() {
        int iHashCode = this.LJIILLIIL.hashCode() * 31;
        LinkmicPositionItem linkmicPositionItem = this.LJIIZILJ;
        return iHashCode + (linkmicPositionItem == null ? 0 : linkmicPositionItem.hashCode());
    }

    @Override // X.C664550PvG
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FirstUserItemData(linkUserMergeData=");
        sb.append(this.LJIILLIIL);
        sb.append(", linkUserPositionName=");
        sb.append(this.LJIIZILJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C664300Pur(C0CI6 linkUserMergeData, LinkmicPositionItem linkmicPositionItem) {
        super(linkUserMergeData, linkmicPositionItem, 60);
        Intrinsics.checkNotNullParameter(linkUserMergeData, "linkUserMergeData");
        this.LJIILLIIL = linkUserMergeData;
        this.LJIIZILJ = linkmicPositionItem;
    }
}
