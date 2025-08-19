package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0617, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0617 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AnonymousClass0614 a;
    public final /* synthetic */ IRoom b;

    public AnonymousClass0617(AnonymousClass0614 anonymousClass0614, IRoom iRoom) {
        this.a = anonymousClass0614;
        this.b = iRoom;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AnonymousClass0610 anonymousClass0610 = this.a.a;
        if (anonymousClass0610 != null) {
            anonymousClass0610.LLL(this.b);
        }
    }
}
