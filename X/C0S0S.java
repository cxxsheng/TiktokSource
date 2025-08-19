package X;

import android.app.Activity;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.memories.data.pastmemory.LaunchMemoriesListConfig;
import com.ss.android.ugc.aweme.memories.ui.list.MemoriesListActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S0S, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S0S {
    public static void LIZ(Activity activity, LaunchMemoriesListConfig launchMemoriesListConfig) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent();
        intent.setClass(activity, MemoriesListActivity.class);
        intent.addFlags(603979776);
        intent.putExtra("INTENT_KEY_CONFIG", launchMemoriesListConfig);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }
}
