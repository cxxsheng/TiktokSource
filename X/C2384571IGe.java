package X;

import com.ss.android.ecom.pigeon.user.repo.UserEnterChatResp;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1IGe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384571IGe {
    public static UserEnterChatResp LIZ(JSONObject obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        UserEnterChatResp userEnterChatResp = new UserEnterChatResp();
        userEnterChatResp.setAnnouncementType(Integer.valueOf(obj.optInt("announcement_type")));
        userEnterChatResp.setContent(obj.optString(MiPushMessage.KEY_CONTENT));
        userEnterChatResp.setUrl(obj.optString("url"));
        userEnterChatResp.setTipText(obj.optString("tip_text"));
        userEnterChatResp.setType(obj.optString("type"));
        userEnterChatResp.setRefreshTime(Integer.valueOf(obj.optInt("refresh_time")));
        userEnterChatResp.setPushRefreshTime(Integer.valueOf(obj.optInt("push_refresh_time")));
        userEnterChatResp.setClear(Boolean.valueOf(obj.optBoolean("clear")));
        userEnterChatResp.setTipIcon(obj.optString("left_icon"));
        userEnterChatResp.setRightIcon(obj.optString("right_icon"));
        userEnterChatResp.setButtonText(obj.optString("button_text"));
        userEnterChatResp.setViewTrackInfo(obj.optString("view_track_info"));
        userEnterChatResp.setBtmCDId(obj.optString("btm_cdid"));
        return userEnterChatResp;
    }
}
