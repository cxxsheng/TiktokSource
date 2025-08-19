package X;

import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;

/* renamed from: X.1Cn7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC2244981Cn7 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ View b;
    public final /* synthetic */ AbstractC2244971Cn6 c;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (this.a.getMeasuredHeight() <= 0) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.b.getViewTreeObserver(), this);
        this.c.LJII(this.b);
    }

    public ViewTreeObserverOnGlobalLayoutListenerC2244981Cn7(View view, View view2, AbstractC2244971Cn6 abstractC2244971Cn6) {
        this.a = view;
        this.b = view2;
        this.c = abstractC2244971Cn6;
    }
}
