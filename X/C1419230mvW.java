package X;

import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0mvW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1419230mvW {
    public static PreviewSourceParam LIZIZ(String str) {
        if (str != null && str.length() != 0) {
            PreviewSourceParam previewSourceParam = (PreviewSourceParam) GsonProtectorUtils.fromJson(PreviewSourceParam.gsonInstance, str, PreviewSourceParam.class);
            previewSourceParam.originalRawString = str;
            previewSourceParam.setHasInit(true);
            Intrinsics.checkNotNull(previewSourceParam);
            return previewSourceParam;
        }
        ALogger.e("PreviewSourceParam", "init raw String null !!!!!");
        return new PreviewSourceParam();
    }

    public static Map LIZ(String str) throws JSONException {
        String string;
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                if (obj != null) {
                    string = obj.toString();
                } else {
                    string = null;
                }
                map.put(next, string);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.api.mo.pre99", "con1tma", "org/json/JSONException", ProfileManager.VERSION);
            ALogger.e("PreviewSourceParams", "convertToMap");
        }
        return map;
    }
}
