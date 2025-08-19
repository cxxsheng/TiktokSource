package androidx.core.view;

import android.view.KeyEvent;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes43.dex */
public final class KeyEventDispatcher {
    public static boolean LIZ;
    public static Method LIZIZ;
    public static boolean LIZJ;
    public static Field LIZLLL;

    public interface Component {
        boolean superDispatchKeyEvent(KeyEvent keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(androidx.core.view.KeyEventDispatcher.Component r9, android.view.View r10, android.view.Window.Callback r11, android.view.KeyEvent r12) throws java.lang.NoSuchFieldException, java.lang.SecurityException {
        /*
            r8 = 0
            if (r9 != 0) goto L4
            return r8
        L4:
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r1 < r0) goto Lf
            boolean r0 = r9.superDispatchKeyEvent(r12)
            return r0
        Lf:
            boolean r0 = r11 instanceof android.app.Activity
            r3 = 0
            r2 = 1
            if (r0 == 0) goto L7f
            android.app.Activity r11 = (android.app.Activity) r11
            r11.onUserInteraction()
            android.view.Window r6 = r11.getWindow()
            r0 = 8
            boolean r0 = r6.hasFeature(r0)
            if (r0 == 0) goto L61
            android.app.ActionBar r7 = r11.getActionBar()
            int r1 = r12.getKeyCode()
            r0 = 82
            if (r1 != r0) goto L61
            if (r7 == 0) goto L61
            boolean r0 = androidx.core.view.KeyEventDispatcher.LIZ
            if (r0 != 0) goto L4c
            java.lang.Class r5 = r7.getClass()     // Catch: java.lang.NoSuchMethodException -> L4a
            java.lang.String r4 = "onMenuKeyEvent"
            java.lang.Class[] r1 = new java.lang.Class[r2]     // Catch: java.lang.NoSuchMethodException -> L4a
            java.lang.Class<android.view.KeyEvent> r0 = android.view.KeyEvent.class
            r1[r8] = r0     // Catch: java.lang.NoSuchMethodException -> L4a
            java.lang.reflect.Method r0 = r5.getMethod(r4, r1)     // Catch: java.lang.NoSuchMethodException -> L4a
            androidx.core.view.KeyEventDispatcher.LIZIZ = r0     // Catch: java.lang.NoSuchMethodException -> L4a
        L4a:
            androidx.core.view.KeyEventDispatcher.LIZ = r2
        L4c:
            java.lang.reflect.Method r1 = androidx.core.view.KeyEventDispatcher.LIZIZ
            if (r1 == 0) goto L61
            java.lang.Object[] r0 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L7c
            r0[r8] = r12     // Catch: java.lang.Throwable -> L7c
            java.lang.Object r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r1, r7, r0)     // Catch: java.lang.Throwable -> L7c
            if (r0 == 0) goto L61
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L7c
            boolean r8 = r0.booleanValue()     // Catch: java.lang.Throwable -> L7c
            goto L7c
        L61:
            boolean r0 = r6.superDispatchKeyEvent(r12)
            if (r0 != 0) goto L7e
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r6)
            boolean r0 = androidx.core.view.ViewCompat.dispatchUnhandledKeyEventBeforeCallback(r1, r12)
            if (r0 != 0) goto L7e
            if (r1 == 0) goto L77
            android.view.KeyEvent$DispatcherState r3 = r1.getKeyDispatcherState()
        L77:
            boolean r2 = r12.dispatch(r11, r3, r11)
            return r2
        L7c:
            if (r8 == 0) goto L61
        L7e:
            return r2
        L7f:
            boolean r0 = r11 instanceof android.app.Dialog
            if (r0 == 0) goto Lce
            android.app.Dialog r11 = (android.app.Dialog) r11
            boolean r0 = androidx.core.view.KeyEventDispatcher.LIZJ
            if (r0 != 0) goto L98
            java.lang.Class<android.app.Dialog> r1 = android.app.Dialog.class
            java.lang.String r0 = "mOnKeyListener"
            java.lang.reflect.Field r0 = r1.getDeclaredField(r0)     // Catch: java.lang.NoSuchFieldException -> L96
            androidx.core.view.KeyEventDispatcher.LIZLLL = r0     // Catch: java.lang.NoSuchFieldException -> L96
            r0.setAccessible(r2)     // Catch: java.lang.NoSuchFieldException -> L96
        L96:
            androidx.core.view.KeyEventDispatcher.LIZJ = r2
        L98:
            java.lang.reflect.Field r0 = androidx.core.view.KeyEventDispatcher.LIZLLL
            if (r0 == 0) goto Laf
            java.lang.Object r1 = r0.get(r11)     // Catch: java.lang.IllegalAccessException -> Laf
            android.content.DialogInterface$OnKeyListener r1 = (android.content.DialogInterface.OnKeyListener) r1     // Catch: java.lang.IllegalAccessException -> Laf
            if (r1 == 0) goto Laf
            int r0 = r12.getKeyCode()
            boolean r0 = r1.onKey(r11, r0, r12)
            if (r0 == 0) goto Laf
            return r2
        Laf:
            android.view.Window r1 = r11.getWindow()
            boolean r0 = r1.superDispatchKeyEvent(r12)
            if (r0 != 0) goto Lcd
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r1)
            boolean r0 = androidx.core.view.ViewCompat.dispatchUnhandledKeyEventBeforeCallback(r1, r12)
            if (r0 != 0) goto Lcd
            if (r1 == 0) goto Lc9
            android.view.KeyEvent$DispatcherState r3 = r1.getKeyDispatcherState()
        Lc9:
            boolean r2 = r12.dispatch(r11, r3, r11)
        Lcd:
            return r2
        Lce:
            if (r10 == 0) goto Ld6
            boolean r0 = androidx.core.view.ViewCompat.dispatchUnhandledKeyEventBeforeCallback(r10, r12)
            if (r0 != 0) goto Ldc
        Ld6:
            boolean r0 = r9.superDispatchKeyEvent(r12)
            if (r0 == 0) goto Ldd
        Ldc:
            r8 = 1
        Ldd:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.KeyEventDispatcher.LIZ(androidx.core.view.KeyEventDispatcher$Component, android.view.View, android.view.Window$Callback, android.view.KeyEvent):boolean");
    }
}
