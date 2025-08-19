package X;

import android.app.Dialog;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.refactor.douyin.share.LinkShareChannelModel;
import com.ss.android.ugc.aweme.share.ShareLinkParams;
import com.ss.android.ugc.aweme.share.action.LinkSharePlatformAction;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hkI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1220070hkI extends AbstractC1088120eJT {
    public final ChannelKey d = ChannelKey.copyLink;

    @Override // X.AbstractC1066610dkm
    public final InterfaceC1081140e8D Y() {
        return this.d;
    }

    @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
    public boolean X() {
        ShareLinkParams shareLinkParams;
        AbstractC1082920eB5 abstractC1082920eB5;
        LinkShareChannelModel linkShareChannelModel;
        AbstractC1069140dor abstractC1069140dorZ = Z();
        Object obj = null;
        if ((abstractC1069140dorZ instanceof LinkShareChannelModel) && (linkShareChannelModel = (LinkShareChannelModel) abstractC1069140dorZ) != null) {
            shareLinkParams = linkShareChannelModel.u;
        } else {
            shareLinkParams = null;
        }
        AbstractC1069060doj abstractC1069060doj = a0().l;
        if (abstractC1069060doj instanceof AbstractC1082920eB5) {
            abstractC1082920eB5 = (AbstractC1082920eB5) abstractC1069060doj;
        } else {
            abstractC1082920eB5 = null;
        }
        if (abstractC1082920eB5 != null && shareLinkParams != null) {
            Object obj2 = abstractC1082920eB5.LJ.get("listener");
            if (obj2 instanceof Object) {
                obj = obj2;
            }
            C20662215mT c20662215mT = new C20662215mT(obj);
            c20662215mT.LIZLLL = AFLambdaS384S0000000_26.get$arr$(71);
            new LinkSharePlatformAction(abstractC1082920eB5.LJI(), abstractC1082920eB5.LIZIZ(), c20662215mT, shareLinkParams).execute(getQContext().context(), abstractC1082920eB5.LIZIZ());
            C1084170eD6 c1084170eD6 = abstractC1082920eB5.LJI;
            if (c1084170eD6 != null) {
                c1084170eD6.LIZ(this.d, true);
            }
        }
        return true;
    }

    @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel");
        QModel qModel2 = (QModel) ((LinkedHashMap) ((C1069070dok) qModel).j).get(this);
        d0((C1069070dok) qModel);
        if (!(qModel2 instanceof LinkShareChannelModel)) {
            return;
        }
        c0((AbstractC1069140dor) qModel2);
        k0((ShareChannelModel) qModel2, new InterfaceC1428105bg() { // from class: X.0hkH
            @Override // X.InterfaceC1428105bg
            public final void LIZ() {
                this.LIZ.X();
                this.LIZ.getClass();
                Dialog dialog = this.LIZ.a0().e;
                if (dialog != null) {
                    dialog.dismiss();
                }
            }
        });
    }
}
