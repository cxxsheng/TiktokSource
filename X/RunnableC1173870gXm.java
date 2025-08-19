package X;

import android.media.AudioRecord;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.bpea.entry.api.audiorecord.AudioRecordEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.vos.asr.AsrRecorder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* renamed from: X.0gXm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class RunnableC1173870gXm implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AsrRecorder a;

    public RunnableC1173870gXm(AsrRecorder asrRecorder) {
        this.a = asrRecorder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AsrRecorder asrRecorder = this.a;
        asrRecorder.getClass();
        try {
            AudioRecord audioRecord = asrRecorder.LJIIIZ;
            if (audioRecord != null) {
                AudioRecordEntry.Companion.release(audioRecord, asrRecorder.LJ);
            }
            asrRecorder.LJIIIZ = null;
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = asrRecorder.LJIIL;
            if (pthreadHandlerThreadV2 != null) {
                pthreadHandlerThreadV2.quit();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.vos.asr.asr3", "dorel", "java/lang/Throwable", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHereDetail(th.toString());
        }
    }
}
