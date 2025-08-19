package X;

import com.ss.android.ugc.aweme.search.components.media.SearchVideoListenerDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Set;

/* renamed from: X.0Y3A, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y3A implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SearchVideoListenerDelegate a;
    public final /* synthetic */ C0Y3F b;

    public C0Y3A(SearchVideoListenerDelegate searchVideoListenerDelegate, C0Y3F c0y3f) {
        this.a = searchVideoListenerDelegate;
        this.b = c0y3f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SearchVideoListenerDelegate searchVideoListenerDelegate = this.a;
        C0Y3F c0y3f = this.b;
        if (searchVideoListenerDelegate.f) {
            ((Set) searchVideoListenerDelegate.e.getValue()).add(c0y3f);
        } else {
            searchVideoListenerDelegate.LIZIZ().remove(c0y3f);
        }
    }
}
