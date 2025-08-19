package X;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.AnchorV3GoodSharePackage;
import com.ss.android.ugc.aweme.commerce.sdk.share.qrcode.ShoppingLiteGoodShareQrCodeParams;
import com.ss.android.ugc.aweme.downgradeimpl.GrowthShoppingDowngradeImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15mC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20660515mC extends AbstractC20661415mL {
    public static final /* synthetic */ int LIZ = 0;

    @Override // X.AbstractC20661415mL
    public final boolean LJ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (bundle.getInt("request_page", -1) == 1001) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC20661415mL
    public final C20661215mJ LIZIZ(final AnchorV3GoodSharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C20662215mT c20662215mT = new C20662215mT() { // from class: X.15mY
        };
        c20662215mT.LIZIZ = new C1094630eTy() { // from class: X.15mS
            @Override // X.C1094630eTy
            public final void LIZIZ() {
                CrashlyticsWrapper.log(4, "DouLiteMotivateSharePanel", "onGo()");
                C20660515mC c20660515mC = this.LIZ;
                SharePackage sharePackage2 = sharePackage;
                c20660515mC.getClass();
                C20660515mC.LJFF(sharePackage2, 3000);
            }
        };
        c20662215mT.LIZLLL = new ALambdaS515S0200000_42(this, sharePackage, 39);
        c20662215mT.LIZJ = new C1090390eN8() { // from class: X.15mN
            @Override // X.C1090390eN8
            public final void LIZIZ(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                CrashlyticsWrapper.log(4, "DouLiteMotivateSharePanel", "onChannelClick");
                C20660515mC c20660515mC = this.LIZ;
                SharePackage sharePackage2 = sharePackage;
                c20660515mC.getClass();
                C20660515mC.LJFF(sharePackage2, 3000);
            }
        };
        InterfaceC1087550eIY interfaceC1087550eIY = new InterfaceC1087550eIY() { // from class: X.15mu
            @Override // X.InterfaceC1087550eIY
            public final void LIZJ(boolean z) {
            }

            @Override // X.InterfaceC1087550eIY
            public final boolean onPreShare(SharePackage sharePackage2) {
                Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                return true;
            }

            @Override // X.InterfaceC1087550eIY
            public final void onShareCancel(SharePackage sharePackage2) {
                Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
            }

            @Override // X.InterfaceC1087550eIY
            @Deprecated(message = "建议使用 onShareFailedWithUser")
            public final void onShareFailed(SharePackage sharePackage2) {
                Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
            }

            @Override // X.InterfaceC1087550eIY
            public final void LIZ(SharePackage sharePackage2) {
                Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                CrashlyticsWrapper.log(4, "DouLiteMotivateSharePanel", "onShareComplete()");
                this.LIZ.getClass();
                C20660515mC.LJFF(sharePackage2, 0);
            }

            @Override // X.InterfaceC1087550eIY
            public final void LIZIZ(SharePackage sharePackage2, List<? extends Object> list) {
                C1087630eIg.LIZJ(this, sharePackage2, list);
            }

            @Override // X.InterfaceC1087550eIY
            public final void onChannelShare(String str, SharePackage sharePackage2) {
                C1087630eIg.LIZ(str, sharePackage2);
            }

            @Override // X.InterfaceC1087550eIY
            public final void onDataNotReady(SharePackage sharePackage2, Function1<? super SharePackage, Unit> function1) {
                C1087630eIg.LIZIZ(sharePackage2, function1);
            }

            @Override // X.InterfaceC1087550eIY
            public final void onShareSuccessWithUser(SharePackage sharePackage2, List<? extends Object> list) {
                C1087630eIg.LIZLLL(this, sharePackage2, list);
            }
        };
        C20660715mE c20660715mE = new C20660715mE();
        c20660715mE.LIZ = 0;
        c20660715mE.LJ = c20662215mT;
        c20660715mE.LJFF = interfaceC1087550eIY;
        c20660715mE.LJI = new ALambdaS515S0200000_42(this, sharePackage, 40);
        c20660715mE.LIZJ(ShoppingLiteGoodShareQrCodeParams.INSTANCE);
        return new C20661215mJ(c20660715mE);
    }

    @Override // X.AbstractC20661415mL
    public final C20658615lt LIZLLL(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("product_id");
        if (string == null) {
            string = "";
        }
        String strLIZIZ = C20658315lq.LIZIZ(bundle);
        String strLIZJ = C20658315lq.LIZJ(bundle);
        String string2 = bundle.getString("channel_id");
        if (string2 == null) {
            string2 = "";
        }
        String strValueOf = String.valueOf(bundle.getInt("channel_type", 0));
        JSONObject jSONObjectLIZ = C20658315lq.LIZ(bundle);
        String string3 = bundle.getString("bcm_chain", "");
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return new C20658615lt(1001, 2, string, strLIZIZ, strLIZJ, string2, strValueOf, jSONObjectLIZ, string3, 256);
    }

    public static void LJFF(SharePackage sharePackage, Integer num) {
        CrashlyticsWrapper.log(4, "DouLiteMotivateSharePanel", "handleShareSuccess()");
        IGrowthShoppingService iGrowthShoppingServiceLJIL = GrowthShoppingDowngradeImpl.LJIL();
        if (iGrowthShoppingServiceLJIL != null) {
            sharePackage.getExtras().getString("share_token");
            iGrowthShoppingServiceLJIL.LJI();
        }
    }

    @Override // X.AbstractC20661415mL
    public final void LIZ(Bundle bundle, C20660015m7 c20660015m7) {
        String strLIZLLL;
        C20661015mH c20661015mHLIZ;
        C20660615mD c20660615mDLJII;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (c20660015m7 != null && (c20661015mHLIZ = c20660015m7.LIZ()) != null && (c20660615mDLJII = c20661015mHLIZ.LJII()) != null) {
            strLIZLLL = c20660615mDLJII.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        bundle.putString("detail_url", strLIZLLL);
    }

    @Override // X.AbstractC20661415mL
    public final void LIZJ(boolean z, Bundle bundle, AnchorV3GoodSharePackage sharePackage, C20660015m7 c20660015m7, Context context) {
        C20660615mD c20660615mDLJII;
        long jLongValue;
        String strLIZJ;
        int iIntValue;
        Integer numLIZJ;
        Long lLIZIZ;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            int iIntValue2 = 0;
            if (c20660015m7 != null && c20660015m7.LIZJ() == 0) {
                Bundle extras = sharePackage.getExtras();
                extras.putInt("channel_type", bundle.getInt("channel_type"));
                extras.putString("channel_id", bundle.getString("channel_id"));
                extras.putString("share_token", bundle.getString("share_token"));
                extras.putString("share_panel_title", bundle.getString("share_panel_title"));
                extras.putString("rule_page_url", bundle.getString("rule_page_url"));
                C20661015mH c20661015mHLIZ = c20660015m7.LIZ();
                if (c20661015mHLIZ != null && (c20660615mDLJII = c20661015mHLIZ.LJII()) != null) {
                    C1490200olz.LIZ(extras, "tips", c20660615mDLJII.LJIIJJI());
                    C1490200olz.LIZ(extras, "command_share_encrypted_schema", c20660615mDLJII.LJIIL());
                    C20661315mK c20661315mKLJI = c20660615mDLJII.LJI();
                    if (c20661315mKLJI != null && (lLIZIZ = c20661315mKLJI.LIZIZ()) != null) {
                        jLongValue = lLIZIZ.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    extras.putString("share_price", C20653415l3.LIZIZ(jLongValue).toString());
                    C20661315mK c20661315mKLJI2 = c20660615mDLJII.LJI();
                    String strLIZIZ = null;
                    if (c20661315mKLJI2 != null) {
                        strLIZJ = c20661315mKLJI2.LIZJ();
                    } else {
                        strLIZJ = null;
                    }
                    extras.putString("share_price_desc", strLIZJ);
                    Integer numLJII = c20660615mDLJII.LJII();
                    if (numLJII != null) {
                        iIntValue = numLJII.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    extras.putInt("purchase_status", iIntValue);
                    C20661515mM c20661515mMLJ = c20660615mDLJII.LJ();
                    if (c20661515mMLJ != null) {
                        strLIZIZ = c20661515mMLJ.LIZIZ();
                    }
                    extras.putString("im_msg_content", strLIZIZ);
                    C20661515mM c20661515mMLJ2 = c20660615mDLJII.LJ();
                    if (c20661515mMLJ2 != null && (numLIZJ = c20661515mMLJ2.LIZJ()) != null) {
                        iIntValue2 = numLIZJ.intValue();
                    }
                    extras.putInt("im_msg_type", iIntValue2);
                }
            }
        }
    }
}
