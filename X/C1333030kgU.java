package X;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kgU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1333030kgU extends MainThreadDisposable implements TextWatcher {
    public final TextView b;
    public final Observer<? super String> c;

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // io.reactivex.android.MainThreadDisposable
    public final void onDispose() {
        this.b.removeTextChangedListener(this);
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String string;
        Observer<? super String> observer = this.c;
        if (editable == null || (string = editable.toString()) == null) {
            string = "";
        }
        observer.onNext(string);
    }

    public C1333030kgU(TextView textView, Observer<? super String> observer) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.b = textView;
        this.c = observer;
    }
}
