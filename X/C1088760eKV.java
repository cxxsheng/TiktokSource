package X;

import android.app.Dialog;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.ChannelUiKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eKV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1088760eKV extends AbstractC1088120eJT {
    public final ChannelKey d = ChannelKey.qrCode;

    @Override // X.AbstractC1066610dkm
    public final InterfaceC1081140e8D Y() {
        return this.d;
    }

    @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
    public final boolean X() {
        MutableLiveData<Function1<Integer, Unit>> mutableLiveData;
        SharePackage sharePackageLIZIZ;
        LiveSharePackage liveSharePackage;
        if (Z().LJIIIIZZ() == ChannelUiKey.LANDSCAPE_UI_TYPE_V2.getKey()) {
            C1069070dok c1069070dokA0 = a0();
            Intrinsics.checkNotNull(c1069070dokA0, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel");
            C1088770eKW.LIZIZ(((SharePanelModel) c1069070dokA0).LJIIJ(), getQContext().activity(), AbstractC1088120eJT.i0(Z()));
            Dialog dialog = a0().e;
            if (dialog != null) {
                dialog.dismiss();
            }
        } else {
            C03D0 c03d0 = (C03D0) C1065070diI.LIZ(a0(), C03D0.class, null);
            if (c03d0 != null && (mutableLiveData = c03d0.a) != null) {
                mutableLiveData.setValue(AFLambdaS365S0000000_12.get$arr$(622));
            }
        }
        AbstractC1069060doj abstractC1069060doj = a0().l;
        if (abstractC1069060doj != null) {
            sharePackageLIZIZ = abstractC1069060doj.LIZIZ();
        } else {
            sharePackageLIZIZ = null;
        }
        if (sharePackageLIZIZ instanceof LiveSharePackage) {
            liveSharePackage = (LiveSharePackage) sharePackageLIZIZ;
        } else {
            liveSharePackage = null;
        }
        if (liveSharePackage == null) {
            return true;
        }
        liveSharePackage.getExtras().putString("qr_enter_method", "qr_code");
        liveSharePackage.getExtras().putString("panel_type", "one_level");
        ShareQrCodeParams shareQrCodeParamsLIZJ = C20651915ko.LIZJ(liveSharePackage);
        if (shareQrCodeParamsLIZJ != null) {
            shareQrCodeParamsLIZJ.LJ(liveSharePackage, null);
        }
        return true;
    }

    @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        final AbstractC1082920eB5 abstractC1082920eB5;
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel");
        QModel qModel2 = (QModel) ((LinkedHashMap) ((C1069070dok) qModel).j).get(this);
        d0((C1069070dok) qModel);
        if (!(qModel2 instanceof ShareChannelModel)) {
            return;
        }
        c0((AbstractC1069140dor) qModel2);
        AbstractC1069060doj abstractC1069060doj = a0().l;
        if ((abstractC1069060doj instanceof AbstractC1082920eB5) && (abstractC1082920eB5 = (AbstractC1082920eB5) abstractC1069060doj) != null) {
            k0((ShareChannelModel) qModel2, new InterfaceC1428105bg() { // from class: X.0eKU
                @Override // X.InterfaceC1428105bg
                public final void LIZ() {
                    this.LIZ.X();
                    C1084170eD6 c1084170eD6 = abstractC1082920eB5.LJI;
                    if (c1084170eD6 != null) {
                        c1084170eD6.LIZ(this.LIZ.d, true);
                    }
                }
            });
        }
    }
}
