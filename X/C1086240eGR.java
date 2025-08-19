package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commerce.service.models.BaseDetailPromotion;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.experiment.DouPlusEnableSlides;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eGR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1086240eGR {
    public static boolean LIZLLL(Aweme aweme) {
        AwemeStatus status;
        long promotionSource;
        if (aweme != null && aweme.getPromotion() != null && aweme.getStatus() != null && C818910Vxe.LIZ.LJ().getCache().booleanValue() && (status = aweme.getStatus()) != null && status.isWithGoods() && aweme.getPromotion() != null) {
            SimplePromotion promotion = aweme.getPromotion();
            if (promotion != null) {
                promotionSource = promotion.getPromotionSource();
            } else {
                promotionSource = 0;
            }
            if (promotionSource == BaseDetailPromotion.SourceType.GAME.getType() || promotionSource == BaseDetailPromotion.SourceType.EASY_GO.getType() || promotionSource == BaseDetailPromotion.SourceType.EASY_GO_SELECTED.getType() || promotionSource == BaseDetailPromotion.SourceType.XIAO_DIAN.getType()) {
                return true;
            }
        }
        return false;
    }

    public static boolean LIZIZ(List typeList, SceneType currentScene) {
        Intrinsics.checkNotNullParameter(typeList, "typeList");
        Intrinsics.checkNotNullParameter(currentScene, "currentScene");
        if (!typeList.contains(currentScene) && !typeList.contains(SceneType.all)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
    public static void LJ(int i, Aweme aweme) {
        if (aweme == null) {
            return;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            List<? extends InterfaceC1082590eAY> list = C1091880ePX.g;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
            eventMapBuilderNewBuilder.appendParam("fail_reason", i);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_dou_plus_failed", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.DouPlusActionExecutor", "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.DouPlusActionExecutor$Companion", "sendFilterDouPlusEntryEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;I)V", "0");
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public static SceneType LIZJ(Aweme aweme, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (sharePackage.getExtras().getBoolean(ExtraKey.privateType.getValue(), false)) {
            return SceneType.isprivate;
        }
        String string = sharePackage.getExtras().getString("share_panel_type", "type_common");
        if (sharePackage.getExtras().getInt("screen_orientation", 0) != 1 && !Intrinsics.areEqual(string, "type_landscape")) {
            if (PrivacyPermissionService.LIZIZ.LJIIJJI(aweme) && !C21629519e6.LJJJJLL(aweme)) {
                return SceneType.friendVisible;
            }
            if (aweme != null && aweme.getAwemeType() == 13) {
                return SceneType.forward;
            }
            if (C1975607hn.LIZJ(aweme) && !C21629519e6.LJJJJLL(aweme)) {
                return SceneType.privacyAwemeOrAuthor;
            }
            if (aweme != null) {
                if (aweme.isAwemeFromXiGua()) {
                    return SceneType.xiGua;
                }
                VideoControl videoControl = aweme.getVideoControl();
                if (videoControl != null && videoControl.timerStatus == 0) {
                    return SceneType.timerAweme;
                }
            }
            return SceneType.others;
        }
        return SceneType.landscape;
    }

    /* JADX WARN: Type inference failed for: r0v50, types: [T, kotlin.Unit] */
    public static boolean LIZ(Aweme aweme, SharePackage sharePackage) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        SceneType type = LIZJ(aweme, sharePackage);
        if (!LIZIZ(C1091880ePX.g, type)) {
            Intrinsics.checkNotNullParameter(type, "type");
            if (type == SceneType.friendVisible) {
                LJ(8, aweme);
            } else {
                if (type == SceneType.forward) {
                    LJ(7, aweme);
                    return false;
                }
                if (type == SceneType.longVideo) {
                    LJ(1, aweme);
                    return false;
                }
                if (type == SceneType.privacyAwemeOrAuthor) {
                    LJ(8, aweme);
                    return false;
                }
                if (type == SceneType.xiGua) {
                    LJ(9, aweme);
                    return false;
                }
                if (type == SceneType.timerAweme) {
                    LJ(10, aweme);
                    return false;
                }
            }
            return false;
        }
        if (type == SceneType.isprivate) {
            if (CommonAdDataBaseUtils.LJLJJI(aweme) && !ComplianceServiceProvider.teenModeService().isTeenModeON() && (aweme == null || !aweme.isLiveReplay())) {
                return true;
            }
            if (!CommonAdDataBaseUtils.LJLJJI(aweme)) {
                LJ(4, aweme);
                return false;
            }
            if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                LJ(2, aweme);
                return false;
            }
            LJ(0, aweme);
            return false;
        }
        if (aweme != null) {
            if (aweme.isLiveReplay()) {
                LJ(0, aweme);
                return false;
            }
            if (aweme.getAwemeType() == 108 && aweme.getVideoControl() != null) {
                VideoControl videoControl = aweme.getVideoControl();
                if (videoControl != null) {
                    bool = videoControl.allowDouplus;
                } else {
                    bool = null;
                }
                if (!C0G0D.LIZLLL(bool)) {
                    LJ(12, aweme);
                    return false;
                }
            }
        }
        if (!AccountProxyService.userService().isLogin()) {
            if (!C01Z8.LIZIZ.LIZ.getWithDouplusEntry().booleanValue()) {
                LJ(5, aweme);
                return false;
            }
        } else if (!CommonAdDataBaseUtils.LJLJJI(aweme) || ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                LJ(2, aweme);
                return false;
            }
            LJ(4, aweme);
            return false;
        }
        if (LIZLLL(aweme)) {
            return false;
        }
        if ((C1660490tCe.LJIIJJI(aweme) && !((Boolean) DouPlusEnableSlides.LIZ.getValue()).booleanValue()) || C21629519e6.LJJIJIIJIL(aweme)) {
            return false;
        }
        return true;
    }
}
