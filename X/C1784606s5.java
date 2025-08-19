package X;

import android.view.KeyEvent;
import android.view.Window;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.06s5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1784606s5 extends WindowCallbackC1907270zcg {
    public static final /* synthetic */ int c = 0;
    public Function1<? super KeyEvent, Unit> b;

    public C1784606s5() {
        throw null;
    }

    @Override // X.WindowCallbackC1907270zcg, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Function1<? super KeyEvent, Unit> function1;
        if (keyEvent != null && (function1 = this.b) != null) {
            function1.invoke(keyEvent);
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public C1784606s5(Window.Callback callback, Function1 function1) {
        super(callback);
        this.b = function1;
    }
}
