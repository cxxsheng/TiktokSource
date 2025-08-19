package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kite_device.constants.NetworkMethodEnum;
import com.bytedance.kite_device.constants.WorkerStatusEnum;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HPj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444760HPj extends AbstractC464700I4b {
    @Override // X.AbstractC464700I4b
    public final String LIZJ() {
        return "ltsh";
    }

    @Override // X.AbstractC464700I4b
    public final void LIZIZ(final C0HQW c0hqw, final C0I4Z c0i4z) {
        final String strLIZJ = C0HMC.LIZJ(c0hqw.LIZ);
        final String strLIZLLL = C0HMC.LIZLLL(c0hqw.LIZ);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C0HQY.LIZLLL("[uaid] ", "------联通开始获取鉴权地址------");
        HashMap map = new HashMap();
        map.put("appid", String.valueOf(1554778161154L));
        AbstractC464700I4b.LIZ(c0hqw, strLIZJ, map, NetworkMethodEnum.GET, strLIZLLL, "https://nisportal.10010.com:9001/api", "", new InterfaceC464740I4f() { // from class: X.0HPk
            @Override // X.InterfaceC464740I4f
            public final void LIZIZ(C0HO1 c0ho1) {
                final C444760HPj c444760HPj = this.LJFF;
                final C0HQW c0hqw2 = c0hqw;
                final String str = strLIZJ;
                final String str2 = strLIZLLL;
                final long j = jCurrentTimeMillis;
                final InterfaceC444820HPp interfaceC444820HPp = c0i4z;
                c444760HPj.getClass();
                C444810HPo c444810HPo = new C444810HPo();
                try {
                    c444810HPo = c444810HPo;
                    try {
                        c444760HPj.LJ(c0ho1, c444810HPo, c0hqw2.LIZIZ, str, str2, j);
                        String strOptString = c444810HPo.LIZIZ.optString("authurl", "");
                        if (TextUtils.isEmpty(strOptString)) {
                            C0HQY.LIZIZ("[uaid] ", "联通鉴权地址解析失败");
                            c444810HPo.LIZLLL = InterfaceC444840HPr.LIZIZ.intValue();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("联通鉴权地址解析失败:");
                            sb.append(c0ho1.LIZLLL);
                            c444810HPo.LJ = StringBuilderCache.release(sb);
                            ((C0I4Z) interfaceC444820HPp).LIZ(c444810HPo, null);
                            return;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strOptString);
                        sb2.append("/api");
                        String strRelease = StringBuilderCache.release(sb2);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(str);
                        sb3.append(" 开始从鉴权URL获取token......");
                        C0HQY.LIZ("[uaid] ", StringBuilderCache.release(sb3));
                        HashMap map2 = new HashMap();
                        map2.put("appid", String.valueOf(1554778161154L));
                        AbstractC464700I4b.LIZ(c0hqw2, str, map2, NetworkMethodEnum.GET, str2, strRelease, "", new InterfaceC464740I4f() { // from class: X.0HPl
                            @Override // X.InterfaceC464740I4f
                            public final void LIZIZ(C0HO1 c0ho12) {
                                C0HQY.LIZLLL("[uaid] ", "---联通获取Token成功---");
                                C444760HPj c444760HPj2 = c444760HPj;
                                C0HQW c0hqw3 = c0hqw2;
                                String str3 = str;
                                String str4 = str2;
                                long j2 = j;
                                InterfaceC444820HPp interfaceC444820HPp2 = interfaceC444820HPp;
                                c444760HPj2.getClass();
                                C444810HPo c444810HPo2 = new C444810HPo();
                                try {
                                    c444760HPj2.LJ(c0ho12, c444810HPo2, c0hqw3.LIZIZ, str3, str4, j2);
                                    ((C0I4Z) interfaceC444820HPp2).LIZ(c444810HPo2, null);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.uaid.ChinaUnicomOperator", "handleAuthCodeResponse", "java/lang/Exception", ProfileManager.VERSION);
                                    c444810HPo2.LIZLLL = InterfaceC444840HPr.LIZIZ.intValue();
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("联通鉴权码请求异常:");
                                    sb4.append(e.getMessage());
                                    c444810HPo2.LJ = StringBuilderCache.release(sb4);
                                    ((C0I4Z) interfaceC444820HPp2).LIZ(c444810HPo2, null);
                                }
                            }

                            @Override // X.InterfaceC464740I4f
                            public final void LIZ(C0HO1 c0ho12, WorkerStatusEnum workerStatusEnum) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(str);
                                sb4.append(" UAID基于鉴权获取Token发生异常:");
                                sb4.append(c0ho12);
                                C0HQY.LIZIZ("[uaid] ", StringBuilderCache.release(sb4));
                                c444760HPj.LIZLLL(c0ho12, workerStatusEnum, c0hqw2, str, str2, j, interfaceC444820HPp);
                            }
                        });
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.uaid.ChinaUnicomOperator", "handleAuthUrlResponse", "java/lang/Exception", ProfileManager.VERSION);
                        c444810HPo.LIZLLL = InterfaceC444840HPr.LIZIZ.intValue();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("联通鉴权地址请求异常:");
                        sb4.append(e.getMessage());
                        c444810HPo.LJ = StringBuilderCache.release(sb4);
                        ((C0I4Z) interfaceC444820HPp).LIZ(c444810HPo, null);
                    }
                } catch (Exception e2) {
                    e = e2;
                    c444810HPo = c444810HPo;
                }
            }

            @Override // X.InterfaceC464740I4f
            public final void LIZ(C0HO1 c0ho1, WorkerStatusEnum workerStatusEnum) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZJ);
                sb.append(" UAID获取鉴权请求发生异常:");
                sb.append(c0ho1);
                C0HQY.LIZIZ("[uaid] ", StringBuilderCache.release(sb));
                this.LJFF.LIZLLL(c0ho1, workerStatusEnum, c0hqw, strLIZJ, strLIZLLL, jCurrentTimeMillis, c0i4z);
            }
        });
    }

    public final void LJ(C0HO1 c0ho1, C444810HPo c444810HPo, int i, String str, String str2, long j) throws JSONException {
        String str3 = "";
        if (c0ho1 != null && !TextUtils.isEmpty(c0ho1.LIZLLL)) {
            try {
                JSONObject jSONObject = new JSONObject(c0ho1.LIZLLL);
                jSONObject.put("appId", i);
                jSONObject.put("carrier", str);
                jSONObject.put("networkStatus", str2);
                jSONObject.put("time", System.currentTimeMillis() - j);
                c444810HPo.LIZIZ = jSONObject;
                c444810HPo.LIZ = c0ho1.LIZIZ;
                Integer num = InterfaceC444840HPr.LIZIZ;
                int iOptInt = jSONObject.optInt("httpCode", num.intValue());
                if (jSONObject.has("province")) {
                    c444810HPo.LJFF = jSONObject.optString("province", "");
                }
                if (iOptInt == 200) {
                    c444810HPo.LIZLLL = 0;
                    c444810HPo.LIZJ = jSONObject.optString("code", "");
                } else if (jSONObject.has("err_code")) {
                    c444810HPo.LIZLLL = jSONObject.optInt("err_code", num.intValue());
                    c444810HPo.LJ = jSONObject.optString("err_msg", "");
                } else if (jSONObject.has("code")) {
                    c444810HPo.LIZLLL = jSONObject.optInt("code", num.intValue());
                    c444810HPo.LJ = jSONObject.optString("msg", "");
                } else {
                    c444810HPo.LIZLLL = num.intValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(" Unknown response format");
                    c444810HPo.LJ = StringBuilderCache.release(sb);
                }
                c444810HPo.LJ = jSONObject.optString("msg", "");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(" UAID解析结果=");
                sb2.append(c444810HPo);
                C0HQY.LIZLLL("[uaid] ", StringBuilderCache.release(sb2));
                return;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.uaid.ChinaUnicomOperator", "hres1", "org/json/JSONException", ProfileManager.VERSION);
                if (!TextUtils.isEmpty(c0ho1.LIZLLL)) {
                    str3 = c0ho1.LIZLLL;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(str);
                sb3.append(" JSON parsing error: ");
                sb3.append(e.getMessage());
                C0HQY.LIZIZ("[uaid] ", StringBuilderCache.release(sb3));
                c444810HPo.LIZLLL = InterfaceC444840HPr.LIZIZ.intValue();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(str);
                sb4.append("JSON parsing error: ");
                sb4.append(e.getMessage());
                sb4.append(",body=");
                sb4.append(str3);
                c444810HPo.LJ = StringBuilderCache.release(sb4);
                return;
            }
        }
        c444810HPo.LIZLLL = InterfaceC444840HPr.LIZIZ.intValue();
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(str);
        sb5.append(" Empty response body");
        c444810HPo.LJ = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(str);
        sb6.append(" Empty response body");
        C0HQY.LIZIZ("[uaid] ", StringBuilderCache.release(sb6));
    }

    public final void LIZLLL(C0HO1 c0ho1, WorkerStatusEnum workerStatusEnum, C0HQW c0hqw, String str, String str2, long j, InterfaceC444820HPp interfaceC444820HPp) {
        C444810HPo c444810HPo = new C444810HPo();
        try {
            LJ(c0ho1, c444810HPo, c0hqw.LIZIZ, str, str2, j);
            ((C0I4Z) interfaceC444820HPp).LIZ(c444810HPo, workerStatusEnum);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.uaid.ChinaUnicomOperator", "handleFailure", "java/lang/Exception", ProfileManager.VERSION);
            c444810HPo.LIZLLL = InterfaceC444840HPr.LIZIZ.intValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleFailure# 解析异常:");
            sb.append(e.getMessage());
            c444810HPo.LJ = StringBuilderCache.release(sb);
            ((C0I4Z) interfaceC444820HPp).LIZ(c444810HPo, workerStatusEnum);
        }
    }
}
