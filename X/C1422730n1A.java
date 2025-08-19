package X;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import com.GlobalProxyLancet;

/* renamed from: X.0n1A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422730n1A {
    public static void LIZ(String str) {
        Application application = C1482800oa3.LIZ;
        if (application != null && !TextUtils.isEmpty(str)) {
            Toast toastMakeText = Toast.makeText(application, str, 0);
            toastMakeText.setGravity(17, 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toastMakeText);
        }
    }

    public static void LIZIZ(Context context, int i) {
        if (context == null && (context = C1482800oa3.LIZ) == null) {
            return;
        }
        String string = context.getString(i);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, string, 0));
    }
}
