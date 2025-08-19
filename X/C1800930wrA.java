package X;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0wrA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1800930wrA {
    public static boolean LIZIZ(Intent intent, Activity activity) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
            return true;
        } catch (ActivityNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.per.miu3", "safstac", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
            return false;
        }
    }

    public static void LIZ(Intent intent, String str) {
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("package://");
        sb.append(str);
        intent.setData(Uri.parse(StringBuilderCache.release(sb)));
        intent.putExtra("package", str);
        intent.setClassName("com.android.settings", "com.android.settings.applications.InstalledAppDetails");
    }
}
