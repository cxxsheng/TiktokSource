package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.bdplatform.model.AuthCodeResponse;
import com.bytedance.sdk.account.bdplatform.model.AuthInfoResponse;
import com.bytedance.sdk.account.bdplatform.model.TicketResponse;
import com.bytedance.sdk.account.common.model.SendAuth$Request;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1HJx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2360061HJx {
    public static AuthCodeResponse LIZIZ(String str) {
        if (str == null) {
            return null;
        }
        AuthCodeResponse authCodeResponse = new AuthCodeResponse();
        try {
            LJ(authCodeResponse, str);
            if (authCodeResponse.success) {
                JSONObject jSONObject = authCodeResponse.data;
                if (jSONObject != null) {
                    authCodeResponse.authCode = jSONObject.optString("code");
                    return authCodeResponse;
                }
                authCodeResponse.errorCode = -1;
                return authCodeResponse;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.bdplatform.im.sen4.BDApiDataParser", "parseAuthCode", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return authCodeResponse;
    }

    public static String LIZ(SendAuth$Request sendAuth$Request) {
        StringBuilder sb = new StringBuilder();
        sb.append(sendAuth$Request.scope);
        if (!TextUtils.isEmpty(sendAuth$Request.optionalScope0)) {
            if (sb.length() > 0 && sb.charAt(sb.length() - 1) != ',') {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.append(sendAuth$Request.optionalScope0);
        }
        if (!TextUtils.isEmpty(sendAuth$Request.optionalScope1)) {
            if (sb.length() > 0 && sb.charAt(sb.length() - 1) != ',') {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.append(sendAuth$Request.optionalScope1);
        }
        return sb.toString();
    }

    public static TicketResponse LJI(String str) {
        if (str == null) {
            return null;
        }
        TicketResponse ticketResponse = new TicketResponse();
        try {
            LJ(ticketResponse, str);
            if (ticketResponse.success) {
                JSONObject jSONObject = ticketResponse.data;
                if (jSONObject != null) {
                    ticketResponse.ticket = jSONObject.optString("ticket");
                    ticketResponse.authorized = ticketResponse.data.optBoolean("authorized");
                    ticketResponse.needAlert = ticketResponse.data.optBoolean("need_alert");
                    return ticketResponse;
                }
                ticketResponse.errorCode = -1;
                return ticketResponse;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.bdplatform.im.sen4.BDApiDataParser", "parseTicket", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return ticketResponse;
    }

    public static AuthInfoResponse LIZJ(String str) {
        if (str == null) {
            return null;
        }
        AuthInfoResponse authInfoResponse = new AuthInfoResponse();
        try {
            LJ(authInfoResponse, str);
            if (authInfoResponse.success) {
                JSONObject jSONObject = authInfoResponse.data;
                if (jSONObject != null) {
                    authInfoResponse.clientName = jSONObject.optString("client_name");
                    authInfoResponse.clientIcon = authInfoResponse.data.optString("client_icon");
                    JSONArray jSONArrayOptJSONArray = authInfoResponse.data.optJSONArray("scopes");
                    if (jSONArrayOptJSONArray != null) {
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            authInfoResponse.scopes.add(jSONArrayOptJSONArray.optString(i));
                        }
                    }
                    JSONObject jSONObjectOptJSONObject = authInfoResponse.data.optJSONObject("scope_dict");
                    if (jSONObjectOptJSONObject != null) {
                        authInfoResponse.scope_dict = jSONObjectOptJSONObject;
                    }
                    JSONObject jSONObjectOptJSONObject2 = authInfoResponse.data.optJSONObject("alert_scope");
                    if (jSONObjectOptJSONObject2 != null) {
                        C2360081HJz c2360081HJz = new C2360081HJz();
                        jSONObjectOptJSONObject2.optString("scope_name");
                        jSONObjectOptJSONObject2.optString(MiPushMessage.KEY_TITLE);
                        jSONObjectOptJSONObject2.optString(MiPushMessage.KEY_CONTENT);
                        jSONObjectOptJSONObject2.optString("negative_button");
                        jSONObjectOptJSONObject2.optString("positive_button");
                        authInfoResponse.alertScope = c2360081HJz;
                    }
                    JSONObject jSONObjectOptJSONObject3 = authInfoResponse.data.optJSONObject("customized_scopes");
                    if (jSONObjectOptJSONObject3 != null) {
                        authInfoResponse.customizedScopes = LJFF(jSONObjectOptJSONObject3);
                    }
                    return authInfoResponse;
                }
                authInfoResponse.errorCode = -1;
                return authInfoResponse;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.bdplatform.im.sen4.BDApiDataParser", "parseAuthInfo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return authInfoResponse;
    }

    public static Map<String, Map<String, Integer[][]>> LJFF(JSONObject jSONObject) {
        HashMap map;
        HashMap map2 = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                map = new HashMap();
                String strOptString = null;
                Integer[][] numArr = null;
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        strOptString = jSONObjectOptJSONObject.optString("style");
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("range");
                        if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() != 0) {
                            numArr = (Integer[][]) Array.newInstance((Class<?>) Integer.class, jSONArrayOptJSONArray2.length(), 2);
                            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                                JSONArray jSONArrayOptJSONArray3 = jSONArrayOptJSONArray2.optJSONArray(i2);
                                if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() == 2) {
                                    numArr[i2][0] = Integer.valueOf(jSONArrayOptJSONArray3.optInt(0));
                                    numArr[i2][1] = Integer.valueOf(jSONArrayOptJSONArray3.optInt(1));
                                }
                            }
                        } else {
                            numArr = null;
                        }
                    }
                    if (!TextUtils.isEmpty(strOptString) && numArr != null) {
                        map.put(strOptString, numArr);
                    }
                }
            } else {
                map = null;
            }
            if (!TextUtils.isEmpty(next) && map != null) {
                map2.put(next, map);
            }
        }
        return map2;
    }

    public static C2360071HJy LIZLLL(String str) {
        if (str == null) {
            return null;
        }
        C2360071HJy c2360071HJy = new C2360071HJy();
        try {
            LJ(c2360071HJy, str);
            if (c2360071HJy.success) {
                JSONObject jSONObject = c2360071HJy.data;
                if (jSONObject != null) {
                    c2360071HJy.clientName = jSONObject.optString("client_name");
                    c2360071HJy.clientIcon = c2360071HJy.data.optString("client_icon");
                    JSONArray jSONArrayOptJSONArray = c2360071HJy.data.optJSONArray("scopes");
                    if (jSONArrayOptJSONArray != null) {
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            c2360071HJy.scopes.add(jSONArrayOptJSONArray.optString(i));
                        }
                    }
                    JSONObject jSONObjectOptJSONObject = c2360071HJy.data.optJSONObject("scope_dict");
                    if (jSONObjectOptJSONObject != null) {
                        c2360071HJy.scope_dict = jSONObjectOptJSONObject;
                    }
                    JSONObject jSONObjectOptJSONObject2 = c2360071HJy.data.optJSONObject("alert_scope");
                    if (jSONObjectOptJSONObject2 != null) {
                        C2360081HJz c2360081HJz = new C2360081HJz();
                        jSONObjectOptJSONObject2.optString("scope_name");
                        jSONObjectOptJSONObject2.optString(MiPushMessage.KEY_TITLE);
                        jSONObjectOptJSONObject2.optString(MiPushMessage.KEY_CONTENT);
                        jSONObjectOptJSONObject2.optString("negative_button");
                        jSONObjectOptJSONObject2.optString("positive_button");
                        c2360071HJy.alertScope = c2360081HJz;
                    }
                    JSONObject jSONObjectOptJSONObject3 = c2360071HJy.data.optJSONObject("customized_scopes");
                    if (jSONObjectOptJSONObject3 != null) {
                        c2360071HJy.customizedScopes = LJFF(jSONObjectOptJSONObject3);
                    }
                    JSONObject jSONObjectOptJSONObject4 = c2360071HJy.data.optJSONObject("scope_description");
                    if (jSONObjectOptJSONObject4 != null) {
                        c2360071HJy.scope_dict = jSONObjectOptJSONObject4;
                    }
                    JSONObject jSONObjectOptJSONObject5 = c2360071HJy.data.optJSONObject("normal_scopes");
                    if (jSONObjectOptJSONObject5 != null) {
                        new C19525811Kr(jSONObjectOptJSONObject5);
                    }
                    JSONObject jSONObjectOptJSONObject6 = c2360071HJy.data.optJSONObject("sensitive_scopes");
                    if (jSONObjectOptJSONObject6 != null) {
                        new C19525811Kr(jSONObjectOptJSONObject6);
                    }
                    c2360071HJy.data.optBoolean("flipchat_conceal");
                    c2360071HJy.data.optBoolean("has_mobile");
                    c2360071HJy.data.optBoolean("login");
                    c2360071HJy.data.optBoolean("need_bind_mobile");
                    c2360071HJy.data.optBoolean("qq_conceal");
                    c2360071HJy.data.optBoolean("toutiao_conceal");
                    c2360071HJy.data.optBoolean("weibo_conceal");
                    c2360071HJy.data.optBoolean("wx_conceal");
                    c2360071HJy.data.optBoolean("contains_invalid_scope");
                    c2360071HJy.data.optString("tips");
                    return c2360071HJy;
                }
                c2360071HJy.errorCode = -1;
                return c2360071HJy;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.bdplatform.im.sen4.BDApiDataParser", "parseAuthInfoV2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return c2360071HJy;
    }

    public static void LJ(C2360041HJv c2360041HJv, String str) {
        if (str != null) {
            JSONObject jSONObject = new JSONObject(str);
            if ("success".equals(jSONObject.optString("message"))) {
                c2360041HJv.success = true;
                c2360041HJv.data = jSONObject.optJSONObject("data");
                return;
            }
            c2360041HJv.success = false;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                return;
            }
            c2360041HJv.errorCode = jSONObjectOptJSONObject.optInt("error_code");
            c2360041HJv.errorMessage = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_DESC);
            return;
        }
        throw new IllegalArgumentException("argument is null");
    }
}
