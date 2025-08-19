package X;

import com.ss.android.ugc.aweme.filter.view.internal.main.FilterListView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0lNe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class RunnableC1359790lNe implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ FilterListView a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public RunnableC1359790lNe(FilterListView filterListView, int i, int i2) {
        this.a = filterListView;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FilterListView filterListView = this.a;
        int i = this.b;
        int i2 = this.c + 1;
        if (filterListView.LIZ.getWidth() == 0 && i2 < 3) {
            TimonTransmit.android_view_View_post(filterListView.LIZ, new RunnableC1359790lNe(filterListView, i, i2));
        } else {
            filterListView.LIZ.scrollToPosition(i);
        }
    }
}
