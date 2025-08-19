package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.watchlater.activity.WatchLaterListActivity;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05n5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1498805n5 {
    @JvmStatic
    public static void LIZ(Context context, Bundle params, List list, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (context == null) {
            return;
        }
        WatchLaterListActivity.C = list;
        Intent intent = new Intent(context, (Class<?>) WatchLaterListActivity.class);
        intent.putExtras(params);
        if (z) {
            intent.setData(Uri.parse("//aweme/watch_later_list"));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
