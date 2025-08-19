package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.publish.feedpreview.PublishFakeFeedView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SbY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C728770SbY extends UIScene<C728780SbZ, C728810Sbc> {
    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        PublishFakeFeedView publishFakeFeedView = (PublishFakeFeedView) findViewById(R.id.ik__res_0x7f0a3b4a);
        if (publishFakeFeedView != null) {
            publishFakeFeedView.LIZ(new C728750SbW(Boolean.valueOf(getUiStates().getState().LIZ), Boolean.valueOf(getUiStates().getState().LIZIZ), getUiStates().getState().LIZJ, getUiStates().getState().LIZLLL));
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e32, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
