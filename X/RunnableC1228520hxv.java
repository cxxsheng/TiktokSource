package X;

import android.view.TouchDelegate;
import android.view.View;
import com.ss.android.ugc.aweme.search.utils.SearchTouchDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0hxv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class RunnableC1228520hxv implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SearchTouchDelegate a;

    @Override // java.lang.Runnable
    public final void run() {
        TouchDelegate touchDelegate;
        C1228510hxu c1228510hxu;
        TouchDelegate touchDelegate2;
        View view = this.a.LIZIZ;
        if (view != null) {
            touchDelegate = view.getTouchDelegate();
        } else {
            touchDelegate = null;
        }
        if ((touchDelegate instanceof C1228510hxu) && (c1228510hxu = (C1228510hxu) touchDelegate) != null && (touchDelegate2 = this.a.LIZ) != null) {
            c1228510hxu.LIZ.remove(touchDelegate2);
            c1228510hxu.LIZIZ.remove(touchDelegate2);
        }
        SearchTouchDelegate searchTouchDelegate = this.a;
        searchTouchDelegate.LIZ = null;
        searchTouchDelegate.LIZLLL = null;
    }

    public RunnableC1228520hxv(SearchTouchDelegate searchTouchDelegate) {
        this.a = searchTouchDelegate;
    }
}
