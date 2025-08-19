package X;

import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lxa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C564070Lxa {
    public static void LIZ(Window window, View rootView, String pageName) {
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
    }

    public static void onKeyEvent(InterfaceC564100Lxd interfaceC564100Lxd, Window window, View rootView, KeyEvent event) {
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public static void onTouchEvent(InterfaceC564100Lxd interfaceC564100Lxd, Window window, View rootView, MotionEvent event) {
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
