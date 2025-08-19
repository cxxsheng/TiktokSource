package X;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VOj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C801220VOj extends C0VRO<CommonRequestResponse> {
    public static final /* synthetic */ int LJIIZILJ = 0;
    public JSONObject LJIILJJIL;
    public JSONObject LJIILL;
    public C810030VjK LJIILLIIL;

    @Override // X.C0VRO
    public void onSendEvent(CommonRequestResponse commonRequestResponse) {
        if (!TextUtils.isEmpty(commonRequestResponse.mRequestUrl) && !commonRequestResponse.mRequestUrl.contains("/passport/token/beat/v2/") && !commonRequestResponse.mRequestUrl.contains("/passport/account/info/v2/")) {
            C0VRW.onEvent("passport_sdk_common_request", null, null, commonRequestResponse, this.LJ);
        }
    }

    @Override // X.C0VRO
    public final void LJII(JSONObject jSONObject, JSONObject jSONObject2) {
        this.LJIILJJIL = jSONObject2;
        this.LJIILL = jSONObject;
    }

    @Override // X.C0VRO
    public final void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2) {
        boolean z;
        this.LJIILJJIL = jSONObject;
        this.LJIILL = jSONObject2;
        if (jSONObject2.optLong("user_id", 0L) > 0) {
            z = true;
        } else {
            z = false;
        }
        C0VRX.LIZ();
        int i = C0VRX.LJJ;
        if (z) {
            if ((i & 1) == 0 || (!TextUtils.isEmpty(this.LIZIZ.LIZ) && this.LIZIZ.LIZ.contains("/passport/") && 1 != 0)) {
                if ((i & 2) == 0 || (!TextUtils.isEmpty(this.LIZJ.LJII))) {
                    this.LJIILLIIL = C0V2W.LIZ(jSONObject);
                }
            }
        }
    }

    @Override // X.C0VRO
    public final BaseApiResponse LJIIL(boolean z, C801250VOm c801250VOm) throws JSONException {
        CommonRequestResponse commonRequestResponse = new CommonRequestResponse(z);
        if (!z) {
            commonRequestResponse.error = c801250VOm.LIZIZ;
            commonRequestResponse.errorMsg = c801250VOm.LIZJ;
        } else {
            commonRequestResponse.LIZ = this.LJIILLIIL;
        }
        commonRequestResponse.result = this.LJIILJJIL;
        commonRequestResponse.data = this.LJIILL;
        if (z && c801250VOm.LIZ.LJ > 0) {
            String strLIZJ = C437160GyN.LIZJ(c801250VOm.LIZLLL);
            Map<String, String> map = c801250VOm.LIZ.LIZJ;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("result", commonRequestResponse.result);
                jSONObject.put("data", commonRequestResponse.data);
                C437160GyN.LIZIZ().LJ(System.currentTimeMillis() + c801250VOm.LIZ.LJ, strLIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), map);
                return commonRequestResponse;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.ac.job.CommonRequestJob", "transformResponse", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return commonRequestResponse;
    }

    public C801220VOj(Context context, C801210VOi c801210VOi, AbsApiCall<CommonRequestResponse> absApiCall) {
        super(context, c801210VOi, absApiCall);
    }

    public static boolean LJIILL(String str, Map<String, String> map, final AbsApiCall<CommonRequestResponse> absApiCall) {
        try {
            String strLIZ = C437160GyN.LIZIZ().LIZ(str, map);
            if (!TextUtils.isEmpty(strLIZ)) {
                final CommonRequestResponse commonRequestResponse = new CommonRequestResponse(true);
                JSONObject jSONObject = new JSONObject(strLIZ);
                commonRequestResponse.result = jSONObject.optJSONObject("result");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                commonRequestResponse.data = jSONObjectOptJSONObject;
                if (jSONObjectOptJSONObject != null && !TextUtils.isEmpty(jSONObjectOptJSONObject.optString("user_id"))) {
                    commonRequestResponse.LIZ = C0V2W.LIZ(commonRequestResponse.result);
                }
                if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                    absApiCall.dispatchOnResponse(commonRequestResponse);
                    return true;
                }
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "CommonRequestJob_hasCache");
                transmitHandler.post(new Runnable() { // from class: X.0VOn
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        absApiCall.dispatchOnResponse(commonRequestResponse);
                    }
                });
                return true;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.job.CommonRequestJob", "hasCache", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static C801210VOi LJIILJJIL(String str, boolean z, Map map, Map map2) {
        C801200VOh c801200VOh = new C801200VOh();
        c801200VOh.LIZ = str;
        if (map != null && !map.isEmpty()) {
            if (c801200VOh.LIZLLL == null) {
                c801200VOh.LIZLLL = new ArrayList();
            }
            for (Map.Entry entry : map.entrySet()) {
                c801200VOh.LIZLLL.add(new C0VTE((String) entry.getKey(), (String) entry.getValue()));
            }
        }
        c801200VOh.LJFF(map2);
        if (z) {
            return c801200VOh.LIZLLL();
        }
        return c801200VOh.LJII();
    }
}
