package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.profile.LiveNotificationSettingManagerActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05lX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1489205lX {
    public final boolean LIZ() {
        if (Live.getService() != null) {
            return Live.getService().getLiveNotificationSettingEnableShow();
        }
        return false;
    }

    public final void LIZIZ(Context context, Bundle arg) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arg, "arg");
        int i = LiveNotificationSettingManagerActivity.d;
        Intent intent = new Intent(context, (Class<?>) LiveNotificationSettingManagerActivity.class);
        intent.putExtras(arg);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
