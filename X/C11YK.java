package X;

import android.os.Build;
import com.ss.android.socialbase.appdownloader.util.RomUtils;

/* renamed from: X.11YK, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11YK {
    public static boolean LIZ(C11XA c11xa) {
        C11WO c11wo = (C11WO) C19565611Zz.LIZ(C11WO.class);
        if (RomUtils.isOppo() && Build.VERSION.SDK_INT < 29 && c11wo != null && c11wo.isAppBackground() && C11X4.LJIILIIL(c11xa).optInt("invoke_app_form_background_switch") == 1 && c11xa.LIZJ.LJIIIZ) {
            return true;
        }
        return false;
    }
}
