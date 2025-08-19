package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qXv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1558360qXv {
    public static void LIZ(Context context, Intent intent) {
        if (context != null && intent != null) {
            AppJumpEntry.startActivity(context, intent, TokenCert.Companion.with("bpea-legacy_ad_open_appjump"));
        }
    }

    public static boolean LIZJ(Context context, String str) {
        String queryParameter;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        if (!uri.isHierarchical()) {
            return false;
        }
        if (!TextUtils.equals(uri.getQueryParameter("isAds"), ProfileManager.VERSION) && (((queryParameter = uri.getQueryParameter("url")) == null && (queryParameter = uri.getQueryParameter("surl")) == null) || !Intrinsics.areEqual(Uri.parse(queryParameter).getQueryParameter("isAds"), ProfileManager.VERSION))) {
            return false;
        }
        if (!NetworkUtils.LIZJ(str) && ((!TextUtils.equals(uri.getHost(), "webview") && !TextUtils.equals(uri.getHost(), "lynxview")) || (!TextUtils.equals(uri.getScheme(), "aweme") && !TextUtils.equals(uri.getScheme(), "sslocal")))) {
            return false;
        }
        SmartRouter.buildRoute(context, str).open();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0103  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(android.content.Context r17, java.lang.String r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1558360qXv.LIZIZ(android.content.Context, java.lang.String, java.lang.String):boolean");
    }
}
