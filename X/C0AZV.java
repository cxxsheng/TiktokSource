package X;

import android.text.TextUtils;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_GAME_PROMOTE_PRELOAD_OPT_ENABLE;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0AZV, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AZV {
    public static final boolean LIZ(Room room) {
        List<IToolbarComponentData> toolbarDataList;
        Intrinsics.checkNotNullParameter(room, "<this>");
        if (LiveConfigSettingKeysCollection$LIVE_GAME_PROMOTE_PRELOAD_OPT_ENABLE.INSTANCE.getValue().booleanValue()) {
            LiveToolbarData liveToolbarData = room.toolbarData;
            if (liveToolbarData != null && (toolbarDataList = liveToolbarData.getToolbarDataList()) != null) {
                for (IToolbarComponentData iToolbarComponentData : toolbarDataList) {
                    if (iToolbarComponentData.getId() == 5 && !TextUtils.isEmpty(iToolbarComponentData.getExtraData())) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        }
        return room.isGameCPRoom();
    }

    public static final boolean LIZIZ(Room room) {
        List<IToolbarComponentData> toolbarDataList;
        Intrinsics.checkNotNullParameter(room, "<this>");
        if (LiveConfigSettingKeysCollection$LIVE_GAME_PROMOTE_PRELOAD_OPT_ENABLE.INSTANCE.getValue().booleanValue()) {
            LiveToolbarData liveToolbarData = room.toolbarData;
            if (liveToolbarData == null || (toolbarDataList = liveToolbarData.getToolbarDataList()) == null) {
                return false;
            }
            for (IToolbarComponentData iToolbarComponentData : toolbarDataList) {
                if (iToolbarComponentData.getId() == 5 && !TextUtils.isEmpty(iToolbarComponentData.getExtraData())) {
                    try {
                        JSONArray jSONArrayOptJSONArray = new JSONObject(iToolbarComponentData.getExtraData()).optJSONArray("game_info");
                        if (jSONArrayOptJSONArray != null) {
                            int length = jSONArrayOptJSONArray.length();
                            for (int i = 0; i < length; i++) {
                                if (JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i).optBoolean("is_introduce")) {
                                    return true;
                                }
                            }
                        } else {
                            continue;
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ut.roo38", "isint15ro", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
            }
            return false;
        }
        return room.isGameCPRoom();
    }
}
