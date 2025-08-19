package X;

import android.view.View;
import com.ss.android.ugc.aweme.specact.mesentra.MessageEntranceManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1ATc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class RunnableC2184091ATc implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ MessageEntranceManager a;

    public RunnableC2184091ATc(MessageEntranceManager messageEntranceManager) {
        this.a = messageEntranceManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View titleView;
        if (this.a.LIZIZ == null) {
            MessageEntranceManager messageEntranceManager = this.a;
            messageEntranceManager.LIZIZ = messageEntranceManager.LJIILLIIL();
        }
        C1ATV c1atv = this.a.LIZIZ;
        if (c1atv != null) {
            MessageEntranceManager messageEntranceManager2 = this.a;
            InterfaceC20638115ia interfaceC20638115ia = messageEntranceManager2.LIZ;
            if (interfaceC20638115ia != null) {
                interfaceC20638115ia.setHeaderController(c1atv);
            }
            View view = messageEntranceManager2.LIZJ;
            if (view != null) {
                c1atv.g = view;
                InterfaceC20638115ia interfaceC20638115ia2 = messageEntranceManager2.LIZ;
                View subTitleView = null;
                if (interfaceC20638115ia2 != null) {
                    titleView = interfaceC20638115ia2.getTitleView();
                } else {
                    titleView = null;
                }
                InterfaceC20638115ia interfaceC20638115ia3 = messageEntranceManager2.LIZ;
                if (interfaceC20638115ia3 != null) {
                    subTitleView = interfaceC20638115ia3.getSubTitleView();
                }
                c1atv.k = titleView;
                c1atv.l = subTitleView;
            }
        }
    }
}
