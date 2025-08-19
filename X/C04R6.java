package X;

import com.bytedance.android.livesdk.rxbus.RxBus;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.04R6, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04R6 implements Runnable {
    public static final C04R6 a = new C04R6();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        C1139804Rd c1139804Rd = new C1139804Rd(1, "source_for_chat_channel_panel_request_landscape");
        c1139804Rd.LJ = 1;
        RxBus.LIZJ().LIZ(c1139804Rd);
    }
}
