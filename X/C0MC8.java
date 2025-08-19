package X;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.favorites.auto_group.CollectFolderAutoGroupActivity;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MC8, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MC8 {
    public static void LIZ(Context from, String str, String enterFrom) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            Intent intent = new Intent(from, (Class<?>) CollectFolderAutoGroupActivity.class);
            intent.putExtra("tag_name", str);
            intent.putExtra("enter_from", enterFrom);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(from, intent);
        }
    }
}
