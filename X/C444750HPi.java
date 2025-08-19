package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kite_device.constants.NetworkMethodEnum;
import com.bytedance.kite_device.constants.WorkerStatusEnum;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HPi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444750HPi extends AbstractC464700I4b {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final Map<String, String> LIZJ;

    @Override // X.AbstractC464700I4b
    public final String LIZJ() {
        return "zyht";
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0066  */
    static {
        /*
            java.text.SimpleDateFormat r1 = new java.text.SimpleDateFormat
            java.lang.String r0 = "yyyyMMddHHmmssSSS"
            r1.<init>(r0)
            java.util.Date r0 = new java.util.Date
            r0.<init>()
            java.lang.String r2 = r1.format(r0)
            X.C444750HPi.LIZ = r2
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r0 = r0.toString()
            X.C444750HPi.LIZIZ = r0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r6 = "300012989892"
            r1.append(r6)
            r1.append(r2)
            r1.append(r0)
            java.lang.String r5 = "2.0"
            r1.append(r5)
            java.lang.String r0 = "B3042FA6E50FD1970E4A94131C67DCDA"
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r2 == 0) goto L66
            int r0 = r2.length()     // Catch: java.lang.Exception -> L5a
            if (r0 == 0) goto L66
            java.lang.String r0 = "MD5"
            java.security.MessageDigest r1 = java.security.MessageDigest.getInstance(r0)     // Catch: java.lang.Exception -> L5a
            java.lang.String r0 = "UTF-8"
            byte[] r0 = r2.getBytes(r0)     // Catch: java.lang.Exception -> L5a
            r1.update(r0)     // Catch: java.lang.Exception -> L5a
            byte[] r0 = r1.digest()     // Catch: java.lang.Exception -> L5a
            java.lang.String r3 = X.C0HGP.LIZ(r0)     // Catch: java.lang.Exception -> L5a
            goto L67
        L5a:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.kite_device.uti.dig"
            java.lang.String r0 = "mdhex"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L66:
            r3 = 0
        L67:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            X.C444750HPi.LIZJ = r2
            java.lang.String r0 = "appId"
            r2.put(r0, r6)
            java.lang.String r1 = "traceId"
            java.lang.String r0 = X.C444750HPi.LIZIZ
            r2.put(r1, r0)
            java.lang.String r1 = "timestamp"
            java.lang.String r0 = X.C444750HPi.LIZ
            r2.put(r1, r0)
            java.lang.String r0 = "interfaceVersion"
            r2.put(r0, r5)
            java.lang.String r0 = "sign"
            r2.put(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C444750HPi.<clinit>():void");
    }

    @Override // X.AbstractC464700I4b
    public final void LIZIZ(final C0HQW c0hqw, final C0I4Z c0i4z) {
        final C444810HPo c444810HPo = new C444810HPo();
        final String strLIZJ = C0HMC.LIZJ(c0hqw.LIZ);
        final String strLIZLLL = C0HMC.LIZLLL(c0hqw.LIZ);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        AbstractC464700I4b.LIZ(c0hqw, strLIZJ, new HashMap(), NetworkMethodEnum.POST, strLIZLLL, "https://msg.cmpassport.com/h5/uaidAdGetMobile", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(LIZJ)), new InterfaceC464740I4f() { // from class: X.0HPn
            @Override // X.InterfaceC464740I4f
            public final void LIZIZ(C0HO1 c0ho1) {
                try {
                    this.LJI.LIZLLL(c0ho1, c444810HPo, c0hqw.LIZIZ, strLIZJ, strLIZLLL, jCurrentTimeMillis);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.uaid.ChinaMobileOperator$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                } catch (Throwable th) {
                    ((C0I4Z) c0i4z).LIZ(c444810HPo, null);
                    throw th;
                }
                ((C0I4Z) c0i4z).LIZ(c444810HPo, null);
            }

            @Override // X.InterfaceC464740I4f
            public final void LIZ(C0HO1 c0ho1, WorkerStatusEnum workerStatusEnum) {
                try {
                    this.LJI.LIZLLL(c0ho1, c444810HPo, c0hqw.LIZIZ, strLIZJ, strLIZLLL, jCurrentTimeMillis);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.uaid.ChinaMobileOperator$1", "ofai", "java/lang/Exception", ProfileManager.VERSION);
                } catch (Throwable th) {
                    ((C0I4Z) c0i4z).LIZ(c444810HPo, workerStatusEnum);
                    throw th;
                }
                ((C0I4Z) c0i4z).LIZ(c444810HPo, workerStatusEnum);
            }
        });
    }

    public final void LIZLLL(C0HO1 c0ho1, C444810HPo c444810HPo, int i, String str, String str2, long j) throws JSONException {
        String str3 = "";
        if (c0ho1 != null && !TextUtils.isEmpty(c0ho1.LIZLLL)) {
            try {
                JSONObject jSONObject = new JSONObject(c0ho1.LIZLLL);
                try {
                    jSONObject.put("appId", i);
                    jSONObject.put("carrier", str);
                    jSONObject.put("networkStatus", str2);
                    jSONObject.put("time", System.currentTimeMillis() - j);
                    jSONObject.put("vendor", "zyht");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.uaid.ChinaMobileOperator", "hres1", "org/json/JSONException", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(" Failed to add custom parameters: ");
                    sb.append(e.getMessage());
                    C0HQY.LIZIZ("[uaid] ", StringBuilderCache.release(sb));
                }
                c444810HPo.LIZIZ = jSONObject;
                c444810HPo.LIZ = c0ho1.LIZIZ;
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("body");
                if (jSONObjectOptJSONObject != null) {
                    try {
                        String strOptString = jSONObjectOptJSONObject.optString(MiPushCommandMessage.KEY_RESULT_CODE, "");
                        String strOptString2 = jSONObjectOptJSONObject.optString("resultDesc", "");
                        if ("103000".equals(strOptString) && "成功".equals(strOptString2)) {
                            c444810HPo.LIZJ = jSONObjectOptJSONObject.optString("token", "");
                            c444810HPo.LIZLLL = 0;
                            c444810HPo.LJ = strOptString2;
                        } else {
                            c444810HPo.LIZLLL = Integer.parseInt(strOptString);
                            c444810HPo.LJ = strOptString2;
                        }
                    } catch (NumberFormatException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.kite_device.wo.uaid.ChinaMobileOperator", "hres1", "java/lang/NumberFormatException", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str);
                        sb2.append(" Invalid status code format: ");
                        sb2.append(e2.getMessage());
                        C0HQY.LIZIZ("[uaid] ", StringBuilderCache.release(sb2));
                        c444810HPo.LIZLLL = InterfaceC444840HPr.LIZIZ.intValue();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(str);
                        sb3.append(" Invalid response format");
                        c444810HPo.LJ = StringBuilderCache.release(sb3);
                    }
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(str);
                sb4.append(" UAID解析结果=");
                sb4.append(c444810HPo);
                C0HQY.LIZLLL("[uaid] ", StringBuilderCache.release(sb4));
                return;
            } catch (JSONException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.kite_device.wo.uaid.ChinaMobileOperator", "hres1", "org/json/JSONException", ProfileManager.VERSION);
                if (!TextUtils.isEmpty(c0ho1.LIZLLL)) {
                    str3 = c0ho1.LIZLLL;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(str);
                sb5.append(" JSON parsing error: ");
                sb5.append(e3.getMessage());
                sb5.append(str3);
                C0HQY.LIZIZ("[uaid] ", StringBuilderCache.release(sb5));
                c444810HPo.LIZLLL = InterfaceC444840HPr.LIZIZ.intValue();
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(str);
                sb6.append(" JSON parsing error: ");
                sb6.append(e3.getMessage());
                sb6.append(",body=");
                sb6.append(str3);
                c444810HPo.LJ = StringBuilderCache.release(sb6);
                return;
            }
        }
        c444810HPo.LIZLLL = InterfaceC444840HPr.LIZIZ.intValue();
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(str);
        sb7.append(" Empty response body");
        c444810HPo.LJ = StringBuilderCache.release(sb7);
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(str);
        sb8.append(" Empty response body");
        C0HQY.LIZIZ("[uaid] ", StringBuilderCache.release(sb8));
    }
}
