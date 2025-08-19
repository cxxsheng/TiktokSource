package X;

import android.app.Activity;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.compliance.api.model.TimingCloseType;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.TimingCloseActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kJj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1318920kJj {
    public static void LIZ(Activity activity, long j, TimingCloseType type, boolean z, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(type, "type");
        Intent intent = new Intent(activity, (Class<?>) TimingCloseActivity.class);
        intent.putExtra("COUNTDOWN_TIME_MINUTE", j);
        intent.putExtra("is_landscape_status", z);
        intent.putExtra("timing_close_type", type.ordinal());
        intent.putExtra("pre_page", str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }
}
