package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06lm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1745506lm {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, String title, String subTitle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        if (!TextUtils.isEmpty(title) && !TextUtils.isEmpty(subTitle)) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0e11, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.v1b);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.widget.TextView");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.v0q);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setText(title);
            ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).setText(subTitle);
            Toast toast = new Toast(context);
            toast.setView(viewInflate);
            toast.setGravity(17, 0, 0);
            toast.setDuration(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast);
        }
    }
}
