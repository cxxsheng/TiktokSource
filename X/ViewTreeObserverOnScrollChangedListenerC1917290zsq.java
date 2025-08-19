package X;

import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import com.GlobalProxyLancet;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zsq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class ViewTreeObserverOnScrollChangedListenerC1917290zsq extends AbstractViewTreeObserverOnWindowAttachListenerC1917280zsp<View> implements ViewTreeObserver.OnScrollChangedListener {
    public final TransmitHandler e;
    public boolean f;
    public final RunnableC1917370zsy g;

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        LIZIZ();
    }

    @Override // X.AbstractViewTreeObserverOnWindowAttachListenerC1917280zsp
    public final void LIZ() {
        super.LIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(this.a.getViewTreeObserver(), this);
        LIZJ();
    }

    @Override // X.AbstractViewTreeObserverOnWindowAttachListenerC1917280zsp
    public final void LIZJ() {
        if (this.d) {
            HostServiceUtilsKt.LJJ().LIZJ();
        }
        super.LIZJ();
        QmiHandler.removeCallbacks2(this.e, this.g);
        this.f = false;
    }

    @Override // X.AbstractViewTreeObserverOnWindowAttachListenerC1917280zsp
    public final void LIZIZ() {
        if (!this.f) {
            return;
        }
        if (!this.d) {
            HostServiceUtilsKt.LJJ().LIZLLL();
        }
        super.LIZIZ();
        QmiHandler.removeCallbacks2(this.e, this.g);
        this.e.postDelayed(this.g, 100L);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0zsy] */
    public ViewTreeObserverOnScrollChangedListenerC1917290zsq(Window window, View view, String page) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(window, "window");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(page);
        sb.append("_scroll");
        super(view, StringBuilderCache.release(sb));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ScrollFpsMonitor_<init>_handler");
        this.e = transmitHandler;
        this.g = new Runnable() { // from class: X.0zsy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZJ();
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(view.getViewTreeObserver(), this);
        final Window.Callback callback = window.getCallback();
        if (callback != null && !(callback instanceof WindowCallbackC1907310zck)) {
            window.setCallback(new Window.Callback(this, callback) { // from class: X.0zck
                public final ViewTreeObserverOnScrollChangedListenerC1917290zsq a;
                public final Window.Callback b;

                @Override // android.view.Window.Callback
                public final void onAttachedToWindow() {
                    this.b.onAttachedToWindow();
                }

                @Override // android.view.Window.Callback
                public final void onContentChanged() {
                    this.b.onContentChanged();
                }

                @Override // android.view.Window.Callback
                public final void onDetachedFromWindow() {
                    this.b.onDetachedFromWindow();
                }

                @Override // android.view.Window.Callback
                public final boolean onSearchRequested() {
                    return this.b.onSearchRequested();
                }

                @Override // android.view.Window.Callback
                public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
                    return this.b.dispatchGenericMotionEvent(motionEvent);
                }

                @Override // android.view.Window.Callback
                public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
                    return this.b.dispatchKeyEvent(keyEvent);
                }

                @Override // android.view.Window.Callback
                public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
                    return this.b.dispatchKeyShortcutEvent(keyEvent);
                }

                @Override // android.view.Window.Callback
                public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
                    return this.b.dispatchPopulateAccessibilityEvent(accessibilityEvent);
                }

                @Override // android.view.Window.Callback
                public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
                    return this.b.dispatchTrackballEvent(motionEvent);
                }

                @Override // android.view.Window.Callback
                public final void onActionModeFinished(ActionMode actionMode) {
                    this.b.onActionModeFinished(actionMode);
                }

                @Override // android.view.Window.Callback
                public final void onActionModeStarted(ActionMode actionMode) {
                    this.b.onActionModeStarted(actionMode);
                }

                @Override // android.view.Window.Callback
                public final View onCreatePanelView(int i) {
                    return this.b.onCreatePanelView(i);
                }

                @Override // android.view.Window.Callback
                public final boolean onSearchRequested(SearchEvent searchEvent) {
                    return this.b.onSearchRequested(searchEvent);
                }

                @Override // android.view.Window.Callback
                public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
                    this.b.onWindowAttributesChanged(layoutParams);
                }

                @Override // android.view.Window.Callback
                public final void onWindowFocusChanged(boolean z) {
                    this.b.onWindowFocusChanged(z);
                }

                @Override // android.view.Window.Callback
                public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback2) {
                    return this.b.onWindowStartingActionMode(callback2);
                }

                @Override // android.view.Window.Callback
                public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
                    this.a.f = true;
                    return this.b.dispatchTouchEvent(motionEvent);
                }

                @Override // android.view.Window.Callback
                public final boolean onCreatePanelMenu(int i, Menu menu) {
                    Intrinsics.checkNotNullParameter(menu, "menu");
                    return this.b.onCreatePanelMenu(i, menu);
                }

                @Override // android.view.Window.Callback
                public final boolean onMenuItemSelected(int i, MenuItem item) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    return this.b.onMenuItemSelected(i, item);
                }

                @Override // android.view.Window.Callback
                public final boolean onMenuOpened(int i, Menu menu) {
                    Intrinsics.checkNotNullParameter(menu, "menu");
                    return this.b.onMenuOpened(i, menu);
                }

                @Override // android.view.Window.Callback
                public final void onPanelClosed(int i, Menu menu) {
                    Intrinsics.checkNotNullParameter(menu, "menu");
                    this.b.onPanelClosed(i, menu);
                }

                @Override // android.view.Window.Callback
                public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback2, int i) {
                    return this.b.onWindowStartingActionMode(callback2, i);
                }

                {
                    Intrinsics.checkNotNullParameter(this, "scrollFpsMonitor");
                    Intrinsics.checkNotNullParameter(callback, "originCallback");
                    this.a = this;
                    this.b = callback;
                }

                @Override // android.view.Window.Callback
                public final boolean onPreparePanel(int i, View view2, Menu menu) {
                    Intrinsics.checkNotNullParameter(menu, "menu");
                    return this.b.onPreparePanel(i, view2, menu);
                }
            });
        }
    }
}
