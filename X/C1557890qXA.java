package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.android.rifle.container.RifleContainerActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.applinksdk.model.AppLinkEventConfig;
import java.net.URLDecoder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0qXA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557890qXA {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(String str) {
        String lowerCase;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str != null) {
            lowerCase = str.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
        } else {
            lowerCase = null;
        }
        if (!TextUtils.equals("sslocal", lowerCase) && !TextUtils.equals("localsdk", lowerCase)) {
            return false;
        }
        return true;
    }

    public static Intent LIZ(Context context, Uri uri) {
        try {
            Intent intent = new Intent(context, (Class<?>) RifleContainerActivity.class);
            String queryParameter = uri.getQueryParameter("url");
            if (StringUtils.isEmpty(queryParameter)) {
                return null;
            }
            intent.setData(Uri.parse(URLDecoder.decode(queryParameter, "UTF-8")));
            return intent;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ut.RifleOpenUtils", "handleWebViewBrowser", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static boolean LJ(Context context, String str, String str2, String str3, String str4) {
        long jLongValue;
        Long longOrNull;
        C12VO c12vo = new C12VO();
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        c12vo.LIZ.LIZIZ = jLongValue;
        if (str2 == null) {
            str2 = "";
        }
        c12vo.LIZ.LJ = str2;
        if (str3 == null) {
            str3 = "";
        }
        c12vo.LIZ.LJI = str3;
        if (str4 == null) {
            str4 = "";
        }
        c12vo.LIZ.LJFF = str4;
        C12VK c12vkLIZ = c12vo.LIZ();
        C12VQ c12vq = new C12VQ();
        AppLinkEventConfig appLinkEventConfig = c12vq.LIZ;
        appLinkEventConfig.LJI = true;
        appLinkEventConfig.LIZLLL = "landing_ad";
        AppLinkEventConfig appLinkEventConfigLIZ = c12vq.LIZ();
        C19808412Vj.LIZ.getClass();
        return C19808412Vj.LIZ(context, c12vkLIZ, appLinkEventConfigLIZ).LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0062 A[Catch: Exception -> 0x011d, TryCatch #0 {Exception -> 0x011d, blocks: (B:5:0x0004, B:7:0x000f, B:9:0x0015, B:13:0x002d, B:17:0x003b, B:19:0x0041, B:21:0x0049, B:23:0x0053, B:27:0x005c, B:29:0x0062, B:37:0x0077, B:41:0x00a1, B:53:0x00db, B:55:0x00e4, B:59:0x0106, B:61:0x010c), top: B:70:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0077 A[Catch: Exception -> 0x011d, TRY_ENTER, TryCatch #0 {Exception -> 0x011d, blocks: (B:5:0x0004, B:7:0x000f, B:9:0x0015, B:13:0x002d, B:17:0x003b, B:19:0x0041, B:21:0x0049, B:23:0x0053, B:27:0x005c, B:29:0x0062, B:37:0x0077, B:41:0x00a1, B:53:0x00db, B:55:0x00e4, B:59:0x0106, B:61:0x010c), top: B:70:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b3 A[Catch: Exception -> 0x011a, TRY_ENTER, TryCatch #1 {Exception -> 0x011a, blocks: (B:11:0x001f, B:31:0x006a, B:33:0x0070, B:39:0x0086, B:44:0x00b3, B:46:0x00c2, B:48:0x00c8, B:51:0x00cf, B:57:0x00ff, B:63:0x0112), top: B:72:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00db A[Catch: Exception -> 0x011d, TRY_ENTER, TryCatch #0 {Exception -> 0x011d, blocks: (B:5:0x0004, B:7:0x000f, B:9:0x0015, B:13:0x002d, B:17:0x003b, B:19:0x0041, B:21:0x0049, B:23:0x0053, B:27:0x005c, B:29:0x0062, B:37:0x0077, B:41:0x00a1, B:53:0x00db, B:55:0x00e4, B:59:0x0106, B:61:0x010c), top: B:70:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(android.content.Context r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1557890qXA.LIZJ(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String):boolean");
    }
}
