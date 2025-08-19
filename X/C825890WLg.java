package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.BdTuringConfig;
import com.bytedance.bdturing.ttnet.ITuringNetworkApi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WLg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C825890WLg {
    public final String LIZ;
    public final Map<String, String> LIZIZ;
    public final Map<String, String> LIZJ;
    public final JSONObject LIZLLL;
    public final Map<String, String> LJ;

    public static JSONObject LIZIZ(Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            try {
                if (map.size() > 0) {
                    for (Map.Entry entry : map.entrySet()) {
                        jSONObject.put((String) entry.getKey(), entry.getValue());
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.ttn.TuringCommonRequest", "buildRequestBody", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jSONObject;
    }

    public final void LIZJ(final InterfaceC825920WLj interfaceC825920WLj) {
        Context applicationContext;
        try {
            String strLIZ = LIZ(this.LIZ, this.LIZIZ);
            Map<String, String> map = this.LJ;
            try {
                BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
                if (bdTuringConfig != null && (applicationContext = bdTuringConfig.getApplicationContext()) != null) {
                    C0HI3.LIZ(applicationContext, strLIZ, map);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.ttn.TuringCommonRequest", "addColorHeader", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            JSONObject jSONObjectLIZIZ = this.LIZLLL;
            if (jSONObjectLIZIZ == null) {
                jSONObjectLIZIZ = LIZIZ(this.LIZJ);
            }
            final byte[] bytes = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ).getBytes(StandardCharsets.UTF_8);
            ((ITuringNetworkApi) RetrofitUtils.getSsRetrofit(strLIZ).create(ITuringNetworkApi.class)).doPost(strLIZ, null, new TypedOutput() { // from class: X.0WLk
                @Override // com.bytedance.retrofit2.mime.TypedOutput
                public final String fileName() {
                    return null;
                }

                @Override // com.bytedance.retrofit2.mime.TypedOutput
                public final String md5Stub() {
                    return null;
                }

                @Override // com.bytedance.retrofit2.mime.TypedOutput, com.bytedance.retrofit2.mime.TypedInput
                public final String mimeType() {
                    return null;
                }

                @Override // com.bytedance.retrofit2.mime.TypedOutput
                public final long length() {
                    return bytes.length;
                }

                @Override // com.bytedance.retrofit2.mime.TypedOutput
                public final void writeTo(OutputStream outputStream) throws IOException {
                    outputStream.write(bytes);
                }
            }, C444390HNy.LIZIZ(this.LJ)).enqueue(new Callback<String>() { // from class: X.0WLh
                @Override // com.bytedance.retrofit2.Callback
                public final void onFailure(Call<String> call, Throwable th) {
                    InterfaceC825920WLj interfaceC825920WLj2 = interfaceC825920WLj;
                    if (interfaceC825920WLj2 != null) {
                        interfaceC825920WLj2.onError(th);
                    }
                }

                @Override // com.bytedance.retrofit2.Callback
                public final void onResponse(Call<String> call, SsResponse<String> ssResponse) throws Throwable {
                    if (interfaceC825920WLj != null) {
                        try {
                            this.b.getClass();
                            String strLIZLLL = C825890WLg.LIZLLL(ssResponse);
                            if (!TextUtils.isEmpty(strLIZLLL)) {
                                JSONObject jSONObject = new JSONObject(strLIZLLL);
                                C825910WLi c825910WLi = new C825910WLi();
                                c825910WLi.LIZ = jSONObject.optInt("code", -9999);
                                c825910WLi.LIZJ = jSONObject.optString("message");
                                c825910WLi.LIZLLL = jSONObject.optString("sec_message");
                                c825910WLi.LIZIZ = jSONObject.optJSONObject("data");
                                interfaceC825920WLj.LIZ(c825910WLi);
                                return;
                            }
                            interfaceC825920WLj.onError(new Throwable("body is Empty"));
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.bdt.ttn.TuringCommonRequest$3", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            interfaceC825920WLj.onError(e2);
                        }
                    }
                }
            });
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bdt.ttn.TuringCommonRequest", "dopo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            interfaceC825920WLj.onError(e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0075 A[Catch: Exception -> 0x0079, TRY_LEAVE, TryCatch #1 {Exception -> 0x0079, blocks: (B:35:0x0070, B:37:0x0075), top: B:48:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZLLL(com.bytedance.retrofit2.SsResponse r8) throws java.lang.Throwable {
        /*
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Exception"
            java.lang.String r5 = "readResponse"
            java.lang.String r4 = "c.b.bdt.ttn.TuringCommonRequest"
            int r1 = r8.code()
            r0 = 200(0xc8, float:2.8E-43)
            if (r1 != r0) goto L88
            r2 = 0
            com.bytedance.retrofit2.client.Response r0 = r8.raw()     // Catch: java.lang.Exception -> L55 java.lang.Throwable -> L6c
            com.bytedance.retrofit2.mime.TypedInput r0 = r0.getBody()     // Catch: java.lang.Exception -> L55 java.lang.Throwable -> L6c
            java.io.InputStream r8 = r0.in()     // Catch: java.lang.Exception -> L55 java.lang.Throwable -> L6c
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L52
            r0.<init>()     // Catch: java.lang.Throwable -> L4e java.lang.Exception -> L52
            r1 = 1024(0x400, float:1.435E-42)
            byte[] r3 = new byte[r1]     // Catch: java.lang.Exception -> L4c java.lang.Throwable -> L69
        L26:
            int r2 = r8.read(r3)     // Catch: java.lang.Exception -> L4c java.lang.Throwable -> L69
            r1 = -1
            if (r2 == r1) goto L32
            r1 = 0
            r0.write(r3, r1, r2)     // Catch: java.lang.Exception -> L4c java.lang.Throwable -> L69
            goto L26
        L32:
            java.lang.String r3 = new java.lang.String     // Catch: java.lang.Exception -> L4c java.lang.Throwable -> L69
            byte[] r2 = r0.toByteArray()     // Catch: java.lang.Exception -> L4c java.lang.Throwable -> L69
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Exception -> L4c java.lang.Throwable -> L69
            r3.<init>(r2, r1)     // Catch: java.lang.Exception -> L4c java.lang.Throwable -> L69
            r8.close()     // Catch: java.lang.Exception -> L44
            r0.close()     // Catch: java.lang.Exception -> L44
            return r3
        L44:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            return r3
        L4c:
            r1 = move-exception
            goto L58
        L4e:
            r1 = move-exception
            r0 = r2
            r2 = r8
            goto L6e
        L52:
            r1 = move-exception
            r0 = r2
            goto L58
        L55:
            r1 = move-exception
            r0 = r2
            r8 = r0
        L58:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L69
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)     // Catch: java.lang.Throwable -> L69
            if (r8 == 0) goto L63
            r8.close()     // Catch: java.lang.Exception -> L81
        L63:
            if (r0 == 0) goto L88
            r0.close()     // Catch: java.lang.Exception -> L81
            goto L88
        L69:
            r1 = move-exception
            r2 = r8
            goto L6e
        L6c:
            r1 = move-exception
            r0 = r2
        L6e:
            if (r2 == 0) goto L73
            r2.close()     // Catch: java.lang.Exception -> L79
        L73:
            if (r0 == 0) goto L80
            r0.close()     // Catch: java.lang.Exception -> L79
            throw r1
        L79:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L80:
            throw r1
        L81:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L88:
            java.lang.String r3 = ""
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C825890WLg.LIZLLL(com.bytedance.retrofit2.SsResponse):java.lang.String");
    }

    public static String LIZ(String str, Map map) {
        HashMap map2 = new HashMap();
        BdTuringConfig bdTuringConfig = C0WBQ.LIZ.LIZ;
        if (bdTuringConfig != null) {
            map2.put("aid", bdTuringConfig.getAppId());
            map2.put("lang", bdTuringConfig.getLanguage());
            map2.put("app_name", bdTuringConfig.getAppName());
            map2.put("locale", bdTuringConfig.getLocale());
            map2.put("channel", bdTuringConfig.getChannel());
            map2.put("ch", bdTuringConfig.getChannel());
            map2.put("app_key", bdTuringConfig.getAppKey());
            map2.put("iid", bdTuringConfig.getInstallId());
            map2.put("did", bdTuringConfig.getDeviceId());
            map2.put("vc", bdTuringConfig.getAppVersion());
            map2.put(Constants.EXTRA_KEY_APP_VERSION, bdTuringConfig.getAppVersion());
            map2.put("region", bdTuringConfig.getRegionType().getName());
            Activity topActivity = bdTuringConfig.getTopActivity();
            if (topActivity != null) {
                map2.put("resolution", C0WJV.LJIIIZ(topActivity));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(C0WJV.LJII(topActivity));
                map2.put("orientation", StringBuilderCache.release(sb));
            }
            map2.put("sdk_version", "4.0.2.cn");
            map2.put("os_version", C825600WKd.LIZJ);
            map2.put("device_brand", C825600WKd.LIZ);
            String str2 = C825600WKd.LIZIZ;
            map2.put("device_model", str2);
            map2.put("os_name", "android");
            map2.put("version_code", bdTuringConfig.getAppVersionCode());
            map2.put("version_name", bdTuringConfig.getAppVersion());
            map2.put("device_type", str2);
            map2.put("device_platform", "android");
            map2.put("os_type", "0");
        }
        if (map != null && map.size() > 0) {
            for (Object obj : map.keySet()) {
                map2.put(obj, map.get(obj));
            }
        }
        if (map2.size() > 0) {
            StringBuilder sb2 = new StringBuilder(str);
            if (!str.contains("?")) {
                sb2.append("?");
            } else {
                sb2.append("&");
            }
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : map2.entrySet()) {
                arrayList.add(new Pair(entry.getKey(), entry.getValue()));
            }
            sb2.append(NetworkUtils.format(arrayList, "UTF-8"));
            return sb2.toString();
        }
        return str;
    }

    public C825890WLg(String str, Map<String, String> map, Map<String, String> map2, Map<String, String> map3) {
        this(str, map, map2, null, map3);
    }

    public C825890WLg(String str, Map<String, String> map, Map<String, String> map2, JSONObject jSONObject, Map<String, String> map3) {
        this.LIZ = str;
        this.LIZIZ = map;
        this.LIZJ = map2;
        this.LIZLLL = jSONObject;
        this.LJ = map3;
        if (!map3.containsKey("Content-Type")) {
            map3.put("Content-Type", "application/json; charset=utf-8");
        }
    }
}
