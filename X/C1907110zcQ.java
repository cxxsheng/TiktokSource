package X;

import android.content.Context;
import android.graphics.Rect;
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
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.0zcQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1907110zcQ {
    public final Window LIZ;
    public final List<View> LIZIZ;
    public final C1907070zcM LIZJ;
    public final Rect[] LIZLLL;
    public boolean LJ;
    public Window.Callback LJFF;

    public C1907110zcQ(Window window, List operationViews, int i, String str, Function0 function0, Function1 function1, int i2) {
        Function0 function02 = function0;
        String mobEventName = str;
        int i3 = (i2 & 4) != 0 ? 1 : i;
        mobEventName = (i2 & 8) != 0 ? "operation_on_poi_detail" : mobEventName;
        function02 = (i2 & 16) != 0 ? null : function02;
        Function1 function12 = (i2 & 32) == 0 ? function1 : null;
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(operationViews, "operationViews");
        Intrinsics.checkNotNullParameter(mobEventName, "mobEventName");
        this.LIZ = window;
        this.LIZIZ = operationViews;
        this.LIZJ = new C1907070zcM();
        int size = operationViews.size();
        Rect[] rectArr = new Rect[size];
        for (int i4 = 0; i4 < size; i4++) {
            rectArr[i4] = new Rect();
        }
        this.LIZLLL = rectArr;
        try {
            final Window.Callback callback = this.LIZ.getCallback();
            this.LJFF = callback;
            this.LIZ.setCallback(new Window.Callback() { // from class: X.0zcU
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
                public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
                    return callback.dispatchKeyEvent(keyEvent);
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
                public final View onCreatePanelView(int i5) {
                    return callback.onCreatePanelView(i5);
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
                public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
                    C1907110zcQ c1907110zcQ = this;
                    if (!c1907110zcQ.LJ) {
                        IntRange indices = ArraysKt___ArraysKt.getIndices(c1907110zcQ.LIZLLL);
                        C1907110zcQ c1907110zcQ2 = this;
                        Iterator<Integer> it = indices.iterator();
                        while (it.hasNext()) {
                            int iNextInt = ((IntIterator) it).nextInt();
                            c1907110zcQ2.LIZIZ.get(iNextInt).getGlobalVisibleRect(c1907110zcQ2.LIZLLL[iNextInt]);
                        }
                        this.LJ = true;
                    }
                    if (motionEvent != null) {
                        C1907110zcQ c1907110zcQ3 = this;
                        int length = c1907110zcQ3.LIZLLL.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= length) {
                                break;
                            }
                            Rect rect = c1907110zcQ3.LIZLLL[i5];
                            if (motionEvent.getRawX() <= rect.right && motionEvent.getRawX() >= rect.left && motionEvent.getRawY() >= rect.top && motionEvent.getRawY() <= rect.bottom) {
                                c1907110zcQ3.LIZJ.LIZ(c1907110zcQ3.LIZ, motionEvent);
                                break;
                            }
                            i5++;
                        }
                    }
                    return callback.dispatchTouchEvent(motionEvent);
                }

                @Override // android.view.Window.Callback
                public final boolean onCreatePanelMenu(int i5, Menu menu) {
                    Intrinsics.checkNotNullParameter(menu, "menu");
                    return callback.onCreatePanelMenu(i5, menu);
                }

                @Override // android.view.Window.Callback
                public final boolean onMenuItemSelected(int i5, MenuItem item) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    return callback.onMenuItemSelected(i5, item);
                }

                @Override // android.view.Window.Callback
                public final boolean onMenuOpened(int i5, Menu menu) {
                    Intrinsics.checkNotNullParameter(menu, "menu");
                    return callback.onMenuOpened(i5, menu);
                }

                @Override // android.view.Window.Callback
                public final void onPanelClosed(int i5, Menu menu) {
                    Intrinsics.checkNotNullParameter(menu, "menu");
                    callback.onPanelClosed(i5, menu);
                }

                @Override // android.view.Window.Callback
                public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback2, int i5) {
                    return callback.onWindowStartingActionMode(callback2, i5);
                }

                @Override // android.view.Window.Callback
                public final boolean onPreparePanel(int i5, View view, Menu menu) {
                    Intrinsics.checkNotNullParameter(menu, "menu");
                    return callback.onPreparePanel(i5, view, menu);
                }
            });
            C1907070zcM c1907070zcM = this.LIZJ;
            Context context = this.LIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1907070zcM.LJ(c1907070zcM, context, CollectionsKt__CollectionsKt.emptyList(), i3, mobEventName, function02, function12, null, null, false, 272);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.new1.mob.poi140", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(th);
        }
    }
}
