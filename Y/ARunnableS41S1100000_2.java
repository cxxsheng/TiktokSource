package Y;

import X.C04IA;
import X.C1116204Ib;
import android.app.Activity;
import com.bytedance.android.livesdk.chatroom.LivePlayFragment;
import com.bytedance.android.livesdk.widget.ScreenShotShareDialog;

/* loaded from: classes23.dex */
public class ARunnableS41S1100000_2 implements Runnable {
    public final int $t;
    public Object l1;
    public String s0;

    public static final void run$0(ARunnableS41S1100000_2 aRunnableS41S1100000_2) {
        ((LivePlayFragment) aRunnableS41S1100000_2.l1).lambda$handleScreenshotShare$1(aRunnableS41S1100000_2.s0);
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

    public static final void run$1(ARunnableS41S1100000_2 aRunnableS41S1100000_2) {
        Activity activity;
        C04IA c04ia = (C04IA) aRunnableS41S1100000_2.l1;
        String str = aRunnableS41S1100000_2.s0;
        c04ia.b = false;
        C1116204Ib c1116204Ib = c04ia.d;
        if (c1116204Ib != null && c1116204Ib.LJIIZILJ != null && c1116204Ib.LJII != null && (activity = c1116204Ib.LJIIIZ) != null && !activity.isFinishing()) {
            ScreenShotShareDialog screenShotShareDialog = ScreenShotShareDialog.getInstance(str, c04ia.d.LJIIZILJ);
            c04ia.c = screenShotShareDialog;
            screenShotShareDialog.show(c04ia.d.LJII.getFragmentManager(), "ScreenShotShareDialog");
        }
    }

    public ARunnableS41S1100000_2(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
