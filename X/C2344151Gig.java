package X;

import android.os.Bundle;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECBottomLeftBanner;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECBottomLeftWidget;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECBottomRightBanner;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECDirectedFLashSaleEntrance;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECFloatingButton;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECHourRankEntrance;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECPlayerBottomWidget;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECPublicScreenBottomWidget;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECStartLivePreviewButtonCommerce;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECToolbarMain;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECToolbarMore;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECToolbarTopRight;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECTopRightRow4thWidget;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.ECTopRightWidget;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.constraint.IECLayoutConstraint;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.PromotionListController;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.constraint.BottomLeftBanner;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.constraint.PublicScreenBottomWidget;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.constraint.ToolbarTopRight;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.constraint.TopRightRow4thWidget;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Gig, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2344151Gig {
    public static final InterfaceC15989067s LIZ(IECLayoutConstraint iECLayoutConstraint) throws Exception {
        Intrinsics.checkNotNullParameter(iECLayoutConstraint, "<this>");
        if (iECLayoutConstraint instanceof ECBottomLeftBanner) {
            return BottomLeftBanner.INSTANCE;
        }
        if (iECLayoutConstraint instanceof ECBottomRightBanner) {
            return C1614906Dw.LIZ;
        }
        if (iECLayoutConstraint instanceof ECFloatingButton) {
            return C15987067q.LIZ;
        }
        if (iECLayoutConstraint instanceof ECTopRightWidget) {
            return C06MZ.LIZ;
        }
        if (iECLayoutConstraint instanceof ECPlayerBottomWidget) {
            return C06CP.LIZ;
        }
        if (iECLayoutConstraint instanceof ECBottomLeftWidget) {
            return C06CO.LIZ;
        }
        if (iECLayoutConstraint instanceof ECToolbarMore) {
            return C1940007c3.LIZ;
        }
        if (iECLayoutConstraint instanceof ECToolbarMain) {
            return C1939907c2.LIZ;
        }
        if (iECLayoutConstraint instanceof ECToolbarTopRight) {
            return ToolbarTopRight.INSTANCE;
        }
        if (iECLayoutConstraint instanceof ECStartLivePreviewButtonCommerce) {
            return C2344171Gii.LIZ;
        }
        if (iECLayoutConstraint instanceof ECHourRankEntrance) {
            return C15988067r.LIZ;
        }
        if (iECLayoutConstraint instanceof ECDirectedFLashSaleEntrance) {
            return C15986067p.LIZ;
        }
        if (iECLayoutConstraint instanceof ECTopRightRow4thWidget) {
            return TopRightRow4thWidget.INSTANCE;
        }
        if (iECLayoutConstraint instanceof ECPublicScreenBottomWidget) {
            return PublicScreenBottomWidget.INSTANCE;
        }
        throw new Exception("unknown layout constraint!!");
    }

    public static final PromotionListController LIZIZ(PromotionListController promotionListController, String str) {
        if (ECLiveABUtils.INSTANCE.getENABLE_CONTROLLER_OPT()) {
            if (promotionListController == null) {
                return ControllerCenter.LJIIIIZZ(null, null);
            }
            return promotionListController;
        }
        return ControllerCenter.LJIIIIZZ(str, null);
    }

    public static final C0OV6 LIZJ(C0OV6 c0ov6, String str) {
        if (ECLiveABUtils.INSTANCE.getENABLE_CONTROLLER_OPT()) {
            if (c0ov6 == null) {
                return ControllerCenter.LIZLLL(null, null);
            }
            return c0ov6;
        }
        return ControllerCenter.LIZLLL(str, null);
    }

    public static final ECRoomState LIZLLL(IRoomState iRoomState, C0OUB roomApiInfo) {
        ECUrlModel eCUrlModel;
        JSONObject jSONObjectOrNull;
        String strTakeIfNotEmpty;
        String strTakeIfNotEmpty2;
        Intrinsics.checkNotNullParameter(roomApiInfo, "roomApiInfo");
        ECUrlModel eCUrlModel2 = null;
        if (iRoomState == null) {
            return null;
        }
        Map<String, String> enterRoomParams = iRoomState.getEnterRoomParams();
        Map<String, String> reportParams = iRoomState.getReportParams();
        if (iRoomState.getEnterRoomParams().containsKey("tmp_log_extra_for_inner")) {
            enterRoomParams = MapsKt__MapsKt.toMutableMap(enterRoomParams);
            String str = enterRoomParams.get("tmp_log_extra_for_inner");
            if (str != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(str)) != null) {
                reportParams = MapsKt__MapsKt.toMutableMap(iRoomState.getReportParams());
                if (!reportParams.containsKey("log_extra") && (strTakeIfNotEmpty2 = StringUtilsKt.takeIfNotEmpty(jSONObjectOrNull.optString("log_extra"))) != null) {
                    reportParams.put("log_extra", strTakeIfNotEmpty2);
                }
                if (!reportParams.containsKey("creative_id") && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(jSONObjectOrNull.optString("creative_id"))) != null) {
                    reportParams.put("creative_id", strTakeIfNotEmpty);
                }
            }
            enterRoomParams.remove("tmp_log_extra_for_inner");
        }
        int itemType = iRoomState.getItemType();
        boolean zIsAnchor = iRoomState.isAnchor();
        boolean zIsPortrait = iRoomState.isPortrait();
        String str2 = roomApiInfo.LIZIZ;
        String roomId = iRoomState.getRoomId();
        String roomAnchorId = iRoomState.getRoomAnchorId();
        String roomAnchorSecId = iRoomState.getRoomAnchorSecId();
        boolean zIsFollowed = iRoomState.isFollowed();
        boolean zIsReplayOpen = iRoomState.isReplayOpen();
        Function0<Boolean> function0IsLoginFunc = iRoomState.isLoginFunc();
        int streamType = iRoomState.getStreamType();
        Bundle extra = iRoomState.getExtra();
        int liveSdkVersion = iRoomState.getLiveSdkVersion();
        Function0<Boolean> function0IsKtvFun = iRoomState.isKtvFun();
        Function0<Boolean> function0IsInInteractionGameFun = iRoomState.isInInteractionGameFun();
        Function0<Integer> panelHeight = iRoomState.getPanelHeight();
        IImageModel cartIcon = iRoomState.getCartIcon();
        if (cartIcon == null) {
            eCUrlModel = null;
        } else {
            eCUrlModel = new ECUrlModel();
            eCUrlModel.setUri(cartIcon.getUri());
            eCUrlModel.setUrlList(cartIcon.getUrls());
        }
        IImageModel landscapeCartIcon = iRoomState.getLandscapeCartIcon();
        if (landscapeCartIcon != null) {
            eCUrlModel2 = new ECUrlModel();
            eCUrlModel2.setUri(landscapeCartIcon.getUri());
            eCUrlModel2.setUrlList(landscapeCartIcon.getUrls());
        }
        return new ECRoomState(itemType, zIsAnchor, zIsPortrait, str2, roomId, roomAnchorId, roomAnchorSecId, zIsFollowed, zIsReplayOpen, function0IsLoginFunc, streamType, reportParams, extra, liveSdkVersion, enterRoomParams, function0IsKtvFun, function0IsInInteractionGameFun, panelHeight, eCUrlModel, eCUrlModel2, false, iRoomState.LIZLLL(), iRoomState.LIZJ());
    }
}
