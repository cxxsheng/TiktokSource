package X;

import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.homepage.ui.view.MainTabStripScrollView;

/* renamed from: X.1BWe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC2210371BWe implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ MainTabStripScrollView a;
    public final /* synthetic */ View b;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int width;
        MainTabStripScrollView mainTabStripScrollView = this.a;
        View view = this.b;
        if (view != null && view.getVisibility() == 0) {
            width = this.a.getWidth();
        } else {
            width = this.a.getWidth() - this.a.l;
        }
        mainTabStripScrollView.p = width;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.b.getViewTreeObserver(), this);
    }

    public ViewTreeObserverOnGlobalLayoutListenerC2210371BWe(MainTabStripScrollView mainTabStripScrollView, View view) {
        this.a = mainTabStripScrollView;
        this.b = view;
    }
}
