package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.livestreamv2.IInputAudioStream;
import com.ss.avframework.livestreamv2.core.IAudioDeviceControl;
import com.ss.avframework.livestreamv2.recorder.IRecorderManager;
import com.ss.avframework.utils.AVLog;

/* renamed from: X.0Owl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C640000Owl {
    public boolean LIZ;
    public boolean LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public byte[] LJFF;
    public TransmitThread LJI;
    public long LJII;
    public long LJIIIIZZ;
    public final InterfaceC639970Owi LJIIIZ;
    public final C641990Ozy LJIIJ;
    public C639990Owk LJIIJJI;

    public final void LIZIZ() {
        AVLog.debugTrace(new Object[0]);
        if (this.LIZ && this.LIZIZ) {
            this.LIZIZ = false;
            try {
                ThreadMethodProxy.join(this.LJI, 300L);
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv6.au.AudioSinkWrapper", "sto", "java/lang/InterruptedException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.LJI = null;
        }
    }

    public final void LIZ() {
        C639990Owk c639990Owk;
        AVLog.debugTrace(new Object[0]);
        this.LIZ = false;
        this.LIZIZ = false;
        TransmitThread transmitThread = this.LJI;
        if (transmitThread != null) {
            try {
                ThreadMethodProxy.join(transmitThread, 300L);
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv6.au.AudioSinkWrapper", "rel", "java/lang/InterruptedException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.LJI = null;
        }
        InterfaceC639970Owi interfaceC639970Owi = this.LJIIIZ;
        if (interfaceC639970Owi != null && (c639990Owk = this.LJIIJJI) != null) {
            ((C639930Owe) interfaceC639970Owi).LJ++;
            synchronized (c639990Owk) {
                IInputAudioStream iInputAudioStream = c639990Owk.LIZIZ;
                if (iInputAudioStream != null) {
                    IRecorderManager iRecorderManager = c639990Owk.LIZ;
                    if (iRecorderManager != null) {
                        iRecorderManager.removeAudioTrack(iInputAudioStream.getAudioTrack());
                        c639990Owk.LIZ = null;
                    }
                    IAudioDeviceControl.IAudioTrack iAudioTrack = c639990Owk.LIZJ;
                    if (iAudioTrack != null) {
                        iAudioTrack.setQuirks(0L);
                        c639990Owk.LIZJ.setAudioTrack(null);
                    }
                    c639990Owk.LIZIZ.stop();
                    c639990Owk.LIZIZ.release();
                    c639990Owk.LIZIZ = null;
                }
                IAudioDeviceControl.IAudioTrack iAudioTrack2 = c639990Owk.LIZJ;
                if (iAudioTrack2 != null) {
                    iAudioTrack2.dispose();
                    c639990Owk.LIZJ = null;
                }
            }
            this.LJIIJJI = null;
        }
    }

    public C640000Owl(InterfaceC639970Owi interfaceC639970Owi, C641990Ozy c641990Ozy) {
        this.LIZJ = 16000;
        this.LIZLLL = 1;
        this.LJ = 10;
        AVLog.debugTrace(new Object[0]);
        this.LJIIIZ = interfaceC639970Owi;
        if (interfaceC639970Owi != null) {
            C639930Owe c639930Owe = (C639930Owe) interfaceC639970Owi;
            int i = c639930Owe.LIZJ;
            this.LIZJ = i;
            int i2 = c639930Owe.LIZIZ;
            this.LIZLLL = i2;
            this.LJ = 10;
            c639930Owe.LIZLLL++;
            this.LJIIJJI = new C639990Owk(c639930Owe.LIZ, InterfaceC630700Ohl.LIZ, i, i2);
        }
        this.LJIIJ = c641990Ozy;
        this.LIZ = true;
    }
}
