package X;

import com.bytedance.ies.ugc.aweme.book.book.vm.LearningBookDetailViewModel;
import com.bytedance.ies.ugc.aweme.knowledge.base.BaseQuickFragment;

/* renamed from: X.10ES, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C10ES extends BaseQuickFragment {
    public LearningBookDetailViewModel g;

    @Override // com.bytedance.ies.ugc.aweme.knowledge.base.BaseQuickFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/book/book/fragment/BaseLearningBookTabDetailFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.knowledge.base.BaseQuickFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseLearningBookTabDetailFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.knowledge.base.BaseQuickFragment
    public final void vV() {
        if (getUserVisibleHint()) {
            super.vV();
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            vV();
        } else {
            wV();
        }
    }
}
