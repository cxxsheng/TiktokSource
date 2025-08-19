package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;

/* renamed from: X.0nn7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class RunnableC1452460nn7 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1452290nmq a;

    public RunnableC1452460nn7(C1452290nmq c1452290nmq) {
        this.a = c1452290nmq;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zLJI;
        LinkedHashMap<String, InterfaceC1452640nnP> linkedHashMap;
        InterfaceC1452640nnP interfaceC1452640nnP;
        C1452540nnF c1452540nnF = this.a.d;
        if (c1452540nnF != null && (linkedHashMap = c1452540nnF.LJI) != null && (interfaceC1452640nnP = linkedHashMap.get("msg_view")) != null) {
            zLJI = interfaceC1452640nnP.LJI();
        } else {
            zLJI = false;
        }
        this.a.LJIJI(!zLJI);
    }
}
