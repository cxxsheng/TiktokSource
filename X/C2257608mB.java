package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS49S0100000_12;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08mB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2257608mB extends TeenBaseFallbackFragment {
    public Map<Integer, View> j = new LinkedHashMap();

    @Override // com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/fallback/fragments/TeenProfileFallbackFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenProfileFallbackFragment";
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
    public final void initEvent() {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.z34);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS49S0100000_12(this, 54));
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.z4e);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS42S0100000_4(this, 553));
        }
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
        ViewGroup.LayoutParams layoutParams;
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iLJIILIIL;
        Intrinsics.checkNotNullParameter(view, "view");
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.z4a);
        ViewGroup.LayoutParams layoutParams2 = null;
        if (view_$_findCachedViewById != null) {
            layoutParams = view_$_findCachedViewById.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            if (ScreenUtils.getScreenWidth(appContextManager.getApplicationContext()) * 2 <= ScreenUtils.getScreenHeight(appContextManager.getApplicationContext())) {
                iLJIILIIL = C14HE.LJIILIIL(appContextManager.getApplicationContext());
            } else {
                iLJIILIIL = 0;
            }
            layoutParams.height = ((ScreenUtils.getScreenWidth(appContextManager.getApplicationContext()) / 3) + (iLJIILIIL / 2)) - UnitUtils.dp2px(13.0d);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(_$_findCachedViewById(R.id.z4a), layoutParams);
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.z36);
        if (view_$_findCachedViewById2 != null) {
            layoutParams2 = view_$_findCachedViewById2.getLayoutParams();
        }
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            i = marginLayoutParams.topMargin;
        } else {
            i = 0;
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.z4a);
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.clearFocus();
            view_$_findCachedViewById3.setFocusable(false);
            view_$_findCachedViewById3.getLayoutParams().height = (ScreenUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext()) / 3) - i;
        }
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.title(R.string.__res_0x7f11890b);
        builder.desc(R.string.__res_0x7f11890a);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f118909, new ACListenerS40S0100000_2(this, 4152));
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
    }

    @Override // com.ss.android.ugc.aweme.teen.fallback.fragments.TeenBaseFallbackFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3689, viewGroup, false);
    }
}
