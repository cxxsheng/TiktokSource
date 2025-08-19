package X;

import android.content.Context;
import android.media.AudioTrack;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.0w4C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1770570w4C implements InterfaceC1770560w4B {
    public Context LIZ;
    public final C1770580w4D LIZIZ = new C1770580w4D();
    public boolean LIZJ;

    @Override // X.InterfaceC1770560w4B
    public int stop() {
        if (this.LIZIZ.LIZJ.get()) {
            C1770580w4D c1770580w4D = this.LIZIZ;
            c1770580w4D.LIZJ.set(false);
            TransmitThread transmitThread = c1770580w4D.LIZIZ;
            if (transmitThread != null) {
                try {
                    ThreadMethodProxy.join(transmitThread);
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ttve.ki.MuteAudioPlayer", "sto", "java/lang/InterruptedException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                c1770580w4D.LIZIZ = null;
            }
        }
        return 0;
    }

    @Override // X.InterfaceC1770560w4B
    public boolean isFeatureSupported(int i) {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1770560w4B
    public int LIZ(TransmitHandler transmitHandler) {
        if (this.LIZJ) {
            final C1770580w4D c1770580w4D = this.LIZIZ;
            if (c1770580w4D.LIZIZ == null) {
                c1770580w4D.LIZIZ = new TransmitThread(new Runnable() { // from class: X.0w4E
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws IllegalStateException {
                        AudioTrack audioTrack = new AudioTrack(3, 44100, 12, 2, c1770580w4D.LIZ.length, 1);
                        int state = audioTrack.getState();
                        if (state == 1 && c1770580w4D.LIZ != null) {
                            audioTrack.play();
                            while (c1770580w4D.LIZJ.get()) {
                                byte[] bArr = c1770580w4D.LIZ;
                                audioTrack.write(bArr, 0, bArr.length);
                            }
                            audioTrack.stop();
                            audioTrack.flush();
                            audioTrack.release();
                            return;
                        }
                        String str = C1770580w4D.LIZLLL;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("new audio track failed: ");
                        sb.append(state);
                        C1765120vvP.LIZJ(str, StringBuilderCache.release(sb));
                        audioTrack.release();
                    }
                });
            }
            c1770580w4D.LIZJ.set(true);
            ThreadMethodProxy.start(c1770580w4D.LIZIZ);
            return 0;
        }
        return 0;
    }
}
