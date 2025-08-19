package X;

import com.bytedance.android.monitorV2.listener.EventWatchTools;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1GWT, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GWT implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ EventWatchTools a;

    public C1GWT(EventWatchTools eventWatchTools) {
        this.a = eventWatchTools;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LJFF();
        EventWatchTools eventWatchTools = this.a;
        TransmitHandler transmitHandler = eventWatchTools.LIZJ;
        if (transmitHandler != null) {
            transmitHandler.postDelayed(new C1GWT(eventWatchTools), 600000L);
        }
    }
}
