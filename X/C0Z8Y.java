package X;

import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchMixHotSpotFusionBottomBar;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z8Y, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z8Y extends BaseModule implements InterfaceC899010Z8m {
    public SearchMixHotSpotFusionBottomBar d;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        if (this.d == null) {
            boolean z = C212000l1.LIZ;
            if (C212000l1.LIZ) {
                this.d = new SearchMixHotSpotFusionBottomBar(moduleContext);
            }
        }
    }

    @Override // X.InterfaceC899010Z8m
    public final void LJII(C1063303z2 root, Function1 checkAndAddView) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(checkAndAddView, "checkAndAddView");
        SearchMixHotSpotFusionBottomBar searchMixHotSpotFusionBottomBar = this.d;
        if (searchMixHotSpotFusionBottomBar != null) {
            checkAndAddView.invoke(searchMixHotSpotFusionBottomBar);
        }
    }
}
