package com.bytedance.android.bcm.impl.jsb;

import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class SetBcmParamsHelper {
    public static boolean LIZIZ(PageFinder pageFinder, Map map) {
        boolean zBooleanValue;
        Object obj;
        BcmParams bcmParams;
        ALogger.INSTANCE.btmApi("FE_setBcmParams", false, new ALambdaS866S0100000_35(map, 77));
        if (pageFinder.isEmpty()) {
            return false;
        }
        Object obj2 = map.get("bcm");
        Object obj3 = map.get("clear_old_value");
        if (!(obj3 instanceof Boolean)) {
            obj3 = null;
        }
        Boolean bool = (Boolean) obj3;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        if (!(obj2 instanceof Map)) {
            obj = null;
        } else {
            obj = obj2;
        }
        Map<String, ? extends Object> map2 = (Map) obj;
        if (map2 != null) {
            bcmParams = new BcmParams();
            bcmParams.merge(map2);
        } else {
            bcmParams = new BcmParams();
            if (!(obj2 instanceof JSONObject)) {
                obj2 = null;
            }
            bcmParams.merge((JSONObject) obj2);
        }
        try {
            if (zBooleanValue) {
                BcmSDK.setPageParams(pageFinder, "ecom_entrance", bcmParams);
                return true;
            }
            BcmSDK.appendPageParams(pageFinder, "ecom_entrance", bcmParams);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.bc.im.js.SetBcmParamsHelper", "handleV2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static boolean LIZ(PageFinder pageFinder, Map map) {
        ALogger.INSTANCE.btmApi("FE_setBcmParams", false, new ALambdaS866S0100000_35(map, 76));
        if (pageFinder.isEmpty()) {
            return false;
        }
        Object obj = map.get("param_type");
        Object obj2 = null;
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        Object obj3 = map.get("update_type");
        if (!(obj3 instanceof String)) {
            obj3 = null;
        }
        String str2 = (String) obj3;
        Object obj4 = map.get(MiPushMessage.KEY_CONTENT);
        if (obj4 instanceof Map) {
            obj2 = obj4;
        }
        Map map2 = (Map) obj2;
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0 && map2 != null && !map2.isEmpty()) {
            boolean zAreEqual = Intrinsics.areEqual(str, "unit");
            boolean zAreEqual2 = Intrinsics.areEqual(str2, "append");
            try {
                JSONObject jSONObject = new JSONObject(map2);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    next.toString();
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                    if (zAreEqual) {
                        if (zAreEqual2) {
                            BcmParams bcmParams = new BcmParams();
                            bcmParams.merge(jSONObjectOptJSONObject);
                            BcmSDK.LIZ.appendUnitParams(pageFinder, next, bcmParams);
                        } else {
                            BcmParams bcmParams2 = new BcmParams();
                            bcmParams2.merge(jSONObjectOptJSONObject);
                            BcmSDK.setUnitParams(pageFinder, next, bcmParams2);
                        }
                    } else if (zAreEqual2) {
                        BcmParams bcmParams3 = new BcmParams();
                        bcmParams3.merge(jSONObjectOptJSONObject);
                        BcmSDK.appendPageParams(pageFinder, next, bcmParams3);
                    } else {
                        BcmParams bcmParams4 = new BcmParams();
                        bcmParams4.merge(jSONObjectOptJSONObject);
                        BcmSDK.setPageParams(pageFinder, next, bcmParams4);
                    }
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.bc.im.js.SetBcmParamsHelper", "h", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return false;
    }
}
