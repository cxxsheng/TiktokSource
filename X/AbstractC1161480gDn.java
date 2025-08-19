package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.BaseFrameFragment;
import com.ss.android.ugc.aweme.base.module.BaseCampaignPresenter;
import com.ss.android.ugc.aweme.base.module.BaseContentModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0gDn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1161480gDn extends BaseFrameFragment {
    @Override // com.ss.android.ugc.aweme.base.fragment.BaseFrameFragment, X.C1E7N, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/base/fragment/BaseCampaignFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.BaseFrameFragment, X.C1E7N, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "BaseCampaignFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.BaseFrameFragment
    public final List HV() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BaseContentModule() { // from class: com.ss.android.ugc.aweme.base.fragment.BaseCampaignFragment$getOtherContentModuleList$1$1
            @Override // com.ss.android.ugc.aweme.base.module.BaseContentModule
            public final int LJIIZILJ() {
                return R.layout.__res_0x7f0d2615;
            }

            @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
            public final String moduleName() {
                return "BaseCampaignFragment$getOtherContentModuleList$1$1";
            }

            @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
            public final QIPresenter presenter() {
                BaseCampaignPresenter baseCampaignPresenter = new BaseCampaignPresenter(this.a);
                this.a.getClass();
                return baseCampaignPresenter;
            }
        });
        return arrayList;
    }
}
