package Y;

import X.C393150FMw;
import android.view.MotionEvent;
import android.view.View;
import androidx.compose.ui.platform.AndroidComposeView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class ARunnableS345S0100000_8 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$0(ARunnableS345S0100000_8 aRunnableS345S0100000_8) {
        C393150FMw.setRippleState$lambda$2((C393150FMw) aRunnableS345S0100000_8.l0);
    }

    public static final void run$2(ARunnableS345S0100000_8 aRunnableS345S0100000_8) {
        ((Function0) aRunnableS345S0100000_8.l0).invoke();
    }

    public static final void run$4(ARunnableS345S0100000_8 aRunnableS345S0100000_8) {
        ((Function0) aRunnableS345S0100000_8.l0).invoke();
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
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$5(ARunnableS345S0100000_8 aRunnableS345S0100000_8) {
        ((DmtTextView) aRunnableS345S0100000_8.l0).setText("syncFinished");
    }

    public static final void run$6(ARunnableS345S0100000_8 aRunnableS345S0100000_8) {
        ((DmtTextView) aRunnableS345S0100000_8.l0).setText("syncFinished");
    }

    public static final void run$7(ARunnableS345S0100000_8 aRunnableS345S0100000_8) {
        ((View) aRunnableS345S0100000_8.l0).sendAccessibilityEvent(128);
    }

    public static final void run$1(ARunnableS345S0100000_8 aRunnableS345S0100000_8) {
        AndroidComposeView androidComposeView = (AndroidComposeView) aRunnableS345S0100000_8.l0;
        androidComposeView.b2 = false;
        MotionEvent motionEvent = androidComposeView.C1;
        Intrinsics.checkNotNull(motionEvent);
        if (motionEvent.getActionMasked() == 10) {
            androidComposeView.LJJIIZ(motionEvent);
        } else {
            "The ACTION_HOVER_EXIT event was not cleared.".toString();
            throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00fd  */
    /* JADX WARN: Type inference failed for: r0v139, types: [X.0FHw] */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.util.AbstractCollection, java.util.Collection, java.util.HashSet, java.util.LinkedHashSet] */
    /* JADX WARN: Type inference failed for: r7v10, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v17, types: [java.util.AbstractCollection, java.util.Collection, java.util.HashSet, java.util.LinkedHashSet] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$3(Y.ARunnableS345S0100000_8 r25) {
        /*
            Method dump skipped, instructions count: 1611
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS345S0100000_8.run$3(Y.ARunnableS345S0100000_8):void");
    }

    public ARunnableS345S0100000_8(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
