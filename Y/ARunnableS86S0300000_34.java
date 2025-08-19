package Y;

import X.C1751590vZa;
import X.C1751600vZb;
import X.C1751630vZe;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioRecordStatus;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* loaded from: classes29.dex */
public class ARunnableS86S0300000_34 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS86S0300000_34 aRunnableS86S0300000_34) {
        C1751600vZb c1751600vZb = (C1751600vZb) aRunnableS86S0300000_34.l0;
        AudioRecordStatus audioRecordStatus = (AudioRecordStatus) aRunnableS86S0300000_34.l1;
        C1751630vZe c1751630vZe = (C1751630vZe) aRunnableS86S0300000_34.l2;
        c1751600vZb.LIZIZ.LJIILIIL.LJ();
        IMLog.i("mRecordListener onCancel");
        c1751600vZb.LIZIZ.LIZIZ(audioRecordStatus, c1751630vZe);
    }

    public static final void run$1(ARunnableS86S0300000_34 aRunnableS86S0300000_34) {
        C1751600vZb c1751600vZb = (C1751600vZb) aRunnableS86S0300000_34.l0;
        c1751600vZb.LIZIZ.LIZIZ((AudioRecordStatus) aRunnableS86S0300000_34.l1, (C1751630vZe) aRunnableS86S0300000_34.l2);
    }

    public static final void run$2(ARunnableS86S0300000_34 aRunnableS86S0300000_34) {
        C1751590vZa c1751590vZa = (C1751590vZa) aRunnableS86S0300000_34.l0;
        AudioRecordStatus audioRecordStatus = (AudioRecordStatus) aRunnableS86S0300000_34.l1;
        C1751630vZe c1751630vZe = (C1751630vZe) aRunnableS86S0300000_34.l2;
        c1751590vZa.LIZIZ.LJIILIIL.LJ();
        IMLog.i("mRecordListener onCancel");
        c1751590vZa.LIZIZ.LIZIZ(audioRecordStatus, c1751630vZe);
    }

    public ARunnableS86S0300000_34(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
