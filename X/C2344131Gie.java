package X;

import android.os.Bundle;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* renamed from: X.1Gie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2344131Gie {
    public static final ECRoomState LIZ(IRoomState iRoomState) {
        ECUrlModel eCUrlModel;
        JSONObject jSONObjectOrNull;
        String strTakeIfNotEmpty;
        String strTakeIfNotEmpty2;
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
        return new ECRoomState(itemType, zIsAnchor, zIsPortrait, "", roomId, roomAnchorId, roomAnchorSecId, zIsFollowed, zIsReplayOpen, function0IsLoginFunc, streamType, reportParams, extra, liveSdkVersion, enterRoomParams, function0IsKtvFun, function0IsInInteractionGameFun, panelHeight, eCUrlModel, eCUrlModel2, false, iRoomState.LIZLLL(), iRoomState.LIZJ());
    }
}
