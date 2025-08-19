package X;

import Y.ACallableS8S0200100_38;
import android.os.Bundle;
import android.view.View;
import bolts.Task;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.MobEventParamsKey;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Fw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19258510Fw extends FullScreenFeedFragment {
    public boolean L;
    public boolean M;

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment, X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/learning/page/fullscreen/FullScreenLearningFragment";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment, X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FullScreenLearningFragment";
    }

    @Override // X.C1B2O
    public final void AV() {
        if (getUserVisibleHint() && this.c != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
            if (jCurrentTimeMillis > 0) {
                Task.callInBackground(new ACallableS8S0200100_38(this, jCurrentTimeMillis, C1AI0.LIZIZ.getRouteParams().LIZ(), 1));
            }
            this.c = -1L;
        }
    }

    public final void cW() {
        Lazy lazy = TabLandGuideStrategy.LIZ;
        if (Intrinsics.areEqual(TabLandGuideStrategy.LIZIZ, "homepage_learning") && C20191713sm.LIZ != null) {
            C1AI0 c1ai0 = C1AI0.LIZIZ;
            c1ai0.getRouteParams().getClass();
            C19258610Fx routeParams = c1ai0.getRouteParams();
            routeParams.b = C20191713sm.LIZ;
            routeParams.c = MobEventParamsKey.EnterMethod.getValue();
            routeParams.d = C20191713sm.LIZJ;
            if (!this.L) {
                this.M = true;
            } else {
                this.M = false;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment, X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (this.L == z) {
            return;
        }
        this.L = z;
        if (z && this.M) {
            cW();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment, X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.d = "homepage_learn";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment, X.InterfaceC994470bsQ
    public final void s(String str, String str2) {
        super.s(str, str2);
        cW();
        C1AI0 c1ai0 = C1AI0.LIZIZ;
        c1ai0.getRouteParams();
        c1ai0.getRouteParams();
        c1ai0.getRouteParams();
    }
}
