package X;

import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.face2face.group.model.EnterF2fParams;
import com.ss.android.ugc.aweme.im.face2face.group.F2fGroupCreateActivity;
import com.ss.android.ugc.aweme.im.face2face.group.setting.ABHlgF2fConfigExperiment2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lp4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376790lp4 {
    public static void LIZ(Context context, EnterF2fParams params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getAccount().LJI()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(platformAbility.getApplication().getApplicationContext(), platformAbility.getApplication().getApplicationContext().getString(R.string.__res_0x7f113be9), 0));
            return;
        }
        Intent intent = new Intent(context, (Class<?>) F2fGroupCreateActivity.class);
        intent.putExtra("enter_params", params);
        C1376630loo c1376630loo = EnterF2fParams.Companion;
        C1376710low callback = params.getCallback();
        c1376630loo.getClass();
        EnterF2fParams.enterF2fCallback = callback;
        if (params.getHlgParamsFor2023() == null && ABHlgF2fConfigExperiment2.LIZIZ().LIZJ().length() > 0) {
            EnterF2fParams.HlgParamsFor2023 hlgParamsFor2023 = new EnterF2fParams.HlgParamsFor2023();
            String strLIZJ = ABHlgF2fConfigExperiment2.LIZIZ().LIZJ();
            if (Intrinsics.areEqual(strLIZJ, "text")) {
                hlgParamsFor2023.setWordUiForHLG(true);
            } else if (Intrinsics.areEqual(strLIZJ, "num")) {
                hlgParamsFor2023.setNumberUiForHLG(true);
            }
            ABHlgF2fConfigExperiment2.LIZ(hlgParamsFor2023);
            params.setHlgParamsFor2023(hlgParamsFor2023);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
