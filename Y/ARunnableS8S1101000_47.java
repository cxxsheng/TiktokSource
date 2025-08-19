package Y;

import com.byted.cast.common.config.IInitListener;

/* loaded from: classes43.dex */
public class ARunnableS8S1101000_47 implements Runnable {
    public final int $t;
    public int i2;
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

    public static final void run$0(ARunnableS8S1101000_47 aRunnableS8S1101000_47) {
        IInitListener iInitListener = (IInitListener) aRunnableS8S1101000_47.l1;
        int i = aRunnableS8S1101000_47.i2;
        String str = aRunnableS8S1101000_47.s0;
        if (iInitListener != null) {
            iInitListener.onFail(i, str, null);
            iInitListener.onError(i, str);
        }
    }

    public static final void run$1(ARunnableS8S1101000_47 aRunnableS8S1101000_47) {
        IInitListener iInitListener = (IInitListener) aRunnableS8S1101000_47.l1;
        int i = aRunnableS8S1101000_47.i2;
        String str = aRunnableS8S1101000_47.s0;
        if (iInitListener != null) {
            iInitListener.onFail(i, str, null);
            iInitListener.onError(i, str);
        }
    }

    public ARunnableS8S1101000_47(IInitListener iInitListener, int i, String str, int i2) {
        this.$t = i2;
        this.l1 = iInitListener;
        this.i2 = i;
        this.s0 = str;
    }
}
