package X;

import android.app.Activity;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.xbridge.ReadableMapImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0O0s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C616710O0s {
    public static final /* synthetic */ int LIZ = 0;

    public static Activity LIZJ() {
        InterfaceC589760Mxv iHybridHostAppInfo;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (iHybridHostAppInfo = iHybridHostServiceObtainECHostService.getIHybridHostAppInfo()) != null) {
            return iHybridHostAppInfo.LIZJ();
        }
        return null;
    }

    public static JSONObject LIZIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        ECServiceManager eCServiceManager = ECServiceManager.INSTANCE;
        jSONObject.put("session_preferred_hand_result", ((IEShoppingHostService) eCServiceManager.getService(IEShoppingHostService.class)).getOHRHandResult("session_preferred"));
        jSONObject.put("most_used_hand_result", ((IEShoppingHostService) eCServiceManager.getService(IEShoppingHostService.class)).getOHRHandResult("most_used"));
        return jSONObject;
    }

    public static ReadableMapImpl LIZ(Map map) {
        JSONObject jSONObject;
        if (map != null && !map.isEmpty()) {
            Intrinsics.checkNotNullParameter(map, "<this>");
            try {
                jSONObject = FastJSONObject.anyToJSONObject(C496101pk.LIZ, map);
                Intrinsics.checkNotNull(jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.mar.sd.im.ext1.for12", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            return new ReadableMapImpl(jSONObject);
        }
        return null;
    }
}
