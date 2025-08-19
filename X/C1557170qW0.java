package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.config.AppConfig;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0qW0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557170qW0 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ(Context ctx, String str) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            if (LIZJ(ctx, str)) {
                if (str != null) {
                    return new Regex("http", RegexOption.IGNORE_CASE).replaceFirst(str, "https");
                }
                return null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sec1.im.htt4", "con1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return str;
    }

    public static boolean LIZIZ(String str, String str2) {
        if (str == null) {
            if (str2 == null) {
                return true;
            }
            return false;
        }
        if (str2 != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = str.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Locale locale2 = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
            String lowerCase2 = str2.toLowerCase(locale2);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            return Intrinsics.areEqual(lowerCase, lowerCase2);
        }
        return false;
    }

    public static boolean LIZJ(Context context, String str) {
        if (!LocalTest.get().enableWebHttps()) {
            return false;
        }
        Uri uri = Uri.parse(str);
        if (!LIZIZ(uri.getScheme(), "http")) {
            return false;
        }
        Iterator it = ((ArrayList) AppConfig.getInstance(context.getApplicationContext()).LJIIIIZZ()).iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            Intrinsics.checkNotNull(uri);
            String strLIZIZ = C5767026o.LIZIZ(uri);
            if (strLIZIZ != null) {
                Intrinsics.checkNotNull(str2);
                if (StringsKt__StringsJVMKt.endsWith(strLIZIZ, str2, true)) {
                    LocalTest.get().showWebHttpsToast();
                    return true;
                }
            }
        }
        return false;
    }
}
