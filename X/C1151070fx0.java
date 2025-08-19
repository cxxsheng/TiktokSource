package X;

import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.XReadableType;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0fx0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1151070fx0 {
    public static final /* synthetic */ int LIZ = 0;

    static {
        QmiHandler.setName2(new HandlerC1150100fvR(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new InterfaceC1150110fvS() { // from class: X.0fx1
            @Override // X.InterfaceC1150110fvS
            public final void handleMsg(Message message) {
            }
        }), "LuckyCatBaseXBridgeKt_<clinit>_mMainHandler");
    }

    public static final JSONArray LIZ(XReadableMap xReadableMap, String str) {
        XReadableArray xReadableArrayOptArray = XCollectionsKt.optArray(xReadableMap, str, null);
        if (xReadableArrayOptArray != null) {
            return XReadableJSONUtils.INSTANCE.xReadableArrayToJSONArray(xReadableArrayOptArray);
        }
        return new JSONArray();
    }

    public static final Map LIZJ(String str, Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        map.put("bridge_version", "x-bridge");
        linkedHashMap.put("data", map);
        linkedHashMap.put("code", 1);
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("msg", str);
        return linkedHashMap;
    }

    public static final int LIZLLL(XReadableMap xReadableMap, String str) {
        if (!xReadableMap.hasKey(str)) {
            return -1;
        }
        XDynamic xDynamic = xReadableMap.get(str);
        if (xDynamic.getType() == XReadableType.Int) {
            return xDynamic.asInt();
        }
        if (xDynamic.getType() == XReadableType.Number) {
            double dAsDouble = xDynamic.asDouble();
            int i = (int) dAsDouble;
            if (Double.compare(dAsDouble, i) == 0) {
                return i;
            }
        }
        return -1;
    }

    public static final Map LIZIZ(int i, String str, JSONObject jSONObject) {
        Object objOpt;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkExpressionValueIsNotNull(itKeys, "data.keys()");
        while (itKeys.hasNext()) {
            String it = itKeys.next();
            if (!TextUtils.isEmpty(it) && (objOpt = jSONObject.opt(it)) != null) {
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                linkedHashMap.put(it, objOpt);
            }
        }
        return LIZJ(str, linkedHashMap);
    }
}
