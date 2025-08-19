package X;

import O.O;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L29, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L29 {
    public static volatile boolean LIZ;

    public static void LIZ(Activity context, C0L2B listener) {
        Intent intent;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((C0L2A) ViewModelProviders.of((FragmentActivity) context).get(C0L2A.class)).a = listener;
        if (C0HDD.LIZJ(context)) {
            listener.onPermissionGranted();
            return;
        }
        LIZ = true;
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
                Intrinsics.checkNotNull(intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName()));
            } else {
                intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse(O.C("package:", context.getPackageName())));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.not30", "opnot2set1", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("NotificationRequestHelper", O.C("openNotificationSettings fail: ", e.getMessage()));
        }
    }
}
