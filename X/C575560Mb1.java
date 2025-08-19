package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0Mb1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C575560Mb1 {
    public static void LIZ(Context context, String str) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.DIAL");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tel:");
        sb.append(str);
        intent.setData(Uri.parse(StringBuilderCache.release(sb)));
        intent.addFlags(268435456);
        if (context != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.int103", "trstac", "java/lang/Exception", ProfileManager.VERSION);
                UIUtils.displayToast(context, R.string.__res_0x7f114b85);
            }
        }
    }
}
