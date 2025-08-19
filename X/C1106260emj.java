package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0emj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1106260emj {
    public CharSequence LIZ = "";

    public final Toast LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Toast toast = new Toast(context);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d06f5, (ViewGroup) null);
        if (viewInflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.d4q);
        }
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (textView != null) {
            textView.setText(this.LIZ);
        }
        Intrinsics.checkNotNull(viewInflate);
        toast.setView(viewInflate);
        toast.setDuration(0);
        toast.setGravity(17, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast);
        return toast;
    }
}
