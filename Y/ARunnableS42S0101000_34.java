package Y;

import X.C1751590vZa;
import X.C1751600vZb;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi;

/* loaded from: classes29.dex */
public class ARunnableS42S0101000_34 implements Runnable {
    public final int $t;
    public int i1;
    public Object l0;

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

    public static final void run$0(ARunnableS42S0101000_34 aRunnableS42S0101000_34) {
        C1751600vZb c1751600vZb = (C1751600vZb) aRunnableS42S0101000_34.l0;
        int i = aRunnableS42S0101000_34.i1;
        AudioUiApi audioUiApi = c1751600vZb.LIZIZ.LIZ;
        if (audioUiApi != null) {
            audioUiApi.onSpeechEngineStop(i);
        }
    }

    public static final void run$1(ARunnableS42S0101000_34 aRunnableS42S0101000_34) {
        C1751590vZa c1751590vZa = (C1751590vZa) aRunnableS42S0101000_34.l0;
        int i = aRunnableS42S0101000_34.i1;
        AudioUiApi audioUiApi = c1751590vZa.LIZIZ.LIZ;
        if (audioUiApi != null) {
            audioUiApi.onSpeechEngineStop(i);
        }
    }

    public ARunnableS42S0101000_34(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
