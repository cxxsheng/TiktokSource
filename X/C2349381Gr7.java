package X;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.SoundPool;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gr7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2349381Gr7 implements InterfaceC2311411FSu {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final TransmitHandler LIZLLL;
    public final SoundPool LJ;
    public final LinkedList<Integer> LJFF;
    public Integer LJI;

    @Override // X.InterfaceC2311411FSu
    public final void release() {
        QmiHandler.removeCallbacksAndMessages2(this.LIZLLL, null);
        this.LJ.release();
        this.LJI = null;
        this.LJFF.clear();
    }

    public final void LIZIZ() {
        Integer numPoll = this.LJFF.poll();
        this.LJI = numPoll;
        if (numPoll != null) {
            this.LJ.play(numPoll.intValue(), 1.0f, 1.0f, 1, 0, 1.0f);
            this.LIZLLL.postDelayed(new Runnable() { // from class: X.1Gr8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2349381Gr7 c2349381Gr7 = this.a;
                    Integer num = c2349381Gr7.LJI;
                    if (num != null) {
                        c2349381Gr7.LJ.stop(num.intValue());
                        c2349381Gr7.LIZIZ();
                    }
                }
            }, 1000L);
        }
    }

    @Override // X.InterfaceC2311411FSu
    public final void LIZ(int i) {
        if (i == 10) {
            int i2 = 0;
            do {
                this.LJFF.offer(Integer.valueOf(this.LIZ));
                i2++;
            } while (i2 < 7);
        }
        this.LJFF.offer(Integer.valueOf(this.LIZIZ));
        this.LJFF.offer(Integer.valueOf(this.LIZIZ));
        this.LJFF.offer(Integer.valueOf(this.LIZJ));
        LIZIZ();
    }

    public C2349381Gr7(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "CountDownSoundManager_<init>_mHandler");
        this.LIZLLL = transmitHandler;
        SoundPool soundPoolBuild = new SoundPool.Builder().setMaxStreams(3).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build()).build();
        Intrinsics.checkNotNull(soundPoolBuild);
        this.LJ = soundPoolBuild;
        this.LIZ = soundPoolBuild.load(context, R.raw.shot_count_down_a, 1);
        this.LIZIZ = soundPoolBuild.load(context, R.raw.shot_count_down_b, 1);
        this.LIZJ = soundPoolBuild.load(context, R.raw.shot_count_down_c, 1);
        this.LJFF = new LinkedList<>();
    }
}
