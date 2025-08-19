package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bd.im.model.share.ShareFunctionKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.service.LocalPromotionServiceImpl;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commerce.service.models.BaseDetailPromotion;
import com.ss.android.ugc.aweme.commercialize.locallife.ILocalPromotionService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.share.improve.action.LocalPromotionAction;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eJA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1087930eJA extends AbstractC1089880eMJ {
    public static final List<? extends InterfaceC1082590eAY> LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.isprivate, SceneType.others, SceneType.privacyAwemeOrAuthor});

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.__res_0x7f082b39);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.LOCAL_PROMOTION.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return Integer.valueOf(R.drawable.__res_0x7f082b39);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1143f9);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final boolean LJIILJJIL() {
        Bundle extras;
        String string;
        SharePackage sharePackage = this.LIZ.LIZ;
        String str = "";
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
            str = string;
        }
        if ((Intrinsics.areEqual("personal_homepage", str) && (this.LIZ.LIZ().getIsFromDouPlusGuideAnimate() || this.LIZ.LIZ().getIsFromDouPlusBubbleGuide())) || ((Intrinsics.areEqual(str, "homepage_follow") || Intrinsics.areEqual(str, "homepage_familiar") || Intrinsics.areEqual(str, "homepage_fresh") || Intrinsics.areEqual(str, "message")) && C21629519e6.LJJJJLL(this.LIZ.LIZ()) && this.LIZ.LIZ().getIsFromDouPlusGuideAnimate())) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        Activity activity;
        int i;
        User curUser;
        String string;
        C1088100eJR c1088100eJR = this.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        SharePackage sharePackage = c1088100eJR.LIZ;
        if (activity != null && sharePackage != null) {
            Bundle extras = sharePackage.getExtras();
            String str = "";
            if (extras != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
                str = string;
            }
            ?? LIZJ = C1087920eJ9.LIZJ(this.LIZ.LIZ());
            if (C1087920eJ9.LIZLLL(this.LIZ.LIZ())) {
                LIZJ = 2;
            }
            int i2 = LIZJ;
            if (C1087920eJ9.LIZ(this.LIZ.LIZ())) {
                i2 = 3;
            }
            if (AccountProxyService.userService().isLogin() && (curUser = AccountProxyService.userService().getCurUser()) != null && curUser.localAdsUserTag) {
                i = 1;
            } else {
                i = 2;
            }
            LocalPromotionAction localPromotionActionLJIILLIIL = ShareActionImpl.LJJJLIIL().LJIILLIIL(activity, this.LIZ.LIZ(), str, i2, i, LJIILJJIL());
            if (localPromotionActionLJIILLIIL != null) {
                localPromotionActionLJIILLIIL.execute(activity, sharePackage);
            }
            return true;
        }
        C559630LqQ.LJFF("LocalPromotionFunction context is null", false, false, false, 14);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v48, types: [T, java.lang.Boolean] */
    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        long promotionSource;
        Aweme awemeLIZ = this.LIZ.LIZ();
        if (!C1085300eEv.LIZ(LJII, this.LIZ.LIZIZ())) {
            return false;
        }
        CallScope callScope = new CallScope();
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
        if (!AccountProxyService.userService().isLogin()) {
            if (!C01Z8.LIZIZ.LIZ.getWithDouplusEntry().booleanValue()) {
                return false;
            }
        } else {
            if (CommonAdDataBaseUtils.LJLJJI(awemeLIZ) && !ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            }
            return false;
        }
        if (awemeLIZ.getPromotion() != null && awemeLIZ.getStatus() != null && C818910Vxe.LIZ.LJ().getCache().booleanValue()) {
            AwemeStatus status = awemeLIZ.getStatus();
            Intrinsics.checkNotNull(status);
            if (status.isWithGoods() && awemeLIZ.getPromotion() != null) {
                SimplePromotion promotion = awemeLIZ.getPromotion();
                if (promotion != null) {
                    promotionSource = promotion.getPromotionSource();
                } else {
                    promotionSource = 0;
                }
                if (promotionSource == BaseDetailPromotion.SourceType.GAME.getType() || promotionSource == BaseDetailPromotion.SourceType.EASY_GO.getType() || promotionSource == BaseDetailPromotion.SourceType.EASY_GO_SELECTED.getType() || promotionSource == BaseDetailPromotion.SourceType.XIAO_DIAN.getType()) {
                    return false;
                }
            }
        }
        ILocalPromotionService iLocalPromotionServiceLIZIZ = LocalPromotionServiceImpl.LIZIZ();
        if (iLocalPromotionServiceLIZIZ != null) {
            return iLocalPromotionServiceLIZIZ.LIZ(awemeLIZ);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // X.AbstractC1089880eMJ
    public final void LJIILIIL() {
        boolean z;
        int i;
        String str;
        String str2;
        ShareChannelModel shareChannelModel;
        User curUser;
        Bundle extras;
        Bundle extras2;
        Bundle extras3;
        Bundle extras4;
        InterfaceC1088000eJH interfaceC1088000eJH;
        if (LJIILJJIL() && (interfaceC1088000eJH = this.LJ) != null) {
            interfaceC1088000eJH.LIZLLL();
        }
        SharePackage sharePackage = this.LIZ.LIZ;
        if (sharePackage != null && (extras4 = sharePackage.getExtras()) != null) {
            extras4.putInt("share_position", this.LIZ.LJI);
        }
        SharePackage sharePackage2 = this.LIZ.LIZ;
        if (sharePackage2 != null && (extras3 = sharePackage2.getExtras()) != null) {
            extras3.putInt("original_position", this.LIZ.LJFF);
        }
        C1088100eJR c1088100eJR = this.LIZ;
        int i2 = 0;
        if (c1088100eJR.LJI != c1088100eJR.LJFF) {
            z = true;
        } else {
            z = false;
        }
        SharePackage sharePackage3 = c1088100eJR.LIZ;
        if (sharePackage3 != null && (extras2 = sharePackage3.getExtras()) != null) {
            extras2.putBoolean("is_move", z);
        }
        SharePackage sharePackage4 = this.LIZ.LIZ;
        String string = null;
        if (sharePackage4 != null && (extras = sharePackage4.getExtras()) != null) {
            string = extras.getString(ExtraKey.enterFrom.getValue(), "");
        }
        ?? LIZJ = C1087920eJ9.LIZJ(this.LIZ.LIZ());
        if (C1087920eJ9.LIZLLL(this.LIZ.LIZ())) {
            LIZJ = 2;
        }
        int i3 = LIZJ;
        if (C1087920eJ9.LIZ(this.LIZ.LIZ())) {
            i3 = 3;
        }
        if (AccountProxyService.userService().isLogin() && (curUser = AccountProxyService.userService().getCurUser()) != null && curUser.localAdsUserTag) {
            i = 1;
        } else {
            i = 2;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("local_ads_referer", string);
        eventMapBuilderNewBuilder.appendParam("local_ads_exposure_position", 1);
        eventMapBuilderNewBuilder.appendParam("local_ads_entrance_level", 2);
        eventMapBuilderNewBuilder.appendParam("local_ads_entrance_type", 1);
        eventMapBuilderNewBuilder.appendParam("local_ads_order_type", 2);
        eventMapBuilderNewBuilder.appendParam("local_ads_anchor_type", i3);
        eventMapBuilderNewBuilder.appendParam("local_identity", i);
        eventMapBuilderNewBuilder.appendParam("basic_information", this.LIZ.LIZ().getAuthorUid() + '_' + this.LIZ.LIZ().getAid());
        eventMapBuilderNewBuilder.appendParam("share_position", this.LIZ.LJI);
        Object obj = this.LIZ;
        if ((obj instanceof ShareChannelModel) && (shareChannelModel = (ShareChannelModel) obj) != null) {
            i2 = shareChannelModel.f12342m;
        }
        eventMapBuilderNewBuilder.appendParam("original_position", i2);
        eventMapBuilderNewBuilder.appendParam("is_move", Boolean.valueOf(z));
        eventMapBuilderNewBuilder.appendParam("entrance_type", "benditui-video-share");
        if (C21629519e6.LJJJJLL(this.LIZ.LIZ())) {
            str = "true";
        } else {
            str = "false";
        }
        eventMapBuilderNewBuilder.appendParam("is_own", str);
        if (LJIILJJIL()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_breathing", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("local_ads_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.LocalPromotionFunction", "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.LocalPromotionFunction", "onFunctionShow", "()V", "0");
    }
}
