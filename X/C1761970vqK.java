package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.model.VETrackParams;
import com.ss.android.vesdk.TERecorder;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.filterparam.VEVideoEffectStreamFilterParam;

/* renamed from: X.0vqK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1761970vqK implements InterfaceC1762730vrY, InterfaceC1763150vsE, InterfaceC699400ROt {
    public final TERecorder LIZ;
    public String LIZIZ;
    public String LIZJ;
    public boolean LJ;
    public int LIZLLL = -1;
    public int LJFF = -1;

    @Override // X.InterfaceC699400ROt
    public final void LIZ(boolean z) {
    }

    @Override // X.InterfaceC1763140vsD
    public final void LIZIZ(boolean z) {
    }

    @Override // X.InterfaceC1763140vsD
    public final void LIZJ(int i, String str) {
    }

    @Override // X.InterfaceC1762730vrY
    public final void LJ() {
    }

    @Override // X.InterfaceC1762730vrY
    public final void LJFF() {
    }

    @Override // X.InterfaceC699400ROt
    public final void LJI(C697420RHd c697420RHd) {
    }

    @Override // X.InterfaceC1762730vrY
    public final void stopRecord() {
        pause();
    }

    @Override // X.InterfaceC1762730vrY
    public final void onCreate() {
        this.LIZ.addRecorderStateListener(this);
        LJIIIZ();
    }

    @Override // X.InterfaceC699400ROt
    public final void pause() {
        this.LIZ.pausePlayTrack(this.LIZLLL, 0);
    }

    public final synchronized void LJIIIZ() {
        LJII(this.LIZJ);
        if (!this.LJ) {
            this.LIZ.alignTo(this.LIZLLL, 0, 0, 0);
            start();
        }
    }

    @Override // X.InterfaceC1762730vrY
    public final void onDestroy() {
        int i = this.LIZLLL;
        if (i >= 0) {
            this.LIZ.LJIIZILJ(0, i, true);
            this.LIZLLL = -1;
        }
        int i2 = this.LJFF;
        if (i2 != -1) {
            removeTrackFilter(i2);
            this.LJFF = -1;
        }
        this.LIZ.removeRecorderStateListener(this);
    }

    @Override // X.InterfaceC699400ROt
    public final void start() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start play track ");
        sb.append(this.LIZLLL);
        C1765120vvP.LJI("TEVideoGifBgProxy", StringBuilderCache.release(sb));
        int i = this.LIZLLL;
        if (i >= 0) {
            this.LIZ.startPlayTrack(i, 0, true);
        }
    }

    @Override // X.InterfaceC1762730vrY
    public final void LIZLLL(float f) {
        if (!this.LJ) {
            this.LJ = true;
            LJIIIIZZ(0L);
        }
        start();
    }

    public final void LJIIIIZZ(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seek ");
        sb.append(j);
        C1765120vvP.LJI("TEVideoGifBgProxy", StringBuilderCache.release(sb));
        int i = this.LIZLLL;
        if (i >= 0) {
            this.LIZ.seekTrack(i, 0, j);
        }
    }

    public final void LJII(String str) {
        C1759790vmo c1759790vmo = new C1759790vmo();
        c1759790vmo.LIZ(str);
        c1759790vmo.LIZLLL();
        c1759790vmo.LJ();
        c1759790vmo.LJFF(-1);
        VETrackParams vETrackParams = c1759790vmo.LIZ;
        vETrackParams.g = 1;
        vETrackParams.h = VETrackParams.TrackPriority.External;
        int iLIZLLL = this.LIZ.LIZLLL(0, vETrackParams, true);
        this.LIZLLL = iLIZLLL;
        this.LIZ.seekTrack(iLIZLLL, 0, 0L);
        int i = this.LIZLLL;
        VEVideoEffectStreamFilterParam vEVideoEffectStreamFilterParam = new VEVideoEffectStreamFilterParam();
        vEVideoEffectStreamFilterParam.a = 6;
        vEVideoEffectStreamFilterParam.b = this.LIZIZ;
        int i2 = this.LJFF;
        if (i2 >= 0) {
            updateTrackFilterParam(i2, vEVideoEffectStreamFilterParam);
        } else {
            this.LJFF = addTrackFilter(0, i, vEVideoEffectStreamFilterParam, -1, -1);
        }
    }

    public C1761970vqK(TERecorder tERecorder, String str, String str2) {
        this.LIZ = tERecorder;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }

    @Override // X.InterfaceC1763150vsE
    public final void onInfo(int i, int i2, String str) {
        if (i == VEInfo.TE_INFO_DELETE_LAST_FRAG_DONE_NOTIFY) {
            LJIIIIZZ(this.LIZ.getEndFrameTime());
        }
    }
}
