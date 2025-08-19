package X;

import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.search.EnterImSearchParams;
import com.ss.android.ugc.aweme.im.search.ui.sub.ImSubSearchActivity;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yKB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857360yKB {
    @JvmStatic
    public static void LIZ(EnterImSearchParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intent intent = new Intent(params.getActivity(), (Class<?>) ImSubSearchActivity.class);
        intent.putExtra("params", params);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(params.getActivity(), intent);
    }
}
