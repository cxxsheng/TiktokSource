package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DQ4, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DQ4 implements C1DQ2 {
    public final C1DQ3 LIZ;
    public final C1DQ5 LIZIZ;
    public Function1<? super Float, Unit> LIZJ;
    public final TransmitHandler LIZLLL;
    public C14IP LJ;
    public int LJFF;
    public int LJI;
    public Pair<Integer, Integer> LJII;
    public boolean LJIIIIZZ;
    public int LJIIIZ;
    public boolean LJIIJ;
    public int LJIIJJI;

    @Override // X.C1DQ2
    public final void LIZ(InterfaceC20284914Iq interfaceC20284914Iq) {
        this.LIZ.LIZ(interfaceC20284914Iq);
    }

    @Override // X.C1DQ2
    public final boolean LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // X.C1DQ2
    public final void LIZLLL(InterfaceC20285014Ir interfaceC20285014Ir) {
        this.LIZ.LIZLLL(interfaceC20285014Ir);
    }

    @Override // X.C1DQ2
    public final int LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // X.C1DQ2
    public final void LJII(C14IU c14iu) {
        this.LIZ.LJII(c14iu);
    }

    @Override // X.C1DQ2
    public final void LJIIIIZZ() {
        this.LIZ.LJIIIIZZ();
    }

    @Override // X.C1DQ2
    public final void LJIIIZ(int i, C14IW c14iw) {
        this.LIZ.LJIIIZ(i, c14iw);
    }

    @Override // X.C1DQ2
    public final int duration() {
        return this.LIZ.duration();
    }

    @Override // X.C1DQ2
    public final void setVolume(float f, float f2) {
        this.LIZ.setVolume(f, f2);
    }

    @Override // X.C1DQ2
    public final boolean isPlaying() {
        return this.LIZ.isPlaying();
    }

    @Override // X.C1DQ2
    public final void LIZIZ() {
        this.LIZ.LIZIZ();
        QmiHandler.removeCallbacks2(this.LIZLLL, this.LIZIZ);
    }

    public final void LJIIJJI() {
        QmiHandler.removeCallbacks2(this.LIZLLL, this.LIZIZ);
        this.LJIIIIZZ = true;
        this.LJI = 0;
        this.LJFF = 0;
    }

    @Override // X.C1DQ2
    public final void pause() {
        this.LIZ.pause();
        QmiHandler.removeCallbacks2(this.LIZLLL, this.LIZIZ);
    }

    @Override // X.C1DQ2
    public final void release() {
        LJIIJJI();
        QmiHandler.removeCallbacks2(this.LIZLLL, this.LIZIZ);
        this.LIZ.release();
    }

    @Override // X.C1DQ2
    public final void resume() {
        this.LIZLLL.post(this.LIZIZ);
        this.LIZ.resume();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1DQ5] */
    public C1DQ4(C1DQ3 musicManager) {
        Intrinsics.checkNotNullParameter(musicManager, "musicManager");
        this.LIZ = musicManager;
        this.LIZIZ = new Runnable() { // from class: X.1DQ5
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:31:0x00dd  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 248
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1DQ5.run():void");
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LoopMusicCutPlayer_<init>_progressHandler");
        this.LIZLLL = transmitHandler;
        this.LJII = TuplesKt.to(0, 0);
        this.LJIIIIZZ = true;
    }

    @Override // X.C1DQ2
    public final void LJI(C14IP musicPlayModel, boolean z) {
        Intrinsics.checkNotNullParameter(musicPlayModel, "musicPlayModel");
        LJIIJJI();
        this.LJ = musicPlayModel;
        this.LIZLLL.post(this.LIZIZ);
        this.LJII = TuplesKt.to(0, Integer.valueOf(musicPlayModel.LJFF));
        this.LIZ.LJI(musicPlayModel, false);
    }

    @Override // X.C1DQ2
    public final void LJ(int i, int i2, boolean z, C14IW c14iw) {
        LJIIJJI();
        this.LIZLLL.post(this.LIZIZ);
        this.LJII = TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2));
        this.LIZ.LJ(i, i2, z, c14iw);
    }

    @Override // X.C1DQ2
    public final void LJIIJ(int i, int i2, C14IP musicPlayModel, boolean z) {
        Intrinsics.checkNotNullParameter(musicPlayModel, "musicPlayModel");
        LJIIJJI();
        this.LJ = musicPlayModel;
        this.LIZLLL.post(this.LIZIZ);
        this.LJII = TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2));
        this.LIZ.LJIIJ(i, i2, musicPlayModel, z);
    }
}
