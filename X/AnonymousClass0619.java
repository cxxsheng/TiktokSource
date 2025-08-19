package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0619, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0619 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AnonymousClass0614 a;
    public final /* synthetic */ String b;

    public AnonymousClass0619(AnonymousClass0614 anonymousClass0614, String str) {
        this.a = anonymousClass0614;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AnonymousClass0610 anonymousClass0610 = this.a.a;
        if (anonymousClass0610 != null) {
            anonymousClass0610.onSei(this.b);
        }
    }
}
