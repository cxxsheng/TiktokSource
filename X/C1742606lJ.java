package X;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06lJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1742606lJ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZ(context, string, 0);
    }

    public static void LIZ(Context context, String content, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(content, "content");
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(C357840Dtj.LIZIZ(16), C357840Dtj.LIZIZ(10), C357840Dtj.LIZIZ(16), C357840Dtj.LIZIZ(10));
        frameLayout.setBackgroundResource(R.drawable.__res_0x7f081111);
        TextView textView = new TextView(context);
        textView.setText(content);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06027d));
        textView.setTextSize(14.0f);
        frameLayout.addView(textView);
        Toast toast = new Toast(context);
        toast.setGravity(17, 0, 0);
        toast.setDuration(i);
        toast.setView(frameLayout);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast);
    }
}
