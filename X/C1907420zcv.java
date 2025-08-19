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
import androidx.fragment.app.Fragment;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zcv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1907420zcv {
    public final Window LIZ;
    public final int LIZIZ;
    public final WeakReference<Fragment> LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public InterfaceC1907430zcw LJFF;
    public Window.Callback LJI;
    public int LJII;

    public C1907420zcv(Window window) {
        Intrinsics.checkNotNullParameter(window, "window");
        this.LIZ = window;
        this.LIZIZ = 20;
        this.LIZJ = null;
        final Window.Callback callback = window.getCallback();
        this.LJI = callback;
        window.setCallback(new Window.Callback() { // from class: X.0zcu
            @Override // android.view.Window.Callback
            public final void onAttachedToWindow() {
                callback.onAttachedToWindow();
            }

            @Override // android.view.Window.Callback
            public final void onContentChanged() {
                callback.onContentChanged();
            }

            @Override // android.view.Window.Callback
            public final void onDetachedFromWindow() {
                callback.onDetachedFromWindow();
            }

            @Override // android.view.Window.Callback
            public final boolean onSearchRequested() {
                return callback.onSearchRequested();
            }

            @Override // android.view.Window.Callback
            public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
                return callback.dispatchGenericMotionEvent(motionEvent);
            }

            @Override // android.view.Window.Callback
            public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
                return callback.dispatchKeyShortcutEvent(keyEvent);
            }

            @Override // android.view.Window.Callback
            public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
                return callback.dispatchPopulateAccessibilityEvent(accessibilityEvent);
            }

            @Override // android.view.Window.Callback
            public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
                return callback.dispatchTrackballEvent(motionEvent);
            }

            @Override // android.view.Window.Callback
            public final void onActionModeFinished(ActionMode actionMode) {
                callback.onActionModeFinished(actionMode);
            }

            @Override // android.view.Window.Callback
            public final void onActionModeStarted(ActionMode actionMode) {
                callback.onActionModeStarted(actionMode);
            }

            @Override // android.view.Window.Callback
            public final View onCreatePanelView(int i) {
                return callback.onCreatePanelView(i);
            }

            @Override // android.view.Window.Callback
            public final boolean onSearchRequested(SearchEvent searchEvent) {
                return callback.onSearchRequested(searchEvent);
            }

            @Override // android.view.Window.Callback
            public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
                callback.onWindowAttributesChanged(layoutParams);
            }

            @Override // android.view.Window.Callback
            public final void onWindowFocusChanged(boolean z) {
                callback.onWindowFocusChanged(z);
            }

            @Override // android.view.Window.Callback
            public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback2) {
                return callback.onWindowStartingActionMode(callback2);
            }

            @Override // android.view.Window.Callback
            public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
                InterfaceC1907430zcw interfaceC1907430zcw;
                WeakReference<Fragment> weakReference = this.a.LIZJ;
                if (weakReference != null && weakReference.get() != null && (interfaceC1907430zcw = this.a.LJFF) != null) {
                    interfaceC1907430zcw.LIZJ();
                }
                return callback.dispatchKeyEvent(keyEvent);
            }

            @Override // android.view.Window.Callback
            public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
                if (motionEvent != null) {
                    C1907420zcv c1907420zcv = this.a;
                    if (!c1907420zcv.LIZLLL || !c1907420zcv.LJ) {
                        int actionMasked = motionEvent.getActionMasked();
                        if (actionMasked != 0) {
                            if (actionMasked == 2) {
                                int iAbs = Math.abs(((int) motionEvent.getY()) - this.a.LJII);
                                C1907420zcv c1907420zcv2 = this.a;
                                if (iAbs > c1907420zcv2.LIZIZ) {
                                    InterfaceC1907430zcw interfaceC1907430zcw = c1907420zcv2.LJFF;
                                    if (interfaceC1907430zcw != null) {
                                        interfaceC1907430zcw.LIZ();
                                    }
                                    this.a.LJ = true;
                                }
                            }
                        } else {
                            this.a.LJII = (int) motionEvent.getY();
                            InterfaceC1907430zcw interfaceC1907430zcw2 = this.a.LJFF;
                            if (interfaceC1907430zcw2 != null) {
                                interfaceC1907430zcw2.LIZIZ();
                            }
                            this.a.LIZLLL = true;
                        }
                    }
                }
                return callback.dispatchTouchEvent(motionEvent);
            }

            @Override // android.view.Window.Callback
            public final boolean onCreatePanelMenu(int i, Menu menu) {
                Intrinsics.checkNotNullParameter(menu, "menu");
                return callback.onCreatePanelMenu(i, menu);
            }

            @Override // android.view.Window.Callback
            public final boolean onMenuItemSelected(int i, MenuItem item) {
                Intrinsics.checkNotNullParameter(item, "item");
                return callback.onMenuItemSelected(i, item);
            }

            @Override // android.view.Window.Callback
            public final boolean onMenuOpened(int i, Menu menu) {
                Intrinsics.checkNotNullParameter(menu, "menu");
                return callback.onMenuOpened(i, menu);
            }

            @Override // android.view.Window.Callback
            public final void onPanelClosed(int i, Menu menu) {
                Intrinsics.checkNotNullParameter(menu, "menu");
                callback.onPanelClosed(i, menu);
            }

            @Override // android.view.Window.Callback
            public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback2, int i) {
                return callback.onWindowStartingActionMode(callback2, i);
            }

            @Override // android.view.Window.Callback
            public final boolean onPreparePanel(int i, View view, Menu menu) {
                Intrinsics.checkNotNullParameter(menu, "menu");
                return callback.onPreparePanel(i, view, menu);
            }
        });
        this.LJII = -1;
    }
}
