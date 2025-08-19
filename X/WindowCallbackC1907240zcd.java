package X;

import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import com.bytedance.oscar.common.view.AppWindows;
import java.util.Iterator;

/* renamed from: X.0zcd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class WindowCallbackC1907240zcd implements Window.Callback {
    public final Window.Callback a;
    public final Window b;
    public final View c;

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.a.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        return this.a.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.a.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.a.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.a.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.a.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        this.a.onContentChanged();
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        return this.a.onCreatePanelMenu(i, menu);
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i) {
        return this.a.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.a.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.a.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) {
        return this.a.onMenuOpened(i, menu);
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        this.a.onPanelClosed(i, menu);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        return this.a.onPreparePanel(i, view, menu);
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.a.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return this.a.onSearchRequested(searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.a.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        this.a.onWindowFocusChanged(z);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return this.a.onWindowStartingActionMode(callback);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        return this.a.onWindowStartingActionMode(callback, i);
    }

    public final View LIZ() {
        return this.c;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        AppWindows.LJI.getClass();
        boolean zDispatchKeyEvent = this.a.dispatchKeyEvent(keyEvent);
        if (zDispatchKeyEvent) {
            Iterator<C0WT7> it = AppWindows.LIZLLL.iterator();
            while (it.hasNext()) {
                it.next().onKeyEvent(this.c, keyEvent);
            }
        } else if (keyEvent.getAction() == 1) {
            Iterator<C0WT7> it2 = AppWindows.LIZLLL.iterator();
            while (it2.hasNext()) {
                it2.next().LJII(keyEvent);
            }
        }
        return zDispatchKeyEvent;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        AppWindows appWindows = AppWindows.LJI;
        appWindows.getClass();
        if (motionEvent.getActionMasked() == 0) {
            appWindows.getClass();
            Iterator<C0WT7> it = AppWindows.LIZLLL.iterator();
            while (it.hasNext()) {
                it.next().LJIIIIZZ(motionEvent);
            }
            boolean zDispatchTouchEvent = this.a.dispatchTouchEvent(motionEvent);
            AppWindows.LJI.getClass();
            Iterator<C0WT7> it2 = AppWindows.LIZLLL.iterator();
            while (it2.hasNext()) {
                it2.next().onTouchEvent(this.b, this.c, motionEvent);
            }
            return zDispatchTouchEvent;
        }
        appWindows.getClass();
        Iterator<C0WT7> it3 = AppWindows.LIZLLL.iterator();
        while (it3.hasNext()) {
            it3.next().onTouchEvent(this.b, this.c, motionEvent);
        }
        return this.a.dispatchTouchEvent(motionEvent);
    }

    public WindowCallbackC1907240zcd(Window.Callback callback, Window window, View view) {
        this.a = callback;
        this.b = window;
        this.c = view;
    }
}
