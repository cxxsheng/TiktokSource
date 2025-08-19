package X;

import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionWrapper;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eYi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1097570eYi {
    public final NLEMediaSessionWrapper LIZ;
    public PthreadHandlerThreadV2 LIZIZ;
    public TransmitHandler LIZJ;
    public final Object LIZLLL;

    public final void LJZ() {
        synchronized (this.LIZLLL) {
            this.LIZJ = null;
            try {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.LIZIZ;
                if (pthreadHandlerThreadV2 != null) {
                    pthreadHandlerThreadV2.quit();
                }
                this.LIZIZ = null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.nl.med15.nle13.NLERuntimeApiBaseImpl", "releaseAsyncHandler", "java/lang/Exception", ProfileManager.VERSION);
                NLELoggerListener nLELoggerListener = NLE.LIZIZ;
                if (nLELoggerListener != null) {
                    nLELoggerListener.onLog(LogLevel.LEVEL_ERROR, Intrinsics.stringPlus("NLEVEPublic2: asyncHandlerThread quit failed ", e.getMessage()));
                }
            }
        }
    }

    public final Handler LJLZ() {
        TransmitHandler transmitHandler;
        synchronized (this.LIZLLL) {
            transmitHandler = this.LIZJ;
            if (transmitHandler == null) {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.LIZIZ;
                if (pthreadHandlerThreadV2 == null) {
                    PthreadHandlerThreadV2 pthreadHandlerThreadV22 = new PthreadHandlerThreadV2("nle-ve-async");
                    ThreadMethodProxy.start(pthreadHandlerThreadV22);
                    TransmitHandler transmitHandler2 = new TransmitHandler(pthreadHandlerThreadV22.getLooper());
                    QmiHandler.setName2(transmitHandler2, "NLERuntimeApiBaseImpl_getAsyncHandler_innerAsyncHandler");
                    this.LIZJ = transmitHandler2;
                    this.LIZIZ = pthreadHandlerThreadV22;
                } else {
                    TransmitHandler transmitHandler3 = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                    QmiHandler.setName2(transmitHandler3, "NLERuntimeApiBaseImpl_getAsyncHandler_innerAsyncHandler");
                    this.LIZJ = transmitHandler3;
                }
                transmitHandler = this.LIZJ;
                Intrinsics.checkNotNull(transmitHandler);
            } else {
                Intrinsics.checkNotNull(transmitHandler);
            }
        }
        return transmitHandler;
    }

    public C1097570eYi(NLEMediaSessionWrapper session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.LIZ = session;
        this.LIZLLL = new Object();
    }
}
