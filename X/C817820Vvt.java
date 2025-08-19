package X;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.provider.Telephony;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;

/* renamed from: X.0Vvt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817820Vvt {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FragmentActivity fragmentActivity, String str, String str2) {
        if (fragmentActivity == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("smsto:");
        sb.append(str);
        Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse(StringBuilderCache.release(sb)));
        String defaultSmsPackage = Telephony.Sms.getDefaultSmsPackage(fragmentActivity);
        intent.putExtra("sms_body", str2);
        if (!TextUtils.isEmpty(defaultSmsPackage)) {
            intent.setPackage(defaultSmsPackage);
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(fragmentActivity, intent);
        } catch (ActivityNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.ut.sha95", "shtsms", "android/content/ActivityNotFoundException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
        }
    }
}
