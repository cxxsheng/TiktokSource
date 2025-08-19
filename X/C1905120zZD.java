package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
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
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.android.monitorV2.util.TouchUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.0zZD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1905120zZD implements Application.ActivityLifecycleCallbacks {
    public final Set<Integer> a = new HashSet();

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        LIZ(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        ((HashSet) this.a).remove(Integer.valueOf(activity.hashCode()));
    }

    public final void LIZ(Activity activity) {
        if (activity != null) {
            try {
                if (!((HashSet) this.a).contains(Integer.valueOf(activity.hashCode()))) {
                    ((HashSet) this.a).add(Integer.valueOf(activity.hashCode()));
                    Window window = activity.getWindow();
                    final Window.Callback callback = window.getCallback();
                    window.setCallback(new Window.Callback(callback) { // from class: X.0zcW
                        public final Window.Callback a;

                        @Override // android.view.Window.Callback
                        public final void onAttachedToWindow() {
                            this.a.onAttachedToWindow();
                        }

                        @Override // android.view.Window.Callback
                        public final void onContentChanged() {
                            this.a.onContentChanged();
                        }

                        @Override // android.view.Window.Callback
                        public final void onDetachedFromWindow() {
                            this.a.onDetachedFromWindow();
                        }

                        @Override // android.view.Window.Callback
                        public final boolean onSearchRequested() {
                            return this.a.onSearchRequested();
                        }

                        {
                            this.a = callback;
                        }

                        @Override // android.view.Window.Callback
                        public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
                            return this.a.dispatchGenericMotionEvent(motionEvent);
                        }

                        @Override // android.view.Window.Callback
                        public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
                            return this.a.dispatchKeyEvent(keyEvent);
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
                        public final View onCreatePanelView(int i) {
                            return this.a.onCreatePanelView(i);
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
                        public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback2) {
                            return this.a.onWindowStartingActionMode(callback2);
                        }

                        @Override // android.view.Window.Callback
                        public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
                            TouchUtil.touch(motionEvent);
                            return this.a.dispatchTouchEvent(motionEvent);
                        }

                        @Override // android.view.Window.Callback
                        public final boolean onCreatePanelMenu(int i, Menu menu) {
                            return this.a.onCreatePanelMenu(i, menu);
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
                        public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback2, int i) {
                            return this.a.onWindowStartingActionMode(callback2, i);
                        }

                        @Override // android.view.Window.Callback
                        public final boolean onPreparePanel(int i, View view, Menu menu) {
                            return this.a.onPreparePanel(i, view, menu);
                        }
                    });
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.mon1.hyb44", "wrawical1", "java/lang/Exception", ProfileManager.VERSION);
                ExceptionUtil.handleException(e);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        LIZ(activity);
    }
}
