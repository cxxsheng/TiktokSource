package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.ss.android.ugc.aweme.discover.webview.SearchWebViewContainer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hUX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1210300hUX implements C1IWY {
    public SearchWebViewContainer a;

    @Override // X.C1IWY
    public void Gr(ViewGroup.LayoutParams layoutParams) {
    }

    @Override // X.C1IWY
    public void RK() {
    }

    @Override // X.C1IWY
    public void Ug() {
    }

    @Override // X.C1IWY
    public final void XO() {
    }

    @Override // X.C1IWY
    public void onDestroy() {
    }

    @Override // X.C1IWY
    public void onLoadFail(String str) {
    }

    @Override // X.C1IWY
    public void onShowLoading() {
    }

    @Override // X.C1IWY, X.InterfaceC887500Ykz
    public void onViewRecycled() {
    }

    public final SearchWebViewContainer LIZ() {
        SearchWebViewContainer searchWebViewContainer = this.a;
        if (searchWebViewContainer != null) {
            return searchWebViewContainer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("host");
        return null;
    }

    @Override // X.C1IWY
    public void onReceivedFeEvent(Js2NativeEvent js2NativeEvent) {
        C1210320hUZ.onReceivedFeEvent(this, js2NativeEvent);
    }

    @Override // X.C1IWY
    public final void EM(SearchWebViewContainer host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.a = host;
    }

    @Override // X.C1IWY, android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    @Override // X.C1IWY, android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }
}
