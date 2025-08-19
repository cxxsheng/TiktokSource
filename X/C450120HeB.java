package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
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
import com.bytedance.common.device.DeviceKeyReceiver;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.event.sync.UserExitsReason;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.ref.WeakReference;
import java.util.Observable;
import java.util.Observer;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HeB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C450120HeB extends AbstractC450020He1 implements Application.ActivityLifecycleCallbacks, Observer {
    public boolean c;
    public UserExitsReason d;
    public WeakReference<Activity> e;

    @Override // X.AbstractC450020He1
    public final String LJJ() {
        return "user_exits";
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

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
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onActivityStarted]activity:");
        sb.append(activity);
        C0HZA.LIZIZ("UserExitsSignalReporter", StringBuilderCache.release(sb));
    }

    public final void LJJIIJ(final Activity activity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[proxyWindowCallback]activity:");
        sb.append(activity);
        sb.append(" window:");
        sb.append(activity.getWindow());
        C0HZA.LIZIZ("UserExitsSignalReporter", StringBuilderCache.release(sb));
        if (activity.getWindow() != null) {
            final Window.Callback callback = activity.getWindow().getCallback();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[proxyWindowCallback]callback:");
            sb2.append(callback);
            C0HZA.LIZIZ("UserExitsSignalReporter", StringBuilderCache.release(sb2));
            activity.getWindow().setCallback(new Window.Callback(callback, activity) { // from class: X.0zci
                public final Window.Callback a;
                public final Activity b;

                @Override // android.view.Window.Callback
                public final void onAttachedToWindow() {
                    Window.Callback callback2 = this.a;
                    if (callback2 != null) {
                        callback2.onAttachedToWindow();
                    }
                }

                @Override // android.view.Window.Callback
                public final void onContentChanged() {
                    Window.Callback callback2 = this.a;
                    if (callback2 != null) {
                        callback2.onContentChanged();
                    }
                }

                @Override // android.view.Window.Callback
                public final void onDetachedFromWindow() {
                    Window.Callback callback2 = this.a;
                    if (callback2 != null) {
                        callback2.onDetachedFromWindow();
                    }
                }

                @Override // android.view.Window.Callback
                public final boolean onSearchRequested() {
                    Window.Callback callback2 = this.a;
                    if (callback2 != null) {
                        callback2.onSearchRequested();
                        return false;
                    }
                    return false;
                }

                @Override // android.view.Window.Callback
                public final void onActionModeFinished(ActionMode actionMode) {
                    Window.Callback callback2 = this.a;
                    if (callback2 != null) {
                        callback2.onActionModeFinished(actionMode);
                    }
                }

                @Override // android.view.Window.Callback
                public final void onActionModeStarted(ActionMode actionMode) {
                    Window.Callback callback2 = this.a;
                    if (callback2 != null) {
                        callback2.onActionModeStarted(actionMode);
                    }
                }

                @Override // android.view.Window.Callback
                public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
                    Window.Callback callback2 = this.a;
                    if (callback2 != null) {
                        callback2.onWindowAttributesChanged(layoutParams);
                    }
                }

                @Override // android.view.Window.Callback
                public final void onWindowFocusChanged(boolean z) {
                    Window.Callback callback2 = this.a;
                    if (callback2 != null) {
                        callback2.onWindowFocusChanged(z);
                    }
                }

                @Override // android.view.Window.Callback
                public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
                    Window.Callback callback2 = this.a;
                    if (callback2 != null) {
                        return callback2.dispatchGenericMotionEvent(motionEvent);
                    }
                    return false;
                }

                @Override // android.view.Window.Callback
                public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
                    Window.Callback callback2 = this.a;
                    if (callback2 != null) {
                        return callback2.dispatchKeyShortcutEvent(keyEvent);
                    }
                    return false;
                }

                @Override // android.view.Window.Callback
                public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
                    Window.Callback callback2 = this.a;
                    if (callback2 != null) {
                        return callback2.dispatchPopulateAccessibilityEvent(accessibilityEvent);
                    }
                    return false;
                }

                @Override // android.view.Window.Callback
                public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
                    Window.Callback callback2 = this.a;
                    if (callback2 != null) {
                        return callback2.dispatchTouchEvent(motionEvent);
                    }
                    return false;
                }

                @Override // android.view.Window.Callback
                public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
                    Window.Callback callback2 = this.a;
                    if (callback2 != null) {
                        return callback2.dispatchTrackballEvent(motionEvent);
                    }
                    return false;
                }

                @Override // android.view.Window.Callback
                public final View onCreatePanelView(int i) {
                    Window.Callback callback2 = this.a;
                    if (callback2 != null) {
                        return callback2.onCreatePanelView(i);
                    }
                    return null;
                }

                @Override // android.view.Window.Callback
                public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback2) {
                    Window.Callback callback3 = this.a;
                    if (callback3 != null) {
                        return callback3.onWindowStartingActionMode(callback2);
                    }
                    return null;
                }

                @Override // android.view.Window.Callback
                public final boolean onSearchRequested(SearchEvent searchEvent) {
                    Window.Callback callback2 = this.a;
                    if (callback2 != null) {
                        return callback2.onSearchRequested(searchEvent);
                    }
                    return false;
                }

                @Override // android.view.Window.Callback
                public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
                    Window.Callback callback2 = this.a;
                    if (callback2 != null) {
                        callback2.dispatchKeyEvent(keyEvent);
                    }
                    C450120HeB c450120HeB = this.c;
                    Activity activity2 = this.b;
                    c450120HeB.getClass();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[findDispatchKeyEvent]event：");
                    sb3.append(keyEvent);
                    C0HZA.LIZIZ("UserExitsSignalReporter", StringBuilderCache.release(sb3));
                    if (keyEvent.getKeyCode() == 3) {
                        C0HZA.LIZIZ("UserExitsSignalReporter", "[findDispatchKeyEvent]find home press");
                        c450120HeB.e = new WeakReference<>(activity2);
                        c450120HeB.d = UserExitsReason.HOME;
                        return false;
                    }
                    if (keyEvent.getKeyCode() != 4) {
                        return false;
                    }
                    C0HZA.LIZIZ("UserExitsSignalReporter", "[findDispatchKeyEvent]find back press");
                    c450120HeB.e = new WeakReference<>(activity2);
                    c450120HeB.d = UserExitsReason.BACK;
                    return false;
                }

                @Override // android.view.Window.Callback
                public final void onPanelClosed(int i, Menu menu) {
                    Window.Callback callback2 = this.a;
                    if (callback2 != null) {
                        callback2.onPanelClosed(i, menu);
                    }
                }

                @Override // android.view.Window.Callback
                public final boolean onCreatePanelMenu(int i, Menu menu) {
                    Window.Callback callback2 = this.a;
                    if (callback2 != null) {
                        return callback2.onCreatePanelMenu(i, menu);
                    }
                    return false;
                }

                @Override // android.view.Window.Callback
                public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
                    Window.Callback callback2 = this.a;
                    if (callback2 != null) {
                        return callback2.onMenuItemSelected(i, menuItem);
                    }
                    return false;
                }

                @Override // android.view.Window.Callback
                public final boolean onMenuOpened(int i, Menu menu) {
                    Window.Callback callback2 = this.a;
                    if (callback2 != null) {
                        return callback2.onMenuOpened(i, menu);
                    }
                    return false;
                }

                @Override // android.view.Window.Callback
                public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback2, int i) {
                    Window.Callback callback3 = this.a;
                    if (callback3 != null) {
                        return callback3.onWindowStartingActionMode(callback2, i);
                    }
                    return null;
                }

                {
                    this.a = callback;
                    this.b = activity;
                }

                @Override // android.view.Window.Callback
                public final boolean onPreparePanel(int i, View view, Menu menu) {
                    Window.Callback callback2 = this.a;
                    if (callback2 != null) {
                        return callback2.onPreparePanel(i, view, menu);
                    }
                    return false;
                }
            });
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onActivityCreated]activity:");
        sb.append(activity);
        C0HZA.LIZIZ("UserExitsSignalReporter", StringBuilderCache.release(sb));
        LJJIIJ(activity);
    }

    @Override // X.AbstractC450020He1
    public final void LJJII(String str, C450090He8 c450090He8) {
        super.LJJII(str, c450090He8);
        Activity topActivity = ActivityLifecycleObserver.getIns().getTopActivity();
        if (topActivity != null) {
            LJJIIJ(topActivity);
        }
        this.c = ActivityLifecycleObserver.getIns().isBackGround();
        ActivityLifecycleObserver.getIns().addObserver(this);
        ActivityLifecycleObserver.getIns().addActivityLifeCycleListener(this);
        DeviceKeyReceiver.registerMultiTaskListener(new DeviceKeyReceiver.IMultiTaskListener() { // from class: X.0HeC
            @Override // com.bytedance.common.device.DeviceKeyReceiver.IMultiTaskListener
            public final void enterMultiTask() {
                C0HZA.LIZIZ("UserExitsSignalReporter", "[enterMultiTask]");
                this.LIZ.d = UserExitsReason.HOME;
            }

            @Override // com.bytedance.common.device.DeviceKeyReceiver.IMultiTaskListener
            public final void onPressHomeKey() {
                C0HZA.LIZIZ("UserExitsSignalReporter", "[onPressHomeKey]");
                this.LIZ.d = UserExitsReason.HOME;
            }
        });
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) throws JSONException {
        Activity activity;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (!this.c && zBooleanValue) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[update]app from foreground to background,mLastOperateType:");
            sb.append(this.d);
            C0HZA.LIZIZ("UserExitsSignalReporter", StringBuilderCache.release(sb));
            if (this.d == null) {
                C0HZA.LJ("UserExitsSignalReporter", "[update]invalid app status change because mUserExitsReason is null");
                return;
            }
            C0HZ3 c0hz3 = C0HZ3.LJIJJLI;
            InterfaceC450140HeD iUserExitsValidityChecker = c0hz3.LJIILL().getIUserExitsValidityChecker();
            if (iUserExitsValidityChecker == null) {
                C0HZA.LJ("UserExitsSignalReporter", "[update]invalid app status change because userExitsValidityChecker is null");
                return;
            }
            WeakReference<Activity> weakReference = this.e;
            if (weakReference != null) {
                activity = weakReference.get();
            } else {
                activity = null;
            }
            C450150HeE c450150HeELIZ = iUserExitsValidityChecker.LIZ(activity, this.d);
            if (c450150HeELIZ == null) {
                C0HZA.LJ("UserExitsSignalReporter", "[update]invalid app status change because userExitsValidityInfo is null");
                return;
            }
            if (!c450150HeELIZ.LIZ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[update]invalid app status change because userExitsValidityInfo#isValid is false,last_page:");
                sb2.append("");
                C0HZA.LJ("UserExitsSignalReporter", StringBuilderCache.release(sb2));
                return;
            }
            JSONObject jSONObject = new JSONObject();
            add(jSONObject, MiPushCommandMessage.KEY_REASON, this.d.exitsReasonStr);
            if (!TextUtils.isEmpty("")) {
                add(jSONObject, "last_page", "");
            } else {
                C0HZA.LJIIIZ("UserExitsSignalReporter", "[update]userExitsValidityInfo#extra is null,can't report last_page");
            }
            ((C449950Hdu) c0hz3.LJIILL().getISignalReporter()).LJJ(this.a, "user_exits", this.b, jSONObject);
        }
        this.c = zBooleanValue;
    }
}
