package X;

import android.text.TextUtils;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0cjK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1027270cjK {
    public static final /* synthetic */ int LIZLLL = 0;
    public String LIZ;
    public String LIZIZ;
    public List<String> LIZJ;

    public static Map LIZ(C1027270cjK c1027270cjK) {
        String string;
        String strOptString;
        JSONObject jSONObjectOrNull;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = c1027270cjK.LIZ;
        if (str != null) {
            linkedHashMap.put("anchor_detail_info", str);
        }
        String str2 = c1027270cjK.LIZIZ;
        if (str2 != null) {
            linkedHashMap.put("sellpoint_bp_video", str2);
        }
        JSONArray jSONArray = new JSONArray();
        List<String> list = c1027270cjK.LIZJ;
        if (list != null) {
            for (String str3 : list) {
                if (str3 != null && (jSONObjectOrNull = ILiveSplitEnterRoomUtils.Utils.INSTANCE.toJSONObjectOrNull(str3)) != null) {
                    strOptString = jSONObjectOrNull.optString("tag_code");
                } else {
                    strOptString = null;
                }
                if (!TextUtils.isEmpty(strOptString)) {
                    jSONArray.put(strOptString);
                }
            }
        }
        if (jSONArray.length() > 0 && (string = jSONArray.toString()) != null) {
            linkedHashMap.put("tag_code_list", string);
        }
        return linkedHashMap;
    }
}
