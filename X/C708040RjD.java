package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.gamora.editor.text.TextEditingActivity;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RjD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708040RjD {
    /* JADX WARN: Type inference failed for: r0v10, types: [T, kotlin.Unit] */
    @JvmStatic
    public static void LIZ(Context context, Intent intent) {
        Activity activity;
        Activity activity2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.setClass(context, TextEditingActivity.class);
        int intExtra = intent.getIntExtra("extra_request_code", -1);
        if (intExtra != -1) {
            if ((context instanceof Activity) && (activity2 = (Activity) context) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity2, intent, intExtra);
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    activity2.overridePendingTransition(R.anim.fade_in, R.anim.activity_no_anim);
                    callResult.value = Unit.INSTANCE;
                }
                callScope.getCallResult();
            }
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                activity.overridePendingTransition(R.anim.bottom_in, R.anim.activity_no_anim);
            }
        }
        AVPerformance.a.start("tool_performance_open_origin_text_edit", "startTextEditingActivity");
    }
}
