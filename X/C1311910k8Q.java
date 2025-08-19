package X;

import android.net.Uri;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k8Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1311910k8Q {
    public static boolean LIZ = true;

    public static boolean LIZ() {
        if (!AppMonitor.INSTANCE.isAppHot() && LIZ) {
            return false;
        }
        return true;
    }

    public static void LIZJ() {
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), "//teen_mode_only/main");
        smartRouteBuildRoute.addFlags(268468224);
        smartRouteBuildRoute.open();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:57:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(android.net.Uri r10, boolean r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1311910k8Q.LIZIZ(android.net.Uri, boolean, boolean):void");
    }

    public static String LIZLLL(Uri uri, String str, String str2, String str3) {
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String queryParameter = uri.getQueryParameter(str);
        if (LIZ()) {
            if (queryParameter != null && queryParameter.length() != 0) {
                if (str2 != null) {
                    return str2;
                }
            } else {
                return null;
            }
        } else if (queryParameter != null && queryParameter.length() != 0) {
            if (str3 != null) {
                return str3;
            }
        } else {
            return "//teen_mode_only/main";
        }
        return string;
    }
}
