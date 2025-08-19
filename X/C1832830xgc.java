package X;

import android.content.Context;
import android.view.View;
import android.view.Window;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xgc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1832830xgc {
    public Context LIZ;
    public View LIZIZ;
    public ViewTreeObserverOnGlobalLayoutListenerC1216860hf7 LIZJ;

    public final void LIZIZ() {
        ViewTreeObserverOnGlobalLayoutListenerC1216860hf7 viewTreeObserverOnGlobalLayoutListenerC1216860hf7 = this.LIZJ;
        if (viewTreeObserverOnGlobalLayoutListenerC1216860hf7 != null) {
            viewTreeObserverOnGlobalLayoutListenerC1216860hf7.LIZJ();
        }
        this.LIZJ = null;
    }

    public final void LIZ(View rootView, Window window, InterfaceC1216840hf5 listener) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ = rootView;
        Context context = this.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        ViewTreeObserverOnGlobalLayoutListenerC1216860hf7 viewTreeObserverOnGlobalLayoutListenerC1216860hf7 = new ViewTreeObserverOnGlobalLayoutListenerC1216860hf7(context, rootView, window, null);
        this.LIZJ = viewTreeObserverOnGlobalLayoutListenerC1216860hf7;
        viewTreeObserverOnGlobalLayoutListenerC1216860hf7.r = listener;
    }
}
