package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.search.MixFlowParam;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lg5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C553220Lg5 extends AbstractC1353760lDv {
    @Override // X.AbstractC1353760lDv, X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/bizmodule/ugcfeed/base/NearbyUgcDetailPageFragment";
    }

    @Override // X.AbstractC1353760lDv, X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "NearbyUgcDetailPageFragment";
    }

    @Override // X.AbstractC1353760lDv
    public final int mW() {
        return 0;
    }

    @Override // X.AbstractC1353760lDv
    public final MixFlowParam lW() {
        return new MixFlowParam("nearby_ugc_feed", "nearby_ugc_feed");
    }

    @Override // X.C1351240l9r
    public final C0LMC xV() {
        FeedParam param = this.q;
        Intrinsics.checkNotNullExpressionValue(param, "param");
        return new C0LRP(param);
    }

    @Override // X.AbstractC1353760lDv
    public final List<Aweme> kW(InterfaceC1351250l9s operator) {
        Intrinsics.checkNotNullParameter(operator, "operator");
        return C1321460kNp.LIZJ;
    }
}
