package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;

/* renamed from: X.05iN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1469605iN {
    public static void LIZ(Context context, String str) {
        String strRelease;
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (!TextUtils.isEmpty(str) && !curUserId.equals(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("snssdk143://profile?uid=");
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "snssdk143://main_activity";
        }
        Uri uri = Uri.parse(strRelease);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
