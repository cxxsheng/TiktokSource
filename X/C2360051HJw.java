package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.bdplatform.api.IBDAuthorizeModel;
import com.bytedance.sdk.account.bdplatform.model.AuthCodeResponse;
import com.bytedance.sdk.account.bdplatform.model.AuthInfoResponse;
import com.bytedance.sdk.account.bdplatform.model.TicketResponse;
import com.bytedance.sdk.account.common.model.SendAuth$Request;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1HJw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2360051HJw implements IBDAuthorizeModel {
    public final Context LIZ;
    public final InterfaceC2214851Bfc LIZIZ;

    public static JSONObject LIZ(SendAuth$Request sendAuth$Request) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            if (sendAuth$Request != null) {
                jSONObject.put("client_key", sendAuth$Request.clientKey);
            }
            jSONObject.put("sdk_version", 7);
            jSONObject.put("params_for_special", "uc_login");
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.bdplatform.im.sen4.BDAuthorizeModel", "gcomd", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.bytedance.sdk.account.bdplatform.api.IBDAuthorizeModel
    public final TicketResponse requestGetTicket(SendAuth$Request sendAuth$Request) {
        this.LIZIZ.LIZJ();
        return requestGetTicket(sendAuth$Request, null, "aweme.snssdk.com", "/passport/open/authorize/ticket/", null);
    }

    public C2360051HJw(Context context, InterfaceC2214851Bfc interfaceC2214851Bfc) {
        this.LIZIZ = interfaceC2214851Bfc;
        this.LIZ = context;
    }

    @Override // com.bytedance.sdk.account.bdplatform.api.IBDAuthorizeModel
    public final AuthInfoResponse requestGetAuthInfo(SendAuth$Request sendAuth$Request, String str) {
        return requestGetAuthInfo(sendAuth$Request, str, null);
    }

    public final void LIZJ(String str, JSONObject jSONObject) {
        try {
            if (this.LIZIZ != null && !TextUtils.isEmpty(str)) {
                this.LIZIZ.onLogEvent(str, jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.bdplatform.im.sen4.BDAuthorizeModel", "oe", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.bytedance.sdk.account.bdplatform.api.IBDAuthorizeModel
    public final AuthCodeResponse requestGetAuthCode(SendAuth$Request sendAuth$Request, String str) {
        this.LIZIZ.LIZLLL();
        return requestGetAuthCode(sendAuth$Request, null, str, "open.douyin.com", "/oauth/authorize/", null);
    }

    @Override // com.bytedance.sdk.account.bdplatform.api.IBDAuthorizeModel
    public final TicketResponse requestGetTicket(SendAuth$Request sendAuth$Request, Map<String, String> map) {
        this.LIZIZ.LIZJ();
        return requestGetTicket(sendAuth$Request, null, "aweme.snssdk.com", "/passport/open/authorize/ticket/", map);
    }

    @Override // com.bytedance.sdk.account.bdplatform.api.IBDAuthorizeModel
    public final AuthCodeResponse requestGetAuthCode(SendAuth$Request sendAuth$Request, String str, Map<String, String> map) {
        this.LIZIZ.LIZLLL();
        return requestGetAuthCode(sendAuth$Request, null, str, "open.douyin.com", "/oauth/authorize/", map);
    }

    @Override // com.bytedance.sdk.account.bdplatform.api.IBDAuthorizeModel
    public final AuthInfoResponse requestGetAuthInfo(SendAuth$Request sendAuth$Request, String str, Map<String, String> map) {
        this.LIZIZ.LIZLLL();
        return requestGetAuthInfo(sendAuth$Request, null, str, "open.douyin.com", "/oauth/auth_info/", map);
    }

    @Override // com.bytedance.sdk.account.bdplatform.api.IBDAuthorizeModel
    public final TicketResponse requestGetTicket(SendAuth$Request sendAuth$Request, String str, Map<String, String> map) {
        this.LIZIZ.LIZJ();
        return requestGetTicket(sendAuth$Request, str, "aweme.snssdk.com", "/passport/open/authorize/ticket/", map);
    }

    public static JSONObject LIZIZ(SendAuth$Request sendAuth$Request, String str, int i, String str2) throws JSONException {
        try {
            JSONObject jSONObjectLIZ = LIZ(sendAuth$Request);
            if (jSONObjectLIZ == null) {
                jSONObjectLIZ = new JSONObject();
            }
            jSONObjectLIZ.put("result", str);
            jSONObjectLIZ.put("errCode", i);
            jSONObjectLIZ.put("errDesc", str2);
            return jSONObjectLIZ;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.bdplatform.im.sen4.BDAuthorizeModel", "getResultData", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // com.bytedance.sdk.account.bdplatform.api.IBDAuthorizeModel
    public final AuthInfoResponse requestGetAuthInfo(SendAuth$Request sendAuth$Request, String str, String str2, Map<String, String> map) {
        this.LIZIZ.LIZLLL();
        return requestGetAuthInfo(sendAuth$Request, str, str2, "open.douyin.com", "/oauth/auth_info/", map);
    }

    @Override // com.bytedance.sdk.account.bdplatform.api.IBDAuthorizeModel
    public final C2360041HJv requestCommonInfo(SendAuth$Request sendAuth$Request, String str, String str2, Map<String, String> map) {
        int i;
        String str3;
        String str4;
        Uri uriBuild = new Uri.Builder().scheme("https").authority(str).path(str2).build();
        C2360041HJv c2360041HJv = new C2360041HJv();
        try {
            C2360061HJx.LJ(c2360041HJv, this.LIZIZ.LIZ(uriBuild.toString(), map));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.ac.bdplatform.im.sen4.BDAuthorizeModel", "requestCommonInfo", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            c2360041HJv = new AuthInfoResponse();
            c2360041HJv.errorCode = C2214841Bfb.LIZ(this.LIZIZ, th);
        }
        if (!c2360041HJv.success) {
            i = c2360041HJv.errorCode;
            str3 = c2360041HJv.errorMessage;
            str4 = "fail";
        } else {
            i = 0;
            str3 = "";
            str4 = "success";
        }
        LIZJ("platform_auth_info", LIZIZ(sendAuth$Request, str4, i, str3));
        return c2360041HJv;
    }

    @Override // com.bytedance.sdk.account.bdplatform.api.IBDAuthorizeModel
    public final AuthCodeResponse requestGetAuthCode(SendAuth$Request sendAuth$Request, String str, String str2, Map<String, String> map) {
        this.LIZIZ.LIZLLL();
        return requestGetAuthCode(sendAuth$Request, str, str2, "open.douyin.com", "/oauth/authorize/", map);
    }

    @Override // com.bytedance.sdk.account.bdplatform.api.IBDAuthorizeModel
    public final C2360071HJy requestGetAuthInfoV2(SendAuth$Request sendAuth$Request, String str, String str2, String str3, Map<String, String> map) {
        C2360071HJy c2360071HJy;
        int i;
        String string;
        if (TextUtils.isEmpty(str)) {
            str = C2360061HJx.LIZ(sendAuth$Request);
        }
        if (TextUtils.isEmpty(str2)) {
            this.LIZIZ.LIZLLL();
            str2 = "open.douyin.com";
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = "/passport/open/auth_info/v2/";
        }
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("https").authority(str2).path(str3).appendQueryParameter("client_key", sendAuth$Request.getClientKey()).appendQueryParameter("scope", str);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                    builderAppendQueryParameter.appendQueryParameter(entry.getKey(), entry.getValue());
                }
            }
        }
        try {
            c2360071HJy = C2360061HJx.LIZLLL(this.LIZIZ.executeGet(builderAppendQueryParameter.build().toString()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.ac.bdplatform.im.sen4.BDAuthorizeModel", "requestGetAuthInfoV2", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            c2360071HJy = new C2360071HJy();
            c2360071HJy.errorCode = C2214841Bfb.LIZ(this.LIZIZ, th);
        }
        String str4 = "fail";
        if (c2360071HJy == null) {
            string = this.LIZ.getString(R.string.__res_0x7f110c2c);
            i = -1;
        } else if (!c2360071HJy.success) {
            i = c2360071HJy.errorCode;
            string = c2360071HJy.errorMessage;
        } else {
            i = 0;
            string = "";
            str4 = "success";
        }
        LIZJ("platform_auth_info", LIZIZ(sendAuth$Request, str4, i, string));
        return c2360071HJy;
    }

    @Override // com.bytedance.sdk.account.bdplatform.api.IBDAuthorizeModel
    public final TicketResponse requestGetTicket(SendAuth$Request sendAuth$Request, String str, String str2, String str3, Map<String, String> map) {
        TicketResponse ticketResponse;
        int i;
        String string;
        if (map == null) {
            map = new HashMap<>();
        }
        if (TextUtils.isEmpty(str)) {
            str = C2360061HJx.LIZ(sendAuth$Request);
        }
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("https").authority(str2).path(str3).appendQueryParameter("client_key", sendAuth$Request.clientKey).appendQueryParameter("scope", str);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                builderAppendQueryParameter.appendQueryParameter(entry.getKey(), entry.getValue());
            }
        }
        try {
            ticketResponse = C2360061HJx.LJI(this.LIZIZ.executeGet(builderAppendQueryParameter.build().toString()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.ac.bdplatform.im.sen4.BDAuthorizeModel", "requestGetTicket", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            ticketResponse = new TicketResponse();
            ticketResponse.errorCode = C2214841Bfb.LIZ(this.LIZIZ, th);
        }
        String str4 = "fail";
        if (ticketResponse == null) {
            string = this.LIZ.getString(R.string.__res_0x7f110c2c);
            i = -1;
        } else if (!ticketResponse.success) {
            i = ticketResponse.errorCode;
            string = ticketResponse.errorMessage;
        } else {
            i = 0;
            string = "";
            str4 = "success";
        }
        LIZJ("platform_auth_ticket", LIZIZ(sendAuth$Request, str4, i, string));
        return ticketResponse;
    }

    @Override // com.bytedance.sdk.account.bdplatform.api.IBDAuthorizeModel
    public final AuthCodeResponse requestGetAuthCodeV2(SendAuth$Request sendAuth$Request, String str, String str2, String str3, Map<String, String> map) {
        AuthCodeResponse authCodeResponse;
        int i;
        String string;
        if (TextUtils.isEmpty(str)) {
            str = sendAuth$Request.scope;
        }
        List<String> listLIZ = C0H7L.LIZ(this.LIZ, sendAuth$Request.getCallerPackage());
        HashMap map2 = new HashMap();
        map2.put("client_key", sendAuth$Request.getClientKey());
        map2.put("response_type", "code");
        map2.put("source", "native");
        map2.put("scope", str);
        if (!TextUtils.isEmpty(sendAuth$Request.authFrom)) {
            map2.put("from", sendAuth$Request.authFrom);
        }
        if (TextUtils.equals("wap_to_native", sendAuth$Request.authFrom) && !TextUtils.isEmpty(sendAuth$Request.redirectUri)) {
            map2.put("redirect_uri", sendAuth$Request.redirectUri);
        }
        if (!TextUtils.isEmpty(sendAuth$Request.state)) {
            map2.put("state", sendAuth$Request.state);
        }
        if (!TextUtils.isEmpty(sendAuth$Request.getCallerPackage())) {
            map2.put("app_identity", C0H83.LIZ(sendAuth$Request.getCallerPackage()));
        }
        String strLIZIZ = C0H7L.LIZIZ(listLIZ);
        if (!TextUtils.isEmpty(strLIZIZ)) {
            map2.put("signature", strLIZIZ);
            map2.put("sign", strLIZIZ);
        }
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        if (TextUtils.isEmpty(str2)) {
            this.LIZIZ.LIZLLL();
            str2 = "open.douyin.com";
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = "/passport/open/auth/";
        }
        try {
            authCodeResponse = C2360061HJx.LIZIZ(this.LIZIZ.LIZ(new Uri.Builder().scheme("https").authority(str2).path(str3).build().toString(), map2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.ac.bdplatform.im.sen4.BDAuthorizeModel", "requestGetAuthCodeV2", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            authCodeResponse = new AuthCodeResponse();
            authCodeResponse.errorCode = C2214841Bfb.LIZ(this.LIZIZ, th);
        }
        String str4 = "fail";
        if (authCodeResponse == null) {
            string = this.LIZ.getString(R.string.__res_0x7f110c2c);
            i = -1;
        } else if (!authCodeResponse.success) {
            i = authCodeResponse.errorCode;
            string = authCodeResponse.errorMessage;
        } else {
            i = 0;
            string = "";
            str4 = "success";
        }
        LIZJ("platform_auth_code", LIZIZ(sendAuth$Request, str4, i, string));
        return authCodeResponse;
    }

    @Override // com.bytedance.sdk.account.bdplatform.api.IBDAuthorizeModel
    public final AuthInfoResponse requestGetAuthInfo(SendAuth$Request sendAuth$Request, String str, String str2, String str3, String str4, Map<String, String> map) {
        AuthInfoResponse authInfoResponse;
        int i;
        String string;
        if (TextUtils.isEmpty(str)) {
            str = C2360061HJx.LIZ(sendAuth$Request);
        }
        HashMap map2 = new HashMap();
        map2.put("client_key", sendAuth$Request.getClientKey());
        map2.put("scope", str);
        map2.put("ticket", str2);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        try {
            authInfoResponse = C2360061HJx.LIZJ(this.LIZIZ.LIZ(new Uri.Builder().scheme("https").authority(str3).path(str4).build().toString(), map2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.ac.bdplatform.im.sen4.BDAuthorizeModel", "requestGetAuthInfo", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            authInfoResponse = new AuthInfoResponse();
            authInfoResponse.errorCode = C2214841Bfb.LIZ(this.LIZIZ, th);
        }
        String str5 = "fail";
        if (authInfoResponse == null) {
            string = this.LIZ.getString(R.string.__res_0x7f110c2c);
            i = -1;
        } else if (!authInfoResponse.success) {
            i = authInfoResponse.errorCode;
            string = authInfoResponse.errorMessage;
        } else {
            i = 0;
            string = "";
            str5 = "success";
        }
        LIZJ("platform_auth_info", LIZIZ(sendAuth$Request, str5, i, string));
        return authInfoResponse;
    }

    @Override // com.bytedance.sdk.account.bdplatform.api.IBDAuthorizeModel
    public final AuthCodeResponse requestGetAuthCode(SendAuth$Request sendAuth$Request, String str, String str2, String str3, String str4, Map<String, String> map) {
        AuthCodeResponse authCodeResponse;
        int i;
        String string;
        if (TextUtils.isEmpty(str)) {
            str = sendAuth$Request.scope;
        }
        List<String> listLIZ = C0H7L.LIZ(this.LIZ, sendAuth$Request.getCallerPackage());
        HashMap map2 = new HashMap();
        map2.put("client_key", sendAuth$Request.getClientKey());
        map2.put("response_type", "code");
        map2.put("scope", str);
        map2.put("ticket", str2);
        if (!TextUtils.isEmpty(sendAuth$Request.authFrom)) {
            map2.put("from", sendAuth$Request.authFrom);
        }
        if (TextUtils.equals("wap_to_native", sendAuth$Request.authFrom) && !TextUtils.isEmpty(sendAuth$Request.redirectUri)) {
            map2.put("redirect_uri", sendAuth$Request.redirectUri);
        }
        if (!TextUtils.isEmpty(sendAuth$Request.state)) {
            map2.put("state", sendAuth$Request.state);
        }
        if (!TextUtils.isEmpty(sendAuth$Request.getCallerPackage())) {
            map2.put("app_identity", C0H83.LIZ(sendAuth$Request.getCallerPackage()));
        }
        String strLIZIZ = C0H7L.LIZIZ(listLIZ);
        if (!TextUtils.isEmpty(strLIZIZ)) {
            map2.put("signature", strLIZIZ);
            map2.put("sign", strLIZIZ);
        }
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        try {
            authCodeResponse = C2360061HJx.LIZIZ(this.LIZIZ.LIZ(new Uri.Builder().scheme("https").authority(str3).path(str4).build().toString(), map2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.ac.bdplatform.im.sen4.BDAuthorizeModel", "requestGetAuthCode", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            authCodeResponse = new AuthCodeResponse();
            authCodeResponse.errorCode = C2214841Bfb.LIZ(this.LIZIZ, th);
        }
        String str5 = "fail";
        if (authCodeResponse == null) {
            string = this.LIZ.getString(R.string.__res_0x7f110c2c);
            i = -1;
        } else if (!authCodeResponse.success) {
            i = authCodeResponse.errorCode;
            string = authCodeResponse.errorMessage;
        } else {
            i = 0;
            string = "";
            str5 = "success";
        }
        LIZJ("platform_auth_code", LIZIZ(sendAuth$Request, str5, i, string));
        return authCodeResponse;
    }
}
