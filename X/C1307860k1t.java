package X;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.teen.base.fragment.TeenBaseComponentFragment;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.profile.mine.TeenProfileMineViewModel;
import com.ss.android.ugc.aweme.teen.profile.mine.viewhelper.TeenProfileMineCoverHelper;
import com.ss.android.ugc.aweme.teen.profile.mine.viewhelper.TeenProfileMineHeadViewHelper;
import com.ss.android.ugc.aweme.teen.profile.mine.viewhelper.TeenProfileMineScrollViewHelper;
import com.ss.android.ugc.aweme.teen.profile.mine.viewhelper.TeenProfileMineTitleBarViewHelper;
import com.ss.android.ugc.aweme.teen.profile.mine.viewhelper.TeenProfileMineUserHelper;
import com.ss.android.ugc.aweme.teen.profile.mine.viewhelper.TeenProfileMineViewPaperViewHelper;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.aweme.utils.permission.AwemePermissionUtils;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k1t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307860k1t extends TeenBaseComponentFragment {
    public Map<Integer, View> g = new LinkedHashMap();
    public final List<AbstractC1307870k1u> h = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1307870k1u[]{new TeenProfileMineHeadViewHelper(), new TeenProfileMineCoverHelper(), new TeenProfileMineScrollViewHelper(), new TeenProfileMineTitleBarViewHelper(), new TeenProfileMineViewPaperViewHelper(), new TeenProfileMineUserHelper()});
    public C536670KuU j;

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.TeenBaseComponentFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/profile/mine/TeenProfileMineFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.TeenBaseComponentFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenProfileMineFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.TeenBaseComponentFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.g.clear();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        C536670KuU c536670KuU = new C536670KuU(null, this, false);
        this.j = c536670KuU;
        if (bundle == null || (string = bundle.getString("profile_cover_file")) == null) {
            string = "";
        }
        c536670KuU.LJ = new File(string);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        String absolutePath;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        C536670KuU c536670KuU = this.j;
        if (c536670KuU != null) {
            File file = c536670KuU.LJ;
            if (file == null || (absolutePath = file.getAbsolutePath()) == null) {
                absolutePath = "";
            }
            outState.putString("profile_cover_file", absolutePath);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.TeenBaseComponentFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.g).get(Integer.valueOf(R.id.z4b));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view2 = getView();
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.z4b)) != null) {
                this.g.put(Integer.valueOf(R.id.z4b), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                UiExtKt.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, AFLambdaS386S0000000_28.get$arr$(189));
            }
        } else {
            UiExtKt.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, AFLambdaS386S0000000_28.get$arr$(189));
        }
        for (AbstractC1307870k1u abstractC1307870k1u : this.h) {
            abstractC1307870k1u.getClass();
            abstractC1307870k1u.a = this;
            abstractC1307870k1u.c = (TeenProfileMineViewModel) ViewModelProviders.of(this).get(TeenProfileMineViewModel.class);
            abstractC1307870k1u.b = getContext();
            getLifecycle().addObserver(abstractC1307870k1u);
            abstractC1307870k1u.LIZ(this);
            TeenProfileMineViewModel teenProfileMineViewModel = abstractC1307870k1u.c;
            if (teenProfileMineViewModel != null) {
                abstractC1307870k1u.LIZIZ(teenProfileMineViewModel);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        C536670KuU c536670KuU = this.j;
        if (c536670KuU != null) {
            c536670KuU.LIZIZ(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.TeenBaseComponentFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return C19281310Oq.LIZJ(getActivity(), R.layout.__res_0x7f0d36bf, inflater, viewGroup);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-fragment");
        }
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        AwemePermissionUtils.onRequestPermissionsResult(getActivity(), i, permissions, grantResults);
        super.onRequestPermissionsResult(i, permissions, grantResults);
    }
}
