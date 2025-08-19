package X;

import com.bytedance.android.livesdk.chatroom.broadcast.utils.LinkWidgetDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0611, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0611 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ LinkWidgetDelegate a;
    public final /* synthetic */ C20993716yq b;

    public AnonymousClass0611(LinkWidgetDelegate linkWidgetDelegate, C20993716yq c20993716yq) {
        this.a = linkWidgetDelegate;
        this.b = c20993716yq;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AnonymousClass0610 anonymousClass0610 = this.a.LIZ;
        if (anonymousClass0610 != null) {
            anonymousClass0610.LLLF(this.b);
        }
    }
}
