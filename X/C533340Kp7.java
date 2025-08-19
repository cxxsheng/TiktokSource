package X;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.im.mangguo.answer.IMGuessFacialActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kp7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533340Kp7 {
    public static void LIZ(FragmentActivity activity, C533330Kp6 facialInfo) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(facialInfo, "facialInfo");
        Intent intent = new Intent(activity, (Class<?>) IMGuessFacialActivity.class);
        intent.putExtra("uid", facialInfo.LIZ);
        intent.putExtra("topic_id", facialInfo.LIZIZ);
        intent.putExtra("reflow_cid", facialInfo.LIZJ);
        intent.putExtra("conversation_short_id", facialInfo.LIZLLL);
        intent.putExtra("exercise_conversation_short_id", facialInfo.LJ);
        intent.putExtra("conversation_type", facialInfo.LJFF);
        intent.putExtra("message_id", facialInfo.LJI);
        intent.putExtra("reflow_msg_id", facialInfo.LJII);
        intent.putExtra("is_from_back_flow", facialInfo.LJIIIIZZ);
        intent.putExtra("is_mute", facialInfo.LJIIJ);
        intent.putExtra("activity_enter_from", facialInfo.LJIIIZ);
        intent.putExtra("mango_reflow_channel", facialInfo.LJIIJJI);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }
}
