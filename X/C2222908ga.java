package X;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08ga, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2222908ga {
    public static TextView LIZ(C2222908ga c2222908ga, Context context, String textValue) {
        c2222908ga.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(textValue, "textValue");
        TextView textView = new TextView(context);
        C322370Cdc.p.getClass();
        int iDip2Px = (int) UIUtils.dip2Px(textView.getContext(), 8.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(textView.getContext(), 2.0f);
        textView.setTextSize(10.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setTextColor(-1);
        textView.setPadding(iDip2Px, iDip2Px2, iDip2Px, iDip2Px2);
        textView.setText(textValue);
        textView.setGravity(17);
        return textView;
    }
}
