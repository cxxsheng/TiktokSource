package X;

import android.net.Uri;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.deeplink.IMRouteSettings;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0LKL, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LKL {
    public static final C0LKL LIZ = new C0LKL();

    @JvmStatic
    public static final boolean LIZIZ(String str) {
        if (str == null) {
            return false;
        }
        if (!StringsKt__StringsJVMKt.startsWith(str, "https", true) && !StringsKt__StringsJVMKt.startsWith(str, "http", true)) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(String str) {
        boolean z;
        Uri uri;
        String queryParameter;
        try {
            uri = Uri.parse(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.dee.imr", "iswelin", "java/lang/Exception", ProfileManager.VERSION);
            String stackTraceString = Log.getStackTraceString(e);
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            IMLog.LIZJ(stackTraceString);
        }
        if (uri != null && (queryParameter = uri.getQueryParameter("url")) != null) {
            if (!StringsKt__StringsJVMKt.startsWith(queryParameter, "http", true)) {
                if (StringsKt__StringsJVMKt.startsWith(queryParameter, "https", true)) {
                }
                z = false;
            }
            z = true;
        } else {
            z = false;
        }
        if ((str != null && (StringsKt__StringsJVMKt.startsWith(str, "https", true) || StringsKt__StringsJVMKt.startsWith(str, "http", true))) || z) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(String str, String str2) {
        C1IRX c1irx = (C1IRX) IMRouteSettings.LIZIZ.getValue();
        List<String> listLIZLLL = null;
        if (c1irx != null) {
            listLIZLLL = c1irx.LIZLLL();
        }
        if (listLIZLLL != null) {
            for (String str3 : listLIZLLL) {
                if (Intrinsics.areEqual(str2, str3) || Intrinsics.areEqual(str, str3)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0062 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0028 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZLLL(android.content.Intent r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LKL.LIZLLL(android.content.Intent, java.lang.String):java.lang.String");
    }
}
