package X;

import android.app.Activity;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.publish.PublishPageAnimation;
import com.ss.android.ugc.aweme.shortvideo.ui.als.AlsBridgeActivity;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rzb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C718200Rzb {
    public static void LIZ(Activity activity, AlsBridgeActivity.Params.InfiniPreview params, Integer num, PublishPageAnimation publishPageAnimation) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Intent intent = new Intent(activity, (Class<?>) AlsBridgeActivity.class);
        intent.putExtra("key_params", params);
        if (publishPageAnimation != null) {
            publishPageAnimation.LIZ(intent);
        }
        if (EnableLargeTransaction.LIZ()) {
            if (num != null) {
                LargeTransaction largeTransaction = LargeTransaction.LIZ;
                int iIntValue = num.intValue();
                boolean editBigIntentOpt = EditorPerfOptSwitch.LIZ().getEditBigIntentOpt();
                largeTransaction.getClass();
                LargeTransaction.LJIIJ(iIntValue, activity, intent, editBigIntentOpt);
            } else {
                LargeTransaction largeTransaction2 = LargeTransaction.LIZ;
                boolean editBigIntentOpt2 = EditorPerfOptSwitch.LIZ().getEditBigIntentOpt();
                largeTransaction2.getClass();
                LargeTransaction.LJIIIIZZ(activity, intent, editBigIntentOpt2);
            }
        } else if (num != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, num.intValue());
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        }
        if (publishPageAnimation != null) {
            publishPageAnimation.LIZLLL(activity);
        }
    }
}
