package X;

import com.ss.android.ugc.aweme.music.model.CollectDiversion;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Aqq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196331Aqq {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final CollectDiversion LJFF;
    public final String LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final int LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2196331Aqq)) {
            return false;
        }
        C2196331Aqq c2196331Aqq = (C2196331Aqq) obj;
        return Intrinsics.areEqual(this.LIZ, c2196331Aqq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2196331Aqq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2196331Aqq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2196331Aqq.LIZLLL) && Intrinsics.areEqual(this.LJ, c2196331Aqq.LJ) && Intrinsics.areEqual(this.LJFF, c2196331Aqq.LJFF) && Intrinsics.areEqual(this.LJI, c2196331Aqq.LJI) && this.LJII == c2196331Aqq.LJII && this.LJIIIIZZ == c2196331Aqq.LJIIIIZZ && this.LJIIIZ == c2196331Aqq.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c2196331Aqq.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c2196331Aqq.LJIIJJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        CollectDiversion collectDiversion = this.LJFF;
        int iHashCode4 = (iHashCode3 + (collectDiversion == null ? 0 : collectDiversion.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode5 = (((((((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + this.LJIIIZ) * 31;
        String str5 = this.LJIIJ;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIJJI;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        return "GuideUseLunaDialogDiversionInfo(musicName=" + this.LIZ + ", artistName=" + this.LIZIZ + ", lunaSongId=" + this.LIZJ + ", mediaType=" + this.LIZLLL + ", dialogScene=" + this.LJ + ", collectDiversion=" + this.LJFF + ", guideUseLunaInfo=" + this.LJI + ", isDegrade=" + this.LJII + ", useMiniLunaGuide=" + this.LJIIIIZZ + ", useMiniLunaGuideStyle=" + this.LJIIIZ + ", musicId=" + this.LJIIJ + ", awemeId=" + this.LJIIJJI + ')';
    }

    public final boolean LIZ() {
        if (this.LJIIIIZZ && this.LJIIIZ != 0) {
            return true;
        }
        return false;
    }

    public C2196331Aqq(String str, String str2, String str3, String mediaType, String dialogScene, CollectDiversion collectDiversion, String str4, boolean z, boolean z2, int i, String str5, String str6) {
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(dialogScene, "dialogScene");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = mediaType;
        this.LJ = dialogScene;
        this.LJFF = collectDiversion;
        this.LJI = str4;
        this.LJII = z;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = i;
        this.LJIIJ = str5;
        this.LJIIJJI = str6;
    }

    public /* synthetic */ C2196331Aqq(String str, String str2, String str3, String str4, String str5, CollectDiversion collectDiversion, String str6, boolean z, boolean z2, String str7, String str8, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, str4, str5, (i & 32) != 0 ? null : collectDiversion, (i & 64) != 0 ? null : str6, (i & 128) != 0 ? false : z, (i & 256) != 0 ? true : z2, 0, (i & 1024) != 0 ? null : str7, (i & 2048) == 0 ? str8 : null);
    }
}
