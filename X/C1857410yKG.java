package X;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.search.EnterImSearchParams;
import com.ss.android.ugc.aweme.im.search.ui.ImSearchActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yKG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857410yKG {
    public static void LIZ(boolean z, View view, Activity activity, String from) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(from, "from");
        EnterImSearchParams enterImSearchParams = new EnterImSearchParams(activity);
        enterImSearchParams.setView(view);
        enterImSearchParams.setFrom(from);
        if (EnterpriseModeManager.LIZJ() || C1857460yKL.LIZJ) {
            enterImSearchParams.setHint("搜索联系人、群聊或聊天记录");
        }
        C579310Mh4.LIZJ().getClass();
        enterImSearchParams.setNeedAnim(z);
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        c1754050vdYLJ.LIZ.storeLong("key_use_search_times", c1754050vdYLJ.LIZ.getLong("key_use_search_times", 0L) + 1);
        Intent intent = new Intent(enterImSearchParams.getActivity(), (Class<?>) ImSearchActivity.class);
        intent.putExtra("params", enterImSearchParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(enterImSearchParams.getActivity(), intent);
        if (!IMExperienceOpt.LIZ(4)) {
            enterImSearchParams.getActivity().overridePendingTransition(R.anim.__res_0x7f0103ea, R.anim.__res_0x7f0103eb);
        }
    }
}
