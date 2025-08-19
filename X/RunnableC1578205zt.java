package X;

import com.bytedance.android.livesdk.chatroom.broadcast.utils.LinkWidgetDelegate;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.05zt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class RunnableC1578205zt implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ LinkWidgetDelegate a;
    public final /* synthetic */ Room b;

    public RunnableC1578205zt(LinkWidgetDelegate linkWidgetDelegate, Room room) {
        this.a = linkWidgetDelegate;
        this.b = room;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AnonymousClass0610 anonymousClass0610 = this.a.LIZ;
        if (anonymousClass0610 != null) {
            anonymousClass0610.LLL(this.b);
        }
    }
}
