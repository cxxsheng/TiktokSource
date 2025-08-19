package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bd.im.model.share.ShareFunctionKey;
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
import com.ss.android.ugc.aweme.feed.experiment.DouPlusEnableSlides;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareExperimentImpl;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.share.improve.action.IDouShareAction;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eJJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1088020eJJ extends AbstractC1089880eMJ {
    public static final List<? extends InterfaceC1082590eAY> LJIIIIZZ = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.isprivate, SceneType.others, SceneType.privacyAwemeOrAuthor});
    public static final String LJIIIZ = "show_dou_plus_failed";
    public static final String LJIIJ = "fail_reason";
    public static final int LJIIJJI = 1;
    public static final int LJIIL = 2;
    public static final int LJIILIIL = 4;
    public static final int LJIILJJIL = 5;
    public static final int LJIILL = 7;
    public static final int LJIILLIIL = 8;
    public static final int LJIIZILJ = 9;
    public static final int LJIJ = 10;
    public static final int LJIJI = 12;
    public boolean LJII;

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.DOU_PLUS.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        int i;
        if (LiveAdSupportService.LJIJ().LJIIJJI()) {
            i = R.drawable.__res_0x7f082c22;
        } else {
            i = R.drawable.__res_0x7f082741;
        }
        return Integer.valueOf(i);
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        if (LiveAdSupportService.LJIJ().LJIIJJI()) {
            return Integer.valueOf(R.drawable.__res_0x7f082c22);
        }
        return Integer.valueOf(R.drawable.__res_0x7f082741);
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        Activity activity;
        Bundle extras;
        String string;
        SharePackage sharePackage = this.LIZ.LIZ;
        String str = "";
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
            str = string;
        }
        Context context = this.LIZ.LIZIZ;
        if ((context instanceof Activity) && (activity = (Activity) context) != null && sharePackage != null) {
            IDouShareAction iDouShareActionLJFF = ShareActionImpl.LJJJLIIL().LJFF(activity, this.LIZ.LIZ(), sharePackage, str);
            if (iDouShareActionLJFF != null) {
                iDouShareActionLJFF.execute(activity, sharePackage);
                return true;
            }
            return true;
        }
        C559630LqQ.LJFF("DouPlusFunction context or sharePackage is null", false, false, false, 14);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, java.lang.Boolean] */
    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        Aweme awemeLIZ = this.LIZ.LIZ();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue()) {
            if (C21629519e6.LJJJJLL(awemeLIZ)) {
                String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1149d9);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            String string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1149ec);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (ShareExperimentImpl.LJIILIIL().LIZIZ()) {
            String string3 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1149da);
            Intrinsics.checkNotNull(string3);
            return string3;
        }
        if (!C21629519e6.LJJJJLL(awemeLIZ)) {
            String string4 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1149ec);
            Intrinsics.checkNotNull(string4);
            return string4;
        }
        String string5 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1149d9);
        Intrinsics.checkNotNull(string5);
        return string5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [T, java.lang.Boolean] */
    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        Aweme awemeLIZ = this.LIZ.LIZ();
        InterfaceC1082590eAY type = this.LIZ.LIZIZ();
        boolean zLIZ = false;
        if (!C1085300eEv.LIZ(LJIIIIZZ, type)) {
            Intrinsics.checkNotNullParameter(type, "type");
            Aweme awemeLIZ2 = this.LIZ.LIZ();
            if (type == SceneType.friendVisible) {
                LJIILJJIL(LJIILLIIL, awemeLIZ2);
            } else {
                if (type == SceneType.forward) {
                    LJIILJJIL(LJIILL, awemeLIZ2);
                    return false;
                }
                if (type == SceneType.longVideo) {
                    LJIILJJIL(LJIIJJI, awemeLIZ2);
                    return false;
                }
                if (type == SceneType.privacyAwemeOrAuthor) {
                    LJIILJJIL(LJIILLIIL, awemeLIZ2);
                    return false;
                }
                if (type == SceneType.xiGua) {
                    LJIILJJIL(LJIIZILJ, awemeLIZ2);
                    return false;
                }
                if (type == SceneType.timerAweme) {
                    LJIILJJIL(LJIJ, awemeLIZ2);
                    return false;
                }
            }
            return false;
        }
        if (type == SceneType.isprivate) {
            if (CommonAdDataBaseUtils.LJLJJI(awemeLIZ) && !ComplianceServiceProvider.teenModeService().isTeenModeON() && !awemeLIZ.isLiveReplay()) {
                return true;
            }
            if (!CommonAdDataBaseUtils.LJLJJI(awemeLIZ)) {
                LJIILJJIL(LJIILIIL, awemeLIZ);
                return false;
            }
            if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                LJIILJJIL(LJIIL, awemeLIZ);
                return false;
            }
            LJIILJJIL(0, awemeLIZ);
            return false;
        }
        if (awemeLIZ.isLiveReplay()) {
            LJIILJJIL(0, awemeLIZ);
            return false;
        }
        if (awemeLIZ.getAwemeType() == 108 && awemeLIZ.getVideoControl() != null) {
            VideoControl videoControl = awemeLIZ.getVideoControl();
            Intrinsics.checkNotNull(videoControl);
            if (!C0G0D.LIZLLL(videoControl.allowDouplus)) {
                LJIILJJIL(LJIJI, awemeLIZ);
                return false;
            }
        }
        if (C1660490tCe.LJIIJJI(awemeLIZ) && !((Boolean) DouPlusEnableSlides.LIZ.getValue()).booleanValue()) {
            return false;
        }
        if (!AccountProxyService.userService().isLogin()) {
            if (!C01Z8.LIZIZ.LIZ.getWithDouplusEntry().booleanValue()) {
                LJIILJJIL(LJIILJJIL, awemeLIZ);
                return false;
            }
        } else if (!CommonAdDataBaseUtils.LJLJJI(awemeLIZ) || ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                LJIILJJIL(LJIIL, awemeLIZ);
                return false;
            }
            LJIILJJIL(LJIILIIL, awemeLIZ);
            return false;
        }
        if (awemeLIZ.getPromotion() != null && awemeLIZ.getStatus() != null && C818910Vxe.LIZ.LJ().getCache().booleanValue()) {
            AwemeStatus status = awemeLIZ.getStatus();
            Intrinsics.checkNotNull(status);
            if (status.isWithGoods() && awemeLIZ.getPromotion() != null) {
                SimplePromotion promotion = awemeLIZ.getPromotion();
                Intrinsics.checkNotNull(promotion);
                long promotionSource = promotion.getPromotionSource();
                if (promotionSource == BaseDetailPromotion.SourceType.GAME.getType() || promotionSource == BaseDetailPromotion.SourceType.EASY_GO.getType() || promotionSource == BaseDetailPromotion.SourceType.EASY_GO_SELECTED.getType() || promotionSource == BaseDetailPromotion.SourceType.XIAO_DIAN.getType()) {
                    return false;
                }
            }
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.TRUE;
        }
        if (!((Boolean) callScope.getCallResult().value).booleanValue()) {
            return true;
        }
        ILocalPromotionService iLocalPromotionServiceLIZIZ = LocalPromotionServiceImpl.LIZIZ();
        if (iLocalPromotionServiceLIZIZ != null) {
            zLIZ = iLocalPromotionServiceLIZIZ.LIZ(awemeLIZ);
        }
        return !zLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02ef  */
    /* JADX WARN: Type inference failed for: r0v133, types: [T, java.lang.Boolean] */
    @Override // X.AbstractC1089880eMJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL() {
        /*
            Method dump skipped, instructions count: 765
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1088020eJJ.LJIILIIL():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Boolean] */
    public static void LJIILJJIL(int i, Aweme aweme) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue()) {
            return;
        }
        String str = LJIIIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam(LJIIJ, i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.DouPlusFunction", "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.DouPlusFunction", "sendFilterDouPlusEntryEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;I)V", "0");
    }
}
