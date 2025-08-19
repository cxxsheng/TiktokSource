package X;

import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.utils.LiveRoomEventParamUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.06y7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1822006y7 {
    @JvmStatic
    public static final Map<String, String> LIZ(Room room, String str) throws JSONException {
        String str2;
        boolean z;
        String str3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (room != null) {
            str2 = room.lifeShareId;
        } else {
            str2 = null;
        }
        boolean z2 = false;
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("life_share_id", str2);
                jSONObject.put("enter_from", "livebroadcasting");
                jSONObject.put("enter_from_merge", LiveRoomEventParamUtils.getLiveRoomEnterFromMerge());
                String strValueOf = String.valueOf(room.getRoomId());
                if (strValueOf == null) {
                    strValueOf = "";
                }
                jSONObject.put("room_id", strValueOf);
                jSONObject.put("enter_method", LiveRoomEventParamUtils.getLiveRoomEnterMethod());
                jSONObject.put("action_type", LiveRoomEventParamUtils.getLiveRoomActionType());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.lo.liv489", "gshd", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            linkedHashMap.put("life_share_ext", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            if (str == null || str.length() == 0) {
                z2 = true;
            }
            if (z2) {
                str3 = "group";
            } else {
                str3 = "private";
            }
            linkedHashMap.put("chat_type", str3);
        }
        return linkedHashMap;
    }
}
