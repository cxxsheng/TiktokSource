package X;

import android.text.Editable;
import android.text.TextWatcher;

/* renamed from: X.04qd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1266004qd implements TextWatcher {
    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        if (editable != null) {
            editable.toString();
        }
        throw null;
    }
}
