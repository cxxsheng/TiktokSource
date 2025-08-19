package X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0H70, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H70 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Intent intent, Bundle bundle) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Intent.class.getDeclaredMethod("setHwFlags", Integer.TYPE), intent, new Object[]{1048576});
        } catch (ReflectiveOperationException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha10.ShareMultiWindowUtils", "setHwFlags", "java/lang/ReflectiveOperationException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setHwFlags ");
            sb.append(e);
            CrashlyticsWrapper.log("ShareMultiWindowUtils", StringBuilderCache.release(sb));
        }
        bundle.putInt("android.activity.windowingMode", 102);
    }

    public static Intent LIZ(PackageManager pm, String packageName, Context context) {
        Intrinsics.checkNotNullParameter(pm, "pm");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(context, "context");
        CrashlyticsWrapper.log("ShareMultiWindowUtils", "开启小窗跳转功能-----");
        Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(pm, packageName);
        Intrinsics.checkNotNull(intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage);
        intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.addFlags(268435456);
        intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.setAction("android.intent.action.SEND");
        intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.putExtra("srcPackageName", context.getPackageName());
        intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.putExtra("dstPackageName", packageName);
        intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.putExtra("oneStepTime", System.currentTimeMillis());
        return intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage;
    }
}
