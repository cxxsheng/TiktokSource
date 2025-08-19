package X;

import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.share.channel.SearchAiShareIMChannelModel;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS908S0100000_24;

/* renamed from: X.0eJq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1088350eJq extends AbstractC1088120eJT {
    public final ChannelKey d = ChannelKey.chat_merge;

    @Override // X.AbstractC1066610dkm
    public final InterfaceC1081140e8D Y() {
        return this.d;
    }

    @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
    public final boolean X() {
        C1084170eD6 c1084170eD6;
        SearchAiShareIMChannelModel searchAiShareIMChannelModel;
        AbstractC1069140dor abstractC1069140dorZ = Z();
        AbstractC1082920eB5 abstractC1082920eB5 = null;
        if ((abstractC1069140dorZ instanceof SearchAiShareIMChannelModel) && (searchAiShareIMChannelModel = (SearchAiShareIMChannelModel) abstractC1069140dorZ) != null) {
            searchAiShareIMChannelModel.v.LIZ(Z().getActivity(), searchAiShareIMChannelModel.u.invoke(), searchAiShareIMChannelModel.w, true, new ALambdaS908S0100000_24(this, 606));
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

    @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        if (!(qModel instanceof SharePanelModel)) {
            return;
        }
        QModel qModel2 = (QModel) ((LinkedHashMap) ((C1069070dok) qModel).j).get(this);
        d0((C1069070dok) qModel);
        if (!(qModel2 instanceof SearchAiShareIMChannelModel)) {
            return;
        }
        c0((AbstractC1069140dor) qModel2);
        k0((ShareChannelModel) qModel2, new InterfaceC1428105bg() { // from class: X.0eJr
            @Override // X.InterfaceC1428105bg
            public final void LIZ() {
                this.LIZ.X();
            }
        });
    }
}
