package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.android.ec.model.BlenderResponse;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.address.AddressResult;
import com.bytedance.android.shopping.api.address.IAddressService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cqo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1031910cqo {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(String str) {
        AddressResult address$default;
        JSONObject jSONObject;
        IAddressService iAddressService = (IAddressService) ECSdk.INSTANCE.getService(IAddressService.class);
        if (iAddressService != null && (address$default = IAddressService.DefaultImpls.getAddress$default(iAddressService, null, str, 0, 4, null)) != null && (jSONObject = address$default.toJSONObject(true, null, null)) != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        return null;
    }

    public static JSONObject LIZ(Map fetchResponse) throws JSONException {
        BlenderResponse blenderResponse;
        JSONObject data;
        JSONObject data2;
        JSONObject jSONObjectOptJSONObject;
        Iterator<String> itKeys;
        Intrinsics.checkNotNullParameter(fetchResponse, "fetchResponse");
        JSONObject jSONObject = new JSONObject();
        Iterator it = fetchResponse.keySet().iterator();
        while (it.hasNext()) {
            Object obj = fetchResponse.get(it.next());
            if ((obj instanceof BlenderResponse) && (data = (blenderResponse = (BlenderResponse) obj).getData()) != null && data.has("global_info") && (data2 = blenderResponse.getData()) != null && (jSONObjectOptJSONObject = data2.optJSONObject("global_info")) != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObjectOptJSONObject.get(next));
                }
            }
        }
        return jSONObject;
    }

    public static String LIZJ(Uri uri, String queryKey, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(queryKey, "queryKey");
        try {
            String queryParameter = uri.getQueryParameter(queryKey);
            if (queryParameter == null) {
                queryParameter = "";
            }
            if (queryParameter.length() <= 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                return "";
            }
            if (z) {
                try {
                    String strDecode = Uri.decode(queryParameter);
                    Intrinsics.checkNotNull(strDecode);
                    return strDecode;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.uti.ble5", "gres2ur", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    Logger.LIZIZ("[engine][util] Inner getResourceUrl Decode Error", th);
                    return "";
                }
            }
            return queryParameter;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.bl.ba.co.uti.ble5", "gres2ur", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZIZ("[engine][util] getResourceUrl error", th2);
            return "";
        }
    }
}
