package X;

import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.refactor.douyin.share.LinkShareChannelModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel.SearchAiShareLinkChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hkE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1220030hkE extends C1220070hkI {
    @Override // X.C1220070hkI, X.AbstractC1088120eJT, X.AbstractC1066610dkm
    public final boolean X() {
        C1084170eD6 c1084170eD6;
        SearchAiShareLinkChannelModel searchAiShareLinkChannelModel;
        AbstractC1069140dor abstractC1069140dorZ = Z();
        AbstractC1082920eB5 abstractC1082920eB5 = null;
        if ((abstractC1069140dorZ instanceof SearchAiShareLinkChannelModel) && (searchAiShareLinkChannelModel = (SearchAiShareLinkChannelModel) abstractC1069140dorZ) != null) {
            searchAiShareLinkChannelModel.x.LIZ(Z().getActivity(), searchAiShareLinkChannelModel.w.invoke(), searchAiShareLinkChannelModel.z, true, new ALambdaS499S0200000_26(this, searchAiShareLinkChannelModel, 45));
            return true;
        }
        AbstractC1069060doj abstractC1069060doj = a0().l;
        if (abstractC1069060doj instanceof AbstractC1082920eB5) {
            abstractC1082920eB5 = (AbstractC1082920eB5) abstractC1069060doj;
        }
        if (abstractC1082920eB5 != null && (c1084170eD6 = abstractC1082920eB5.LJI) != null) {
            c1084170eD6.LIZ(this.d, false);
        }
        return false;
    }

    @Override // X.C1220070hkI, X.AbstractC1088120eJT, X.AbstractC1066610dkm, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel");
        QModel qModel2 = (QModel) ((LinkedHashMap) ((C1069070dok) qModel).j).get(this);
        d0((C1069070dok) qModel);
        if (!(qModel2 instanceof LinkShareChannelModel)) {
            return;
        }
        c0((AbstractC1069140dor) qModel2);
        k0((ShareChannelModel) qModel2, new InterfaceC1428105bg() { // from class: X.0hkG
            @Override // X.InterfaceC1428105bg
            public final void LIZ() {
                this.LIZ.X();
            }
        });
    }
}
