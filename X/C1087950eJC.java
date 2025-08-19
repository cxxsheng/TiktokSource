package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bd.im.model.share.ShareFunctionKey;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commerce.service.models.BaseDetailPromotion;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eJC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1087950eJC extends AbstractC1089880eMJ {
    public static final List<? extends InterfaceC1082590eAY> LJIIIIZZ = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.privacyAwemeOrAuthor, SceneType.others});
    public SheetAction LJII;

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.__res_0x7f08301a);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.DOU_SHOP.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return Integer.valueOf(R.drawable.__res_0x7f08301a);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1149db);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if ((context instanceof Activity) && context != null && sharePackage != null) {
            if (this.LJII == null) {
                this.LJII = LJIILL();
            }
            SheetAction sheetAction = this.LJII;
            if (sheetAction != null) {
                sheetAction.execute(context, sharePackage);
                return true;
            }
            return true;
        }
        C559630LqQ.LJFF("DouShopFunction context or sharePackage is null", false, false, false, 14);
        return false;
    }

    public final SheetAction LJIILL() {
        Activity activity;
        Bundle extras;
        String string;
        C1088100eJR c1088100eJR = this.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
            return null;
        }
        SharePackage sharePackage = c1088100eJR.LIZ;
        String str = "";
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
            str = string;
        }
        return ShareActionImpl.LJJJLIIL().LJ(this.LIZ.LIZ(), activity, LJIILJJIL(str), str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v42, types: [T, java.lang.Boolean] */
    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        Aweme awemeLIZ = this.LIZ.LIZ();
        if (!C1085300eEv.LIZ(LJIIIIZZ, this.LIZ.LIZIZ())) {
            return false;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue() || awemeLIZ.isLiveReplay() || PhotosService.LIZIZ.LJJJ().isSlides(awemeLIZ)) {
            return false;
        }
        if (awemeLIZ.getAwemeType() == 108 && awemeLIZ.getVideoControl() != null) {
            VideoControl videoControl = awemeLIZ.getVideoControl();
            Intrinsics.checkNotNull(videoControl);
            if (!C0G0D.LIZLLL(videoControl.allowDouplus)) {
                return false;
            }
        }
        if ((!AccountProxyService.userService().isLogin() || !ComplianceServiceProvider.teenModeService().isTeenModeON()) && awemeLIZ.getPromotion() != null && awemeLIZ.getStatus() != null && C818910Vxe.LIZ.LJ().getCache().booleanValue()) {
            AwemeStatus status = awemeLIZ.getStatus();
            Intrinsics.checkNotNull(status);
            if (status.isWithGoods() && awemeLIZ.getPromotion() != null) {
                SimplePromotion promotion = awemeLIZ.getPromotion();
                Intrinsics.checkNotNull(promotion);
                long promotionSource = promotion.getPromotionSource();
                if (promotionSource == BaseDetailPromotion.SourceType.GAME.getType() || promotionSource == BaseDetailPromotion.SourceType.EASY_GO.getType() || promotionSource == BaseDetailPromotion.SourceType.EASY_GO_SELECTED.getType() || promotionSource == BaseDetailPromotion.SourceType.XIAO_DIAN.getType()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x009f  */
    @Override // X.AbstractC1089880eMJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL() {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1087950eJC.LJIILIIL():void");
    }

    public final boolean LJIILLIIL(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (Intrinsics.areEqual("personal_homepage", enterFrom)) {
            if (this.LIZ.LIZ().getIsFromDouPlusGuideAnimate() || this.LIZ.LIZ().getIsFromDouPlusBubbleGuide()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJIILJJIL(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (LJIILLIIL(enterFrom)) {
            return true;
        }
        if ((Intrinsics.areEqual(enterFrom, "homepage_follow") || Intrinsics.areEqual(enterFrom, "homepage_familiar") || Intrinsics.areEqual(enterFrom, "homepage_fresh") || Intrinsics.areEqual(enterFrom, "message")) && C21629519e6.LJJJJLL(this.LIZ.LIZ()) && this.LIZ.LIZ().getIsFromDouPlusGuideAnimate()) {
            return true;
        }
        return false;
    }
}
