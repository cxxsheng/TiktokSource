package X;

import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.scene.Scene;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0a5D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925520a5D {
    public static void LIZ(int i, String str, String str2, String str3, String msg) {
        String str4;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(msg, "msg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("uri", str3);
        jSONObject.put("msg", msg);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("schema", str2);
        jSONObject2.put(Scene.SCENE_SERVICE, str);
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter == null || (map = filter.getMap()) == null || (str4 = map.get("enter_from_merge")) == null) {
            str4 = "";
        }
        if (C459601jr.LIZ(str4)) {
            jSONObject2.put("enter_from_merge", str4);
        }
        InterfaceC919900Zw9 interfaceC919900Zw9LJII = C936980aNh.LJII();
        if (interfaceC919900Zw9LJII != null) {
            interfaceC919900Zw9LJII.yi(i, jSONObject2, new JSONObject(), jSONObject, msg);
        }
    }
}
