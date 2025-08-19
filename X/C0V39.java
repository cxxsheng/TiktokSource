package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.experiment.FeedAvatarAreaEnlargeOpt;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V39, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V39 implements InterfaceC807680VfX {
    @Override // X.InterfaceC807680VfX
    public final void LIZ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id._3z0_res_0x7f0ac275);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            int iLIZ = FeedAvatarAreaEnlargeOpt.LIZ();
            if (iLIZ != 1) {
                if (iLIZ != 2) {
                    if (iLIZ != 3) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(4);
                    } else {
                        layoutParams2.height = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(78.0f))).intValue();
                        layoutParams2.setMargins(0, ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(10.0f))).intValue(), 0, 0);
                    }
                } else {
                    layoutParams2.height = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(70.0f))).intValue();
                    layoutParams2.setMargins(0, ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(18.0f))).intValue(), 0, 0);
                }
            } else {
                layoutParams2.height = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(62.0f))).intValue();
                layoutParams2.setMargins(0, ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(26.0f))).intValue(), 0, 0);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(root, 4606));
        }
    }
}
