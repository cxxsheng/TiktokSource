package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.common.utils.UExKt;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.im.abtest.ImPublicGroupEmptyViewSetting;
import com.ss.android.ugc.aweme.im.abtest.PublicGroupEmptyViewConfig;
import com.ss.android.ugc.aweme.im.abtest.PublicGroupEmptyViewDetail;
import com.ss.android.ugc.aweme.im.sdk.chat.IBackPressOwner;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.view.PublicGroupEmptyView;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.SelfFansGroupViewModel;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xl8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1835630xl8 extends AmeBaseFragment implements InterfaceC1834930xk0 {
    public Map<Integer, View> c = new LinkedHashMap();
    public SelfFansGroupViewModel d;
    public ViewGroup e;
    public PublicGroupEmptyView f;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/group/fansgroup/SelfFansGroupEmptyFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SelfFansGroupEmptyFragment";
    }

    @Override // X.InterfaceC1834930xk0
    public final boolean onBackPressed() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final String uV() throws Resources.NotFoundException {
        if (C0FQE.LIZIZ().getOnlyCreateServiceGroup()) {
            String string = getResources().getString(R.string.__res_0x7f113de9);
            Intrinsics.checkNotNull(string);
            return string;
        }
        if (C0FQE.LIZIZ().getCanCreatePublicGroup()) {
            String string2 = getResources().getString(R.string.__res_0x7f113de2);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        IBackPressOwner iBackPressOwner;
        super.onCreate(bundle);
        if (getActivity() instanceof IBackPressOwner) {
            KeyEventDispatcher.Component activity = getActivity();
            if ((activity instanceof IBackPressOwner) && (iBackPressOwner = (IBackPressOwner) activity) != null) {
                iBackPressOwner.addBackPressObserver(this);
            }
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            SelfFansGroupViewModel selfFansGroupViewModel = (SelfFansGroupViewModel) ViewModelProviders.of(activity2).get(SelfFansGroupViewModel.class);
            Intrinsics.checkNotNullParameter(selfFansGroupViewModel, "<set-?>");
            this.d = selfFansGroupViewModel;
        }
    }

    public final void vV(boolean z) {
        boolean z2;
        DuxTextView duxTextView;
        int iLIZIZ;
        ImTextTitleBar imTextTitleBar = (ImTextTitleBar) requireActivity().findViewById(R.id.xqr);
        if (imTextTitleBar == null) {
            imTextTitleBar = (ImTextTitleBar) requireActivity().findViewById(R.id.title_bar);
        }
        ViewGroup viewGroup = this.e;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        PublicGroupEmptyView publicGroupEmptyView = this.f;
        if (publicGroupEmptyView != null) {
            if (uV().length() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            publicGroupEmptyView.setVisibility(0);
            PublicGroupEmptyViewConfig publicGroupEmptyViewConfig = (PublicGroupEmptyViewConfig) ImPublicGroupEmptyViewSetting.LIZIZ.getValue();
            publicGroupEmptyView.a.setText(publicGroupEmptyViewConfig.getTitle());
            publicGroupEmptyView.b.setText(publicGroupEmptyViewConfig.getDes());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(publicGroupEmptyView.c);
            List<PublicGroupEmptyViewDetail> list = publicGroupEmptyViewConfig.getList();
            if (list != null) {
                int i = 0;
                for (PublicGroupEmptyViewDetail p : list) {
                    LinearLayout linearLayout = publicGroupEmptyView.c;
                    Context context = publicGroupEmptyView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C10736041r c10736041r = new C10736041r(context);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c10736041r, new ConstraintLayout.LayoutParams(-1, -2));
                    if (i == 0) {
                        iLIZIZ = 0;
                    } else {
                        iLIZIZ = UExKt.LIZIZ(32);
                    }
                    IMExtKt.LJIILL(c10736041r, iLIZIZ);
                    Intrinsics.checkNotNullParameter(p, "p");
                    C555440Ljf c555440Ljf = new C555440Ljf(c10736041r.a);
                    c555440Ljf.LIZ("cause__PublicGroupEmptyItemView");
                    String icon = p.getIcon();
                    FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                    frescoLoadParams.LIZLLL = icon;
                    frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
                    ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                    c10736041r.b.setText(p.getTitle());
                    c10736041r.c.setText(p.getDes());
                    linearLayout.addView(c10736041r);
                    i++;
                }
            }
            publicGroupEmptyView.d.bind();
            if (z2) {
                publicGroupEmptyView.e.setVisibility(0);
            } else {
                publicGroupEmptyView.e.setVisibility(8);
            }
            if (!publicGroupEmptyView.g && (duxTextView = publicGroupEmptyView.e) != null && duxTextView.getVisibility() == 0) {
                publicGroupEmptyView.g = true;
                SelfFansGroupViewModel viewModel = publicGroupEmptyView.getViewModel();
                if (viewModel != null) {
                    String str = C1848800y6N.LIZ;
                    C1848800y6N.LJJIL(viewModel.F, viewModel.hl1());
                }
            }
        }
        if (imTextTitleBar != null) {
            imTextTitleBar.setTitle("");
            imTextTitleBar.setBackground(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e7  */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r9, android.os.Bundle r10) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1835630xl8.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1847, viewGroup, false);
    }
}
