package X;

import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.goodsposter.GoodsPosterPresenter;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15mh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20663615mh {
    public static SharePanelModel LIZ(C20661215mJ shoppingSharePanelConfig, C1086920eHX config, AbstractC1082920eB5 commonModel) {
        SharePanelModel sharePanelModel;
        Intrinsics.checkNotNullParameter(shoppingSharePanelConfig, "shoppingSharePanelConfig");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        SharePanelModel sharePanelModelLJIIIIZZ = ShareUtilImpl.LJJJLIIL().LJIIIIZZ(config);
        if (shoppingSharePanelConfig.LJ.LIZ) {
            C20663815mj c20663815mj = new C20663815mj();
            c20663815mj.LJIIL(sharePanelModelLJIIIIZZ);
            C20662415mV c20662415mV = shoppingSharePanelConfig.LJ;
            if (c20662415mV.LIZIZ) {
                sharePanelModel = new SharePanelModel() { // from class: X.15mW
                    @Override // X.C1069070dok
                    public final boolean LIZLLL() {
                        return false;
                    }

                    {
                        new GoodsPosterPresenter();
                    }

                    @Override // X.C1069070dok
                    public final C1069070dok LIZJ(C1069070dok item, int i) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        super.LIZJ(item, i);
                        return this;
                    }
                };
            } else {
                sharePanelModel = c20662415mV.LIZJ;
            }
            c20663815mj.LJIILIIL(sharePanelModel);
            sharePanelModelLJIIIIZZ = c20663815mj;
        }
        sharePanelModelLJIIIIZZ.getClass();
        sharePanelModelLJIIIIZZ.n = config;
        sharePanelModelLJIIIIZZ.l = commonModel;
        return sharePanelModelLJIIIIZZ;
    }
}
