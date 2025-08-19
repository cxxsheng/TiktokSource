package X;

import android.os.Bundle;
import com.bytedance.android.live.broadcast.context.MiniAppPluginContext;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.mt.dataguard.cacheinvalidate.Log;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0nz5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1459880nz5 {
    public static final void LIZ(List<String> list, MiniAppPluginContext miniAppPluginContext) {
        String appId;
        JSONArray jSONArray;
        InterfaceC1459970nzE interfaceC1459970nzE = miniAppPluginContext.i;
        if (interfaceC1459970nzE != null && (appId = interfaceC1459970nzE.getAppId()) != null && !list.isEmpty()) {
            JSONArray jSONArray2 = new JSONArray();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectOrNull = ILiveSplitEnterRoomUtils.Utils.INSTANCE.toJSONObjectOrNull(it.next());
                if (jSONObjectOrNull != null && (jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObjectOrNull, "data")) != null) {
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                        if (Intrinsics.areEqual(JSONObjectProtectorUtils.getString(jSONObject, "mini_app_id"), appId)) {
                            jSONArray2.put(jSONObject);
                        }
                    }
                }
            }
            String string = jSONArray2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Bundle bundle = new Bundle();
            bundle.putString("event_name", "onLiveInteractPluginMessage");
            bundle.putString("live_message", string);
            miniAppPluginContext.d.LIZIZ(bundle, "command_live_message");
            Log.LIZ("AnchorLiveRoomMessageListener", string);
        }
    }
}
