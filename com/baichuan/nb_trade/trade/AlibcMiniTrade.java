package com.baichuan.nb_trade.trade;

import X.C1241030iI6;
import X.C1278890jHA;
import X.C1278920jHD;
import X.C1278930jHE;
import X.C1278940jHF;
import X.C21689719no;
import X.C21690019nr;
import X.C21690519nw;
import X.C21691219o3;
import X.C437210GyS;
import android.app.Application;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.alibaba.fastjson.JSON;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.opensdk.IOpenSDKComponent;
import com.baichuan.nb_trade.core.ErrorEnum;
import com.baichuan.nb_trade.core.GlobalStatusEnum;
import com.baichuan.nb_trade.model.ConfigDO;
import com.baichuan.nb_trade.trade.AlibcMiniTrade;
import com.baichuan.nb_trade.utils.net.HttpHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class AlibcMiniTrade {
    public static String a(String str, Object obj) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(str, obj);
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public static boolean a(ConfigDO configDO) {
        return configDO != null && configDO.getSdkStatus() == 0;
    }

    public static boolean a(String str, Map<String, Object> map, AlibcTradeCallback alibcTradeCallback) {
        int i;
        String str2;
        if (GlobalStatusEnum.INIT_SDK_FAIL.getStatus() == C21691219o3.LIZIZ) {
            i = 100;
            str2 = "SDK初始化失败，请检查SDK初始化流程~";
        } else {
            if (!TextUtils.isEmpty(str)) {
                return true;
            }
            i = 1100;
            str2 = "传入的url为空";
        }
        alibcTradeCallback.onFailure(i, str2);
        return false;
    }

    public static String b(ConfigDO configDO) {
        IOpenSDKComponent openSDKComp;
        String jumpEnv = "";
        try {
            openSDKComp = SecurityGuardManager.getInstance(C21690519nw.LJ).getOpenSDKComp();
        } catch (SecException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("安全接口调用异常： errorCode = ");
            sb.append(e.getErrorCode());
            StringBuilderCache.release(sb);
            int i = C1278940jHF.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("生成的加密串: ");
            sb2.append(jumpEnv);
            StringBuilderCache.release(sb2);
            int i2 = C1278940jHF.LIZ;
            return Uri.encode(jumpEnv, "UTF-8");
        } catch (Exception e2) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("安全接口调用异常： msg = ");
            sb3.append(e2.getMessage());
            StringBuilderCache.release(sb3);
            int i3 = C1278940jHF.LIZ;
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append("生成的加密串: ");
            sb22.append(jumpEnv);
            StringBuilderCache.release(sb22);
            int i22 = C1278940jHF.LIZ;
            return Uri.encode(jumpEnv, "UTF-8");
        }
        if (configDO == null) {
            int i4 = C1278940jHF.LIZ;
            return "";
        }
        jumpEnv = openSDKComp.getJumpEnv(C21690519nw.LIZ, null, "", configDO.getEncryptParam(), "");
        StringBuilder sb222 = StringBuilderCache.get();
        sb222.append("生成的加密串: ");
        sb222.append(jumpEnv);
        StringBuilderCache.release(sb222);
        int i222 = C1278940jHF.LIZ;
        return Uri.encode(jumpEnv, "UTF-8");
    }

    public static Map<String, Object> a(Map<String, Object> map, ConfigDO configDO) {
        String strB;
        if (map == null) {
            map = new HashMap<>();
        }
        if (configDO != null && 1 == configDO.getStackStatus()) {
            strB = b(configDO);
        } else {
            strB = "";
        }
        map.put("linkcs", strB);
        map.put("utdid", C21690519nw.LIZIZ);
        return map;
    }

    public static void convertUrl(final String str, final Map<String, Object> map, AlibcTradeCallback alibcTradeCallback) throws IOException {
        ConfigDO configDOLIZ = C21690019nr.LIZIZ().LIZ();
        if (a(configDOLIZ)) {
            configDOLIZ.getErrorMsg();
            int i = C1278940jHF.LIZ;
            alibcTradeCallback.onFailure(1000, configDOLIZ.getErrorMsg());
        } else {
            if (!a(str, map, alibcTradeCallback)) {
                return;
            }
            Application application = C21690519nw.LJ;
            final C1278890jHA c1278890jHA = new C1278890jHA(application, new C1278920jHD(map, alibcTradeCallback));
            if (C437210GyS.LIZ(application)) {
                C1241030iI6 c1241030iI6LIZ = C1241030iI6.LIZ();
                c1241030iI6LIZ.LIZJ.postDelayed(new Runnable() { // from class: X.0jHC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        com.alibaba.fastjson.JSONObject jSONObject;
                        String strValueOf;
                        try {
                            try {
                                com.alibaba.fastjson.JSONObject jSONObject2 = (com.alibaba.fastjson.JSONObject) JSON.parse(C1268000izb.LIZ(HttpHelper.LIZ("https://tunion-api.m.taobao.com/newconvert", "POST", C1278890jHA.LIZ(c1278890jHA, str, map))));
                                if (jSONObject2 == null || (jSONObject = (com.alibaba.fastjson.JSONObject) jSONObject2.get("convert")) == null) {
                                    strValueOf = "";
                                } else {
                                    strValueOf = String.valueOf(jSONObject.get("url"));
                                }
                                C1278920jHD c1278920jHD = (C1278920jHD) c1278890jHA.LIZ;
                                AlibcMiniTrade.b(c1278920jHD.LIZ, true, 2400, "", C1278930jHE.LIZIZ);
                                c1278920jHD.LIZIZ.onSuccess(strValueOf);
                            } catch (Exception e) {
                                if (e instanceof HttpHelper.HttpHelperException) {
                                    throw e;
                                }
                                throw new HttpHelper.HttpHelperException(e);
                            }
                        } catch (Exception e2) {
                            if (e2 instanceof HttpHelper.HttpHelperException) {
                                int i2 = ((HttpHelper.HttpHelperException) e2).statusCode;
                                if (i2 == -999) {
                                    i2 = -1;
                                }
                                InterfaceC1278900jHB interfaceC1278900jHB = c1278890jHA.LIZ;
                                String message = e2.getMessage();
                                C1278920jHD c1278920jHD2 = (C1278920jHD) interfaceC1278900jHB;
                                AlibcMiniTrade.b(c1278920jHD2.LIZ, true, i2, message, C1278930jHE.LIZIZ);
                                c1278920jHD2.LIZIZ.onFailure(i2, message);
                            }
                        }
                    }
                }, 2000L);
            } else {
                b(map, true, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, "网络异常，请检查网络配置~", C1278930jHE.LIZIZ);
                alibcTradeCallback.onFailure(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, "网络异常，请检查网络配置~");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void openUrl(java.lang.String r5, java.util.Map<java.lang.String, java.lang.Object> r6, com.baichuan.nb_trade.trade.AlibcTradeCallback r7) throws java.io.IOException {
        /*
            X.19nr r0 = X.C21690019nr.LIZIZ()
            com.baichuan.nb_trade.model.ConfigDO r2 = r0.LIZ()
            boolean r0 = a(r2)
            if (r0 == 0) goto L1d
            r2.getErrorMsg()
            int r0 = X.C1278940jHF.LIZ
            r1 = 1000(0x3e8, float:1.401E-42)
            java.lang.String r0 = r2.getErrorMsg()
        L19:
            r7.onFailure(r1, r0)
            return
        L1d:
            boolean r0 = a(r5, r6, r7)
            if (r0 != 0) goto L24
            return
        L24:
            int r0 = r2.getAllowLaunch()
            if (r0 != 0) goto L2f
            r1 = 1200(0x4b0, float:1.682E-42)
            java.lang.String r0 = "不允许唤端"
            goto L19
        L2f:
            java.util.Map r4 = a(r6, r2)
            com.alibaba.alibclinkpartner.simple.data.ALSLSimpleUri r2 = new com.alibaba.alibclinkpartner.simple.data.ALSLSimpleUri
            r2.<init>()
            java.lang.String r0 = "backUrl"
            java.lang.Object r0 = r4.get(r0)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r2.backUrl = r0
            java.lang.String r0 = "degradeH5Url"
            java.lang.Object r0 = r4.get(r0)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r2.degradeH5Url = r0
            java.lang.String r0 = "degradeType"
            java.lang.Object r0 = r4.get(r0)
            java.lang.String r3 = java.lang.String.valueOf(r0)
            java.lang.String r1 = "h5"
            boolean r0 = r1.equals(r3)
            if (r0 == 0) goto La5
            com.alibaba.alibclinkpartner.simple.data.ALSLSimpleUri$ALSLdegradeType r0 = com.alibaba.alibclinkpartner.simple.data.ALSLSimpleUri.ALSLdegradeType.H5
        L64:
            r2.degradeType = r0
        L66:
            r2.module = r1
            r2.extraParam = r4
            java.lang.String r0 = "com.taobao.taobao"
            r2.packageName = r0
            java.lang.String r0 = "com.taobao.open.intent.action.GETWAY"
            r2.action = r0
            r2.url = r5
            java.lang.String r0 = "bc_lite_android"
            r2.bcFlSrc = r0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "open url: "
            r1.append(r0)
            java.lang.String r0 = r2.url
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            int r0 = X.C1278940jHF.LIZ
            com.alibaba.alibclinkpartner.simple.AppLinkCenter r1 = com.alibaba.alibclinkpartner.simple.AppLinkCenter.instance()
            android.app.Application r0 = X.C21690519nw.LJ
            int r3 = r1.openUrl(r0, r2)
            r0 = 1001(0x3e9, float:1.403E-42)
            java.lang.String r2 = ""
            if (r3 != r0) goto Lbb
            r1 = 1
            java.lang.String r0 = X.C1278930jHE.LIZ
            b(r6, r1, r3, r2, r0)
            r7.onSuccess(r2)
            return
        La5:
            java.lang.String r0 = "none"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto Lb0
            com.alibaba.alibclinkpartner.simple.data.ALSLSimpleUri$ALSLdegradeType r0 = com.alibaba.alibclinkpartner.simple.data.ALSLSimpleUri.ALSLdegradeType.NONE
            goto L64
        Lb0:
            java.lang.String r0 = "download"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L66
            com.alibaba.alibclinkpartner.simple.data.ALSLSimpleUri$ALSLdegradeType r0 = com.alibaba.alibclinkpartner.simple.data.ALSLSimpleUri.ALSLdegradeType.Download
            goto L64
        Lbb:
            r1 = 0
            java.lang.String r0 = X.C1278930jHE.LIZ
            b(r6, r1, r3, r2, r0)
            com.baichuan.nb_trade.core.ErrorEnum r0 = com.baichuan.nb_trade.core.ErrorEnum.valueOfCode(r3)
            if (r0 == 0) goto Lcb
            java.lang.String r2 = r0.getMsg()
        Lcb:
            r7.onFailure(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baichuan.nb_trade.trade.AlibcMiniTrade.openUrl(java.lang.String, java.util.Map, com.baichuan.nb_trade.trade.AlibcTradeCallback):void");
    }

    public static void b(Map<String, Object> map, boolean z, int i, String str, String str2) throws IOException {
        String str3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("唤端打点：openSuccess = ");
        sb.append(z);
        StringBuilderCache.release(sb);
        int i2 = C1278940jHF.LIZ;
        HashMap map2 = new HashMap(16);
        if (!TextUtils.isEmpty(C21690519nw.LIZ)) {
            map2.put("appkey", C21690519nw.LIZ);
        }
        if (map != null && map.size() > 0) {
            map2.put("param", a("param", map));
        }
        map2.put("from", "lite_nbsdk");
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        map2.put("isSuccess", str3);
        String msg = "";
        if (TextUtils.isEmpty(str)) {
            ErrorEnum errorEnumValueOfCode = ErrorEnum.valueOfCode(i);
            if (!z && errorEnumValueOfCode != null) {
                msg = errorEnumValueOfCode.getMsg();
            }
            map2.put("errorCode", msg);
        } else {
            if (z) {
                str = "";
            }
            map2.put("errorCode", str);
        }
        C21689719no.LIZIZ().getClass();
        C21689719no.LIZ(str2, map2);
    }
}
