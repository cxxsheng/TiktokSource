package X;

import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;

/* renamed from: X.0n1B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422740n1B {
    public static String LIZ;
    public static long LIZIZ;

    public static void LIZ(int i) {
        Context applicationContext = ((IHostContext) ServiceManager.getService(IHostContext.class)).context().getApplicationContext();
        LIZIZ(applicationContext, applicationContext.getString(i), 0);
    }

    public static void LIZJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        LIZIZ(((IHostContext) ServiceManager.getService(IHostContext.class)).context().getApplicationContext(), str, 0);
    }

    public static void LIZIZ(Context context, String str, int i) {
        int i2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (context == null) {
            context = ((IHostContext) ServiceManager.getService(IHostContext.class)).context();
        }
        Context applicationContext = context.getApplicationContext();
        if (i == 0) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        if (!str.equals(LIZ) || System.currentTimeMillis() - LIZIZ >= 2500) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(applicationContext, str, i2));
            LIZ = str;
            LIZIZ = System.currentTimeMillis();
        }
    }
}
