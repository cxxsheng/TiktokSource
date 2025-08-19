package X;

import com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Aqo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196311Aqo {
    public final C2196321Aqp LIZ;
    public final C2196421Aqz LIZIZ;
    public final C1348570l5Y LIZJ;
    public final C2196341Aqr LIZLLL;
    public final C1919020zvd LJ;
    public final C11H8 LJFF;
    public int LJI;
    public GuideUseLunaDialogScene LJII;
    public String LJIIIIZZ;
    public HashMap<String, String> LJIIIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C2196311Aqo() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 2047);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2196311Aqo)) {
            return false;
        }
        C2196311Aqo c2196311Aqo = (C2196311Aqo) obj;
        return Intrinsics.areEqual(this.LIZ, c2196311Aqo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2196311Aqo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2196311Aqo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2196311Aqo.LIZLLL) && Intrinsics.areEqual(this.LJ, c2196311Aqo.LJ) && Intrinsics.areEqual(this.LJFF, c2196311Aqo.LJFF) && Intrinsics.areEqual((Object) null, (Object) null) && this.LJI == c2196311Aqo.LJI && Intrinsics.areEqual(this.LJII, c2196311Aqo.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2196311Aqo.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2196311Aqo.LJIIIZ);
    }

    public final int hashCode() {
        C2196321Aqp c2196321Aqp = this.LIZ;
        int iHashCode = (c2196321Aqp == null ? 0 : c2196321Aqp.hashCode()) * 31;
        C2196421Aqz c2196421Aqz = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c2196421Aqz == null ? 0 : c2196421Aqz.hashCode())) * 31;
        C1348570l5Y c1348570l5Y = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1348570l5Y == null ? 0 : c1348570l5Y.hashCode())) * 31;
        C2196341Aqr c2196341Aqr = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c2196341Aqr == null ? 0 : c2196341Aqr.hashCode())) * 31;
        C1919020zvd c1919020zvd = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1919020zvd == null ? 0 : c1919020zvd.hashCode())) * 31;
        C11H8 c11h8 = this.LJFF;
        int iHashCode6 = (((iHashCode5 + (c11h8 == null ? 0 : c11h8.hashCode())) * 31 * 31) + this.LJI) * 31;
        GuideUseLunaDialogScene guideUseLunaDialogScene = this.LJII;
        int iHashCode7 = (((iHashCode6 + (guideUseLunaDialogScene == null ? 0 : guideUseLunaDialogScene.hashCode())) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        HashMap<String, String> map = this.LJIIIZ;
        return iHashCode7 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "LogDownloadPageParams(commonParams=" + this.LIZ + ", artistParams=" + this.LIZIZ + ", mvParams=" + this.LIZJ + ", musicDetailParams=" + this.LIZLLL + ", collectMusicParams=" + this.LJ + ", miniParams=" + this.LJFF + ", popSongInfo=null, popStyle=" + this.LJI + ", popScene=" + this.LJII + ", lastFromAction=" + this.LJIIIIZZ + ", extra=" + this.LJIIIZ + ')';
    }

    public static C2196311Aqo LIZ(C2196311Aqo c2196311Aqo) {
        C2196321Aqp c2196321Aqp = c2196311Aqo.LIZ;
        C2196421Aqz c2196421Aqz = c2196311Aqo.LIZIZ;
        C1348570l5Y c1348570l5Y = c2196311Aqo.LIZJ;
        C2196341Aqr c2196341Aqr = c2196311Aqo.LIZLLL;
        C1919020zvd c1919020zvd = c2196311Aqo.LJ;
        C11H8 c11h8 = c2196311Aqo.LJFF;
        int i = c2196311Aqo.LJI;
        GuideUseLunaDialogScene guideUseLunaDialogScene = c2196311Aqo.LJII;
        String lastFromAction = c2196311Aqo.LJIIIIZZ;
        HashMap<String, String> map = c2196311Aqo.LJIIIZ;
        Intrinsics.checkNotNullParameter(lastFromAction, "lastFromAction");
        return new C2196311Aqo(c2196321Aqp, c2196421Aqz, c1348570l5Y, c2196341Aqr, c1919020zvd, c11h8, i, guideUseLunaDialogScene, lastFromAction, map);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C2196311Aqo(C2196321Aqp c2196321Aqp, C2196421Aqz c2196421Aqz, C1348570l5Y c1348570l5Y, C2196341Aqr c2196341Aqr, C1919020zvd c1919020zvd, C11H8 c11h8, GuideUseLunaDialogScene guideUseLunaDialogScene, HashMap map, int i) {
        String str;
        GuideUseLunaDialogScene guideUseLunaDialogScene2 = guideUseLunaDialogScene;
        C11H8 c11h82 = c11h8;
        C1919020zvd c1919020zvd2 = c1919020zvd;
        C2196341Aqr c2196341Aqr2 = c2196341Aqr;
        C1348570l5Y c1348570l5Y2 = c1348570l5Y;
        C2196421Aqz c2196421Aqz2 = c2196421Aqz;
        C2196321Aqp c2196321Aqp2 = (i & 1) != 0 ? null : c2196321Aqp;
        c2196421Aqz2 = (i & 2) != 0 ? null : c2196421Aqz2;
        c1348570l5Y2 = (i & 4) != 0 ? null : c1348570l5Y2;
        c2196341Aqr2 = (i & 8) != 0 ? null : c2196341Aqr2;
        c1919020zvd2 = (i & 16) != 0 ? null : c1919020zvd2;
        c11h82 = (i & 32) != 0 ? null : c11h82;
        guideUseLunaDialogScene2 = (i & 256) != 0 ? null : guideUseLunaDialogScene2;
        if ((i & 512) != 0) {
            str = "btn";
        } else {
            str = null;
        }
        this(c2196321Aqp2, c2196421Aqz2, c1348570l5Y2, c2196341Aqr2, c1919020zvd2, c11h82, 0, guideUseLunaDialogScene2, str, (i & 1024) == 0 ? map : null);
    }

    public C2196311Aqo(C2196321Aqp c2196321Aqp, C2196421Aqz c2196421Aqz, C1348570l5Y c1348570l5Y, C2196341Aqr c2196341Aqr, C1919020zvd c1919020zvd, C11H8 c11h8, int i, GuideUseLunaDialogScene guideUseLunaDialogScene, String lastFromAction, HashMap map) {
        Intrinsics.checkNotNullParameter(lastFromAction, "lastFromAction");
        this.LIZ = c2196321Aqp;
        this.LIZIZ = c2196421Aqz;
        this.LIZJ = c1348570l5Y;
        this.LIZLLL = c2196341Aqr;
        this.LJ = c1919020zvd;
        this.LJFF = c11h8;
        this.LJI = i;
        this.LJII = guideUseLunaDialogScene;
        this.LJIIIIZZ = lastFromAction;
        this.LJIIIZ = map;
    }
}
