package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.teen.profile.editprofile.item.TeenHeaderDetailActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L07, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L07 {
    public static void LIZ(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (activity != null) {
            Intent intent = new Intent(activity, (Class<?>) TeenHeaderDetailActivity.class);
            intent.putExtras(bundle);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
            activity.overridePendingTransition(0, 0);
        }
    }
}
