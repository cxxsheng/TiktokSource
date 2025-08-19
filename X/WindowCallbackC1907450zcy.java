package X;

import android.os.SystemClock;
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
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCalculator;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zcy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class WindowCallbackC1907450zcy implements Window.Callback {
    public final CopyOnWriteArrayList<FmpCalculator> a;
    public final int b;
    public final Window.Callback c;

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.c.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        this.c.onContentChanged();
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.c.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        Iterator<FmpCalculator> it = this.a.iterator();
        while (it.hasNext()) {
            FmpCalculator next = it.next();
            ((LinkedHashMap) next.LJJIIJZLJL).clear();
            ViewTreeObserverOnPreDrawListenerC1907480zd1 viewTreeObserverOnPreDrawListenerC1907480zd1 = next.LJJIIZ;
            if (viewTreeObserverOnPreDrawListenerC1907480zd1 != null) {
                ViewTreeObserver viewTreeObserver = next.LJJJI.getViewTreeObserver();
                Intrinsics.checkNotNullExpressionValue(viewTreeObserver, "viewTreeObserver");
                if (viewTreeObserver.isAlive()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, viewTreeObserverOnPreDrawListenerC1907480zd1);
                }
            }
        }
        this.a.clear();
        Lazy lazy = FmpCalculator.LJJJJZ;
        FmpCalculator.LJJJLIIL.remove(this.b);
        this.c.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.c.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.c.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        return this.c.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.c.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.c.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.c.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.c.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i) {
        return this.c.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return this.c.onSearchRequested(searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.c.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        this.c.onWindowFocusChanged(z);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return this.c.onWindowStartingActionMode(callback);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        FmpCallback fmpCallback;
        Iterator<FmpCalculator> it = this.a.iterator();
        while (it.hasNext()) {
            FmpCalculator next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "this");
            synchronized (next) {
                if (!next.LJIIJJI && (fmpCallback = next.LJIIIIZZ) != null && fmpCallback.canStartCalculate()) {
                    FmpCallback.Type type = FmpCallback.Type.Touch;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (!next.LJIIJJI) {
                        next.LJIIJJI = true;
                        long j = next.LJJJJ;
                        next.LIZJ = jElapsedRealtime - j;
                        next.LJIIZILJ(type, jElapsedRealtime - j, jElapsedRealtime);
                    }
                    next.stopMonitorFmp();
                }
            }
        }
        return this.c.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        return this.c.onCreatePanelMenu(i, menu);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return this.c.onMenuItemSelected(i, item);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        return this.c.onMenuOpened(i, menu);
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        this.c.onPanelClosed(i, menu);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        return this.c.onWindowStartingActionMode(callback, i);
    }

    public WindowCallbackC1907450zcy(int i, Window.Callback originCallback) {
        Intrinsics.checkNotNullParameter(originCallback, "originCallback");
        this.b = i;
        this.c = originCallback;
        this.a = new CopyOnWriteArrayList<>();
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        return this.c.onPreparePanel(i, view, menu);
    }
}
