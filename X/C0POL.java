package X;

import com.bytedance.android.live.liveinteract.revenue.game.LinkMicGameWidget;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0POL, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0POL implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ LinkMicGameWidget a;

    public C0POL(LinkMicGameWidget linkMicGameWidget) {
        this.a = linkMicGameWidget;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.uh(true);
    }
}
