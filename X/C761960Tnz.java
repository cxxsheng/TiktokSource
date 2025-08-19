package X;

import Y.ACListenerS16S0200000_2;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.utils.EditLayoutViewIds;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tnz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761960Tnz extends UIScene<C415400GAl, C1256804p9> {
    public AutoRTLImageView a;

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        AutoRTLImageView autoRTLImageView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.a = (AutoRTLImageView) findViewById(R.id.anp);
        if (getUiActions().LIZJ.invoke().booleanValue() && (autoRTLImageView = this.a) != null) {
            autoRTLImageView.setImageResource(R.drawable.__res_0x7f083284);
        }
        AutoRTLImageView autoRTLImageView2 = this.a;
        if (autoRTLImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(autoRTLImageView2, new ACListenerS16S0200000_2(this, autoRTLImageView2, 1174));
            getUiActions().LIZIZ.invoke(autoRTLImageView2);
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        int iLIZ = EditLayoutViewIds.LIZ("scene_infini_edit_container_title_bar");
        if (C0RSY.LIZ(iLIZ, "InfiniTitleBarScene")) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            View viewLIZIZ = C0RSY.LIZIZ(activityRequireActivity, iLIZ, "InfiniTitleBarScene");
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewLIZIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, iLIZ, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
