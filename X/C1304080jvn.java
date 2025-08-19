package X;

import android.util.SparseArray;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.base.fragment.TeenBaseComponentFragment;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.detailfeed.mine.work.container.TeenDetailFeedContainerViewPagerComponent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jvn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1304080jvn extends TeenBaseComponentFragment {
    public final int g = R.layout.__res_0x7f0d3619;

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.TeenBaseComponentFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/detailfeed/mine/work/container/TeenDetailFeedContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.TeenBaseComponentFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenDetailFeedContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.TeenBaseComponentFragment
    public final Integer zV() {
        return Integer.valueOf(this.g);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.ss.android.ugc.common.component.ComponentProvidor
    public final SparseArray<InterfaceC1403770mWa> registerComponents() {
        SparseArray<InterfaceC1403770mWa> sparseArrayRegisterComponents = super.registerComponents();
        Intrinsics.checkNotNullExpressionValue(sparseArrayRegisterComponents, "registerComponents(...)");
        ModelExtKt.LIZ(sparseArrayRegisterComponents, new TeenDetailFeedContainerViewPagerComponent());
        return sparseArrayRegisterComponents;
    }
}
