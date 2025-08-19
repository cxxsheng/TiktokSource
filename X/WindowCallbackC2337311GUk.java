package X;

import android.app.Activity;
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
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.1GUk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class WindowCallbackC2337311GUk implements Window.Callback {
    public final Window.Callback a;
    public long b;
    public int c;
    public boolean d;
    public final RunnableC2337381GUr e;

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
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.a.dispatchTouchEvent(motionEvent);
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

    public final void LIZIZ(String str) {
        CrashlyticsWrapper.log(4, FunctoolsKt.LIZIZ(this), str);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1GUr] */
    public WindowCallbackC2337311GUk(Window.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = callback;
        this.e = new Runnable() { // from class: X.1GUr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ("keyCode is space");
                WindowCallbackC2337311GUk.LIZ(this.a, 62, false, false, false, 14);
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
    @Override // android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r19) {
        /*
            Method dump skipped, instructions count: 568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.WindowCallbackC2337311GUk.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    public static void LIZ(WindowCallbackC2337311GUk windowCallbackC2337311GUk, int i, boolean z, boolean z2, boolean z3, int i2) {
        FragmentActivity fragmentActivity;
        boolean z4 = z3;
        boolean z5 = z2;
        boolean z6 = z;
        if ((i2 & 2) != 0) {
            z6 = false;
        }
        if ((i2 & 4) != 0) {
            z5 = false;
        }
        if ((i2 & 8) != 0) {
            z4 = false;
        }
        windowCallbackC2337311GUk.getClass();
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            if (C1068910doU.LIZIZ.LJFF(currentActivity)) {
                CommentService.LIZ.getClass();
                if (CommentServiceImpl.LLLL().LLJZ(currentActivity)) {
                    windowCallbackC2337311GUk.LIZIZ("close comment split screen, return");
                    CommentServiceImpl.LLLL().LJJLL(currentActivity);
                    return;
                }
            }
            IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
            boolean z7 = currentActivity instanceof FragmentActivity;
            if (z7) {
                fragmentActivity = (FragmentActivity) currentActivity;
            } else {
                fragmentActivity = null;
            }
            if (iPadMultiScreenDelegate.LJIILL(fragmentActivity, null)) {
                iPadMultiScreenDelegate.LIZJ((FragmentActivity) currentActivity, true, "keyboard", null);
                return;
            }
            if (!z7) {
                return;
            }
            AbstractC21647719h2.w.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ((FragmentActivity) currentActivity);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("currentPager is ");
            sb.append(abstractC21647719h2LIZ.getCurrentPagerName());
            windowCallbackC2337311GUk.LIZIZ(StringBuilderCache.release(sb));
            if ((!abstractC21647719h2LIZ.isCurrentPager("page_feed") || (!C21625919dW.LIZIZ && !C21625919dW.LIZJ)) && (!abstractC21647719h2LIZ.isCurrentPager("page_profile") || i != 34)) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("keyCode is ");
            sb2.append(i);
            sb2.append(", postPadKeyEvent");
            windowCallbackC2337311GUk.LIZIZ(StringBuilderCache.release(sb2));
            EventBus.getDefault().post(new C1348680l5j(C21625919dW.LIZ, z6, z5, z4, i));
        }
    }
}
