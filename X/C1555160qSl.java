package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.hybrid.impl.bridges.nagivate.CallData;
import com.ss.android.ugc.aweme.ad.hybrid.impl.bridges.nagivate.Config;
import com.ss.android.ugc.aweme.ad.hybrid.impl.bridges.nagivate.LogData;
import com.ss.android.ugc.aweme.ad.hybrid.impl.bridges.nagivate.NavigateModel;
import com.ss.android.ugc.aweme.ad.hybrid.impl.bridges.nagivate.monitor.CANMonitorModel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qSl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555160qSl {
    public static JSONObject LIZ(NavigateModel org2) throws JSONException {
        String rawAdData;
        String productId;
        String tag;
        boolean zBooleanValue;
        Boolean forbiddenOpenForm;
        Boolean forbiddenOpen3rdApp;
        String refer;
        String rawAdData2;
        Intrinsics.checkNotNullParameter(org2, "org");
        JSONObject jSONObject = new JSONObject();
        try {
            CallData data = org2.getData();
            if (data != null) {
                rawAdData = data.getRawAdData();
            } else {
                rawAdData = null;
            }
            String str = "";
            if (!TextUtils.isEmpty(rawAdData)) {
                CallData data2 = org2.getData();
                if (data2 == null || (rawAdData2 = data2.getRawAdData()) == null) {
                    rawAdData2 = "";
                }
                jSONObject.put("raw_ad_data", rawAdData2);
            }
            LogData logData = org2.getLogData();
            if (logData == null || (productId = logData.getProductId()) == null) {
                productId = "";
            }
            jSONObject.put("product_id", productId);
            LogData logData2 = org2.getLogData();
            if (logData2 == null || (tag = logData2.getTag()) == null) {
                tag = "";
            }
            jSONObject.put("tag", tag);
            LogData logData3 = org2.getLogData();
            if (logData3 != null && (refer = logData3.getRefer()) != null) {
                str = refer;
            }
            jSONObject.put("refer", str);
            Config config = org2.getConfig();
            boolean zBooleanValue2 = false;
            if (config != null && (forbiddenOpen3rdApp = config.getForbiddenOpen3rdApp()) != null) {
                zBooleanValue = forbiddenOpen3rdApp.booleanValue();
            } else {
                zBooleanValue = false;
            }
            jSONObject.put("forbidden_open_3rd_app", zBooleanValue);
            Config config2 = org2.getConfig();
            if (config2 != null && (forbiddenOpenForm = config2.getForbiddenOpenForm()) != null) {
                zBooleanValue2 = forbiddenOpenForm.booleanValue();
            }
            jSONObject.put("forbidden_open_form", zBooleanValue2);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.hy.im.bri.can9", "par5foopadrou1met", "java/lang/Exception", ProfileManager.VERSION);
            CANMonitorModel cANMonitorModel = new CANMonitorModel();
            Integer numValueOf = Integer.valueOf(CANMonitorModel.NavigateState.START.getCode());
            if (numValueOf != null) {
                cANMonitorModel.put("state", numValueOf.intValue());
            }
            String string = org2.toString();
            if (!TextUtils.isEmpty(string)) {
                cANMonitorModel.put("navigate_data", string);
            }
            Integer num = -1;
            if (num != null) {
                cANMonitorModel.put("fail_code", num.intValue());
            }
            if (!TextUtils.isEmpty("前端数据解析失败")) {
                cANMonitorModel.put("fail_reason", "前端数据解析失败");
            }
            cANMonitorModel.LIZIZ();
            return jSONObject;
        }
    }
}
