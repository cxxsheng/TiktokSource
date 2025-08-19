package X;

import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cNh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1013860cNh {
    public static final void LIZ(final View view, final Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (view.hasWindowFocus()) {
            callback.invoke();
        } else {
            if (!view.getViewTreeObserver().isAlive()) {
                return;
            }
            view.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: X.0cNg
                @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
                public final void onWindowFocusChanged(boolean z) {
                    if (z) {
                        callback.invoke();
                        if (view.getViewTreeObserver().isAlive()) {
                            view.getViewTreeObserver().removeOnWindowFocusChangeListener(this);
                        }
                    }
                }
            });
        }
    }
}
