package X;

import android.content.Context;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08KD, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08KD {
    public static C08KC LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.__res_0x7f115027);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = context.getString(R.string.__res_0x7f11b811);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        C08KC c08kc = new C08KC(context, null, 0);
        TextView textView = c08kc.a;
        if (textView != null) {
            textView.setText(string);
        }
        TextView textView2 = c08kc.b;
        if (textView2 != null) {
            textView2.setText(string2);
        }
        return c08kc;
    }
}
