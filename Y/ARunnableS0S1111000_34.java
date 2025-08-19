package Y;

import X.C1751590vZa;
import X.C1751600vZb;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi;

/* loaded from: classes29.dex */
public class ARunnableS0S1111000_34 implements Runnable {
    public final int $t;
    public int i3;
    public Object l1;
    public String s0;
    public boolean z2;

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

    public static final void run$0(ARunnableS0S1111000_34 aRunnableS0S1111000_34) {
        C1751600vZb c1751600vZb = (C1751600vZb) aRunnableS0S1111000_34.l1;
        String str = aRunnableS0S1111000_34.s0;
        boolean z = aRunnableS0S1111000_34.z2;
        int i = aRunnableS0S1111000_34.i3;
        AudioUiApi audioUiApi = c1751600vZb.LIZIZ.LIZ;
        if (audioUiApi != null) {
            audioUiApi.onSpeechRecognize(str, z, i);
        }
    }

    public static final void run$1(ARunnableS0S1111000_34 aRunnableS0S1111000_34) {
        C1751590vZa c1751590vZa = (C1751590vZa) aRunnableS0S1111000_34.l1;
        String str = aRunnableS0S1111000_34.s0;
        boolean z = aRunnableS0S1111000_34.z2;
        int i = aRunnableS0S1111000_34.i3;
        AudioUiApi audioUiApi = c1751590vZa.LIZIZ.LIZ;
        if (audioUiApi != null) {
            audioUiApi.onSpeechRecognize(str, z, i);
        }
    }

    public ARunnableS0S1111000_34(Object obj, String str, boolean z, int i, int i2) {
        this.$t = i2;
        this.l1 = obj;
        this.s0 = str;
        this.z2 = z;
        this.i3 = i;
    }
}
