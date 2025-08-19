package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0qSA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554790qSA {
    public static void LIZIZ(Intent intent, String str) {
        boolean z;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("hide_bar");
        boolean z2 = true;
        if (!TextUtils.isEmpty(queryParameter)) {
            try {
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.ut.BrowserUtils", "applyUrlStyle", "java/lang/NumberFormatException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (Integer.parseInt(queryParameter) <= 0) {
                z = false;
            } else {
                z = true;
            }
            intent.putExtra("hide_bar", z);
        }
        String queryParameter2 = uri.getQueryParameter("hide_nav_bar");
        if (!TextUtils.isEmpty(queryParameter2)) {
            try {
            } catch (NumberFormatException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ug.sd.lu.im.ut.BrowserUtils", "applyUrlStyle", "java/lang/NumberFormatException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            if (Integer.parseInt(queryParameter2) <= 0) {
                z2 = false;
            }
            intent.putExtra("hide_bar", z2);
        }
    }

    public static Intent LIZJ(Context context, String str) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("packageName = ");
        sb.append(str);
        sb.append(", context is null: ");
        if (context == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C1160410gC4.LIZJ("BrowserUtils", StringBuilderCache.release(sb));
        if (context == null || TextUtils.isEmpty(str)) {
            return null;
        }
        Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(context.getPackageManager(), str);
        if (intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage == null) {
            C1160410gC4.LIZJ("BrowserUtils", "getLaunchIntentForPackage intent is null");
            return null;
        }
        if (!intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.hasCategory("android.intent.category.LAUNCHER")) {
            intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
        }
        intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.setPackage(null);
        intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.addFlags(2097152);
        intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.addFlags(268435456);
        return intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage;
    }

    public static void LIZLLL(Bundle bundle, String str) {
        Uri uri;
        if (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null) {
            return;
        }
        String queryParameter = uri.getQueryParameter("webview_bg_color");
        if (!TextUtils.isEmpty(queryParameter)) {
            bundle.putString("webview_bg_color", queryParameter);
        }
        String queryParameter2 = uri.getQueryParameter("page_keep_alive");
        if (!TextUtils.isEmpty(queryParameter2)) {
            boolean z = false;
            try {
                if (Integer.parseInt(queryParameter2) > 0) {
                    z = true;
                }
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.ut.BrowserUtils", "handleFragmentBundle", "java/lang/NumberFormatException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            bundle.putBoolean("page_keep_alive", z);
        }
        String queryParameter3 = uri.getQueryParameter("webview_text_zoom");
        if (!TextUtils.isEmpty(queryParameter3)) {
            bundle.putString("webview_text_zoom", queryParameter3);
        }
    }

    public static void LIZ(Intent intent, Uri uri) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        String queryParameter = uri.getQueryParameter("hide_bar");
        if (!TextUtils.isEmpty(queryParameter)) {
            try {
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.ut.BrowserUtils", "applyBrowserBtnStyleToIntent", "java/lang/NumberFormatException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (Integer.parseInt(queryParameter) <= 0) {
                z = false;
            } else {
                z = true;
            }
            intent.putExtra("hide_bar", z);
        }
        String queryParameter2 = uri.getQueryParameter("hide_nav_bar");
        if (!TextUtils.isEmpty(queryParameter2)) {
            try {
            } catch (NumberFormatException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ug.sd.lu.im.ut.BrowserUtils", "applyBrowserBtnStyleToIntent", "java/lang/NumberFormatException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            if (Integer.parseInt(queryParameter2) <= 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            intent.putExtra("hide_bar", z2);
        }
        String queryParameter3 = uri.getQueryParameter("hide_status_bar");
        if (!TextUtils.isEmpty(queryParameter3)) {
            try {
                if (Integer.parseInt(queryParameter3) > 0) {
                    intent.putExtra("hide_status_bar", true);
                }
            } catch (NumberFormatException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.ug.sd.lu.im.ut.BrowserUtils", "applyBrowserBtnStyleToIntent", "java/lang/NumberFormatException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
        }
        String queryParameter4 = uri.getQueryParameter("hide_back_button");
        if (!TextUtils.isEmpty(queryParameter4)) {
            try {
            } catch (NumberFormatException e4) {
                CatcherTrace.reportThrowable(e4, "c.b.ug.sd.lu.im.ut.BrowserUtils", "applyBrowserBtnStyleToIntent", "java/lang/NumberFormatException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
            }
            if (Integer.parseInt(queryParameter4) <= 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            intent.putExtra("hide_back_button", z3);
        }
        String queryParameter5 = uri.getQueryParameter("hide_back_btn");
        if (!TextUtils.isEmpty(queryParameter5)) {
            try {
            } catch (NumberFormatException e5) {
                CatcherTrace.reportThrowable(e5, "c.b.ug.sd.lu.im.ut.BrowserUtils", "applyBrowserBtnStyleToIntent", "java/lang/NumberFormatException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
            }
            if (Integer.parseInt(queryParameter5) <= 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            intent.putExtra("hide_back_button", z4);
        }
        String queryParameter6 = uri.getQueryParameter("back_button_color");
        if (!TextUtils.isEmpty(queryParameter6)) {
            intent.putExtra("back_button_color", queryParameter6);
        }
        String queryParameter7 = uri.getQueryParameter("back_button_icon");
        if (!TextUtils.isEmpty(queryParameter7)) {
            intent.putExtra("back_button_icon", queryParameter7);
        }
        String queryParameter8 = uri.getQueryParameter("back_button_position");
        if (!TextUtils.isEmpty(queryParameter8)) {
            intent.putExtra("back_button_position", queryParameter8);
        }
        String queryParameter9 = uri.getQueryParameter("status_bar_color");
        if (!TextUtils.isEmpty(queryParameter9)) {
            intent.putExtra("status_bar_text_color", queryParameter9);
        }
        String queryParameter10 = uri.getQueryParameter("status_bar_text_color");
        if (!TextUtils.isEmpty(queryParameter10)) {
            intent.putExtra("status_bar_text_color", queryParameter10);
        }
        String queryParameter11 = uri.getQueryParameter("status_bar_background");
        if (!TextUtils.isEmpty(queryParameter11)) {
            intent.putExtra("status_bar_bg_color", queryParameter11);
        }
        String queryParameter12 = uri.getQueryParameter("status_bar_bg_color");
        if (!TextUtils.isEmpty(queryParameter12)) {
            intent.putExtra("status_bar_bg_color", queryParameter12);
        }
        String queryParameter13 = uri.getQueryParameter("webview_bg_color");
        if (!TextUtils.isEmpty(queryParameter13)) {
            intent.putExtra("webview_bg_color", queryParameter13);
        }
        String queryParameter14 = uri.getQueryParameter("soft_input_mode");
        if (!TextUtils.isEmpty(queryParameter14)) {
            intent.putExtra("soft_input_mode", queryParameter14);
        }
        String queryParameter15 = uri.getQueryParameter("page_keep_alive");
        if (!TextUtils.isEmpty(queryParameter15)) {
            try {
            } catch (NumberFormatException e6) {
                CatcherTrace.reportThrowable(e6, "c.b.ug.sd.lu.im.ut.BrowserUtils", "applyBrowserBtnStyleToIntent", "java/lang/NumberFormatException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
            }
            if (Integer.parseInt(queryParameter15) <= 0) {
                z5 = false;
            } else {
                z5 = true;
            }
            intent.putExtra("page_keep_alive", z5);
        }
        String queryParameter16 = uri.getQueryParameter("webview_text_zoom");
        if (!TextUtils.isEmpty(queryParameter16)) {
            intent.putExtra("webview_text_zoom", queryParameter16);
        }
        String queryParameter17 = uri.getQueryParameter("disableHistory");
        if (!TextUtils.isEmpty(queryParameter17)) {
            try {
            } catch (NumberFormatException e7) {
                CatcherTrace.reportThrowable(e7, "c.b.ug.sd.lu.im.ut.BrowserUtils", "applyBrowserBtnStyleToIntent", "java/lang/NumberFormatException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e7);
            }
            if (Integer.parseInt(queryParameter17) <= 0) {
                z6 = false;
            } else {
                z6 = true;
            }
            intent.putExtra("disableHistory", z6);
        }
        String queryParameter18 = uri.getQueryParameter(MiPushMessage.KEY_TITLE);
        if (!TextUtils.isEmpty(queryParameter18)) {
            intent.putExtra(MiPushMessage.KEY_TITLE, queryParameter18);
        }
        String queryParameter19 = uri.getQueryParameter("bundle_user_webview_title");
        if (!TextUtils.isEmpty(queryParameter19) && ProfileManager.VERSION.equals(queryParameter19)) {
            intent.putExtra("bundle_user_webview_title", true);
        }
        String queryParameter20 = uri.getQueryParameter("hide_more");
        if (!TextUtils.isEmpty(queryParameter20) && ProfileManager.VERSION.equals(queryParameter20)) {
            intent.putExtra("hide_more", true);
        }
        intent.putExtra("translucent_navigationbar", uri.getBooleanQueryParameter("translucent_navigationbar", false));
        intent.putExtra("hide_loading", uri.getBooleanQueryParameter("hide_loading", false));
    }
}
