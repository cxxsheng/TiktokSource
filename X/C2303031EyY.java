package X;

import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.impl.BcmRecorder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1EyY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303031EyY implements InterfaceC2303331Ez2 {
    @Override // X.InterfaceC2303331Ez2
    public final void LIZIZ() throws JSONException {
        boolean z = BcmRecorder.LIZ;
        C2304051F0m c2304051F0m = BcmRecorder.LIZLLL;
        if (c2304051F0m != null) {
            JSONObject jSONObject = new JSONObject();
            Map<String, C14W9> synchronizedMap = BcmRecorder.LIZJ;
            Intrinsics.checkExpressionValueIsNotNull(synchronizedMap, "synchronizedMap");
            for (Map.Entry<String, C14W9> entry : synchronizedMap.entrySet()) {
                jSONObject.putOpt(entry.getKey(), entry.getValue());
            }
            c2304051F0m.LIZ("key_bcm", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }

    @Override // X.InterfaceC2303331Ez2
    public final int LIZ() {
        String strLIZIZ;
        C14W9 c14w9;
        Iterator<String> itKeys;
        Iterator<String> itKeys2;
        boolean z = BcmRecorder.LIZ;
        C2304051F0m c2304051F0m = BcmRecorder.LIZLLL;
        if (c2304051F0m == null || (strLIZIZ = c2304051F0m.LIZIZ("key_bcm", "")) == null) {
            strLIZIZ = "";
        }
        if (strLIZIZ.length() > 0) {
            JSONObject jSONObject = new JSONObject(strLIZIZ);
            Iterator<String> itKeys3 = jSONObject.keys();
            Intrinsics.checkExpressionValueIsNotNull(itKeys3, "jsonObject.keys()");
            while (itKeys3.hasNext()) {
                String next = itKeys3.next();
                Map<String, C14W9> synchronizedMap = BcmRecorder.LIZJ;
                Intrinsics.checkExpressionValueIsNotNull(synchronizedMap, "synchronizedMap");
                String strOptString = jSONObject.optString(next);
                if (strOptString != null && strOptString.length() != 0) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(strOptString);
                        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("page");
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (jSONObjectOptJSONObject != null && (itKeys2 = jSONObjectOptJSONObject.keys()) != null) {
                            while (itKeys2.hasNext()) {
                                String it = itKeys2.next();
                                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                                linkedHashMap.put(it, BcmParams.Companion.fromJSON(jSONObjectOptJSONObject.optJSONObject(it)));
                            }
                        }
                        JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("unit");
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        if (jSONObjectOptJSONObject2 != null && (itKeys = jSONObjectOptJSONObject2.keys()) != null) {
                            while (itKeys.hasNext()) {
                                String it2 = itKeys.next();
                                Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                                linkedHashMap2.put(it2, BcmParams.Companion.fromJSON(jSONObjectOptJSONObject2.optJSONObject(it2)));
                            }
                        }
                        c14w9 = new C14W9(linkedHashMap, linkedHashMap2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.bc.im.mo.ContentParams$Companion", "fstr", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                } else {
                    c14w9 = null;
                }
                synchronizedMap.put(next, c14w9);
            }
        }
        C2304051F0m c2304051F0m2 = BcmRecorder.LIZLLL;
        if (c2304051F0m2 != null) {
            c2304051F0m2.LIZJ("key_bcm", "");
        }
        return BcmRecorder.LIZJ.size();
    }
}
