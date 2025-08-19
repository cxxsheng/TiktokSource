package X;

import android.content.Context;
import android.graphics.Typeface;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08gZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2222808gZ {
    public static TextView LIZ(Context context, String textValue) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(textValue, "textValue");
        TextView textView = new TextView(context);
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, -2);
        }
        layoutParams.width = -2;
        layoutParams.height = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        textView.setSingleLine(true);
        int iDip2Px = (int) UIUtils.dip2Px(textView.getContext(), 8.0f);
        textView.setTextSize(10.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setGravity(17);
        textView.setTextColor(-1);
        textView.setPadding(iDip2Px, 0, iDip2Px, 0);
        textView.setText(textValue);
        return textView;
    }
}
