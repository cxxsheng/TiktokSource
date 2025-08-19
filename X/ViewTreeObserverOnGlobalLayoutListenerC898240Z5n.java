package X;

import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.discover.ui.SearchFragment;

/* renamed from: X.0Z5n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC898240Z5n implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ SearchFragment<Object> a;
    public final /* synthetic */ RecyclerView b;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (this.a.getUserVisibleHintCompat() && this.a.tW(this.b)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.b.getViewTreeObserver(), this);
        }
    }

    public ViewTreeObserverOnGlobalLayoutListenerC898240Z5n(SearchFragment<Object> searchFragment, RecyclerView recyclerView) {
        this.a = searchFragment;
        this.b = recyclerView;
    }
}
