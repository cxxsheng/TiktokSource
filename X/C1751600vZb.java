package X;

import Y.ARunnableS0S1111000_34;
import Y.ARunnableS370S0100000_34;
import Y.ARunnableS37S0400000_34;
import Y.ARunnableS42S0101000_34;
import Y.ARunnableS86S0300000_34;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioRecordStatus;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0vZb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1751600vZb implements C1IIV {
    public final C2348811GqC LIZ = new C2348811GqC();
    public final /* synthetic */ C1751100vYn LIZIZ;

    public C1751600vZb(C1751100vYn c1751100vYn) {
        this.LIZIZ = c1751100vYn;
    }

    @Override // X.C1IIV
    public final void onSpeechEngineStop(int i) {
        C470940ISb.LIZIZ(new ARunnableS42S0101000_34(this, i, 0));
    }

    @Override // X.C1IIV
    public final void LIZ(boolean z) {
        if (z) {
            CountDownTimerC1751210vYy countDownTimerC1751210vYy = this.LIZIZ.LIZJ;
            if (countDownTimerC1751210vYy != null) {
                CallbackContextCarrier.captureAndSet(countDownTimerC1751210vYy);
                countDownTimerC1751210vYy.start();
                return;
            }
            return;
        }
        CountDownTimerC1751210vYy countDownTimerC1751210vYy2 = this.LIZIZ.LIZJ;
        if (countDownTimerC1751210vYy2 == null) {
            return;
        }
        countDownTimerC1751210vYy2.cancel();
    }

    @Override // X.C1IIV
    public final void LIZIZ(final AudioRecordStatus audioRecordStatus, final C1751630vZe c1751630vZe) {
        long jLongValue;
        if (audioRecordStatus == AudioRecordStatus.RECORD_START) {
            C1752390vas.LIZLLL(true);
            C1752640vbH.LIZLLL();
            this.LIZIZ.LIZIZ(audioRecordStatus, c1751630vZe);
            C2348811GqC c2348811GqC = this.LIZ;
            Long l = c1751630vZe.LJ;
            if (l != null) {
                c2348811GqC.getClass();
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            c2348811GqC.LIZIZ = jLongValue;
            this.LIZIZ.LIZLLL();
            return;
        }
        if (audioRecordStatus == AudioRecordStatus.RECORD_COMPLETE) {
            C1752390vas.LIZLLL(false);
            C1752640vbH.LJ();
            Long l2 = c1751630vZe.LIZIZ;
            if (l2 != null) {
                c1751630vZe.LIZJ = this.LIZIZ.LJ(l2.longValue());
            }
            C1751100vYn c1751100vYn = this.LIZIZ;
            if (c1751100vYn.LJ != null && c1751100vYn.LJI != null) {
                Worker.postMain(new Runnable() { // from class: X.0vZc
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.c.LIZIZ.LJIILIIL.LJ();
                        IMLog.i("onRecordComplete");
                        this.c.LIZIZ.LIZIZ(audioRecordStatus, c1751630vZe);
                    }
                });
            }
            this.LIZ.LIZJ(this.LIZIZ.LIZIZ, l2, 2);
            this.LIZIZ.LIZLLL();
            return;
        }
        if (audioRecordStatus == AudioRecordStatus.RECORD_CANCEL) {
            C1752390vas.LIZLLL(false);
            C1752640vbH.LJ();
            Worker.postMain(new ARunnableS86S0300000_34(this, audioRecordStatus, c1751630vZe, 0));
            this.LIZ.LIZJ(this.LIZIZ.LIZIZ, c1751630vZe.LIZIZ, 1);
            this.LIZIZ.LIZLLL();
            return;
        }
        if (audioRecordStatus == AudioRecordStatus.RRCORD_ERROR) {
            Integer num = c1751630vZe.LIZLLL;
            C1752390vas.LIZLLL(false);
            C1752640vbH.LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mRecordListener onError, code: ");
            sb.append(num);
            IMLog.i(StringBuilderCache.release(sb));
            if (num != null && num.intValue() == -1) {
                Worker.postMain(new ARunnableS37S0400000_34(this, num, audioRecordStatus, c1751630vZe, 0));
                this.LIZ.LIZJ(this.LIZIZ.LIZIZ, c1751630vZe.LIZIZ, 3);
            } else {
                this.LIZ.LIZIZ(c1751630vZe.LIZLLL, this.LIZIZ.LIZIZ, c1751630vZe.LIZIZ);
            }
            this.LIZIZ.LIZLLL();
            return;
        }
        if (audioRecordStatus == AudioRecordStatus.RECORD_INIT_ERROR) {
            IMLog.i("mRecordListener onError, RECORD_INIT_ERROR");
            C470940ISb.LIZIZ(new ARunnableS370S0100000_34(this, 0));
        } else {
            if (audioRecordStatus != AudioRecordStatus.RECORD_ASR) {
                return;
            }
            IMLog.i("mRecordListener recordAsR");
            Worker.postMain(new ARunnableS86S0300000_34(this, audioRecordStatus, c1751630vZe, 1));
        }
    }

    @Override // X.C1IIV
    public final void onSpeechRecognize(String str, boolean z, int i) {
        C470940ISb.LIZIZ(new ARunnableS0S1111000_34(this, str, z, i, 0));
    }
}
