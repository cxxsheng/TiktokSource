package X;

import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoCommengLongPanelConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dN8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1051950dN8 {
    public final CommentRoot<?> LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final VideoCommentPageParam LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final BravoInputConfig LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final BravoCommengLongPanelConfig LJIILIIL;
    public final boolean LJIILJJIL;

    public C1051950dN8() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1051950dN8)) {
            return false;
        }
        C1051950dN8 c1051950dN8 = (C1051950dN8) obj;
        return Intrinsics.areEqual(this.LIZ, c1051950dN8.LIZ) && this.LIZIZ == c1051950dN8.LIZIZ && this.LIZJ == c1051950dN8.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1051950dN8.LIZLLL) && this.LJ == c1051950dN8.LJ && this.LJFF == c1051950dN8.LJFF && this.LJI == c1051950dN8.LJI && this.LJII == c1051950dN8.LJII && this.LJIIIIZZ == c1051950dN8.LJIIIIZZ && this.LJIIIZ == c1051950dN8.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c1051950dN8.LJIIJ) && this.LJIIJJI == c1051950dN8.LJIIJJI && this.LJIIL == c1051950dN8.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c1051950dN8.LJIILIIL) && this.LJIILJJIL == c1051950dN8.LJIILJJIL;
    }

    public final int hashCode() {
        CommentRoot<?> commentRoot = this.LIZ;
        int iHashCode = (((((commentRoot == null ? 0 : commentRoot.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        VideoCommentPageParam videoCommentPageParam = this.LIZLLL;
        int iHashCode2 = (((((((((((((iHashCode + (videoCommentPageParam == null ? 0 : videoCommentPageParam.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31;
        BravoInputConfig bravoInputConfig = this.LJIIJ;
        int iHashCode3 = (((((iHashCode2 + (bravoInputConfig == null ? 0 : bravoInputConfig.hashCode())) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + (this.LJIIL ? 1231 : 1237)) * 31;
        BravoCommengLongPanelConfig bravoCommengLongPanelConfig = this.LJIILIIL;
        return ((iHashCode3 + (bravoCommengLongPanelConfig != null ? bravoCommengLongPanelConfig.hashCode() : 0)) * 31) + (this.LJIILJJIL ? 1231 : 1237);
    }

    public final String toString() {
        return "InFlowConfig(commentRoot=" + this.LIZ + ", initLocatePosition=" + this.LIZIZ + ", multiImagePosition=" + this.LIZJ + ", pageParam=" + this.LIZLLL + ", hideBottomInput=" + this.LJ + ", hidePublishImageTag=" + this.LJFF + ", hideDigg=" + this.LJI + ", hideContent=" + this.LJII + ", disableLongPress=" + this.LJIIIIZZ + ", disableNameClick=" + this.LJIIIZ + ", bravoInputConfig=" + this.LJIIJ + ", hideBottomUi=" + this.LJIIJJI + ", needShowGuides=" + this.LJIIL + ", longPanelConfig=" + this.LJIILIIL + ", showInDialog=" + this.LJIILJJIL + ')';
    }

    public C1051950dN8(CommentRoot commentRoot, int i, int i2, VideoCommentPageParam videoCommentPageParam, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, BravoInputConfig bravoInputConfig, boolean z6, BravoCommengLongPanelConfig bravoCommengLongPanelConfig, boolean z7, int i3) {
        boolean z8;
        int i4 = i2;
        boolean z9 = z;
        boolean z10 = z3;
        boolean z11 = z2;
        boolean z12 = z5;
        boolean z13 = z4;
        boolean z14 = z6;
        BravoInputConfig bravoInputConfig2 = bravoInputConfig;
        boolean z15 = z7;
        int i5 = (i3 & 2) != 0 ? 0 : i;
        i4 = (i3 & 4) != 0 ? 0 : i4;
        z9 = (i3 & 16) != 0 ? false : z9;
        z11 = (i3 & 32) != 0 ? false : z11;
        z10 = (i3 & 64) != 0 ? false : z10;
        z13 = (i3 & 128) != 0 ? false : z13;
        z12 = (i3 & 512) != 0 ? false : z12;
        bravoInputConfig2 = (i3 & 1024) != 0 ? null : bravoInputConfig2;
        z14 = (i3 & 2048) != 0 ? false : z14;
        if ((i3 & 4096) != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        BravoCommengLongPanelConfig bravoCommengLongPanelConfig2 = (i3 & 8192) == 0 ? bravoCommengLongPanelConfig : null;
        z15 = (i3 & 16384) != 0 ? false : z15;
        this.LIZ = commentRoot;
        this.LIZIZ = i5;
        this.LIZJ = i4;
        this.LIZLLL = videoCommentPageParam;
        this.LJ = z9;
        this.LJFF = z11;
        this.LJI = z10;
        this.LJII = z13;
        this.LJIIIIZZ = false;
        this.LJIIIZ = z12;
        this.LJIIJ = bravoInputConfig2;
        this.LJIIJJI = z14;
        this.LJIIL = z8;
        this.LJIILIIL = bravoCommengLongPanelConfig2;
        this.LJIILJJIL = z15;
    }
}
