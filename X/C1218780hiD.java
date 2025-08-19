package X;

import android.graphics.Paint;
import android.text.Editable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.widget.EditText;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hiD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1218780hiD {
    public static int LIZ;

    public static final void LIZLLL(EditText editText) {
        if (editText == null) {
            return;
        }
        editText.setFocusable(true);
        editText.setFocusableInTouchMode(true);
        editText.requestFocus();
        C1365670lX8.LIZJ(editText.getContext(), editText);
        editText.setSelection(editText.getText().length());
    }

    public static final int LIZ(EditText editText) {
        if (editText == null) {
            return 0;
        }
        try {
            if (editText.getLayout() == null) {
                return new StaticLayout(editText.getText(), editText.getPaint(), editText.getMaxWidth(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount();
            }
            return editText.getLayout().getLineCount();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.vot2.vot3", "grea1lin1cou", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0;
        }
    }

    public static final void LIZIZ(int i, EditText editText) {
        Editable text;
        if (editText != null && (text = editText.getText()) != null && text.length() != 0 && LIZ(editText) > i) {
            String string = editText.getText().toString();
            int i2 = i * 50;
            if (string.length() >= i2) {
                string = string.substring(0, i2);
                Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
            }
            String strSubstring = string.substring(0, string.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            for (int length = strSubstring.length() - 1; length >= 0 && Character.isHighSurrogate(strSubstring.charAt(length)); length--) {
                strSubstring = strSubstring.substring(0, length);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
            editText.setText(strSubstring);
            editText.setSelection(editText.getText().length());
        }
    }

    public static final void LIZJ(EditText editText, double d) {
        if (editText == null) {
            return;
        }
        if (TextUtils.isEmpty(editText.getText().toString()) && editText.getHint() != null) {
            Paint paint = new Paint();
            paint.setTextSize(editText.getTextSize());
            paint.setTypeface(editText.getTypeface());
            int iMeasureText = (int) ((editText.getLayoutParams().width - paint.measureText(editText.getHint().toString())) / 2);
            if (iMeasureText < 0) {
                editText.setPaddingRelative(0, 0, 0, 0);
                editText.setGravity(8388659);
                return;
            } else {
                editText.setPaddingRelative(iMeasureText, 0, 0, 0);
                editText.setGravity(8388627);
                return;
            }
        }
        editText.setGravity(17);
        editText.setPaddingRelative(C423810Gcq.LIZ(d), 0, C423810Gcq.LIZ(d), 0);
    }
}
