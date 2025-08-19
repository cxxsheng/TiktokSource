package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.checkloginpage.ChatCheckLoginActivity;
import com.ss.android.ugc.aweme.im.service.model.IMAdLog;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "仅兼容存量调用")
/* renamed from: X.0jkj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1297220jkj {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, long j, String from, String str, String str2, String str3, IMAdLog iMAdLog, String str4, String str5, String str6, String str7, String str8, Bundle bundle, String str9) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(from, "from");
        if (PlatformAbility.LIZIZ.getAccount().isLogin()) {
            new C1727930uxQ(context, j, from, str, str2, str3, iMAdLog, str4, str5, str6, str8, bundle, str9).LIZIZ();
            return;
        }
        Intent intent = new Intent(context, (Class<?>) ChatCheckLoginActivity.class);
        intent.putExtra("extra_start_time", j);
        intent.putExtra("extra_from", from);
        intent.putExtra("extra_uid", str);
        intent.putExtra("extra_sec_uid", str2);
        intent.putExtra("extra_ext", str3);
        intent.putExtra("extra_imadlog", iMAdLog);
        intent.putExtra("activity_extra_json", str7);
        intent.putExtra("need_float_mode", str4);
        intent.putExtra("type", str5);
        intent.putExtra("cid", str6);
        intent.putExtra("enter_from", str8);
        intent.putExtra("extra_params", bundle);
        intent.addFlags(268435456);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
