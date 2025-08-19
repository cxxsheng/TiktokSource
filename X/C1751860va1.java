package X;

import android.media.MediaRecorder;
import android.os.CountDownTimer;
import com.bytedance.apm.util.AppUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioRecordStatus;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0va1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1751860va1 {
    public final InterfaceC1752940vbl LIZ;
    public final CopyOnWriteArrayList<InterfaceC1751380vZF> LIZIZ;
    public final ArrayList<Float> LIZJ;
    public final C1833610xhs LIZLLL;
    public final C1IIQ LJ;
    public final CountDownTimerC1752910vbi LJFF;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0va0] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0vbi] */
    public C1751860va1(C1751900va5 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
        this.LIZIZ = new CopyOnWriteArrayList<>();
        this.LIZJ = new ArrayList<>();
        this.LIZLLL = new C1833610xhs(new InterfaceC1751530vZU() { // from class: X.0va2
            @Override // X.InterfaceC1751530vZU
            public final void LIZ(C1751290vZ6 c1751290vZ6) {
            }
        }, false);
        this.LJ = new C1IIQ(new C1IIV() { // from class: X.0va0
            @Override // X.C1IIV
            public final void onSpeechEngineStop(int i) {
            }

            @Override // X.C1IIV
            public final void LIZ(boolean z) {
                if (z) {
                    CountDownTimerC1752910vbi countDownTimerC1752910vbi = this.LIZ.LJFF;
                    if (countDownTimerC1752910vbi != null) {
                        CallbackContextCarrier.captureAndSet(countDownTimerC1752910vbi);
                    }
                    countDownTimerC1752910vbi.start();
                    return;
                }
                cancel();
            }

            @Override // X.C1IIV
            public final void LIZIZ(final AudioRecordStatus audioRecordStatus, final C1751630vZe info) {
                Intrinsics.checkNotNullParameter(info, "info");
                final C1751860va1 c1751860va1 = this.LIZ;
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0vZu
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Removed duplicated region for block: B:62:0x0143  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            Method dump skipped, instructions count: 356
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1751790vZu.run():void");
                    }
                });
            }

            @Override // X.C1IIV
            public final void onSpeechRecognize(String info, boolean z, int i) {
                Intrinsics.checkNotNullParameter(info, "info");
            }
        });
        final long j = 15 * 1000;
        this.LJFF = new CountDownTimer(j) { // from class: X.0vbi
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    final C1751860va1 c1751860va1 = this.LIZ;
                    Worker.postMain(new Runnable() { // from class: X.0vbk
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c1751860va1.LIZ.LIZ();
                        }
                    });
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j2) throws IllegalStateException {
                int maxAmplitude;
                final float f;
                C1IIQ c1iiq = this.LIZ.LJ;
                MediaRecorder mediaRecorder = c1iiq.LIZJ;
                if (mediaRecorder != null) {
                    try {
                        Intrinsics.checkNotNull(mediaRecorder);
                        maxAmplitude = mediaRecorder.getMaxAmplitude();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.spr.w.red3", "gvolevne", "java/lang/Exception", ProfileManager.VERSION);
                        if (AppUtils.isDebug(C1740710vI2.LIZJ())) {
                            C559630LqQ.LJI(e, false, false, 14);
                        }
                        IMLog.e("RedPacketMonitor", e);
                        maxAmplitude = 0;
                    }
                    C0MRZ.LIZJ("RedPacketAudioRecordManager", "" + maxAmplitude);
                    int i = maxAmplitude / 1000;
                    Integer num = c1iiq.LJIIIIZZ.get(i);
                    Intrinsics.checkNotNullExpressionValue(num, "get(...)");
                    int iIntValue = num.intValue();
                    int i2 = iIntValue + 1;
                    c1iiq.LJIIIIZZ.set(i, Integer.valueOf(i2));
                    if (i2 > c1iiq.LJIIIZ) {
                        c1iiq.LJIIIZ = i2;
                    }
                    int i3 = i + 1;
                    int i4 = i3 * 1000;
                    if (maxAmplitude > i4) {
                        maxAmplitude = i4;
                    }
                    int i5 = maxAmplitude / i3;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(maxAmplitude);
                    sb.append(", ");
                    sb.append(i);
                    sb.append(", ");
                    sb.append(iIntValue);
                    sb.append(", ");
                    sb.append(i5);
                    sb.append(", ");
                    sb.append(c1iiq.LJIIIZ);
                    C0MRZ.LIZJ("RedPacketAudioRecordManager", StringBuilderCache.release(sb));
                    f = i5 / 1000.0f;
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("mMediaRecorder is null, ");
                    sb2.append(c1iiq.LJIIIZ);
                    C0MRZ.LIZJ("RedPacketAudioRecordManager", StringBuilderCache.release(sb2));
                    f = 0.0f;
                }
                final C1751860va1 c1751860va1 = this.LIZ;
                Worker.postMain(new Runnable() { // from class: X.0vbj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c1751860va1.LIZ.setVolumeLevel(f);
                    }
                });
                this.LIZ.LIZJ.add(Float.valueOf(f));
            }
        };
    }

    public final void LIZ(AudioRecordStatus audioRecordStatus, C1751630vZe c1751630vZe) {
        Iterator<InterfaceC1751380vZF> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(audioRecordStatus, c1751630vZe);
        }
    }
}
