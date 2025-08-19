package X;

import com.ss.android.ugc.aweme.dsp.download.LunaDownloadDelegate;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;

/* renamed from: X.12OV, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12OV {
    public C2196311Aqo LIZ;
    public Integer LIZIZ;
    public String LIZJ;
    public long LIZLLL;
    public long LJ;
    public int LJFF;
    public int LJII;
    public int LJI = -1;
    public long LJIIIIZZ = -1;
    public long LJIIIZ = -1;

    public final void LIZ() {
        if (this.LJIIIZ < 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
        LunaDownloadDelegate lunaDownloadDelegate = LunaDownloadUtils.LJI;
        if (lunaDownloadDelegate != null && lunaDownloadDelegate.LIZ) {
            this.LIZLLL += jCurrentTimeMillis - this.LJIIIZ;
        } else {
            this.LJ += jCurrentTimeMillis - this.LJIIIZ;
        }
        this.LJIIIZ = jCurrentTimeMillis;
    }
}
