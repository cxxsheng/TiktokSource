package Y;

import com.bytedance.android.livesdk.chatroom.ui.SimpleInputDialogFragment;
import com.bytedance.android.livesdk.interactivity.comment.LiveInputDialogFragment;

/* loaded from: classes27.dex */
public class ARunnableS0S0102100_32 implements Runnable {
    public final int $t;
    public int i1;
    public int i2;
    public long j3;
    public Object l0;

    public static final void run$0(ARunnableS0S0102100_32 aRunnableS0S0102100_32) {
        ((SimpleInputDialogFragment) aRunnableS0S0102100_32.l0).lambda$tryRestoreSoftKeyboard$3(aRunnableS0S0102100_32.j3, aRunnableS0S0102100_32.i1, aRunnableS0S0102100_32.i2);
    }

    public static final void run$1(ARunnableS0S0102100_32 aRunnableS0S0102100_32) {
        ((LiveInputDialogFragment) aRunnableS0S0102100_32.l0).lambda$tryRestoreSoftKeyboard$3(aRunnableS0S0102100_32.j3, aRunnableS0S0102100_32.i1, aRunnableS0S0102100_32.i2);
    }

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

    public ARunnableS0S0102100_32(Object obj, long j, int i, int i2, int i3) {
        this.$t = i3;
        this.l0 = obj;
        this.j3 = j;
        this.i1 = i;
        this.i2 = i2;
    }
}
