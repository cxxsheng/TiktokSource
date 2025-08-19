package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;

/* renamed from: X.13O3, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13O3 {
    public Object LIZ;
    public String LIZIZ;
    public int LIZJ;
    public C20044813Oh LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIILL;
    public int LJIIZILJ;
    public double LJIJ;
    public double LJIJI;
    public double LJIJJ;
    public double LJIJJLI;
    public double LJIL;
    public String[] LJJ;
    public int LJIIJ = -1;
    public int LJIIJJI = -1;
    public int LJIIL = -1;
    public boolean LJIILIIL = PlayerSettingCenter.getEnableBmfMultiSharpenSr();
    public final boolean LJIILJJIL = true;
    public String LJIILLIIL = "";
    public C20042013Nf LJJI = new C20042013Nf();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProcessUrlData{url=");
        sb.append(this.LIZ);
        sb.append(", ratio='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", ratioLevel=");
        sb.append(0);
        sb.append(", codecType=");
        sb.append(this.LIZJ);
        sb.append(", bitRate=");
        sb.append(this.LIZLLL);
        sb.append(", urlKey='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append(", checkSum='");
        sb.append(this.LJFF);
        sb.append('\'');
        sb.append(", forceSoftwareDecode=");
        sb.append(this.LJII);
        sb.append(", isOpenSuperResolution=");
        sb.append(this.LJIIIZ);
        sb.append(", asyncInitSr=");
        sb.append(this.LJIILJJIL);
        sb.append(", speed=");
        sb.append(this.LJIILL);
        sb.append(", changedReason='");
        sb.append(this.LJIILLIIL);
        sb.append('\'');
        sb.append(", bitrateQuality=");
        sb.append(this.LJIIZILJ);
        sb.append(", curveFirstParam=");
        sb.append(this.LJIJ);
        sb.append(", curveSecondParam=");
        sb.append(this.LJIJI);
        sb.append(", curveThirdParam=");
        sb.append(this.LJIJJ);
        sb.append(", curveFourthParam=");
        sb.append(this.LJIJJLI);
        sb.append(", curveMinBitrate=");
        sb.append(this.LJIL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
