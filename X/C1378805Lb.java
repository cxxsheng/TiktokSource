package X;

import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;
import android.widget.EditText;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Lb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1378805Lb implements TextWatcher {
    public final EditText a;
    public final int b;
    public final int c;

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public C1378805Lb(EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        this.a = editText;
        this.b = 30;
        this.c = R.string.__res_0x7f117017;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String strSubstring;
        Context activity = ViewUtils.getActivity(this.a);
        if (activity == null) {
            activity = this.a.getContext();
        }
        Editable text = this.a.getText();
        if (Character.codePointCount(text, 0, text.length()) > this.b) {
            DmtToast.makeNegativeToast(activity, activity.getString(this.c)).show();
            int selectionEnd = Selection.getSelectionEnd(text);
            String string = text.toString();
            String strSubstring2 = "";
            if (selectionEnd == 0) {
                strSubstring = "";
            } else {
                strSubstring = string.substring(0, selectionEnd);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
            if (selectionEnd != string.length()) {
                strSubstring2 = string.substring(selectionEnd);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            }
            int iCodePointCount = Character.codePointCount(strSubstring2, 0, strSubstring2.length());
            StringBuilder sb = new StringBuilder();
            int i = this.b - iCodePointCount;
            for (int i2 = 0; i2 < i; i2++) {
                sb.append(Character.toChars(Character.codePointAt(strSubstring, sb.length())));
            }
            sb.append(strSubstring2);
            this.a.setText(sb.toString());
            Selection.setSelection(this.a.getText(), Math.min(this.a.length() - strSubstring2.length(), this.a.length()));
        }
    }
}
