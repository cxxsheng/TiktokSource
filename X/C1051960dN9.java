package X;

import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoCommengLongPanelConfig;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dN9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1051960dN9 {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final String LJII;
    public final CommentRoot<?> LJIIIIZZ;
    public final boolean LJIIIZ;
    public final String LJIIJ;
    public final boolean LJIIJJI;
    public final BravoCommengLongPanelConfig LJIIL;

    public C1051960dN9() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1051960dN9)) {
            return false;
        }
        C1051960dN9 c1051960dN9 = (C1051960dN9) obj;
        return Intrinsics.areEqual(this.LIZ, c1051960dN9.LIZ) && this.LIZIZ == c1051960dN9.LIZIZ && this.LIZJ == c1051960dN9.LIZJ && this.LIZLLL == c1051960dN9.LIZLLL && this.LJ == c1051960dN9.LJ && this.LJFF == c1051960dN9.LJFF && this.LJI == c1051960dN9.LJI && Intrinsics.areEqual(this.LJII, c1051960dN9.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1051960dN9.LJIIIIZZ) && this.LJIIIZ == c1051960dN9.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c1051960dN9.LJIIJ) && this.LJIIJJI == c1051960dN9.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c1051960dN9.LJIIL);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        String str = this.LJII;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CommentRoot<?> commentRoot = this.LJIIIIZZ;
        int iHashCode3 = (((iHashCode2 + (commentRoot == null ? 0 : commentRoot.hashCode())) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31;
        String str2 = this.LJIIJ;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31;
        BravoCommengLongPanelConfig bravoCommengLongPanelConfig = this.LJIIL;
        return iHashCode4 + (bravoCommengLongPanelConfig != null ? bravoCommengLongPanelConfig.hashCode() : 0);
    }

    public final String toString() {
        return "BrowseConfig(mediaType=" + this.LIZ + ", topModulePinchDismiss=" + this.LIZIZ + ", disableLongPress=" + this.LIZJ + ", initLocatePosition=" + this.LIZLLL + ", initHLocatePosition=" + this.LJ + ", resizeLongImage=" + this.LJFF + ", isHorizontal=" + this.LJI + ", enterSceneId=" + this.LJII + ", commentRoot=" + this.LJIIIIZZ + ", muteVideo=" + this.LJIIIZ + ", extraTrackInfo=" + this.LJIIJ + ", hideTopPageNumber=" + this.LJIIJJI + ", longPanelConfig=" + this.LJIIL + ')';
    }

    public C1051960dN9(String mediaType, boolean z, int i, int i2, boolean z2, boolean z3, String str, CommentRoot commentRoot, String str2, boolean z4, BravoCommengLongPanelConfig bravoCommengLongPanelConfig, int i3) {
        boolean z5;
        if ((i3 & 2) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        z = (i3 & 4) != 0 ? false : z;
        i = (i3 & 8) != 0 ? 0 : i;
        i2 = (i3 & 16) != 0 ? 0 : i2;
        z2 = (i3 & 32) != 0 ? false : z2;
        z3 = (i3 & 64) != 0 ? false : z3;
        str = (i3 & 128) != 0 ? null : str;
        commentRoot = (i3 & 256) != 0 ? null : commentRoot;
        boolean z6 = (i3 & 512) != 0;
        str2 = (i3 & 1024) != 0 ? null : str2;
        boolean z7 = (i3 & 2048) == 0 ? z4 : false;
        BravoCommengLongPanelConfig bravoCommengLongPanelConfig2 = (i3 & 4096) == 0 ? bravoCommengLongPanelConfig : null;
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        this.LIZ = mediaType;
        this.LIZIZ = z5;
        this.LIZJ = z;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = z2;
        this.LJI = z3;
        this.LJII = str;
        this.LJIIIIZZ = commentRoot;
        this.LJIIIZ = z6;
        this.LJIIJ = str2;
        this.LJIIJJI = z7;
        this.LJIIL = bravoCommengLongPanelConfig2;
    }
}
