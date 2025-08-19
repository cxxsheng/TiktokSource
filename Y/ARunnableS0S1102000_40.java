package Y;

import X.C13ZI;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;

/* loaded from: classes36.dex */
public class ARunnableS0S1102000_40 implements Runnable {
    public final int $t;
    public int i2;
    public int i3;
    public Object l1;
    public String s0;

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

    public static final void run$1(ARunnableS0S1102000_40 aRunnableS0S1102000_40) {
        C13ZI c13zi = (C13ZI) aRunnableS0S1102000_40.l1;
        c13zi.LIZ.C.onVideoSizeChanged(aRunnableS0S1102000_40.s0, aRunnableS0S1102000_40.i2, aRunnableS0S1102000_40.i3);
    }

    public static final void run$0(ARunnableS0S1102000_40 aRunnableS0S1102000_40) {
        float f;
        C13ZI c13zi = (C13ZI) aRunnableS0S1102000_40.l1;
        int i = aRunnableS0S1102000_40.i2;
        int i2 = aRunnableS0S1102000_40.i3;
        String str = aRunnableS0S1102000_40.s0;
        OnUIPlayListener onUIPlayListener = c13zi.LIZ.C;
        if (i == 0) {
            f = 0.0f;
        } else {
            f = (i * 100.0f) / i2;
        }
        onUIPlayListener.onPlayProgressChange(f);
        c13zi.LIZ.C.onPlayProgressChange(str, i, i2);
    }

    public ARunnableS0S1102000_40(int i, int i2, C13ZI c13zi, String str, int i3) {
        this.$t = i3;
        if (i3 != 0) {
            this.l1 = c13zi;
            this.s0 = str;
            this.i2 = i;
            this.i3 = i2;
            return;
        }
        this.l1 = c13zi;
        this.i2 = i;
        this.i3 = i2;
        this.s0 = str;
    }
}
