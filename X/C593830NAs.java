package X;

import android.net.Uri;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NAs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593830NAs {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final List<String> LIZLLL;
    public final Map<String, Object> LJ;
    public final Map<String, Object> LJFF;
    public final Map<String, Object> LJI;
    public final String LJII;
    public final Uri LJIIIIZZ;
    public final C593900NAz LJIIIZ;
    public final C593910NBa LJIIJ;
    public final List<Object> LJIIJJI;
    public final boolean LJIIL;
    public final ECLynxCardPerfSession LJIILIIL;
    public final C592370N5c LJIILJJIL;
    public final String LJIILL;
    public final Integer LJIILLIIL;
    public final boolean LJIIZILJ;
    public final boolean LJIJ;
    public final int LJIJI;
    public final int LJIJJ;

    public C593830NAs() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C593830NAs)) {
            return false;
        }
        C593830NAs c593830NAs = (C593830NAs) obj;
        return Intrinsics.areEqual(this.LIZ, c593830NAs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c593830NAs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c593830NAs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c593830NAs.LIZLLL) && Intrinsics.areEqual(this.LJ, c593830NAs.LJ) && Intrinsics.areEqual(this.LJFF, c593830NAs.LJFF) && Intrinsics.areEqual(this.LJI, c593830NAs.LJI) && Intrinsics.areEqual(this.LJII, c593830NAs.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c593830NAs.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c593830NAs.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c593830NAs.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c593830NAs.LJIIJJI) && this.LJIIL == c593830NAs.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c593830NAs.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c593830NAs.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c593830NAs.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c593830NAs.LJIILLIIL) && this.LJIIZILJ == c593830NAs.LJIIZILJ && this.LJIJ == c593830NAs.LJIJ && this.LJIJI == c593830NAs.LJIJI && this.LJIJJ == c593830NAs.LJIJJ;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, Object> map = this.LJ;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, Object> map3 = this.LJI;
        int iHashCode7 = (((((iHashCode6 + (map3 == null ? 0 : map3.hashCode())) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        C593900NAz c593900NAz = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (c593900NAz == null ? 0 : c593900NAz.hashCode())) * 31;
        C593910NBa c593910NBa = this.LJIIJ;
        int iHashCode9 = (iHashCode8 + (c593910NBa == null ? 0 : c593910NBa.hashCode())) * 31;
        List<Object> list2 = this.LJIIJJI;
        int iHashCode10 = (((iHashCode9 + (list2 == null ? 0 : list2.hashCode())) * 31) + (this.LJIIL ? 1231 : 1237)) * 31;
        ECLynxCardPerfSession eCLynxCardPerfSession = this.LJIILIIL;
        int iHashCode11 = (iHashCode10 + (eCLynxCardPerfSession == null ? 0 : eCLynxCardPerfSession.hashCode())) * 31;
        C592370N5c c592370N5c = this.LJIILJJIL;
        int iHashCode12 = (iHashCode11 + (c592370N5c == null ? 0 : c592370N5c.hashCode())) * 31;
        String str2 = this.LJIILL;
        int iHashCode13 = (iHashCode12 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num3 = this.LJIILLIIL;
        return ((((((((iHashCode13 + (num3 != null ? num3.hashCode() : 0)) * 31) + (this.LJIIZILJ ? 1231 : 1237)) * 31) + (this.LJIJ ? 1231 : 1237)) * 31) + this.LJIJI) * 31) + this.LJIJJ;
    }

    public final String toString() {
        return "KitInitParamsCreatorConfig(presetHeightSpec=" + this.LIZ + ", presetWidthSpec=" + this.LIZIZ + ", initData=" + this.LIZJ + ", initDataStrings=" + this.LIZLLL + ", appendData=" + this.LJ + ", rootGlobalProps=" + this.LJFF + ", ecGlobalProps=" + this.LJI + ", schema=" + this.LJII + ", schemaUri=" + this.LJIIIIZZ + ", ecLoadSession=" + this.LJIIIZ + ", lifecycle=" + this.LJIIJ + ", behaviors=" + this.LJIIJJI + ", enableSyncFlush=" + this.LJIIL + ", perfSession=" + this.LJIILIIL + ", sharedGroup=" + this.LJIILJJIL + ", pageName=" + this.LJIILL + ", itemType=" + this.LJIILLIIL + ", loopAsync=" + this.LJIIZILJ + ", isNeedPendingJS=" + this.LJIJ + ", screenWidth=" + this.LJIJI + ", screenHeight=" + this.LJIJJ + ')';
    }

    public C593830NAs(Integer num, Integer num2, String str, List list, Map map, Map map2, Map map3, String schema, Uri schemaUri, C593900NAz c593900NAz, C593910NBa c593910NBa, List list2, boolean z, ECLynxCardPerfSession eCLynxCardPerfSession, String str2, Integer num3, boolean z2, boolean z3, int i, int i2, int i3) {
        Integer num4 = num2;
        String str3 = str;
        List list3 = list;
        Map map4 = map;
        Map map5 = map2;
        Map map6 = map3;
        C593910NBa c593910NBa2 = c593910NBa;
        ECLynxCardPerfSession eCLynxCardPerfSession2 = eCLynxCardPerfSession;
        boolean z4 = z;
        List list4 = list2;
        Integer num5 = num3;
        String str4 = str2;
        Integer num6 = (i3 & 1) != 0 ? null : num;
        num4 = (i3 & 2) != 0 ? null : num4;
        str3 = (i3 & 4) != 0 ? null : str3;
        list3 = (i3 & 8) != 0 ? null : list3;
        map4 = (i3 & 16) != 0 ? null : map4;
        map5 = (i3 & 32) != 0 ? null : map5;
        map6 = (i3 & 64) != 0 ? null : map6;
        c593910NBa2 = (i3 & 1024) != 0 ? null : c593910NBa2;
        list4 = (i3 & 2048) != 0 ? null : list4;
        z4 = (i3 & 4096) != 0 ? false : z4;
        eCLynxCardPerfSession2 = (i3 & 8192) != 0 ? null : eCLynxCardPerfSession2;
        str4 = (32768 & i3) != 0 ? null : str4;
        num5 = (i3 & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) != 0 ? null : num5;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(schemaUri, "schemaUri");
        this.LIZ = num6;
        this.LIZIZ = num4;
        this.LIZJ = str3;
        this.LIZLLL = list3;
        this.LJ = map4;
        this.LJFF = map5;
        this.LJI = map6;
        this.LJII = schema;
        this.LJIIIIZZ = schemaUri;
        this.LJIIIZ = c593900NAz;
        this.LJIIJ = c593910NBa2;
        this.LJIIJJI = list4;
        this.LJIIL = z4;
        this.LJIILIIL = eCLynxCardPerfSession2;
        this.LJIILJJIL = null;
        this.LJIILL = str4;
        this.LJIILLIIL = num5;
        this.LJIIZILJ = z2;
        this.LJIJ = z3;
        this.LJIJI = i;
        this.LJIJJ = i2;
    }
}
