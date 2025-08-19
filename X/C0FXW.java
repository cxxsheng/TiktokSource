package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupSettingsFragmentContainerActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FXW, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FXW {
    public static void LIZ(Context context, Class fragmentClass, Bundle args) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentClass, "fragmentClass");
        Intrinsics.checkNotNullParameter(args, "args");
        Intent intent = new Intent(context, (Class<?>) GroupSettingsFragmentContainerActivity.class);
        intent.putExtra("fragment_class", fragmentClass);
        intent.putExtra("fragment_args", args);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
