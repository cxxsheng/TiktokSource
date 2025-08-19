package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1G1V, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G1V {
    public final int LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final boolean LJIIJ;
    public final int LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final boolean LJIILJJIL;
    public final boolean LJIILL;
    public final boolean LJIILLIIL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SettingsConfig{remainFlowThresholdCmcc=");
        sb.append(this.LIZ);
        sb.append(", cmccEnable=");
        sb.append(this.LIZIZ);
        sb.append(", isEnable=");
        sb.append(this.LIZJ);
        sb.append(", isShowOrderTips=");
        sb.append(this.LIZLLL);
        sb.append(", requestInterval=");
        sb.append(this.LJ);
        sb.append(", remainFlowThreshold=");
        sb.append(this.LJFF);
        sb.append(", localQueryInterval=");
        sb.append(this.LJI);
        sb.append(", serverDataInterval=");
        sb.append(this.LJII);
        sb.append(", cmccRequestIntervalLowThreshold=");
        sb.append(this.LJIIIIZZ);
        sb.append(", lastRequestUpdateInterval=");
        sb.append(this.LJIIIZ);
        sb.append(", mIsReportMobileDataUsage=");
        sb.append(this.LJIIJ);
        sb.append(", mTokenCacheTime=");
        sb.append(this.LJIIJJI);
        sb.append(", mMobileTokenUrl='");
        sb.append(this.LJIIL);
        sb.append('\'');
        sb.append(", mTelecomTokenUrl='");
        sb.append(this.LJIILIIL);
        sb.append('\'');
        sb.append(", mEnableGetHostAddressOpt=");
        sb.append(this.LJIILJJIL);
        sb.append(", enableAgainRequestFreeMobileService=");
        sb.append(this.LJIILLIIL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1G1V(C1G1U c1g1u) {
        this.LIZ = 10;
        this.LJ = 900;
        this.LJFF = 307200;
        this.LJI = 120;
        this.LJII = 120;
        this.LJIIIIZZ = 600;
        this.LJIIIZ = 3600;
        this.LJIIJJI = 86400;
        this.LJIILL = true;
        this.LIZ = c1g1u.LIZ;
        this.LIZIZ = c1g1u.LIZIZ;
        this.LIZJ = c1g1u.LIZJ;
        this.LIZLLL = c1g1u.LIZLLL;
        this.LJ = c1g1u.LJ;
        this.LJFF = c1g1u.LJFF;
        this.LJI = c1g1u.LJI;
        this.LJII = c1g1u.LJII;
        this.LJIIIIZZ = c1g1u.LJIIIIZZ;
        this.LJIIIZ = c1g1u.LJIIIZ;
        this.LJIIJJI = c1g1u.LJIIJ;
        this.LJIIJ = c1g1u.LJIIJJI;
        this.LJIIL = c1g1u.LJIIL;
        this.LJIILIIL = c1g1u.LJIILIIL;
        this.LJIILJJIL = c1g1u.LJIILJJIL;
        this.LJIILL = c1g1u.LJIILL;
        this.LJIILLIIL = c1g1u.LJIILLIIL;
    }
}
