package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.capture.audio.AudioCapturer;

/* renamed from: X.0OaY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C626230OaY extends AudioCapturer {
    public int a;
    public final /* synthetic */ C626160OaR b;

    @Override // com.ss.avframework.engine.MediaSource
    public final int status() {
        return this.a;
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer, com.ss.avframework.engine.AudioSource, com.bytedance.velivepusher.engine.NativeObject
    public final void release() {
        stop();
        this.a = 2;
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public final int updateChannel() {
        return this.b.b;
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public final void start() {
        if (this.a == 0) {
            this.b.e.post(new Runnable() { // from class: X.0Oac
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C626160OaR c626160OaR = this.a.b;
                    c626160OaR.f = 6;
                    c626160OaR.LJIIJ();
                }
            });
            this.a = 1;
        }
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public final void stop() {
        if (this.a == 1) {
            C626160OaR c626160OaR = this.b;
            QmiHandler.removeCallbacks2(c626160OaR.e, c626160OaR.r);
            this.a = 0;
        }
    }

    public C626230OaY(C626160OaR c626160OaR) {
        this.b = c626160OaR;
    }
}
