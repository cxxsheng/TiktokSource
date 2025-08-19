package X;

import android.media.AudioRecord;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* renamed from: X.0QFX, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QFX {
    public int LIZ;
    public byte[] LIZIZ;
    public AudioRecord LIZJ;
    public C0QFZ LIZLLL;
    public final TransmitHandler LJ;
    public volatile int LJFF;
    public final C0QFY LJI = new Runnable() { // from class: X.0QFY
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            int i;
            C0QFZ c0qfz;
            C0QFX c0qfx = this.a;
            byte[] bArr = c0qfx.LIZIZ;
            if (bArr != null) {
                while (c0qfx.LJFF == 2) {
                    AudioRecord audioRecord = c0qfx.LIZJ;
                    if (audioRecord != null) {
                        i = audioRecord.read(bArr, 0, c0qfx.LIZ);
                    } else {
                        i = -10086;
                    }
                    if (i == bArr.length && (c0qfz = c0qfx.LIZLLL) != null) {
                        c0qfz.LIZ(i, bArr);
                    }
                }
            }
        }
    };

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0QFY] */
    public C0QFX() {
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.voi1.rad.asr.aud6", "cau", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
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
}
