package X;

import android.content.Context;
import androidx.core.widget.ScrollerCompat;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.1EUH, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EUH implements Runnable {
    public CallbackRunnable _d_p;
    public final ScrollerCompat a;
    public int b;
    public int c;
    public final /* synthetic */ C1EUK d;

    @Override // java.lang.Runnable
    public final void run() {
        DraweeView<GenericDraweeHierarchy> draweeViewLJII;
        if (!this.a.isFinished() && (draweeViewLJII = this.d.LJII()) != null && this.a.computeScrollOffset()) {
            int currX = this.a.getCurrX();
            int currY = this.a.getCurrY();
            this.d.f4815m.postTranslate(this.b - currX, this.c - currY);
            draweeViewLJII.invalidate();
            this.b = currX;
            this.c = currY;
            this.d.getClass();
            TimonTransmit.android_view_View_postOnAnimation(draweeViewLJII, this);
        }
    }

    public C1EUH(C1EUK c1euk, Context context) {
        this.d = c1euk;
        this.a = ScrollerCompat.create(context);
    }
}
