package X;

import android.view.View;
import com.bytedance.android.shopping.yata.biz.popup.behavior.SheetBaseBehavior;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import t.TimonTransmit;

/* renamed from: X.0E2x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class RunnableC362480E2x implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ViewOnClickListenerC362470E2w a;

    public RunnableC362480E2x(ViewOnClickListenerC362470E2w viewOnClickListenerC362470E2w) {
        this.a = viewOnClickListenerC362470E2w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C362460E2v c362460E2v = this.a.c;
        if (c362460E2v != null) {
            InterfaceC362440E2t interfaceC362440E2t = c362460E2v.LJ;
            if (interfaceC362440E2t != null) {
                interfaceC362440E2t.LIZJ(c362460E2v);
            }
            Iterator<C0E32> it = c362460E2v.LJFF.iterator();
            while (it.hasNext()) {
                it.next().LIZJ(c362460E2v);
            }
        }
        SheetBaseBehavior<?> sheetBaseBehavior = this.a.g;
        if (sheetBaseBehavior != null) {
            sheetBaseBehavior.setState(5);
        }
        this.a.LJ(true);
        final ViewOnClickListenerC362470E2w viewOnClickListenerC362470E2w = this.a;
        View view = viewOnClickListenerC362470E2w.e;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0E33
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SheetBaseBehavior<?> sheetBaseBehavior2 = viewOnClickListenerC362470E2w.g;
                    if (sheetBaseBehavior2 != null) {
                        sheetBaseBehavior2.setState(3);
                        if (!sheetBaseBehavior2.c) {
                            sheetBaseBehavior2.setState(4);
                        }
                    }
                }
            });
        }
    }
}
