package X;

import android.app.Dialog;
import android.text.TextUtils;
import android.view.Window;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.tools.view.style.StyleTextView;

/* renamed from: X.0Ra3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C702360Ra3 {
    public static void LIZ(Dialog dialog) {
        Window window;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 1024, 1024);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), MessageConstant.MessageType.MESSAGE_LAUNCH_ALARM);
        }
    }

    public static void LIZJ(SimpleDraweeView simpleDraweeView, int i) {
        if (simpleDraweeView == null || simpleDraweeView.getVisibility() == i) {
            return;
        }
        if (i == 0 && simpleDraweeView.getAlpha() < Float.MIN_VALUE) {
            simpleDraweeView.setAlpha(1.0f);
        }
        simpleDraweeView.setVisibility(i);
    }

    public static void LIZIZ(StyleTextView styleTextView, CharSequence charSequence) {
        if (styleTextView == null) {
            return;
        }
        if (TextUtils.isEmpty(styleTextView.getText())) {
            if (!TextUtils.isEmpty(charSequence)) {
                styleTextView.setText(charSequence);
            }
        } else {
            if (styleTextView.getText().equals(charSequence)) {
                return;
            }
            styleTextView.setText(charSequence);
        }
    }
}
