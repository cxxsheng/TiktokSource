package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0LX4, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LX4 {
    public static void LIZ(final InterfaceC2150508Nw interfaceC2150508Nw, final int i) {
        if (interfaceC2150508Nw == null) {
            return;
        }
        C527320KfP.LIZ().post(new Runnable() { // from class: X.08U3
            public CallbackRunnable _d_p;
            public final /* synthetic */ Object c = null;

            @Override // java.lang.Runnable
            public final void run() {
                interfaceC2150508Nw.onResult(i, this.c);
            }
        });
    }
}
