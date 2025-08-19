package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPreview;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPreviewState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04tV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1283804tV implements IFlowControlUIPreviewState {
    public final boolean LIZ;
    public final String LIZIZ;
    public final C05AF LIZJ;
    public final IFlowControlUIPreview LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1283804tV)) {
            return false;
        }
        C1283804tV c1283804tV = (C1283804tV) obj;
        return this.LIZ == c1283804tV.LIZ && Intrinsics.areEqual(this.LIZIZ, c1283804tV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1283804tV.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1283804tV.LIZLLL) && this.LJ == c1283804tV.LJ && this.LJFF == c1283804tV.LJFF;
    }

    public final int hashCode() {
        int iHashCode = (((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        IFlowControlUIPreview iFlowControlUIPreview = this.LIZLLL;
        return ((((iHashCode + (iFlowControlUIPreview == null ? 0 : iFlowControlUIPreview.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomInfiniPreviewBottomBarStates(show=");
        sb.append(this.LIZ);
        sb.append(", coverText=");
        sb.append(this.LIZIZ);
        sb.append(", publishBtnParams=");
        sb.append(this.LIZJ);
        sb.append(", customView=");
        sb.append(this.LIZLLL);
        sb.append(", shouldFriendsStoryPublish=");
        sb.append(this.LJ);
        sb.append(", shouldCloseStoryPublish=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPreviewState
    public final String getCoverText() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPreviewState
    public final boolean getShouldCloseStoryPublish() {
        return this.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPreviewState
    public final boolean getShouldFriendsStoryPublish() {
        return this.LJ;
    }

    public C1283804tV(boolean z, String coverText, C05AF publishBtnParams, IFlowControlUIPreview iFlowControlUIPreview, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(coverText, "coverText");
        Intrinsics.checkNotNullParameter(publishBtnParams, "publishBtnParams");
        this.LIZ = z;
        this.LIZIZ = coverText;
        this.LIZJ = publishBtnParams;
        this.LIZLLL = iFlowControlUIPreview;
        this.LJ = z2;
        this.LJFF = z3;
    }
}
