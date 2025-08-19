package X;

import android.app.Activity;
import android.content.Context;
import android.view.Window;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06s4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1784506s4 {
    public static void LIZIZ(Context context) {
        Activity activity;
        Window window;
        C1784606s5 c1784606s5;
        if (context != null && (context instanceof Activity) && (activity = (Activity) context) != null && (window = activity.getWindow()) != null && (window.getCallback() instanceof C1784606s5)) {
            Window.Callback callback = window.getCallback();
            if ((callback instanceof C1784606s5) && (c1784606s5 = (C1784606s5) callback) != null) {
                c1784606s5.b = null;
            }
        }
    }

    public static void LIZ(Context context, Function1 block) {
        Activity activity;
        Window window;
        C1784606s5 c1784606s5;
        Intrinsics.checkNotNullParameter(block, "block");
        if (context == null || !(context instanceof Activity) || (activity = (Activity) context) == null || (window = activity.getWindow()) == null || window.getCallback() == null) {
            return;
        }
        if (window.getCallback() instanceof C1784606s5) {
            Window.Callback callback = window.getCallback();
            if ((callback instanceof C1784606s5) && (c1784606s5 = (C1784606s5) callback) != null) {
                c1784606s5.b = block;
                return;
            }
            return;
        }
        Window.Callback callback2 = window.getCallback();
        Intrinsics.checkNotNullExpressionValue(callback2, "getCallback(...)");
        window.setCallback(new C1784606s5(callback2, block));
    }
}
