package X;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.config.setting.GroupProxyActivitySwitch;
import com.ss.android.ugc.aweme.im.group.impl.common.ui.proxy.GroupTransparentProxyActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D6a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337810D6a {
    public static boolean LIZ(Context context, InterfaceC337820D6b onActivityCreatedCallBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onActivityCreatedCallBack, "onActivityCreatedCallBack");
        if (!((Boolean) GroupProxyActivitySwitch.LIZ.getValue()).booleanValue()) {
            return false;
        }
        GroupTransparentProxyActivity.b = onActivityCreatedCallBack;
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent(context, (Class<?>) GroupTransparentProxyActivity.class));
        return true;
    }
}
