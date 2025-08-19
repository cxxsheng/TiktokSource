package X;

import android.content.Context;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0oRh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1477620oRh {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final Map<String, Object> LJI;
    public final Map<String, Object> LJII;
    public final Map<String, Object> LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final int LJIILIIL;
    public final boolean LJIILJJIL;
    public final int LJIILL;
    public final boolean LJIILLIIL;
    public final boolean LJIIZILJ;
    public final List<String> LJIJ;
    public final boolean LJIJI;
    public final Context LJIJJ;
    public final JSONArray LJIJJLI;
    public final int LJIL;

    public C1477620oRh() {
        this(null, null, 0, 0, 0, 0, null, null, false, false, false, false, false, false, null, false, null, null, 8388607);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1477620oRh)) {
            return false;
        }
        C1477620oRh c1477620oRh = (C1477620oRh) obj;
        return Intrinsics.areEqual(this.LIZ, c1477620oRh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1477620oRh.LIZIZ) && this.LIZJ == c1477620oRh.LIZJ && this.LIZLLL == c1477620oRh.LIZLLL && this.LJ == c1477620oRh.LJ && this.LJFF == c1477620oRh.LJFF && Intrinsics.areEqual(this.LJI, c1477620oRh.LJI) && Intrinsics.areEqual(this.LJII, c1477620oRh.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1477620oRh.LJIIIIZZ) && this.LJIIIZ == c1477620oRh.LJIIIZ && this.LJIIJ == c1477620oRh.LJIIJ && this.LJIIJJI == c1477620oRh.LJIIJJI && this.LJIIL == c1477620oRh.LJIIL && this.LJIILIIL == c1477620oRh.LJIILIIL && this.LJIILJJIL == c1477620oRh.LJIILJJIL && this.LJIILL == c1477620oRh.LJIILL && this.LJIILLIIL == c1477620oRh.LJIILLIIL && this.LJIIZILJ == c1477620oRh.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, c1477620oRh.LJIJ) && this.LJIJI == c1477620oRh.LJIJI && Intrinsics.areEqual(this.LJIJJ, c1477620oRh.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c1477620oRh.LJIJJLI) && this.LJIL == c1477620oRh.LJIL;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + this.LJIILIIL) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31) + this.LJIILL) * 31) + (this.LJIILLIIL ? 1231 : 1237)) * 31) + (this.LJIIZILJ ? 1231 : 1237)) * 31) + this.LJIJ.hashCode()) * 31) + (this.LJIJI ? 1231 : 1237)) * 31;
        Context context = this.LJIJJ;
        int iHashCode2 = (iHashCode + (context == null ? 0 : context.hashCode())) * 31;
        JSONArray jSONArray = this.LJIJJLI;
        return ((iHashCode2 + (jSONArray != null ? jSONArray.hashCode() : 0)) * 31) + this.LJIL;
    }

    public final String toString() {
        return "XplayBasicStartParams(gameId=" + this.LIZ + ", channel=" + this.LIZIZ + ", displayWidth=" + this.LIZJ + ", displayHeight=" + this.LIZLLL + ", widthRatio=" + this.LJ + ", heightRatio=" + this.LJFF + ", extraToGame=" + this.LJI + ", extraToServer=" + this.LJII + ", monitorCommonParams=" + this.LJIIIIZZ + ", enableRTCMulti=" + this.LJIIIZ + ", muteAudioPlayback=" + this.LJIIJ + ", enableVideoFrame=" + this.LJIIJJI + ", enableAudioFrame=" + this.LJIIL + ", renderBackgroundColor=" + this.LJIILIIL + ", isUseTextureView=" + this.LJIILJJIL + ", videoFrameFormat=" + this.LJIILL + ", enableFrameSEIData=" + this.LJIILLIIL + ", enableExternalRender=" + this.LJIIZILJ + ", cloudPlayers=" + this.LJIJ + ", useApplicationContext=" + this.LJIJI + ", applicationContext=" + this.LJIJJ + ", videoSimulcast=" + this.LJIJJLI + ", roomGuestType=" + this.LJIL + ')';
    }

    public C1477620oRh(String str, String str2, int i, int i2, int i3, int i4, Map map, Map map2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, List list, boolean z7, Context context, JSONArray jSONArray, int i5) {
        LinkedHashMap monitorCommonParams;
        int i6 = i3;
        int i7 = i2;
        int i8 = i;
        boolean z8 = z4;
        boolean z9 = z3;
        boolean z10 = z2;
        boolean z11 = z;
        Map extraToServer = map2;
        Map extraToGame = map;
        int i9 = i4;
        JSONArray jSONArray2 = jSONArray;
        Context context2 = context;
        boolean z12 = z7;
        List cloudPlayers = list;
        boolean z13 = z6;
        boolean z14 = z5;
        String str3 = (i5 & 1) != 0 ? "" : str;
        String channel = (i5 & 2) == 0 ? str2 : "";
        i8 = (i5 & 4) != 0 ? 0 : i8;
        i7 = (i5 & 8) != 0 ? 0 : i7;
        i6 = (i5 & 16) != 0 ? 0 : i6;
        i9 = (i5 & 32) != 0 ? 0 : i9;
        extraToGame = (i5 & 64) != 0 ? new LinkedHashMap() : extraToGame;
        extraToServer = (i5 & 128) != 0 ? new LinkedHashMap() : extraToServer;
        if ((i5 & 256) != 0) {
            monitorCommonParams = new LinkedHashMap();
        } else {
            monitorCommonParams = null;
        }
        z11 = (i5 & 512) != 0 ? false : z11;
        z10 = (i5 & 1024) != 0 ? false : z10;
        z9 = (i5 & 2048) != 0 ? false : z9;
        z8 = (i5 & 16384) != 0 ? false : z8;
        z14 = (65536 & i5) != 0 ? false : z14;
        z13 = (131072 & i5) != 0 ? false : z13;
        cloudPlayers = (262144 & i5) != 0 ? new ArrayList() : cloudPlayers;
        z12 = (524288 & i5) != 0 ? false : z12;
        context2 = (1048576 & i5) != 0 ? null : context2;
        jSONArray2 = (i5 & 2097152) != 0 ? null : jSONArray2;
        String gameId = str3;
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(extraToGame, "extraToGame");
        Intrinsics.checkNotNullParameter(extraToServer, "extraToServer");
        Intrinsics.checkNotNullParameter(monitorCommonParams, "monitorCommonParams");
        Intrinsics.checkNotNullParameter(cloudPlayers, "cloudPlayers");
        this.LIZ = str3;
        this.LIZIZ = channel;
        this.LIZJ = i8;
        this.LIZLLL = i7;
        this.LJ = i6;
        this.LJFF = i9;
        this.LJI = extraToGame;
        this.LJII = extraToServer;
        this.LJIIIIZZ = monitorCommonParams;
        this.LJIIIZ = z11;
        this.LJIIJ = z10;
        this.LJIIJJI = z9;
        this.LJIIL = false;
        this.LJIILIIL = 0;
        this.LJIILJJIL = z8;
        this.LJIILL = 0;
        this.LJIILLIIL = z14;
        this.LJIIZILJ = z13;
        this.LJIJ = cloudPlayers;
        this.LJIJI = z12;
        this.LJIJJ = context2;
        this.LJIJJLI = jSONArray2;
        this.LJIL = 0;
    }
}
