package X;

import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;

/* renamed from: X.05fo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public class C1453705fo implements TextWatcher {
    public boolean a;
    public boolean b;
    public int c;
    public int d;

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final synchronized void afterTextChanged(Editable editable) {
        if (this.b) {
            if (editable.length() < this.c) {
                this.b = false;
                editable.replace(0, editable.length(), "");
            }
            return;
        }
        if (this.a) {
            return;
        }
        int selectionEnd = Selection.getSelectionEnd(editable);
        int length = editable.length();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            int iDigit = Character.digit(editable.charAt(i3), 10);
            if (iDigit != -1) {
                sb.append(iDigit);
                if ((sb.length() - i2) % 4 == 0) {
                    sb.insert(sb.length() - 1, ' ');
                    i2++;
                    if (i3 < selectionEnd) {
                        i--;
                    }
                }
            } else if (i3 < selectionEnd) {
                i++;
            }
        }
        this.d = selectionEnd - i;
        String string = sb.toString();
        this.a = true;
        editable.replace(0, editable.length(), string, 0, string.length());
        if (string.equals(editable.toString())) {
            Selection.setSelection(editable, this.d);
        }
        this.a = false;
    }
}
