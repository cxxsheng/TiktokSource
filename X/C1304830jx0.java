package X;

import android.util.SparseArray;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.base.fragment.TeenBaseComponentFragment;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component.TeenDetailFeedMineWorkDownloadResultComponent;
import com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component.TeenDownloadActionPerformComponent;
import com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component.common.TeenBaseFeedResultComponent;
import com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component.common.TeenBaseFeedSeekBarComponent;
import com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component.common.TeenBaseFeedStatusViewComponent;
import com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component.common.TeenBaseFeedVideoMobComponent;
import com.ss.android.ugc.aweme.teen.detailfeed.mine.work.component.detail.TeenDetailFeedSyncOutComponent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jx0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1304830jx0 extends TeenBaseComponentFragment {
    public final int g = R.layout.__res_0x7f0d3645;

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.TeenBaseComponentFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/detailfeed/mine/work/TeenDetailFeedFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.TeenBaseComponentFragment, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenDetailFeedFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.teen.base.fragment.TeenBaseComponentFragment
    public final Integer zV() {
        return Integer.valueOf(this.g);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.ss.android.ugc.common.component.ComponentProvidor
    public final SparseArray<InterfaceC1403770mWa> registerComponents() {
        SparseArray<InterfaceC1403770mWa> sparseArrayRegisterComponents = super.registerComponents();
        Intrinsics.checkNotNullExpressionValue(sparseArrayRegisterComponents, "registerComponents(...)");
        ModelExtKt.LIZ(sparseArrayRegisterComponents, new TeenBaseFeedSeekBarComponent());
        ModelExtKt.LIZ(sparseArrayRegisterComponents, new C1304790jww() { // from class: X.0jwx
            @Override // X.C1304790jww
            public final void LLILII(Aweme aweme) {
                DmtTextView dmtTextViewLLIIZ = LLIIZ();
                if (dmtTextViewLLIIZ != null) {
                    dmtTextViewLLIIZ.setText(UiExtKt.LJIILJJIL(R.string.__res_0x7f1188b1));
                }
            }
        });
        ModelExtKt.LIZ(sparseArrayRegisterComponents, new C1305980jyr());
        ModelExtKt.LIZ(sparseArrayRegisterComponents, new TeenBaseFeedStatusViewComponent());
        ModelExtKt.LIZ(sparseArrayRegisterComponents, new TeenDetailFeedSyncOutComponent());
        ModelExtKt.LIZ(sparseArrayRegisterComponents, new TeenBaseFeedResultComponent());
        ModelExtKt.LIZ(sparseArrayRegisterComponents, new TeenBaseFeedVideoMobComponent() { // from class: X.0jwz
        });
        ModelExtKt.LIZ(sparseArrayRegisterComponents, new C0LSD());
        ModelExtKt.LIZ(sparseArrayRegisterComponents, new TeenDownloadActionPerformComponent());
        ModelExtKt.LIZ(sparseArrayRegisterComponents, new TeenDetailFeedMineWorkDownloadResultComponent());
        ModelExtKt.LIZ(sparseArrayRegisterComponents, new C548730LXg());
        ModelExtKt.LIZ(sparseArrayRegisterComponents, new C1304850jx2());
        return sparseArrayRegisterComponents;
    }
}
