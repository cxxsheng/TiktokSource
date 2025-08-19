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

/* renamed from: X.0BUO, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BUO {
    public static void LIZ(Context context, String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        LIZIZ(i, context, str);
    }

    public static void LIZIZ(int i, Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            Context applicationContext = context.getApplicationContext();
            View viewInflate = ((LayoutInflater) applicationContext.getSystemService("layout_inflater")).inflate(R.layout.__res_0x7f0d3f0c, (ViewGroup) null);
            if (viewInflate instanceof TextView) {
                ((TextView) viewInflate).setText(str);
                Toast toast = new Toast(applicationContext);
                toast.setGravity(17, 0, 0);
                toast.setView(viewInflate);
                toast.setDuration(i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast);
            }
        }
    }
}
