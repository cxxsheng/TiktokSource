package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.ss.android.ugc.aweme.discover.webview.SearchWebViewContainer;

/* renamed from: X.1IWY, reason: invalid class name */
/* loaded from: classes50.dex */
public interface C1IWY extends View.OnAttachStateChangeListener, InterfaceC887500Ykz {
    void EM(SearchWebViewContainer searchWebViewContainer);

    void Gr(ViewGroup.LayoutParams layoutParams);

    void RK();

    void Ug();

    void XO();

    void onDestroy();

    void onLoadFail(String str);

    void onReceivedFeEvent(Js2NativeEvent js2NativeEvent);

    void onShowLoading();

    @Override // android.view.View.OnAttachStateChangeListener
    void onViewAttachedToWindow(View view);

    @Override // android.view.View.OnAttachStateChangeListener
    void onViewDetachedFromWindow(View view);

    void onViewRecycled();
}
