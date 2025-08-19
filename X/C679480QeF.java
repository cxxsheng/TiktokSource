package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editframe.InfiniRecordPreloadEditPageViews;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QeF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C679480QeF extends UIScene<C01J2, C1247104na> {
    public View a;
    public ImageView b;

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.a = findViewById(R.id.nq7);
        this.b = (ImageView) findViewById(R.id.nq2);
        View view2 = this.a;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS16S0200000_2(this, view2, 1156));
        }
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setImageResource(R.drawable.__res_0x7f0829ad);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 4273));
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Object reuseViewWithActvity$default;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (InfiniRecordPreloadEditPageViews.LIZ() && getActivity() != null && C679490QeG.LIZ(this)) {
            Nita nita = Nita.INSTANCE;
            String string = C695920RBj.class.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            AbsGlobalNitaView absGlobalNitaView = (AbsGlobalNitaView) nita.getNitaView(string);
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            reuseViewWithActvity$default = AbsGlobalNitaView.getReuseViewWithActvity$default(absGlobalNitaView, R.layout.__res_0x7f0d2e2c, activity, false, 4, null);
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e2c, container, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            reuseViewWithActvity$default = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        Intrinsics.checkNotNull(reuseViewWithActvity$default, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) reuseViewWithActvity$default;
    }
}
