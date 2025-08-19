package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy;
import com.ss.android.ugc.aweme.familiar.QuickPublishBtnConfig;
import com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.redpacket.RedPacketSettings;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.utils.FamiliarGlobalState;
import com.ss.android.ugc.aweme.utils.FriendsDailyUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.NearbyModel;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TQX, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TQX {
    public static final boolean LIZ(VideoPublishEditModel editModel) {
        String defaultCircleId;
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        if (C701690RXo.LJ().LIZLLL == null && !editModel.isDynamicRecorder() && !C017S.LIZ(editModel.getEditReportModel().getShootWay()) && !editModel.isFromAppletPublish.booleanValue()) {
            NearbyModel nearbyModel = editModel.nearbyModel;
            if (nearbyModel != null) {
                defaultCircleId = nearbyModel.getDefaultCircleId();
            } else {
                defaultCircleId = null;
            }
            if (TextUtils.isEmpty(defaultCircleId)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static final boolean LIZIZ(VideoPublishEditModel videoPublishEditModel) {
        RedPacketInfo redPacketInfo;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (VideoPublishEditModelExt.LJJLIIIJJIZ(videoPublishEditModel) && ArraysKt___ArraysKt.contains(RedPacketSettings.LIZ().getActivityTypes(), videoPublishEditModel.getEditContextModel().getActivityVideoType()) && (redPacketInfo = videoPublishEditModel.redPacketInfo) != null && redPacketInfo.isCouponRp()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v58, types: [T, java.lang.Boolean] */
    public static final boolean LIZJ(VideoPublishEditModel editModel, IFamiliarToolsServiceProxy familiarToolsService) {
        EditContextModel editContextModel;
        String defaultCircleId;
        Anchor nonCommerceAnchor;
        QuickPublishBtnConfig quickPublishBtnConfig;
        Integer visibility;
        QuickPublishBtnConfig quickPublishBtnConfig2;
        Integer visibility2;
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        Intrinsics.checkNotNullParameter(familiarToolsService, "familiarToolsService");
        FriendsDailyUtils.INSTANCE.getClass();
        if (FriendsDailyUtils.LIZ()) {
            return true;
        }
        if (Intrinsics.areEqual(editModel.getEditReportModel().getShootWay(), "aweme_avatar")) {
            EditUiConfigSessionReference editUiConfigSessionReference = editModel.editUiConfig;
            if (editUiConfigSessionReference != null && (quickPublishBtnConfig2 = editUiConfigSessionReference.getQuickPublishBtnConfig()) != null && (visibility2 = quickPublishBtnConfig2.getVisibility()) != null && visibility2.intValue() == 8) {
                return true;
            }
            return false;
        }
        if (Intrinsics.areEqual(editModel.getEditReportModel().getShootWay(), "others_share") || Intrinsics.areEqual(editModel.getEditReportModel().getShootEnterFrom(), "ecommerce_list_h5_share") || VideoPublishEditModelExtKt.LJLIIL(editModel) || LIZIZ(editModel)) {
            return false;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (!((Boolean) callScope.getCallResult().value).booleanValue() && C701690RXo.LJ().LIZLLL == null && !editModel.isDynamicRecorder() && (((editContextModel = editModel.getEditContextModel()) == null || editContextModel.getEditPageBottomButtonStyle() != 2) && !C017S.LIZ(editModel.getEditReportModel().getShootWay()) && !editModel.isFromAppletPublish.booleanValue())) {
            NearbyModel nearbyModel = editModel.nearbyModel;
            if (nearbyModel != null) {
                defaultCircleId = nearbyModel.getDefaultCircleId();
            } else {
                defaultCircleId = null;
            }
            if (TextUtils.isEmpty(defaultCircleId) && !LIZ(editModel)) {
                EditUiConfigSessionReference editUiConfigSessionReference2 = editModel.editUiConfig;
                if (editUiConfigSessionReference2 != null && (quickPublishBtnConfig = editUiConfigSessionReference2.getQuickPublishBtnConfig()) != null && (visibility = quickPublishBtnConfig.getVisibility()) != null && visibility.intValue() == 8) {
                    return true;
                }
                EditReportModel editReportModel = editModel.getEditReportModel();
                if (editReportModel != null && (nonCommerceAnchor = editReportModel.getNonCommerceAnchor()) != null && nonCommerceAnchor.getType() == 13009) {
                    return true;
                }
                if (!Intrinsics.areEqual(editModel.getEditReportModel().getShootWay(), "commerce_share") && !Intrinsics.areEqual(editModel.getEditReportModel().getShootWay(), "comment_success_page_commerce_share") && !Intrinsics.areEqual(editModel.getEditReportModel().getShootWay(), "comment_list_shaidan_guide_edit") && !C2268221DjV.LIZ().getCommerceService().checkNoCommerceData(editModel.getCommerceModel())) {
                    familiarToolsService.LJI();
                    if (!FamiliarGlobalState.LIZ.LIZ(editModel.getEditContextModel().getCreationId(), editModel.fromDraft())) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZLLL(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r1, int r2, com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy r3) {
        /*
            java.lang.String r0 = "editModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "familiarToolsService"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r0 = LIZJ(r1, r3)
            r2 = 1
            if (r0 == 0) goto L1c
            com.ss.android.ugc.aweme.utils.FriendsDailyUtils r0 = com.ss.android.ugc.aweme.utils.FriendsDailyUtils.INSTANCE
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.utils.FriendsDailyUtils.LIZ()
            if (r0 == 0) goto L40
        L1c:
            boolean r0 = r1.isAvatarStory()
            if (r0 != 0) goto L40
            boolean r0 = LIZIZ(r1)
            if (r0 != 0) goto L40
            com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference r0 = r1.editUiConfig
            if (r0 == 0) goto L41
            com.ss.android.ugc.aweme.familiar.ShareBtnConfig r0 = r0.getShareBtnConfig()
            if (r0 == 0) goto L41
            java.lang.Integer r0 = r0.getVisibility()
            if (r0 == 0) goto L41
            int r1 = r0.intValue()
            r0 = 8
            if (r1 != r0) goto L41
        L40:
            return r2
        L41:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TQX.LIZLLL(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel, int, com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy):boolean");
    }
}
