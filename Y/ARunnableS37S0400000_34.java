package Y;

import X.C1751590vZa;
import X.C1751600vZb;
import X.C1751630vZe;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioRecordStatus;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* loaded from: classes29.dex */
public class ARunnableS37S0400000_34 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS37S0400000_34 aRunnableS37S0400000_34) {
        C1751600vZb c1751600vZb = (C1751600vZb) aRunnableS37S0400000_34.l0;
        Integer num = (Integer) aRunnableS37S0400000_34.l1;
        AudioRecordStatus audioRecordStatus = (AudioRecordStatus) aRunnableS37S0400000_34.l2;
        C1751630vZe c1751630vZe = (C1751630vZe) aRunnableS37S0400000_34.l3;
        AudioUiApi audioUiApi = c1751600vZb.LIZIZ.LIZ;
        if (audioUiApi != null) {
            audioUiApi.showTooShortError();
        }
        c1751600vZb.LIZIZ.LJIILIIL.LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(num);
        IMLog.i(StringBuilderCache.release(sb));
        c1751600vZb.LIZIZ.LIZIZ(audioRecordStatus, c1751630vZe);
    }

    public static final void run$1(ARunnableS37S0400000_34 aRunnableS37S0400000_34) {
        C1751590vZa c1751590vZa = (C1751590vZa) aRunnableS37S0400000_34.l0;
        Integer num = (Integer) aRunnableS37S0400000_34.l1;
        AudioRecordStatus audioRecordStatus = (AudioRecordStatus) aRunnableS37S0400000_34.l2;
        C1751630vZe c1751630vZe = (C1751630vZe) aRunnableS37S0400000_34.l3;
        AudioUiApi audioUiApi = c1751590vZa.LIZIZ.LIZ;
        if (audioUiApi != null) {
            audioUiApi.showTooShortError();
        }
        c1751590vZa.LIZIZ.LJIILIIL.LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(num);
        IMLog.i(StringBuilderCache.release(sb));
        c1751590vZa.LIZIZ.LIZIZ(audioRecordStatus, c1751630vZe);
    }

    public ARunnableS37S0400000_34(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
