package X;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1FRW, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FRW implements InterfaceC2311351FSo {
    public MediaPlayer LIZ;
    public final TransmitHandler LIZIZ;
    public C1DRC LIZJ;
    public C1FRV LIZLLL;
    public boolean LJ;

    public final void LIZJ() {
        if (!this.LJ) {
            this.LJ = true;
            MediaPlayer mediaPlayer = this.LIZ;
            if (mediaPlayer == null) {
                return;
            }
            try {
                mediaPlayer.release();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cou5.cou7", "rel", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJIIIZ(C432510Gqs.LIZIZ, e);
            }
            C1FRV c1frv = this.LIZLLL;
            if (c1frv != null) {
                QmiHandler.removeCallbacks2(this.LIZIZ, c1frv);
            }
        }
    }

    @Override // X.InterfaceC2311351FSo
    public final void pause() {
        MediaPlayer mediaPlayer = this.LIZ;
        if (mediaPlayer == null) {
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(mediaPlayer);
            C1FRV c1frv = this.LIZLLL;
            if (c1frv != null) {
                QmiHandler.removeCallbacks2(this.LIZIZ, c1frv);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cou5.cou7", "pau", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIZ(C432510Gqs.LIZIZ, e);
        }
    }

    @Override // X.InterfaceC2311351FSo
    public final void resume() {
        MediaPlayer mediaPlayer = this.LIZ;
        if (mediaPlayer == null) {
            return;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(mediaPlayer);
            C1FRV c1frv = this.LIZLLL;
            if (c1frv != null) {
                this.LIZIZ.post(c1frv);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cou5.cou7", "res3", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIZ(C432510Gqs.LIZIZ, e);
        }
    }

    @Override // X.InterfaceC2311351FSo
    public final void LIZ(C2311371FSq c2311371FSq) {
        this.LIZJ = c2311371FSq;
    }

    @Override // X.InterfaceC2311351FSo
    public final void release(boolean z) {
        LIZJ();
    }

    public C1FRW(Context context, Uri uri) {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "CountdownMusicPreview_<init>_mHandler");
        this.LIZIZ = transmitHandler;
        try {
            this.LIZ = MediaPlayer.create(context, uri);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cou5.cou7", "<i", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIZ(C432510Gqs.LIZIZ, e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.1FRV, java.lang.Runnable] */
    @Override // X.InterfaceC2311351FSo
    public final void LIZIZ(int i, final int i2) throws IllegalStateException {
        MediaPlayer mediaPlayer = this.LIZ;
        if (mediaPlayer == null) {
            return;
        }
        try {
            mediaPlayer.seekTo(i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(this.LIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cou5.cou7", "pre4mu", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIZ(C432510Gqs.LIZIZ, e);
        }
        ?? r1 = new Runnable() { // from class: X.1FRV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C1FRW c1frw = this.b;
                    if (!c1frw.LJ && c1frw.LIZ.isPlaying()) {
                        int currentPosition = this.b.LIZ.getCurrentPosition();
                        if (currentPosition < i2) {
                            C1DRC c1drc = this.b.LIZJ;
                            if (c1drc != null) {
                                c1drc.LIZ(currentPosition);
                            }
                            this.b.LIZIZ.post(this);
                            return;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(this.b.LIZ);
                        this.b.LIZJ();
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.cou5.CountdownMusicPreview$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    C1G59.LJIIIZ(C432510Gqs.LIZIZ, e2);
                }
            }
        };
        this.LIZLLL = r1;
        this.LIZIZ.post(r1);
    }
}
