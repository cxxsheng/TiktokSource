package X;

import android.view.ViewGroup;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore.DoubleFeedLoadMoreRootModule;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.UiInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03eh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C937203eh extends AbstractC1206410hOG<C1208790hS6> implements InterfaceC937303ei {
    @Override // X.AbstractC1206410hOG
    public final QUIModule LJJLIL() {
        return new DoubleFeedLoadMoreRootModule(C1206370hOC.LIZ(getContext()), this);
    }

    @Override // X.AbstractC893690Yuy
    public final void LJJLIIIIJ(UiInfo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        int i = C938903ey.LIZ[C1206370hOC.LIZ(getContext()).ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            super.LJJLIIIIJ(it);
        } else {
            getView().setBackgroundResource(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C937203eh(CachalotContext context, ViewGroup parent) {
        super(context, parent);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
    }
}
