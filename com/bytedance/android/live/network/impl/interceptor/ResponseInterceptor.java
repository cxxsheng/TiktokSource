package com.bytedance.android.live.network.impl.interceptor;

import O.O;
import X.AbstractC19783712Lw;
import X.AbstractC19784012Lz;
import X.C12M4;
import X.C1430760nE7;
import X.C1430970nES;
import X.C1449230nhu;
import X.C288390BBy;
import X.C288400BBz;
import X.C941030aUE;
import X.InterfaceC19783512Lu;
import X.InterfaceC307870BvK;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.exceptions.local.EmptyResponseException;
import com.bytedance.android.live.api.exceptions.local.ResponseNoDataException;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.MinorExtra;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.verify.interceptor.MinorInterceptor;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.live.network.response.UnifiedResponsesKt;
import com.bytedance.android.livesdk.config.LIVE_ROOM_FORCE_LOGIN;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ttnet.http.HttpRequestInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ResponseInterceptor implements Interceptor, IResponseInterceptor {
    public static final Pattern b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(".*/webcast/wallet_api/diamond_buy.*");
    public static final Pattern c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(".*/webcast/wallet/recharge/.*");
    public static final Pattern d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(".*/webcast/room/enter/.*");
    public static ResponseInterceptor e;
    public final List<InterfaceC307870BvK> a;

    public ResponseInterceptor() {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        arrayList.add(DSLimitInterceptor.LIZ);
        arrayList.add(LiveRechargeInterceptor.LIZ);
    }

    public static ResponseInterceptor LIZ() {
        if (e == null) {
            synchronized (ResponseInterceptor.class) {
                if (e == null) {
                    e = new ResponseInterceptor();
                }
            }
        }
        return e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0165  */
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.retrofit2.SsResponse intercept(com.bytedance.retrofit2.intercept.Interceptor.Chain r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.network.impl.interceptor.ResponseInterceptor.intercept(com.bytedance.retrofit2.intercept.Interceptor$Chain):com.bytedance.retrofit2.SsResponse");
    }

    public static void LJFF(JSONObject jSONObject, String str, int i) throws JSONException {
        try {
            jSONObject.put(str, i);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.n.im.int2.res12", "safpu", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJI(JSONObject jSONObject, String str, String str2) throws JSONException {
        try {
            jSONObject.put(str, str2);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.n.im.int2.res12", "safpu", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZLLL(int i, RequestError requestError, Extra extra) {
        if (!(extra instanceof C1430970nES) && new SSettingKey<Boolean>() { // from class: X.0sqP
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            if (extra instanceof MinorExtra) {
                MinorInterceptor.LIZ.LIZJ(i, extra, requestError);
            } else {
                MinorInterceptor.LIZ.LIZJ(i, null, requestError);
            }
        }
    }

    public final void LIZJ(String str, C1430760nE7 c1430760nE7, int i, RequestError requestError) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext() && !((InterfaceC307870BvK) it.next()).LIZIZ(str, i, c1430760nE7, "live_detail", requestError)) {
        }
    }

    public static void LIZIZ(int i, Extra extra, RequestError requestError, String str) {
        if (i == 42201 || i == 42202 || i == 42200) {
            try {
                if (!b.matcher(str).matches() && !c.matcher(str).matches()) {
                    LIZLLL(i, requestError, extra);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.n.im.int2.res12", "hcusercod", "java/lang/Throwable", ProfileManager.VERSION);
                ALogger.e("ResponseInterceptor", O.C("matcherCrash=", th.getMessage()));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(String str, Object obj, String str2, String str3, String str4, SsResponse ssResponse) {
        String value;
        List<Header> listHeaders;
        if (obj instanceof InterfaceC19783512Lu) {
            InterfaceC19783512Lu interfaceC19783512Lu = (InterfaceC19783512Lu) obj;
            int statusCode = interfaceC19783512Lu.getStatusCode();
            RequestError error = interfaceC19783512Lu.getError();
            Iterator it = ((ArrayList) this.a).iterator();
            while (it.hasNext() && !((InterfaceC307870BvK) it.next()).LIZJ(statusCode, interfaceC19783512Lu, error)) {
            }
            if (interfaceC19783512Lu.getStatusCode() != 0) {
                interfaceC19783512Lu.getError().url = str;
                LIZIZ(interfaceC19783512Lu.getStatusCode(), interfaceC19783512Lu.LIZ(), interfaceC19783512Lu.getError(), str);
            }
            ExceptionUtils.throwError(interfaceC19783512Lu.getStatusCode(), interfaceC19783512Lu.getError(), GsonProtectorUtils.toJson(GsonHelper.get(), interfaceC19783512Lu.LIZ()), str2, str3);
            return;
        }
        if (obj instanceof ExtraResponse) {
            ExtraResponse extraResponse = (ExtraResponse) obj;
            Iterator it2 = ((ArrayList) this.a).iterator();
            while (it2.hasNext()) {
                ((InterfaceC307870BvK) it2.next()).LIZ(str, extraResponse);
            }
            if (obj instanceof AbstractC19783712Lw) {
                ExtraResponse extraResponse2 = (ExtraResponse) obj;
                extraResponse2.getClass();
                ((Field) UnifiedResponsesKt.LIZ.getValue()).set(extraResponse2, str2);
                extraResponse2.LIZIZ = str3;
                return;
            }
            if (obj instanceof AbstractC19784012Lz) {
                ExtraResponse extraResponse3 = (ExtraResponse) obj;
                extraResponse3.getClass();
                ((Field) UnifiedResponsesKt.LIZ.getValue()).set(extraResponse3, str2);
                extraResponse3.LIZIZ = str3;
                return;
            }
            if (obj instanceof C12M4) {
                ExtraResponse extraResponse4 = (ExtraResponse) obj;
                extraResponse4.getClass();
                ((Field) UnifiedResponsesKt.LIZ.getValue()).set(extraResponse4, str2);
                extraResponse4.LIZIZ = str3;
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unknown type of ExtraResponse: ");
            sb.append(obj.getClass().getCanonicalName());
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        if (obj instanceof C1449230nhu) {
            C1449230nhu c1449230nhu = (C1449230nhu) obj;
            c1449230nhu.getClass();
            if (c1449230nhu.LIZ == 0) {
                return;
            }
            if (c1449230nhu.LIZLLL == null) {
                c1449230nhu.LIZLLL = new RequestError();
            }
            RequestError requestError = c1449230nhu.LIZLLL;
            requestError.url = str;
            Room room = (Room) c1449230nhu.LIZIZ;
            requestError.message = room.message;
            requestError.prompts = room.prompts;
            LIZIZ(c1449230nhu.LIZ, null, requestError, str);
            ExceptionUtils.throwError(c1449230nhu.LIZ, c1449230nhu.LIZLLL, GsonProtectorUtils.toJson(GsonHelper.get(), c1449230nhu.LIZJ), str2, str3);
            return;
        }
        if (obj instanceof C941030aUE) {
            C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
            c1430760nE7.logId = str2;
            c1430760nE7.traceId = str3;
            LIZJ(str, c1430760nE7, c1430760nE7.statusCode, c1430760nE7.error);
            if (c1430760nE7.statusCode == 0) {
                return;
            }
            if (c1430760nE7.error == null) {
                c1430760nE7.error = new RequestError();
            }
            RequestError requestError2 = c1430760nE7.error;
            requestError2.url = str;
            LIZIZ(c1430760nE7.statusCode, c1430760nE7.extra, requestError2, str);
            ExceptionUtils.throwError(c1430760nE7.statusCode, c1430760nE7.error, c1430760nE7.extra, str2, str3);
            return;
        }
        if (obj instanceof C288400BBz) {
            C288390BBy c288390BBy = (C288390BBy) obj;
            if (c288390BBy.LIZ == 0) {
                return;
            }
            if (c288390BBy.LIZLLL == null) {
                c288390BBy.LIZLLL = new RequestError();
            }
            RequestError requestError3 = c288390BBy.LIZLLL;
            requestError3.url = str;
            LIZIZ(c288390BBy.LIZ, c288390BBy.LIZJ, requestError3, str);
            ExceptionUtils.throwError(c288390BBy.LIZ, c288390BBy.LIZLLL, c288390BBy.LIZJ, str2, str3);
            return;
        }
        if (obj instanceof C288390BBy) {
            C288390BBy c288390BBy2 = (C288390BBy) obj;
            if (c288390BBy2.LIZ != 0) {
                if (c288390BBy2.LIZLLL == null) {
                    c288390BBy2.LIZLLL = new RequestError();
                }
                RequestError requestError4 = c288390BBy2.LIZLLL;
                requestError4.url = str;
                LIZIZ(c288390BBy2.LIZ, c288390BBy2.LIZJ, requestError4, str);
                ExceptionUtils.throwError(c288390BBy2.LIZ, c288390BBy2.LIZLLL, c288390BBy2.LIZJ, str2, str3);
                return;
            }
            if (c288390BBy2.LIZIZ != null) {
                return;
            } else {
                throw new ResponseNoDataException();
            }
        }
        if (obj instanceof C1430760nE7) {
            C1430760nE7 c1430760nE72 = (C1430760nE7) obj;
            c1430760nE72.logId = str2;
            c1430760nE72.traceId = str3;
            c1430760nE72.ttStable = str4;
            if (ssResponse != null && ssResponse.raw() != null && ssResponse.raw().getExtraInfo() != null && (ssResponse.raw().getExtraInfo() instanceof HttpRequestInfo)) {
                c1430760nE72.isSocketReuse = ((BaseHttpRequestInfo) ssResponse.raw().getExtraInfo()).isSocketReused ? 1 : 0;
            } else {
                c1430760nE72.isSocketReuse = -1;
            }
            LIZJ(str, c1430760nE72, c1430760nE72.statusCode, c1430760nE72.error);
            if (c1430760nE72.statusCode != 0) {
                if (c1430760nE72.error == null) {
                    c1430760nE72.error = new RequestError();
                }
                RequestError requestError5 = c1430760nE72.error;
                requestError5.url = str;
                LIZIZ(c1430760nE72.statusCode, c1430760nE72.extra, requestError5, str);
                ExceptionUtils.throwError(c1430760nE72.statusCode, c1430760nE72.error, c1430760nE72.extra, str2, str3);
                return;
            }
            if (c1430760nE72.data != 0) {
                return;
            } else {
                throw new ResponseNoDataException(c1430760nE72);
            }
        }
        boolean z = false;
        if (obj instanceof String) {
            String str5 = (String) obj;
            if (!StringUtils.isEmpty(str5)) {
                JSONObject jSONObject = new JSONObject(str5);
                if (jSONObject.has("status_code") && jSONObject.optInt("status_code") == 0) {
                    z = true;
                }
                if (!z) {
                    int iOptInt = jSONObject.optInt("status_code");
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                    RequestError requestError6 = new RequestError();
                    requestError6.prompts = jSONObjectOptJSONObject.optString("prompts", "");
                    requestError6.message = jSONObjectOptJSONObject.optString("message", "");
                    requestError6.alert = jSONObjectOptJSONObject.optString("alert", "");
                    requestError6.url = str;
                    if (iOptInt == 42201 || iOptInt == 42202 || iOptInt == 42200) {
                        try {
                            if (!b.matcher(str).matches() && !c.matcher(str).matches()) {
                                LIZLLL(iOptInt, requestError6, (Extra) GsonHelper.get().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA)), Extra.class));
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.l.n.im.int2.res12", "han11cusercod", "java/lang/Throwable", ProfileManager.VERSION);
                            ALogger.e("ResponseInterceptor", "matcherCrash=" + th.getMessage());
                        }
                    }
                    ExceptionUtils.throwError(iOptInt, requestError6, jSONObject.optString(MiPushMessage.KEY_EXTRA, ""), str2, str3);
                    return;
                }
                if (jSONObject.has("data")) {
                    return;
                } else {
                    throw new ResponseNoDataException();
                }
            }
            throw new EmptyResponseException();
        }
        if (str == null || obj != null || TextUtils.isEmpty(str2) || !d.matcher(str).matches()) {
            return;
        }
        if (ssResponse == null || (listHeaders = ssResponse.raw().headers("Bdturing-Login-Room-Enter")) == null || listHeaders.size() <= 0) {
            value = "";
        } else {
            value = listHeaders.get(0).getValue();
        }
        if (TextUtils.equals(value, "{}") && LIVE_ROOM_FORCE_LOGIN.INSTANCE.getValue().booleanValue()) {
            RequestError requestError7 = new RequestError();
            requestError7.prompts = "";
            ExceptionUtils.throwError(-10002, requestError7, new Extra(), str2, str3);
            return;
        }
        ExceptionUtils.throwError(-10001, (RequestError) null, new Extra(), str2, str3);
    }
}
