package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment;
import com.ss.android.ugc.aweme.framework.ITabFeed;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.smart.api.IFeatureCenter;
import com.ss.android.ugc.aweme.search.smart.api.ISearchFeatureCenterManager;
import com.ss.android.ugc.aweme.search.smart.common.SearchSmartServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZDi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C900270ZDi extends SearchBaseFragment implements ITabFeed {
    public TabFeedModel o;
    public final C1183050gma p = new C1183050gma(hashCode());

    @Override // X.InterfaceC1176160gbT
    public final void Cy() {
    }

    @Override // X.InterfaceC1176160gbT
    public void LJJJJI() {
    }

    @Override // X.InterfaceC1176160gbT
    public final void ae() {
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/feedcontainer/modules/container/SearchModuleFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SearchModuleFragment";
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public boolean mD() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public final void n() {
    }

    @Override // X.InterfaceC1176160gbT
    public final String o2() {
        return "SearchModuleFragment";
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public final TabFeedModel Ig() {
        return this.o;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        C1182980gmT.LIZ(this.p);
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public final void z5(TabFeedModel tabFeedModel) {
        Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
        this.o = tabFeedModel;
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed, com.ss.android.ugc.aweme.search.smart.api.ITabFeatureCenterProvider
    public final IFeatureCenter getTabFeatureCenter(String tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ISearchFeatureCenterManager searchFeatureCenterManager = SearchSmartServiceImpl.LIZ().getSearchFeatureCenterManager(activity);
            if (searchFeatureCenterManager != null) {
                return searchFeatureCenterManager.getFeatureCenter(tabType);
            }
            return null;
        }
        return ITabFeed.DefaultImpls.getTabFeatureCenter(this, tabType);
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed, com.ss.android.ugc.aweme.search.smart.api.ITabFeatureCenterProvider
    public final void createTabFeatureCenter(String tabType, FragmentActivity fragmentActivity) {
        ISearchFeatureCenterManager searchFeatureCenterManager;
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        if (fragmentActivity != null && (searchFeatureCenterManager = SearchSmartServiceImpl.LIZ().getSearchFeatureCenterManager(fragmentActivity)) != null) {
            searchFeatureCenterManager.addFeatureCenter(tabType);
        }
    }
}
