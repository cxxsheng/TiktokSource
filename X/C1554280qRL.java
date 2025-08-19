package X;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qRL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554280qRL {
    public Context LIZ;
    public String LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public Map<String, String> LJ;
    public boolean LJFF;
    public C1554370qRU LJI;
    public boolean LJII;
    public int LJIIIIZZ;
    public boolean LJIIIZ;
    public String LJIIJ;
    public Aweme LJIIJJI;

    public C1554280qRL() {
        this(null, null, null, false, null, false, null, null, 4095);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1554280qRL)) {
            return false;
        }
        C1554280qRL c1554280qRL = (C1554280qRL) obj;
        return Intrinsics.areEqual(this.LIZ, c1554280qRL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1554280qRL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1554280qRL.LIZJ) && this.LIZLLL == c1554280qRL.LIZLLL && Intrinsics.areEqual(this.LJ, c1554280qRL.LJ) && this.LJFF == c1554280qRL.LJFF && Intrinsics.areEqual(this.LJI, c1554280qRL.LJI) && this.LJII == c1554280qRL.LJII && this.LJIIIIZZ == c1554280qRL.LJIIIIZZ && this.LJIIIZ == c1554280qRL.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c1554280qRL.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1554280qRL.LJIIJJI);
    }

    public final int hashCode() {
        Context context = this.LIZ;
        int iHashCode = (context == null ? 0 : context.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Map<String, String> map = this.LJ;
        int iHashCode4 = (((iHashCode3 + (map == null ? 0 : map.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        C1554370qRU c1554370qRU = this.LJI;
        int iHashCode5 = (((((((iHashCode4 + (c1554370qRU == null ? 0 : c1554370qRU.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31) + this.LJIIIIZZ) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31;
        String str3 = this.LJIIJ;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Aweme aweme = this.LJIIJJI;
        return iHashCode6 + (aweme != null ? aweme.hashCode() : 0);
    }

    public final String toString() {
        return "LandPageModel(context=" + this.LIZ + ", url=" + this.LIZIZ + ", title=" + this.LIZJ + ", hideNavBar=" + this.LIZLLL + ", params=" + this.LJ + ", useOrdinaryWeb=" + this.LJFF + ", data=" + this.LJI + ", withLog=" + this.LJII + ", appAdFrom=" + this.LJIIIIZZ + ", openFromSplash=" + this.LJIIIZ + ", complianceData=" + this.LJIIJ + ", aweme=" + this.LJIIJJI + ')';
    }

    public C1554280qRL(Context context, String str, String str2, boolean z, Map map, boolean z2, C1554370qRU c1554370qRU, Aweme aweme, int i) {
        boolean z3;
        int i2;
        AwemeRawAd awemeRawAdLIZIZ;
        context = (i & 1) != 0 ? null : context;
        str = (i & 2) != 0 ? null : str;
        str2 = (i & 4) != 0 ? null : str2;
        boolean z4 = false;
        z = (i & 8) != 0 ? false : z;
        map = (i & 16) != 0 ? null : map;
        z2 = (i & 32) != 0 ? true : z2;
        c1554370qRU = (i & 64) != 0 ? null : c1554370qRU;
        if ((i & 128) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((i & 256) != 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        aweme = (i & 2048) != 0 ? null : aweme;
        this.LIZ = context;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = z;
        this.LJ = map;
        this.LJFF = z2;
        this.LJI = c1554370qRU;
        this.LJII = z3;
        this.LJIIIIZZ = i2;
        this.LJIIIZ = false;
        this.LJIIJ = null;
        this.LJIIJJI = aweme;
        if (aweme != null) {
            if (aweme.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getUseOrdinaryWeb()) {
                z4 = true;
            }
            this.LJFF = z4;
        }
    }
}
