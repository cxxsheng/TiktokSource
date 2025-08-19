package X;

import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08mC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2257708mC extends TeenBaseFallbackFragment {
    public Map<Integer, View> j = new LinkedHashMap();

    @Override // com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/fallback/fragments/TeenMessageFallbackFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenMessageFallbackFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment
    public final void _$_clearFindViewByIdCache() {
        this.j.clear();
    }

    @Override // com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment
    public final View _$_findCachedViewById(int i) {
        if (this.j == null) {
            this.j = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.j.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.j.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment
    public final void wV(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.title(R.string.__res_0x7f11890b);
        builder.desc(R.string.__res_0x7f11890a);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f118909, new ACListenerS40S0100000_2(this, 4151));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.v6v);
        if (dmtStatusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        DmtStatusView dmtStatusView2 = (DmtStatusView) _$_findCachedViewById(R.id.v6v);
        if (dmtStatusView2 != null) {
            dmtStatusView2.showError();
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.szb);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.status_bar).getLayoutParams();
        layoutParams.height = C853520XTn.LIZJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(_$_findCachedViewById(R.id.status_bar), layoutParams);
    }
}
