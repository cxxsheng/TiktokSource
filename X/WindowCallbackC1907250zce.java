package X;

import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.hook.window.AppWindows;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class WindowCallbackC1907250zce implements Window.Callback {
    public final Window.Callback a;
    public final Window b;
    public final View c;
    public final Window.Callback d;
    public boolean e;
    public final /* synthetic */ AppWindows f;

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
    public final boolean onCreatePanelMenu(int i, Menu p1) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        return this.a.onCreatePanelMenu(i, p1);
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
    public final boolean onMenuItemSelected(int i, MenuItem p1) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        return this.a.onMenuItemSelected(i, p1);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu p1) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        return this.a.onMenuOpened(i, p1);
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, Menu p1) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.a.onPanelClosed(i, p1);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu p2) {
        Intrinsics.checkNotNullParameter(p2, "p2");
        return this.a.onPreparePanel(i, view, p2);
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

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<InterfaceC564100Lxd> it = this.f.LJI.iterator();
        while (it.hasNext()) {
            it.next().onKeyEvent(this.b, this.c, event);
        }
        try {
            return this.a.dispatchKeyEvent(event);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.hoo.wi.app31", "dis2ke", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
            return false;
        }
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent event) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zDispatchTouchEvent = false;
        if (this.f.LJIIIIZZ) {
            if (this.d != null) {
                if (event.getAction() == 0) {
                    View view = this.c;
                    if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                        AppWindows appWindows = this.f;
                        int childCount = viewGroup.getChildCount();
                        for (int i = 0; i < childCount; i++) {
                            View childAt = viewGroup.getChildAt(i);
                            Intrinsics.checkNotNull(childAt);
                            appWindows.getClass();
                            int[] iArr = new int[2];
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(childAt, iArr);
                            int i2 = iArr[0];
                            int i3 = iArr[1];
                            if (event.getX() >= i2 && event.getX() <= i2 + childAt.getWidth() && event.getY() >= i3 && event.getY() <= i3 + childAt.getHeight()) {
                                this.e = true;
                            }
                        }
                    }
                }
                if (this.e) {
                    Window.Callback callback = this.d;
                    Intrinsics.checkNotNull(callback);
                    return callback.dispatchTouchEvent(event);
                }
                if (event.getAction() == 1 || event.getAction() == 3) {
                    this.e = false;
                }
            }
            Iterator<InterfaceC564100Lxd> it = this.f.LJI.iterator();
            while (it.hasNext()) {
                it.next().onTouchEvent(this.b, this.c, event);
            }
        }
        try {
            zDispatchTouchEvent = this.a.dispatchTouchEvent(event);
            return zDispatchTouchEvent;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.hoo.wi.app31", "dis2toe", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
            return zDispatchTouchEvent;
        }
    }

    public WindowCallbackC1907250zce(AppWindows appWindows, Window.Callback origin, Window window, View rootView) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.f = appWindows;
        this.a = origin;
        this.b = window;
        this.c = rootView;
        if (appWindows.LJ.getValue() != null) {
            Class cls = (Class) appWindows.LJ.getValue();
            Intrinsics.checkNotNull(cls);
            if (cls.isAssignableFrom(origin.getClass())) {
                try {
                    Class cls2 = (Class) appWindows.LJ.getValue();
                    Intrinsics.checkNotNull(cls2);
                    Field declaredField = cls2.getDeclaredField("mWrapped");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(origin);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.view.Window.Callback");
                    this.d = (Window.Callback) obj;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.hoo.wi.app31", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                    th.getMessage();
                }
            }
        }
    }
}
