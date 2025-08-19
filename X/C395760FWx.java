package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperSettingActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FWx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395760FWx {
    public static void LIZ(Context context, Integer num, String str, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intent intent = new Intent(context, (Class<?>) WallpaperSettingActivity.class);
        intent.putExtra("conversation_id", str);
        intent.putExtra("enter_from", enterFrom);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        } else if (num != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult((Activity) context, intent, num.intValue());
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
