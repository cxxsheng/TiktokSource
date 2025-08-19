package X;

import android.view.KeyEvent;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Eb1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C371720Eb1 extends C0FK7 implements C0FLE {
    public Function1<? super C371710Eb0, Boolean> n;
    public Function1<? super C371710Eb0, Boolean> o;

    @Override // X.C0FLE
    public final boolean LJL(KeyEvent keyEvent) {
        Function1<? super C371710Eb0, Boolean> function1 = this.n;
        if (function1 != null) {
            return function1.invoke(new C371710Eb0(keyEvent)).booleanValue();
        }
        return false;
    }

    @Override // X.C0FLE
    public final boolean LJLIIIL(KeyEvent keyEvent) {
        Function1<? super C371710Eb0, Boolean> function1 = this.o;
        if (function1 != null) {
            return function1.invoke(new C371710Eb0(keyEvent)).booleanValue();
        }
        return false;
    }

    public C371720Eb1(Function1<? super C371710Eb0, Boolean> function1, Function1<? super C371710Eb0, Boolean> function12) {
        this.n = function1;
        this.o = function12;
    }
}
