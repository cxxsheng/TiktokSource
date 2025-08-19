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
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zcR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1907120zcR {
    public final Window LIZ;
    public final List<View> LIZIZ;
    public final C1907090zcO LIZJ;
    public final Rect[] LIZLLL;
    public boolean LJ;
    public Window.Callback LJFF;

    public C1907120zcR(Window window, List operationViews, int i, String str, Function0 function0, Function1 function1, C1015720cQh c1015720cQh, boolean z, int i2) {
        Function1 function12 = function1;
        Function0 function02 = function0;
        String mobEventName = str;
        boolean z2 = z;
        int i3 = (i2 & 4) != 0 ? 1 : i;
        mobEventName = (i2 & 8) != 0 ? "operation_on_poi_detail" : mobEventName;
        function02 = (i2 & 16) != 0 ? null : function02;
        function12 = (i2 & 32) != 0 ? null : function12;
        C1015720cQh c1015720cQh2 = (i2 & 64) == 0 ? c1015720cQh : null;
        z2 = (i2 & 128) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(operationViews, "operationViews");
        Intrinsics.checkNotNullParameter(mobEventName, "mobEventName");
        this.LIZ = window;
        this.LIZIZ = operationViews;
        this.LIZJ = new C1907090zcO();
        int size = operationViews.size();
        Rect[] rectArr = new Rect[size];
        for (int i4 = 0; i4 < size; i4++) {
            rectArr[i4] = new Rect();
        }
        this.LIZLLL = rectArr;
        try {
            final Window.Callback callback = this.LIZ.getCallback();
            this.LJFF = callback;
            this.LIZ.setCallback(new Window.Callback() { // from class: X.0zcT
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
                public final void onWindowFocusChanged(boolean z3) {
                    callback.onWindowFocusChanged(z3);
                }

                @Override // android.view.Window.Callback
                public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback2) {
                    return callback.onWindowStartingActionMode(callback2);
                }

                /* JADX WARN: Code restructure failed: missing block: B:52:0x0104, code lost:
                
                    r0 = r6.LIZLLL;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:53:0x0106, code lost:
                
                    if (r0 == null) goto L108;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:54:0x0108, code lost:
                
                    r8 = r0.floatValue();
                    r7 = null;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:55:0x010f, code lost:
                
                    if (r6.LIZJ == null) goto L59;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:57:0x0121, code lost:
                
                    if (java.lang.Math.abs(r14.getRawY() - r8) < r0.intValue()) goto L59;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:58:0x0123, code lost:
                
                    r6.LIZLLL = null;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:59:0x0127, code lost:
                
                    r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r12);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "window.decorView");
                    r9 = X.C1907090zcO.LIZIZ(r0);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:60:0x0132, code lost:
                
                    if (r9 == null) goto L108;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:62:0x0136, code lost:
                
                    if (r6.LJIILL == false) goto L72;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:64:0x013a, code lost:
                
                    if (r6.LJIILIIL != false) goto L72;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:66:0x0142, code lost:
                
                    if (r6.LJ.isEmpty() != false) goto L72;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:67:0x0144, code lost:
                
                    r6.LJIILIIL = true;
                    r8 = r6.LJIIJJI;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:68:0x0148, code lost:
                
                    if (r8 == null) goto L71;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:69:0x014a, code lost:
                
                    r8.LIZ(r6.LJIILJJIL, r6.LJ);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:70:0x0153, code lost:
                
                    if (kotlin.Unit.INSTANCE != null) goto L72;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:71:0x0155, code lost:
                
                    X.C1015280cPz.LIZJ(r6.LJIILJJIL, r6.LJ);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:72:0x015c, code lost:
                
                    r1 = X.C1907090zcO.LIZJ(r9);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:73:0x0160, code lost:
                
                    if (r1 == null) goto L86;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:75:0x0164, code lost:
                
                    if ((r1 instanceof android.view.ViewGroup) == false) goto L86;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:76:0x0166, code lost:
                
                    r0 = X.C1907090zcO.LJJ;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:77:0x0168, code lost:
                
                    if (r0 == null) goto L86;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:79:0x016e, code lost:
                
                    if (r0.isInstance(r1) != false) goto L86;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:81:0x0174, code lost:
                
                    if (X.C1907090zcO.LIZLLL(r1) != false) goto L86;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:82:0x0176, code lost:
                
                    r0 = r6.LJIIL;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:83:0x0178, code lost:
                
                    if (r0 != null) goto L85;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:84:0x017a, code lost:
                
                    r0 = "other";
                 */
                /* JADX WARN: Code restructure failed: missing block: B:85:0x017c, code lost:
                
                    r6.LJFF(r0);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:87:0x0182, code lost:
                
                    if (r6.LIZ != false) goto L104;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:88:0x0184, code lost:
                
                    r9 = r14.getRawX();
                    r8 = r14.getRawY();
                    r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r12);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "window.decorView");
                    r0 = X.C1907090zcO.LIZ(r1, r9, r8, new int[2]);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:89:0x0199, code lost:
                
                    if (r0 == null) goto L94;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:90:0x019b, code lost:
                
                    r0 = r0.getModel();
                 */
                /* JADX WARN: Code restructure failed: missing block: B:91:0x019f, code lost:
                
                    if (r0 == null) goto L94;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:92:0x01a1, code lost:
                
                    r0 = r0.LIZIZ.LIZIZ;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:93:0x01a5, code lost:
                
                    r1 = java.lang.String.valueOf(r0);
                    kotlin.Result.m1866constructorimpl(r1);
                 */
                /* JADX WARN: Code restructure failed: missing block: B:94:0x01ad, code lost:
                
                    r0 = null;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:95:0x01af, code lost:
                
                    r0 = move-exception;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:96:0x01b0, code lost:
                
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.lo.biz.com.ope12.pag4", "dis2toe", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                    r1 = kotlin.ResultKt.createFailure(r0);
                    kotlin.Result.m1866constructorimpl(r1);
                 */
                @Override // android.view.Window.Callback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean dispatchTouchEvent(android.view.MotionEvent r14) {
                    /*
                        Method dump skipped, instructions count: 492
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.WindowCallbackC1907140zcT.dispatchTouchEvent(android.view.MotionEvent):boolean");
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
            C1907090zcO c1907090zcO = this.LIZJ;
            Context context = this.LIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "window.context");
            C1907090zcO.LJ(c1907090zcO, context, CollectionsKt__CollectionsKt.emptyList(), i3, mobEventName, function02, function12, c1015720cQh2, z2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.biz.com.ope12.poi140", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            HostServiceUtilsKt.LIZ().LIZ(th);
        }
    }
}
