package X;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qTj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555760qTj {
    public final Context LIZ;
    public final AwemeRawAd LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final boolean LJI;
    public final String LJII;
    public final boolean LJIIIIZZ;
    public final Aweme LJIIIZ = null;
    public final C1564600qhz LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1555760qTj)) {
            return false;
        }
        C1555760qTj c1555760qTj = (C1555760qTj) obj;
        return Intrinsics.areEqual(this.LIZ, c1555760qTj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1555760qTj.LIZIZ) && this.LIZJ == c1555760qTj.LIZJ && this.LIZLLL == c1555760qTj.LIZLLL && Intrinsics.areEqual(this.LJ, c1555760qTj.LJ) && Intrinsics.areEqual(this.LJFF, c1555760qTj.LJFF) && this.LJI == c1555760qTj.LJI && Intrinsics.areEqual(this.LJII, c1555760qTj.LJII) && this.LJIIIIZZ == c1555760qTj.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1555760qTj.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1555760qTj.LJIIJ);
    }

    public final int hashCode() {
        Context context = this.LIZ;
        int iHashCode = (context == null ? 0 : context.hashCode()) * 31;
        AwemeRawAd awemeRawAd = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (awemeRawAd == null ? 0 : awemeRawAd.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        String str3 = this.LJII;
        int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        Aweme aweme = this.LJIIIZ;
        int iHashCode6 = (iHashCode5 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        C1564600qhz c1564600qhz = this.LJIIJ;
        return iHashCode6 + (c1564600qhz != null ? c1564600qhz.hashCode() : 0);
    }

    public final String toString() {
        return "AdPopUpWebOpenParams(context=" + this.LIZ + ", awemeRawAd=" + this.LIZIZ + ", mode=" + this.LIZJ + ", clickFrom=" + this.LIZLLL + ", webUrl=" + this.LJ + ", webTitle=" + this.LJFF + ", enableHorizontalSlide=" + this.LJI + ", awemeId=" + this.LJII + ", hideTitleBarWhenSix=" + this.LJIIIIZZ + ", aweme=" + this.LJIIIZ + ", watchdog=" + this.LJIIJ + ')';
    }

    public C1555760qTj(Context context, AwemeRawAd awemeRawAd, int i, int i2, String str, String str2, boolean z, String str3, boolean z2, C1564600qhz c1564600qhz) {
        this.LIZ = context;
        this.LIZIZ = awemeRawAd;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = z;
        this.LJII = str3;
        this.LJIIIIZZ = z2;
        this.LJIIJ = c1564600qhz;
    }
}
