package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.OChannelGrabMicShowMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Bn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1863607Bn {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ(OChannelGrabMicShowMessage oChannelGrabMicShowMessage) {
        String idStr;
        String nickName;
        User user = oChannelGrabMicShowMessage.f;
        if (user != null) {
            idStr = user.getIdStr();
        } else {
            idStr = null;
        }
        String strValueOf = String.valueOf(idStr);
        User user2 = oChannelGrabMicShowMessage.f;
        String str = "";
        if (user2 == null || (nickName = user2.getNickName()) == null) {
            nickName = "";
        }
        String strValueOf2 = String.valueOf(oChannelGrabMicShowMessage.b);
        String str2 = oChannelGrabMicShowMessage.g;
        if (str2 != null) {
            str = str2;
        }
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("channel_uid", strValueOf), TuplesKt.to("channel_name", nickName), TuplesKt.to("program_id", strValueOf2), TuplesKt.to("program_name", str));
    }

    @JvmStatic
    public static final void LIZIZ(OChannelGrabMicShowMessage oChannelGrabMicShowMessage, String selectType) {
        Map<String, String> linkedHashMap;
        Intrinsics.checkNotNullParameter(selectType, "selectType");
        if (oChannelGrabMicShowMessage == null || (linkedHashMap = LIZ(oChannelGrabMicShowMessage)) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        linkedHashMap.put("select_type", selectType);
        C2359291HGy.LIZLLL().sendLog("carousel_grasp_microphone_click", linkedHashMap, Room.class);
    }
}
