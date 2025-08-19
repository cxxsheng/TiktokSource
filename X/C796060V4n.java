package X;

import android.text.Editable;
import android.text.TextWatcher;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0V4n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C796060V4n implements TextWatcher {
    public Function1<? super Editable, Unit> a;

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        Function1<? super Editable, Unit> function1 = this.a;
        if (function1 != null) {
            function1.invoke(editable);
        }
    }
}
