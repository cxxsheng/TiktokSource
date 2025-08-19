package X;

import android.telephony.PhoneNumberUtils;
import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;

/* renamed from: X.05fn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public class C1453605fn implements TextWatcher {
    public boolean a;
    public boolean b;
    public int c;

    @Override // android.text.TextWatcher
    public final synchronized void afterTextChanged(Editable editable) {
        boolean z = false;
        if (this.b) {
            if (editable.length() != 0) {
                z = true;
            }
            this.b = z;
            return;
        }
        if (this.a) {
            return;
        }
        int selectionEnd = Selection.getSelectionEnd(editable);
        int length = editable.length();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int iDigit = Character.digit(editable.charAt(i2), 10);
            if (iDigit != -1) {
                sb.append(iDigit);
                if ((sb.length() + 1) % 4 == 0) {
                    sb.append(' ');
                    if (i2 < selectionEnd) {
                        i--;
                    }
                }
            } else if (i2 < selectionEnd) {
                i++;
            }
        }
        this.c = selectionEnd - i;
        String string = sb.toString();
        this.a = true;
        editable.replace(0, editable.length(), string, 0, string.length());
        if (string.equals(editable.toString())) {
            Selection.setSelection(editable, this.c);
        }
        this.a = false;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (!this.a && !this.b && i2 > 0) {
            for (int i4 = i; i4 < i + i2; i4++) {
                if (!PhoneNumberUtils.isNonSeparator(charSequence.charAt(i4))) {
                    this.b = true;
                    return;
                }
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (!this.a && !this.b && i3 > 0) {
            for (int i4 = i; i4 < i + i3; i4++) {
                if (!PhoneNumberUtils.isNonSeparator(charSequence.charAt(i4))) {
                    this.b = true;
                    return;
                }
            }
        }
    }
}
