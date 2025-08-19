package X;

import X.C1734720v8N;
import android.view.LayoutInflater;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.SoftInputResizeFuncLayoutView;

/* renamed from: X.0uiY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractViewOnAttachStateChangeListenerC1718710uiY<P extends C1734720v8N> extends C0MXZ implements View.OnAttachStateChangeListener {
    public View b;

    public abstract int LJIIL();

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }

    public AbstractViewOnAttachStateChangeListenerC1718710uiY(SoftInputResizeFuncLayoutView softInputResizeFuncLayoutView) {
        if (this.b == null) {
            this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(softInputResizeFuncLayoutView.getContext()), LJIIL(), softInputResizeFuncLayoutView, false);
        }
        this.b.addOnAttachStateChangeListener(this);
    }
}
