package X;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.ui.theme.LoginShowThemeHelperV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VJ6, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VJ6 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ(Context context) {
        if (context == null) {
            return "";
        }
        String string = context.getString(R.string.__res_0x7f1166fb);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static String LIZ(Bundle bundle) {
        String string;
        String strLIZJ;
        Bundle bundle2;
        Bundle bundle3;
        C0VDA c0vdaLIZLLL;
        C0VD9 c0vd9LIZJ;
        if (bundle != null && !bundle.getBoolean("is_cold_start_guide")) {
            return LIZIZ(C840820Wrt.LIZJ(), bundle);
        }
        String str = "";
        if (bundle == null || (string = bundle.getString("loginDesc")) == null) {
            string = "";
        }
        C0VJ5 c0vj5 = LoginShowThemeHelperV2.LIZLLL;
        if (c0vj5 != null && (c0vdaLIZLLL = c0vj5.LIZLLL()) != null && (c0vd9LIZJ = c0vdaLIZLLL.LIZJ()) != null) {
            strLIZJ = c0vd9LIZJ.LIZJ();
        } else {
            strLIZJ = null;
        }
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f115e3f);
        String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f115e3f);
        if (strLJFF2 != null) {
            str = strLJFF2;
        }
        if (bundle == null) {
            bundle2 = new Bundle();
        } else {
            bundle2 = bundle;
        }
        if (C799380VHh.LIZ(bundle2) && strLIZJ != null && strLIZJ.length() > 0) {
            return strLIZJ;
        }
        if (bundle == null) {
            bundle3 = new Bundle();
        } else {
            bundle3 = bundle;
        }
        if (C799380VHh.LIZ(bundle3) && string.length() > 0) {
            return string;
        }
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!C799380VHh.LIZ(bundle)) {
            Intrinsics.checkNotNull(strLJFF);
            if (strLJFF.length() > 0) {
                return strLJFF;
            }
            if (string.length() > 0) {
                return string;
            }
        }
        return str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x009a, code lost:
    
        if (r0.length() == 0) goto L19;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003d A[PHI: r0
      0x003d: PHI (r0v40 java.lang.String) = (r0v6 java.lang.String), (r0v41 java.lang.String) binds: [B:51:0x009a, B:20:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(android.content.Context r6, android.os.Bundle r7) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0VJ6.LIZIZ(android.content.Context, android.os.Bundle):java.lang.String");
    }
}
