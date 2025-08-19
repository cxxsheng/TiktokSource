package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JNB, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JNB {
    public final BdpAppContext LIZ;

    public C0JNB(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0JNC] */
    public final void LIZ(final String path, final String eveId, final String method, final Map<String, String> map, final JSONObject jSONObject, final C0JNH callback) throws JSONException {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(eveId, "eveId");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = this.LIZ.getAppInfo().getAppId();
        final BdpAppContext appContext = this.LIZ;
        final ?? r7 = new C0JNG() { // from class: X.0JNC
            @Override // X.C0JNG
            public final void LIZ(C0JND error) {
                Intrinsics.checkNotNullParameter(error, "error");
                C0JNH c0jnh = callback;
                C0JNI c0jni = new C0JNI();
                c0jni.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, error.LIZIZ);
                c0jni.LIZ.put("statusCode", Integer.valueOf(error.LIZ));
                c0jnh.onResult(c0jni);
            }

            @Override // X.C0JNG
            public final void LIZIZ(String sid) {
                Intrinsics.checkNotNullParameter(sid, "sid");
                if (TextUtils.isEmpty(sid)) {
                    C0JNH c0jnh = callback;
                    C0JNI c0jni = new C0JNI();
                    C0JND c0jnd = C0JNF.LIZ;
                    c0jni.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, c0jnd.LIZIZ);
                    c0jni.LIZ.put("statusCode", Integer.valueOf(c0jnd.LIZ));
                    c0jnh.onResult(c0jni);
                    return;
                }
                C0JNK c0jnk = new C0JNK();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://");
                sb.append("dycloud.volces.com");
                sb.append(path);
                sb.append('?');
                c0jnk.LIZ(StringBuilderCache.release(sb));
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("content-type", "application/json");
                jSONObject2.put("X-TT-ENVID", eveId);
                jSONObject2.put("X-TT-APPID", objectRef.element);
                jSONObject2.put("X-TT-SID", sid);
                Map<String, String> map2 = map;
                if (map2 != null) {
                    for (Map.Entry<String, String> entry : map2.entrySet()) {
                        jSONObject2.put(entry.getKey(), entry.getValue());
                    }
                }
                c0jnk.LIZJ = jSONObject2;
                String str = method;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c0jnk.LIZIZ = str;
                c0jnk.LJFF = true;
                c0jnk.LJ = true;
                JSONObject jSONObject3 = jSONObject;
                if (jSONObject3 != null) {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "body.toString()");
                    c0jnk.LIZLLL = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                }
                C2228681C4p.LIZIZ(this.LIZ, c0jnk, callback);
            }
        };
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (TextUtils.isEmpty(C0JNA.LIZ)) {
            r7.LIZ(C0JNF.LIZ);
            return;
        }
        if (C0JNA.LIZIZ > 0 && System.currentTimeMillis() / 1000 < C0JNA.LIZIZ) {
            r7.LIZIZ(C0JNA.LIZ);
            return;
        }
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = C0JNA.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshSid preSid = ");
        sb.append((String) objectRef2.element);
        sb.append(' ');
        BdpLogger.d("DyCloudSidManager", StringBuilderCache.release(sb));
        C0JNK c0jnk = new C0JNK();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append("dycloud.volces.com");
        sb2.append("/api/gateway/refresh_session/?sid=");
        sb2.append((String) objectRef2.element);
        c0jnk.LIZ(StringBuilderCache.release(sb2));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("content-type", "application/json");
        jSONObject2.put("X-TT-APPID", appContext.getAppInfo().getAppId());
        c0jnk.LIZJ = jSONObject2;
        c0jnk.LJFF = true;
        c0jnk.LJ = true;
        C2228681C4p.LIZIZ(appContext, c0jnk, new C0JNH() { // from class: X.0JN8
            @Override // X.C0JNH
            public final void onResult(C0JNI requestResult) throws NumberFormatException {
                Intrinsics.checkNotNullParameter(requestResult, "requestResult");
                if (!Intrinsics.areEqual(objectRef2.element, C0JNA.LIZ) && !TextUtils.isEmpty(C0JNA.LIZ)) {
                    r7.LIZIZ(C0JNA.LIZ);
                    return;
                }
                JSONObject jSONObjectLIZ = requestResult.LIZ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("refreshSid responseJson = ");
                sb3.append(jSONObjectLIZ);
                sb3.append(' ');
                BdpLogger.e("DyCloudSidManager", StringBuilderCache.release(sb3));
                int iOptInt = jSONObjectLIZ.optInt("status_code");
                if (iOptInt != 0) {
                    if (iOptInt == 13001) {
                        final BdpAppContext appContext2 = appContext;
                        final C0JNG getSidCallback = r7;
                        Intrinsics.checkNotNullParameter(appContext2, "appContext");
                        Intrinsics.checkNotNullParameter(getSidCallback, "getSidCallback");
                        C0J8I c0j8i = new C0J8I(appContext2);
                        C0J8M c0j8m = new C0J8M() { // from class: X.0JNE
                            @Override // X.C0J8M
                            public final void onLoginFail(String errMsg) {
                                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                                C0JNG c0jng = getSidCallback;
                                C0JND c0jnd = C0JNF.LIZLLL;
                                c0jnd.LIZ(errMsg);
                                c0jng.LIZ(c0jnd);
                            }

                            @Override // X.C0J8M
                            public final void onLoginSuccess(String str, String str2, String str3, String str4, Boolean bool) {
                                C0JNA.LIZ(appContext2, str3, str4, getSidCallback);
                            }
                        };
                        c0j8i.LIZJ = false;
                        c0j8i.LIZIZ = c0j8m;
                        BdpThreadUtil.runOnWorkThread(new C0J8F(c0j8i, false, false, c0j8m));
                        return;
                    }
                } else {
                    JSONObject jSONObjectOptJSONObject = jSONObjectLIZ.optJSONObject("data");
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    String newSessionId = jSONObjectOptJSONObject.optString("sid");
                    String strOptString = jSONObjectOptJSONObject.optString("expire_in");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "responseData.optString(\"expire_in\")");
                    long j = Long.parseLong(strOptString);
                    if (!TextUtils.isEmpty(newSessionId)) {
                        Intrinsics.checkNotNullExpressionValue(newSessionId, "newSessionId");
                        C0JNA.LIZ = newSessionId;
                        C0JNA.LIZIZ = j;
                        r7.LIZIZ(C0JNA.LIZ);
                        return;
                    }
                }
                C0JNG c0jng = r7;
                C0JND c0jnd = C0JNF.LIZJ;
                c0jnd.LIZ(requestResult.LIZIZ());
                c0jng.LIZ(c0jnd);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("onLoginCode2Sid server errorMsg = ");
                sb4.append(requestResult.LIZIZ());
                BdpLogger.e("DyCloudSidManager", StringBuilderCache.release(sb4));
            }
        });
    }
}
