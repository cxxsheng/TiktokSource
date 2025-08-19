package X;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.widget.TextView;
import io.reactivex.Observer;
import io.reactivex.android.MainThreadDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kgV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1333040kgV extends MainThreadDisposable implements TextWatcher {
    public final TextView b;
    public Observer<? super CharSequence> c;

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

    public C1333040kgV(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        this.b = textView;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        Observer<? super CharSequence> observer = this.c;
        if (observer != null) {
            CharSequence charSequence = editable;
            if (editable == null) {
                charSequence = "";
            }
            observer.onNext(new SpannableStringBuilder(charSequence));
        }
    }
}
