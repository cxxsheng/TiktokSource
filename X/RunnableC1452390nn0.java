package X;

import com.bytedance.android.live.broadcast.bgbroadcast.game.window.LiveGameMsgFloatWindow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0nn0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class RunnableC1452390nn0 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ LiveGameMsgFloatWindow a;

    public RunnableC1452390nn0(LiveGameMsgFloatWindow liveGameMsgFloatWindow) {
        this.a = liveGameMsgFloatWindow;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1457430nv8 c1457430nv8;
        this.a.getClass();
        if (!LiveGameMsgFloatWindow.LJIJ() && (c1457430nv8 = this.a.i) != null) {
            c1457430nv8.setState(2);
        }
        if (this.a.LJIL()) {
            this.a.LJJIFFI(null);
            return;
        }
        C1452540nnF c1452540nnF = this.a.c;
        if (c1452540nnF == null) {
            return;
        }
        c1452540nnF.LJFF(null);
    }
}
