package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimAudioBitrate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;

/* renamed from: X.13OG, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13OG {
    public SimBitRate LIZ;
    public SimAudioBitrate LIZIZ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public Integer LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJJI;
    public boolean LJIIL;
    public int LJIILIIL;
    public boolean LJIJ;
    public int LJIJI;
    public int LIZJ = -1;
    public int LIZLLL = -1;
    public IResolution LJ = IResolution.Undefine;
    public int LJIIJ = -1;
    public int LJIILJJIL = -1;
    public int LJIILL = -1;
    public boolean LJIILLIIL = PlayerSettingCenter.getEnableBmfMultiSharpenSr();
    public final boolean LJIIZILJ = true;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DashBitrateSelectResult{videoBitrate=");
        sb.append(this.LIZ);
        sb.append(", audioBitrate=");
        sb.append(this.LIZIZ);
        sb.append(", videoBitrateInModel=");
        sb.append(this.LIZJ);
        sb.append(", audioBitrateInModel=");
        sb.append(this.LIZLLL);
        sb.append(", resolution=");
        sb.append(this.LJ);
        sb.append(", quality='");
        sb.append(this.LJFF);
        sb.append('\'');
        sb.append(", videoFileId='");
        sb.append(this.LJI);
        sb.append('\'');
        sb.append(", audioFileId='");
        sb.append(this.LJII);
        sb.append('\'');
        sb.append(", audioInfoId=");
        sb.append(this.LJIIIIZZ);
        sb.append(", isOpenSuperResolution=");
        sb.append(this.LJIIIZ);
        sb.append(", preResolution=");
        sb.append(this.LJIIJJI);
        sb.append(", isSharpen=");
        sb.append(this.LJIIL);
        sb.append(", preSharpen=");
        sb.append(this.LJIILIIL);
        sb.append(", asyncInitSr=");
        sb.append(this.LJIIZILJ);
        sb.append(", isNewVideoModel=");
        sb.append(this.LJIJ);
        sb.append(", isBytevc1InOldVideoModel=");
        sb.append(this.LJIJI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
