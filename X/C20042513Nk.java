package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;

/* renamed from: X.13Nk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20042513Nk {
    public String[] LIZ;
    public int LIZIZ;
    public String LIZJ;
    public C13NO LIZLLL;
    public String LJ;
    public boolean LJFF;
    public boolean LJII;
    public int LJIIJJI;
    public int LJIILIIL;
    public InterfaceC20043313Ns LJIILJJIL;
    public String LJIILL;
    public int LJI = -1;
    public int LJIIIIZZ = -1;
    public int LJIIIZ = -1;
    public boolean LJIIJ = PlayerSettingCenter.getEnableBmfMultiSharpenSr();
    public String LJIIL = "";
    public boolean LJIILLIIL = false;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoProcessedUrl{ codecType=");
        sb.append(this.LIZIZ);
        sb.append(", key='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", bitRate=");
        sb.append(this.LIZLLL);
        sb.append(", checksum='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append(", isOpenSuperResolution=");
        sb.append(this.LJFF);
        sb.append(", superResolutionSharpenStrength=");
        sb.append(this.LJI);
        sb.append(", isSharpen=");
        sb.append(this.LJII);
        sb.append(", srAlgType=");
        sb.append(this.LJIIIIZZ);
        sb.append(", srScaleType=");
        sb.append(this.LJIIIZ);
        sb.append(", srIsSharp=");
        sb.append(this.LJIIJ);
        sb.append(", speed=");
        sb.append(this.LJIIJJI);
        sb.append(", changedReason='");
        sb.append(this.LJIIL);
        sb.append('\'');
        sb.append(", autoBitrateSet=");
        sb.append(this.LJIILJJIL);
        sb.append(", aK='");
        sb.append(this.LJIILL);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
