package X;

import Y.ACListenerS16S0200000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Zf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1415605Zf implements InterfaceC1621480sBj<InterfaceC1621240sBL> {
    public final PluginProperty<Integer> LIZ;
    public final /* synthetic */ C1621340sBV LIZIZ;

    @Override // X.InterfaceC1621480sBj
    public final View LIZ(ViewGroup parentView) throws Throwable {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parentView.getContext()), R.layout.__res_0x7f0d4333, parentView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public C1415605Zf(C1621340sBV c1621340sBV) {
        this.LIZIZ = c1621340sBV;
        PluginProperty<Integer> pluginProperty = new PluginProperty<>("audience_public_screen_config_red_dot_show_count", 0);
        this.LIZ = pluginProperty;
        if (pluginProperty.LIZ().intValue() < 3) {
            C289910BHu.LJ(pluginProperty, Integer.valueOf(pluginProperty.LIZ().intValue() + 1));
        }
    }

    @Override // X.InterfaceC1621480sBj
    public final void LIZIZ(View itemView, InterfaceC1621240sBL model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.red_dot);
        if (this.LIZ.LIZ().intValue() < 3) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            UtilityKotlinExtentionsKt.LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS16S0200000_2(this.LIZIZ, this, NitaOptAB.OPEN_ALL));
    }
}
