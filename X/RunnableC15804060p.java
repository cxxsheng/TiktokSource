package X;

import com.bytedance.android.livesdk.chatroom.broadcast.utils.LinkWidgetDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.060p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class RunnableC15804060p implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ LinkWidgetDelegate a;
    public final /* synthetic */ String b;

    public RunnableC15804060p(LinkWidgetDelegate linkWidgetDelegate, String str) {
        this.a = linkWidgetDelegate;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AnonymousClass0610 anonymousClass0610 = this.a.LIZ;
        if (anonymousClass0610 != null) {
            anonymousClass0610.onSei(this.b);
        }
    }
}
