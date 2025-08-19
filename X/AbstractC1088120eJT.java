package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.SharePlatformServiceImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharePlatformApi.ISharePlatformService;
import com.ss.android.ugc.aweme.shareplatform.root.ChannelUiKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.sharer.model.VisualMode;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eJT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1088120eJT extends AbstractC1066610dkm {
    public InterfaceC1088000eJH c;

    @Override // X.AbstractC1066610dkm
    public final void T() {
    }

    @Override // X.AbstractC1066610dkm
    public boolean U() {
        return true;
    }

    @Override // X.AbstractC1066610dkm
    public boolean W() {
        return this instanceof C1088760eKV;
    }

    public void e0(ShareChannelModel channelModel) {
        Intrinsics.checkNotNullParameter(channelModel, "channelModel");
    }

    @Override // X.AbstractC1066610dkm
    public void b0() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("channel key ");
        sb.append(Y());
        CrashlyticsWrapper.log("channelshow", StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC1066610dkm
    public boolean X() {
        ShareChannelModel shareChannelModel;
        AbstractC20673315oG abstractC20673315oGSelectContent;
        Boolean boolValueOf;
        AbstractC1069140dor abstractC1069140dorZ = Z();
        if (abstractC1069140dorZ instanceof ShareChannelModel) {
            shareChannelModel = (ShareChannelModel) abstractC1069140dorZ;
        } else {
            shareChannelModel = null;
        }
        if (shareChannelModel == null) {
            return true;
        }
        String string = i0(shareChannelModel).getExtras().getString("enter_from");
        if (string == null) {
            string = "";
        }
        int iLJI = f0(shareChannelModel).LJI();
        HashMap map = new HashMap();
        map.put("enter_from", string);
        map.put("schema_type", Integer.valueOf(iLJI));
        C1093370eRw.LIZIZ(map);
        int iLJIIZILJ = shareChannelModel.LJIIZILJ();
        if (iLJIIZILJ != 1) {
            if (iLJIIZILJ != 3) {
                return true;
            }
            SharePackage sharePackageI0 = i0(shareChannelModel);
            shareChannelModel.LJJIII();
            SheetAction sheetAction = shareChannelModel.r;
            if (sheetAction != null) {
                sheetAction.execute(getQContext().activity(), sharePackageI0);
            }
            return true;
        }
        SharePackage sharePackageI02 = i0(shareChannelModel);
        shareChannelModel.LJJIII();
        InterfaceC1094210eTI interfaceC1094210eTI = shareChannelModel.q;
        if (interfaceC1094210eTI != null && (abstractC20673315oGSelectContent = sharePackageI02.selectContent(interfaceC1094210eTI)) != null && (boolValueOf = Boolean.valueOf(interfaceC1094210eTI.LJI(getQContext().context(), abstractC20673315oGSelectContent))) != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    public static AbstractC1082920eB5 f0(AbstractC1069140dor abstractC1069140dor) {
        Intrinsics.checkNotNullParameter(abstractC1069140dor, "<this>");
        AbstractC1082920eB5 abstractC1082920eB5 = ((ShareChannelModel) abstractC1069140dor).p;
        if (abstractC1082920eB5 == null) {
            return new AbstractC1082920eB5() { // from class: X.0eJk
                @Override // X.AbstractC1082920eB5
                public final String LJ() {
                    return "";
                }

                @Override // X.AbstractC1082920eB5
                public final int LJI() {
                    return -1;
                }
            };
        }
        return abstractC1082920eB5;
    }

    public static SharePackage i0(AbstractC1069140dor abstractC1069140dor) {
        Intrinsics.checkNotNullParameter(abstractC1069140dor, "<this>");
        SharePackage sharePackageLJJ = ((ShareChannelModel) abstractC1069140dor).LJJ();
        if (sharePackageLJJ == null) {
            return new SharePackage(new SharePackage.Builder());
        }
        return sharePackageLJJ;
    }

    @Override // X.AbstractC1066610dkm
    public final void V(int i) {
        InterfaceC1088000eJH interfaceC1088000eJH;
        if (i != 0) {
            if (i == 1 && (interfaceC1088000eJH = this.c) != null) {
                interfaceC1088000eJH.LIZJ();
                return;
            }
            return;
        }
        if (Z().e) {
            return;
        }
        new Rect();
        Z().e = true;
        b0();
    }

    @Override // X.AbstractC1066610dkm, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        if (!(qModel instanceof SharePanelModel)) {
            return;
        }
        final QModel qModel2 = (QModel) ((LinkedHashMap) ((C1069070dok) qModel).j).get(this);
        d0((C1069070dok) qModel);
        if (!(qModel2 instanceof ShareChannelModel)) {
            return;
        }
        c0((AbstractC1069140dor) qModel2);
        k0((ShareChannelModel) qModel2, new InterfaceC1428105bg() { // from class: X.0eDa
            @Override // X.InterfaceC1428105bg
            public final void LIZ() {
                String str;
                Dialog dialog;
                Bundle extras;
                AbstractC1088120eJT abstractC1088120eJT = this.LIZ;
                ShareChannelModel shareChannelModel = (ShareChannelModel) qModel2;
                abstractC1088120eJT.getClass();
                InterfaceC1081140e8D interfaceC1081140e8DLJIIJ = shareChannelModel.LJIIJ();
                if (interfaceC1081140e8DLJIIJ == ChannelKey.copyLink) {
                    str = "c488989.d22070";
                } else if (interfaceC1081140e8DLJIIJ == ChannelKey.qrCode) {
                    str = "c488989.d828897";
                } else if (interfaceC1081140e8DLJIIJ == ChannelKey.report) {
                    str = "c488989.d18146";
                } else if (interfaceC1081140e8DLJIIJ == ChannelKey.download) {
                    str = "c488989.d06435";
                } else if (interfaceC1081140e8DLJIIJ == ChannelKey.dislike) {
                    str = "c488989.d336878";
                } else {
                    str = "";
                }
                String strCreateBtmId = null;
                if (!TextUtils.isEmpty(str)) {
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    BtmItemBuilder btmItemBuilder = new BtmItemBuilder(str, null);
                    btmItemBuilder.withPageFinder(PageFinder.via(abstractC1088120eJT.Z().b));
                    strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
                }
                SharePackage sharePackageLJJ = shareChannelModel.LJJ();
                if (sharePackageLJJ != null && (extras = sharePackageLJJ.getExtras()) != null) {
                    extras.putString("btm_id", strCreateBtmId);
                }
                this.LIZ.e0((ShareChannelModel) qModel2);
                boolean zX = this.LIZ.X();
                C1084170eD6 c1084170eD6LJIL = ((ShareChannelModel) qModel2).LJIL();
                if (c1084170eD6LJIL != null) {
                    c1084170eD6LJIL.LIZ(((AbstractC1069140dor) qModel2).LJIIJ(), zX);
                }
                if ((this.LIZ.U() || this.LIZ.W()) && (dialog = this.LIZ.a0().e) != null) {
                    dialog.dismiss();
                }
            }
        });
    }

    public boolean k0(ShareChannelModel channelModel, InterfaceC1428105bg callBack) {
        C1HEQ icon;
        Intrinsics.checkNotNullParameter(channelModel, "channelModel");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        C1088220eJd c1088220eJd = new C1088220eJd();
        int iLJIIIIZZ = Z().LJIIIIZZ();
        c1088220eJd.LIZ = iLJIIIIZZ;
        if (iLJIIIIZZ == ChannelUiKey.LANDSCAPE_UI_TYPE.getKey()) {
            icon = channelModel.getIcon();
        } else if (iLJIIIIZZ == ChannelUiKey.COMMON_FULL_TYPE.getKey() || iLJIIIIZZ == ChannelUiKey.COMMON_HOR_TYPE_V2.getKey()) {
            icon = channelModel.LJJI();
        } else if (iLJIIIIZZ == ChannelUiKey.SMART_CIRCLE_DUX_TYPE.getKey() || iLJIIIIZZ == ChannelUiKey.COMMON_GRAY_TYPE_56.getKey() || iLJIIIIZZ == ChannelUiKey.COMMON_GRAY_32_TYPE_56.getKey()) {
            icon = channelModel.LIZLLL();
        } else if (iLJIIIIZZ == ChannelUiKey.COMMON_HOR_TYPE_56.getKey()) {
            icon = channelModel.LJIJ();
        } else if (iLJIIIIZZ == ChannelUiKey.COMMON_FILLED_TYPE_56.getKey()) {
            icon = channelModel.LJIJJ();
        } else if (iLJIIIIZZ == ChannelUiKey.VER_LONG_TYPE.getKey()) {
            icon = channelModel.LJJII();
        } else if (iLJIIIIZZ == ChannelUiKey.COMMON_HOR_TYPE_V3.getKey()) {
            icon = channelModel.LJIJI();
        } else {
            icon = channelModel.getIcon();
        }
        c1088220eJd.LJ = icon;
        c1088220eJd.LJFF = channelModel.LJIJJLI();
        Z().getClass();
        c1088220eJd.LIZJ = false;
        c1088220eJd.LJI = false;
        c1088220eJd.LIZLLL = U();
        VisualMode visualModeLJIIL = Z().LJIIL();
        Intrinsics.checkNotNullParameter(visualModeLJIIL, "<set-?>");
        c1088220eJd.LIZIZ = visualModeLJIIL;
        if (!SharePlatformServiceImpl.LJIIJJI().LJII(getView(), c1088220eJd, Z().LJII(), callBack, a0().c)) {
            return false;
        }
        ISharePlatformService iSharePlatformServiceLJIIJJI = SharePlatformServiceImpl.LJIIJJI();
        View view = getView();
        Context context = getView().getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        this.c = iSharePlatformServiceLJIIJJI.LJIIIIZZ(view, c1088220eJd, (Activity) context);
        return true;
    }
}
