package X;

import com.bytedance.android.live.base.model.ShortTouchArea;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.message.model.ShortTouchAreaMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ASx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267320ASx extends BaseStatelessMethod<C267330ASy, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final Object invoke(C267330ASy c267330ASy, CallContext p1) throws JSONException {
        C267330ASy params = c267330ASy;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(p1, "p1");
        if (params.LIZIZ() == null) {
            ALogger.e("ShortTouchMethod", "roomId is null");
            return null;
        }
        C04YG c04yg = RoomContext.R9;
        long jLongValue = params.LIZIZ().longValue();
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(jLongValue, null);
        if (roomContextLIZ == null) {
            ALogger.e("ShortTouchMethod", "roomContext is null");
            return null;
        }
        Room value = roomContextLIZ.getRoom().getValue();
        if (value.getId() == 0) {
            ALogger.e("ShortTouchMethod", "room is error");
            return null;
        }
        if (params.LIZJ() == null) {
            ALogger.e("ShortTouchMethod", "shortTouchArea is null");
            return null;
        }
        ShortTouchArea shortTouchAreaLIZJ = params.LIZJ();
        Intrinsics.checkNotNull(shortTouchAreaLIZJ);
        int i = shortTouchAreaLIZJ.LIZ;
        Intrinsics.checkNotNull(params.LIZJ());
        Map<Integer, C265240AKx> map = value.shortTermIndicatorConfig.LIZ;
        if (map != null) {
            Iterator<Map.Entry<Integer, C265240AKx>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue().LIZ == i) {
                    HashMap map2 = new HashMap();
                    map2.put("source", ProfileManager.VERSION);
                    ShortTouchAreaMessage shortTouchAreaMessage = new ShortTouchAreaMessage();
                    shortTouchAreaMessage.b = Integer.valueOf(params.LIZ());
                    shortTouchAreaMessage.c = params.LIZJ();
                    shortTouchAreaMessage.messageExtra = map2;
                    IMessageManager value2 = roomContextLIZ.LJIIL().getValue();
                    if (value2 != null) {
                        value2.insertMessage(shortTouchAreaMessage, true);
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", 1);
                    return jSONObject;
                }
            }
        }
        ALogger.i("ShortTouchMethod", "not in white list");
        return null;
    }
}
