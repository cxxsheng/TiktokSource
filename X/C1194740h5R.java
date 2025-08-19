package X;

import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h5R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1194740h5R extends AmeBaseFragment {
    public VisualSearchViewModel c;
    public RelativeLayout d;
    public ImageView e;
    public RelativeLayout f;
    public InterfaceC1194750h5S g;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/visualsearch/fragment/VisualSearchBackgroundFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VisualSearchBackgroundFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        InterfaceC1194750h5S interfaceC1194750h5S = this.g;
        if (interfaceC1194750h5S != null) {
            interfaceC1194750h5S.onDestroy();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        InterfaceC1194750h5S interfaceC1194750h5S = this.g;
        if (interfaceC1194750h5S != null) {
            interfaceC1194750h5S.onConfigurationChanged(newConfig);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        NextLiveData<VisualSearchParams> nextLiveDataAl1;
        VisualSearchParams value;
        super.onCreate(bundle);
        this.c = C1194790h5W.LIZ(getActivity());
        C837900WnB.LIZ(getActivity());
        VisualSearchViewModel visualSearchViewModel = this.c;
        if (visualSearchViewModel != null && (nextLiveDataAl1 = visualSearchViewModel.al1()) != null && (value = nextLiveDataAl1.getValue()) != null) {
            value.getScanType();
        }
        if (C1190240gyB.LIZ(this.c)) {
            BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b347878", (String) null);
        }
    }

    public final void uV(InterfaceC1194750h5S interfaceC1194750h5S) {
        ImageView imageView;
        if (Intrinsics.areEqual(interfaceC1194750h5S, this.g)) {
            return;
        }
        InterfaceC1194750h5S interfaceC1194750h5S2 = this.g;
        if (interfaceC1194750h5S2 != null) {
            interfaceC1194750h5S2.detach();
        }
        this.g = interfaceC1194750h5S;
        RelativeLayout relativeLayout = this.d;
        if (relativeLayout != null && (imageView = this.e) != null && interfaceC1194750h5S != null) {
            interfaceC1194750h5S.LIZ(this, relativeLayout, imageView, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        InterfaceC1194750h5S interfaceC1194750h5S = this.g;
        if (interfaceC1194750h5S != null) {
            interfaceC1194750h5S.LIZ(this, this.d, this.e, true);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        NextLiveData<VisualSearchParams> nextLiveDataAl1;
        VisualSearchParams value;
        RelativeLayout relativeLayout;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d300f, viewGroup, false);
        RelativeLayout relativeLayout2 = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4wy_res_0x7f0ac845);
        if (relativeLayout2 == null) {
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        this.d = relativeLayout2;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4wz_res_0x7f0ac846);
        if (imageView == null) {
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        this.e = imageView;
        this.f = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.w9f);
        VisualSearchViewModel visualSearchViewModel = this.c;
        if (visualSearchViewModel != null && (nextLiveDataAl1 = visualSearchViewModel.al1()) != null && (value = nextLiveDataAl1.getValue()) != null && value.isSuggestMode() == 1 && (relativeLayout = this.f) != null) {
            relativeLayout.setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80000000")));
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
