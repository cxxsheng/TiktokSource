package X;

import android.text.Editable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.method.KeyListener;
import androidx.appcompat.widget.AppCompatEditText;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VmU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C811990VmU {
    public static final void LIZIZ(AppCompatEditText appCompatEditText, boolean z) {
        if (appCompatEditText == null) {
            return;
        }
        if (!z) {
            if (appCompatEditText.getKeyListener() != null) {
                appCompatEditText.setTag(-1043131756, appCompatEditText.getKeyListener());
            }
            appCompatEditText.setKeyListener(null);
        } else {
            Object tag = appCompatEditText.getTag(-1043131756);
            if (!(tag instanceof KeyListener)) {
                return;
            }
            appCompatEditText.setKeyListener((KeyListener) tag);
        }
    }

    public static final void LIZ(AppCompatEditText appCompatEditText, int i, int i2, Integer num) {
        Editable text;
        int maxWidth;
        int lineCount;
        if (appCompatEditText != null && (text = appCompatEditText.getText()) != null && text.length() != 0) {
            if (num != null) {
                maxWidth = num.intValue();
            } else {
                maxWidth = appCompatEditText.getMaxWidth();
            }
            try {
                if (appCompatEditText.getLayout() == null) {
                    lineCount = new StaticLayout(appCompatEditText.getText(), appCompatEditText.getPaint(), maxWidth, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount();
                } else {
                    lineCount = appCompatEditText.getLayout().getLineCount();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.uti.edi47", "grea1lin1cou", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                lineCount = 0;
            }
            if (lineCount > i || appCompatEditText.getText().length() > i2) {
                String string = appCompatEditText.getText().toString();
                int i3 = i * 50;
                if (string.length() >= i3) {
                    string = string.substring(0, i3);
                    Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
                }
                String strSubstring = string.substring(0, string.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                for (int length = strSubstring.length() - 1; length >= 0 && Character.isHighSurrogate(strSubstring.charAt(length)); length--) {
                    strSubstring = strSubstring.substring(0, length);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
                appCompatEditText.setText(strSubstring);
                appCompatEditText.setSelection(appCompatEditText.getText().length());
            }
        }
    }
}
