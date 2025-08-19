package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Ez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1363005Ez extends C05F0 {
    public C05F4 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1363005Ez(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.a7b), new ACListenerS40S0100000_2(this, 441));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4a3_res_0x7f0ac4d3), new ACListenerS40S0100000_2(this, 442));
    }

    @Override // X.C05F0
    public final void h2(C05F4 panelItem) {
        Intrinsics.checkNotNullParameter(panelItem, "panelItem");
        this.a = panelItem;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.a7c);
        UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setSelected(false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4a4_res_0x7f0ac4d4);
        UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setSelected(false);
        Object objLIZIZ = panelItem.LIZIZ();
        Intrinsics.checkNotNull(objLIZIZ, "null cannot be cast to non-null type com.bytedance.android.live.livepkaudience.emoji.panel.DigitShowModeData");
        C05F1 c05f1 = (C05F1) objLIZIZ;
        for (int i : c05f1.LIZ) {
            if (i != 1) {
                if (i == 2) {
                    UtilityKotlinExtentionsKt.LJIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.a7c));
                }
            } else {
                UtilityKotlinExtentionsKt.LJIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4a4_res_0x7f0ac4d4));
            }
        }
        int i2 = c05f1.LIZIZ;
        if (i2 != 1) {
            if (i2 == 2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.a7c).setSelected(true);
                return;
            }
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4a4_res_0x7f0ac4d4).setSelected(true);
    }
}
