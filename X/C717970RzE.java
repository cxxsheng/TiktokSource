package X;

import android.app.Activity;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.tools.infini.core.BussinessData;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniCommonEditActivity;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniScenario;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RzE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C717970RzE {
    public static void LIZIZ(Activity activity, Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            boolean editBigIntentOpt = EditorPerfOptSwitch.LIZ().getEditBigIntentOpt();
            largeTransaction.getClass();
            LargeTransaction.LJIIIIZZ(activity, intent, editBigIntentOpt);
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }

    public static Intent LIZ(Activity activity, InfiniScenario scenario, BussinessData bussinessData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        Intent intent = new Intent(activity, (Class<?>) InfiniCommonEditActivity.class);
        intent.putExtra("scenario_type", scenario.getTag());
        intent.putExtra("bussiness_data", bussinessData);
        return intent;
    }

    public static void LIZJ(Activity activity, int i, Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            boolean editBigIntentOpt = EditorPerfOptSwitch.LIZ().getEditBigIntentOpt();
            largeTransaction.getClass();
            LargeTransaction.LJIIJ(i, activity, intent, editBigIntentOpt);
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, i);
    }
}
