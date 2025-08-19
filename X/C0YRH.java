package X;

import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;

/* renamed from: X.0YRH, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YRH implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C887600Yl9 a;

    public C0YRH(C887600Yl9 c887600Yl9) {
        this.a = c887600Yl9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C874120YAt c874120YAt;
        Object obj;
        Object next;
        a0 scrollStateManager;
        C0ZHL c0zhlB0 = this.a.B0();
        if (c0zhlB0 != null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC887430Yks) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC887430Yks) {
                obj = next;
            }
            InterfaceC887430Yks interfaceC887430Yks = (InterfaceC887430Yks) obj;
            if (interfaceC887430Yks != null && (scrollStateManager = interfaceC887430Yks.getScrollStateManager()) != null) {
                scrollStateManager.LJFF();
            }
        }
    }
}
