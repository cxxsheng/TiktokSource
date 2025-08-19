package X;

import com.bytedance.android.livesdk.chatroom.room.business.message.RoomMessageObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.msg.replay.IReplayMessageManager;

/* renamed from: X.0rho, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1602930rho implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RoomMessageObserver a;

    public RunnableC1602930rho(RoomMessageObserver roomMessageObserver) {
        this.a = roomMessageObserver;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1DGN.LIZ("replay over time, end replay");
        IMessageManager iMessageManager = this.a.b;
        if (iMessageManager != null && (iMessageManager instanceof IReplayMessageManager)) {
            ((IReplayMessageManager) iMessageManager).LJIIIIZZ();
        }
        this.a.j = null;
    }
}
