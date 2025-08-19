package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.ss.android.ugc.aweme.discover.webview.SearchWebViewContainer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hUW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1210290hUW extends C1210310hUY implements C1IWY {
    public SearchWebViewContainer d;

    @Override // X.C1IWY
    public void Gr(ViewGroup.LayoutParams layoutParams) {
    }

    @Override // X.C1IWY
    public final void RK() {
    }

    @Override // X.C1IWY
    public void Ug() {
    }

    @Override // X.C1IWY
    public void XO() {
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public void onDestroy() {
    }

    @Override // X.C1IWY
    public void onLoadFail(String str) {
    }

    @Override // X.C1IWY
    public final void onShowLoading() {
    }

    @Override // X.C1IWY, X.InterfaceC887500Ykz
    public void onViewRecycled() {
    }

    public final SearchWebViewContainer I0() {
        SearchWebViewContainer searchWebViewContainer = this.d;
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
    public void EM(SearchWebViewContainer host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.d = host;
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
