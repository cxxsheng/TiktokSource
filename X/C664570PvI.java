package X;

import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PvI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664570PvI extends C664550PvG {
    public final C0CI6 LJIILLIIL;
    public final LinkmicPositionItem LJIIZILJ;
    public C664600PvL LJIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C664570PvI)) {
            return false;
        }
        C664570PvI c664570PvI = (C664570PvI) obj;
        return Intrinsics.areEqual(this.LJIILLIIL, c664570PvI.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c664570PvI.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c664570PvI.LJIJ);
    }

    public final int hashCode() {
        int iHashCode = this.LJIILLIIL.hashCode() * 31;
        LinkmicPositionItem linkmicPositionItem = this.LJIIZILJ;
        return ((iHashCode + (linkmicPositionItem == null ? 0 : linkmicPositionItem.hashCode())) * 31) + this.LJIJ.hashCode();
    }

    @Override // X.C664550PvG
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioFirstUserVirtualAvatarItemData(linkUserMergeData=");
        sb.append(this.LJIILLIIL);
        sb.append(", linkUserPositionName=");
        sb.append(this.LJIIZILJ);
        sb.append(", voiceAnchorGuideInfo=");
        sb.append(this.LJIJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C664570PvI(C0CI6 linkUserMergeData, LinkmicPositionItem linkmicPositionItem, C664600PvL voiceAnchorGuideInfo) {
        super(linkUserMergeData, linkmicPositionItem, 60);
        Intrinsics.checkNotNullParameter(linkUserMergeData, "linkUserMergeData");
        Intrinsics.checkNotNullParameter(voiceAnchorGuideInfo, "voiceAnchorGuideInfo");
        this.LJIILLIIL = linkUserMergeData;
        this.LJIIZILJ = linkmicPositionItem;
        this.LJIJ = voiceAnchorGuideInfo;
    }
}
