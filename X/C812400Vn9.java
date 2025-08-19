package X;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.login.PushLoginActivity;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vn9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C812400Vn9 {
    @JvmStatic
    public static Intent LIZ(Context context, Intent intent, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!AppMonitor.INSTANCE.isHomeActivityLaunch()) {
            Intent intent2 = new Intent();
            AppContextManager.INSTANCE.getClientType();
            intent2.setClassName(context, "com.ss.android.ugc.aweme.main.MainActivity");
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent2);
        }
        Intent intent3 = new Intent(context, (Class<?>) PushLoginActivity.class);
        if (intent != null) {
            intent3.putExtra("next_step", intent);
            intent3.putExtra("is_build_from_smart_router", true);
        }
        intent3.putExtra("multi_account_push_uid", str);
        return intent3;
    }
}
