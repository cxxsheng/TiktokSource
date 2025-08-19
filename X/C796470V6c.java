package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.account.experiment.PassportErrorInterceptRefactorExp;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0V6c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C796470V6c {
    @JvmStatic
    public static final boolean LIZ(int i, String str, String str2) {
        if ((PassportErrorInterceptRefactorExp.LIZ() && i == 0) || TextUtils.isEmpty(str2) || (str != null && str.equals("/passport/safe/query_decision/"))) {
            return false;
        }
        C803570VXk.LIZJ().getClass();
        return C803570VXk.LIZ(i, str, str2, null, false);
    }
}
