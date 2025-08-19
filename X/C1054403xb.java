package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.presenter.BaseAiPauseMiddlePresenter;

/* renamed from: X.03xb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1054403xb extends BaseAiPauseMiddlePresenter {
    public View b;
    public int c;
    public final ViewTreeObserverOnGlobalLayoutListenerC1054503xc d = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.03xc
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            NextLiveData<Boolean> nextLiveData;
            NextLiveData<Boolean> nextLiveData2;
            C1054403xb c1054403xb = this.a;
            c1054403xb.getClass();
            Rect rect = new Rect();
            View view = c1054403xb.b;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(view, rect);
            }
            int i = rect.bottom;
            int i2 = c1054403xb.c;
            if (i2 == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("previousVisibleHeight is 0, set previousVisibleHeight to visibleHeight:");
                sb.append(i);
                C1200500hEj.LIZIZ("HandleInputKeyboardShowPresenter", StringBuilderCache.release(sb));
                c1054403xb.c = i;
                return;
            }
            if (i2 == i) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("previousVisibleHeight == visibleHeight, previousVisibleHeight:");
                sb2.append(i2);
                sb2.append(" visibleHeight:");
                sb2.append(i);
                C1200500hEj.LIZIZ("HandleInputKeyboardShowPresenter", StringBuilderCache.release(sb2));
                return;
            }
            int i3 = i2 - i;
            if (i3 > 200) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("previousVisibleHeight - visibleHeight > 200, 展示键盘，previousVisibleHeight:");
                sb3.append(i2);
                sb3.append(" visibleHeight:");
                sb3.append(i);
                C1200500hEj.LIZIZ("HandleInputKeyboardShowPresenter", StringBuilderCache.release(sb3));
                View view2 = c1054403xb.b;
                if (view2 != null) {
                    view2.setPadding(0, 0, 0, i3);
                }
                C1201600hGV c1201600hGVT = c1054403xb.T();
                if (c1201600hGVT != null && (nextLiveData2 = c1201600hGVT.f3059m) != null) {
                    nextLiveData2.setValue(Boolean.TRUE);
                }
                c1054403xb.c = i;
                return;
            }
            if (i - i2 <= 200) {
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("visibleHeight - previousVisibleHeight > 200, 收起键盘，previousVisibleHeight:");
            sb4.append(i2);
            sb4.append(" visibleHeight:");
            sb4.append(i);
            C1200500hEj.LIZIZ("HandleInputKeyboardShowPresenter", StringBuilderCache.release(sb4));
            View view3 = c1054403xb.b;
            if (view3 != null) {
                view3.setPadding(0, 0, 0, 0);
            }
            C1201600hGV c1201600hGVT2 = c1054403xb.T();
            if (c1201600hGVT2 != null && (nextLiveData = c1201600hGVT2.f3059m) != null) {
                nextLiveData.setValue(Boolean.FALSE);
            }
            c1054403xb.c = i;
        }
    };

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        ViewTreeObserver viewTreeObserver;
        View view = this.b;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.d);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        View viewRootView;
        ViewTreeObserver viewTreeObserver;
        QUIManager uiManager = getQContext().getUiManager();
        if (uiManager != null) {
            viewRootView = uiManager.rootView();
        } else {
            viewRootView = null;
        }
        this.b = viewRootView;
        if (viewRootView != null && (viewTreeObserver = viewRootView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.d);
        }
    }
}
