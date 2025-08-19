package X;

import O.O;
import android.media.AudioRecord;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QFe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C671430QFe {
    public int LIZ;
    public byte[] LIZIZ;
    public AudioRecord LIZJ;
    public InterfaceC671450QFg LIZLLL;
    public final TransmitHandler LJ;
    public volatile int LJFF;
    public final RunnableC671440QFf LJI = new Runnable() { // from class: X.0QFf
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            int i;
            InterfaceC671450QFg interfaceC671450QFg;
            C671430QFe c671430QFe = this.a;
            byte[] bArr = c671430QFe.LIZIZ;
            if (bArr != null) {
                while (c671430QFe.LJFF == 2) {
                    AudioRecord audioRecord = c671430QFe.LIZJ;
                    if (audioRecord != null) {
                        i = audioRecord.read(bArr, 0, c671430QFe.LIZ);
                    } else {
                        i = -10086;
                    }
                    if (i == bArr.length && (interfaceC671450QFg = c671430QFe.LIZLLL) != null) {
                        interfaceC671450QFg.LIZ(bArr);
                    }
                }
            }
        }
    };

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0QFf] */
    public C671430QFe() {
        try {
            int minBufferSize = AudioRecord.getMinBufferSize(16000, 16, 2);
            this.LIZ = minBufferSize;
            if (minBufferSize > 0) {
                this.LIZIZ = new byte[minBufferSize];
                this.LIZJ = new AudioRecord(1, 16000, 16, 2, this.LIZ);
                this.LJFF = 1;
            } else {
                this.LJFF = 0;
            }
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.au.aud6", "cau", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Create Record Exception: ");
            sb.append(e.getMessage());
            C944170aZI.LIZJ(StringBuilderCache.release(sb));
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("Audio_Recorder");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "AudioRecorder_<init>_recordHandler");
        this.LJ = transmitHandler;
    }

    public final void LIZIZ(TokenCert cert) {
        Intrinsics.checkNotNullParameter(cert, "cert");
        try {
            AudioRecord audioRecord = this.LIZJ;
            if (audioRecord != null) {
                C671470QFi.LIZJ(audioRecord, cert);
            }
            this.LJFF = 1;
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.au.aud6", "storec", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            C944170aZI.LIZJ(O.C("Stop Record BPEAException: ", e.getMessage()));
        } catch (IllegalStateException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.int.com4.au.aud6", "storec", "java/lang/IllegalStateException", ProfileManager.VERSION);
            C944170aZI.LIZJ(O.C("Stop Record Exception: ", e2.getMessage()));
        }
    }

    public final void LIZ(TokenCert cert) {
        Intrinsics.checkNotNullParameter(cert, "cert");
        try {
            AudioRecord audioRecord = this.LIZJ;
            if (audioRecord != null) {
                C671470QFi.LIZIZ(audioRecord, cert);
            }
            this.LJFF = 2;
            TransmitHandler transmitHandler = this.LJ;
            if (transmitHandler != null) {
                transmitHandler.post(this.LJI);
            }
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.com4.au.aud6", "strec", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            C944170aZI.LIZJ(O.C("Start Record BPEAException: ", e.getMessage()));
        } catch (IllegalStateException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.int.com4.au.aud6", "strec", "java/lang/IllegalStateException", ProfileManager.VERSION);
            C944170aZI.LIZJ(O.C("Start Record Exception: ", e2.getMessage()));
        }
    }
}
