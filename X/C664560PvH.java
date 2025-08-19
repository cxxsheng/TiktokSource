package X;

import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PvH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664560PvH extends C664550PvG {
    public final C0CI6 LJIILLIIL;
    public final LinkmicPositionItem LJIIZILJ;
    public final C664600PvL LJIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C664560PvH)) {
            return false;
        }
        C664560PvH c664560PvH = (C664560PvH) obj;
        return Intrinsics.areEqual(this.LJIILLIIL, c664560PvH.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c664560PvH.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c664560PvH.LJIJ);
    }

    public final int hashCode() {
        int iHashCode = this.LJIILLIIL.hashCode() * 31;
        LinkmicPositionItem linkmicPositionItem = this.LJIIZILJ;
        return ((iHashCode + (linkmicPositionItem == null ? 0 : linkmicPositionItem.hashCode())) * 31) + this.LJIJ.hashCode();
    }

    @Override // X.C664550PvG
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFirstUserItemData(linkUserMergeData=");
        sb.append(this.LJIILLIIL);
        sb.append(", linkUserPositionName=");
        sb.append(this.LJIIZILJ);
        sb.append(", voiceAnchorGuideInfo=");
        sb.append(this.LJIJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C664560PvH(C0CI6 linkUserMergeData, LinkmicPositionItem linkmicPositionItem, C664600PvL voiceAnchorGuideInfo) {
        super(linkUserMergeData, linkmicPositionItem, 60);
        Intrinsics.checkNotNullParameter(linkUserMergeData, "linkUserMergeData");
        Intrinsics.checkNotNullParameter(voiceAnchorGuideInfo, "voiceAnchorGuideInfo");
        this.LJIILLIIL = linkUserMergeData;
        this.LJIIZILJ = linkmicPositionItem;
        this.LJIJ = voiceAnchorGuideInfo;
    }
}
