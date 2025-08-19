package com.byted.cast.common.pin;

import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.byted.cast.common.Logger;
import com.byted.cast.common.UrlUtils;
import com.byted.cast.common.api.IHttpNetWork;
import com.byted.cast.common.api.Response;
import com.byted.cast.common.bean.SinkInfoBean;
import com.byted.cast.common.crypto.CryptoUtil;
import com.byted.cast.common.network.DefaultHttpNetWork;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class QRPinNetWork {
    public final IHttpNetWork httpNetWork;
    public final String TAG = "QRPinNetWork";
    public final String ACTION_UPLOAD_RESOURCE = "UploadResource";
    public final String ACTION_DOWNLOAD_RESOURCE = "DownloadResource";
    public final String mSplit = "_0_";
    public String tokenAndTime = "_0_0";
    public boolean isBoe;
    public String hostName = UrlUtils.getQRDataDomain(this.isBoe);
    public String tokenHost = UrlUtils.getQRTokenDomain(this.isBoe);

    public QRPinNetWork() {
        DefaultHttpNetWork defaultHttpNetWork = new DefaultHttpNetWork();
        this.httpNetWork = defaultHttpNetWork;
        if (defaultHttpNetWork instanceof DefaultHttpNetWork) {
            defaultHttpNetWork.setTimeOut(5000);
        }
    }

    public QRPinNetWork(IHttpNetWork iHttpNetWork) {
        iHttpNetWork = iHttpNetWork == null ? new DefaultHttpNetWork() : iHttpNetWork;
        this.httpNetWork = iHttpNetWork;
        if (iHttpNetWork instanceof DefaultHttpNetWork) {
            ((DefaultHttpNetWork) iHttpNetWork).setTimeOut(5000);
        }
    }

    private String doRequestTokenAndHostName(String str) {
        JSONObject jSONObjectOptJSONObject;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doRequestToken tokenHost:");
        sb.append(this.tokenHost);
        sb.append(", action:");
        sb.append(str);
        Logger.d("QRPinNetWork", StringBuilderCache.release(sb));
        String[] strArrSplit = this.tokenAndTime.split("_0_");
        if (strArrSplit.length == 2 && System.currentTimeMillis() - Long.parseLong(strArrSplit[1]) <= 840000) {
            return strArrSplit[0];
        }
        try {
            String strBase64Encode = CryptoUtil.base64Encode(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("action", str)));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MiPushMessage.KEY_CONTENT, strBase64Encode);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            HashMap map = new HashMap();
            map.put("Content-Type", "application/json");
            Response responseDoPost = this.httpNetWork.doPost(this.tokenHost, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, map);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("response : ");
            sb2.append(responseDoPost);
            Logger.d("QRPinNetWork", StringBuilderCache.release(sb2));
            if (responseDoPost != null && responseDoPost.code == 200) {
                JSONObject jSONObject2 = new JSONObject(responseDoPost.body);
                if (jSONObject2.optInt("status_code") == 0 && (jSONObjectOptJSONObject = jSONObject2.optJSONObject("data")) != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("token");
                    String strOptString2 = jSONObjectOptJSONObject.optString("url");
                    if (!TextUtils.isEmpty(strOptString2)) {
                        this.hostName = strOptString2;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strOptString);
                    sb3.append("_0_");
                    sb3.append(System.currentTimeMillis());
                    this.tokenAndTime = StringBuilderCache.release(sb3);
                    return strOptString;
                }
                return "";
            }
            return "";
        } catch (Throwable th) {
            Logger.e("QRPinNetWork", th.toString());
            return "";
        }
    }

    public synchronized String uploadLinkInfo(SinkInfoBean sinkInfoBean) {
        JSONObject jSONObjectOptJSONObject;
        String strEncodeToString = Base64.encodeToString(GsonProtectorUtils.toJson(new Gson(), sinkInfoBean).getBytes(), 2);
        int i = 0;
        Response responseDoPost = null;
        do {
            i++;
            try {
                String strDoRequestTokenAndHostName = doRequestTokenAndHostName("UploadResource");
                if (!TextUtils.isEmpty(strDoRequestTokenAndHostName)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.hostName);
                    sb.append("?");
                    sb.append(strDoRequestTokenAndHostName);
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("uploadLinkInfo url : ");
                    sb2.append(strRelease);
                    Logger.i("QRPinNetWork", StringBuilderCache.release(sb2));
                    IHttpNetWork iHttpNetWork = this.httpNetWork;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("{ \"data\":\"");
                    sb3.append(strEncodeToString);
                    sb3.append("\"}");
                    responseDoPost = iHttpNetWork.doPost(strRelease, StringBuilderCache.release(sb3), Collections.emptyMap());
                }
            } catch (Exception e) {
                try {
                    e.printStackTrace();
                } catch (Exception e2) {
                    Logger.e("QRPinNetWork", e2.toString());
                }
            }
            if (responseDoPost != null) {
                break;
            }
        } while (i <= 3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("uploadLinkInfo response : ");
        sb4.append(responseDoPost);
        Logger.i("QRPinNetWork", StringBuilderCache.release(sb4));
        if (responseDoPost != null && responseDoPost.code == 200 && (jSONObjectOptJSONObject = new JSONObject(responseDoPost.body).optJSONObject("Result")) != null) {
            return jSONObjectOptJSONObject.optString("Number");
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x009e, code lost:
    
        r1 = new org.json.JSONObject(r3.body).optJSONObject("Result");
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00ab, code lost:
    
        if (r1 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00ad, code lost:
    
        r3 = new java.lang.String(android.util.Base64.decode(r1.optString("Data"), 2));
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("getLinkInfoByContent data : ");
        r1.append(r3);
        com.byted.cast.common.Logger.i("QRPinNetWork", com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00e0, code lost:
    
        return (com.byted.cast.common.bean.SinkInfoBean) new com.google.gson.Gson().fromJson(r3, com.byted.cast.common.bean.SinkInfoBean.class);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized com.byted.cast.common.bean.SinkInfoBean getLinkInfoByContent(java.lang.String r7, com.byted.cast.common.config.Config r8) {
        /*
            r6 = this;
            monitor-enter(r6)
            java.lang.String r0 = "DownloadResource"
            java.lang.String r4 = r6.doRequestTokenAndHostName(r0)     // Catch: java.lang.Throwable -> Lee
            java.lang.String r3 = ""
            java.lang.String r2 = "QRPinNetWork"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lee
            java.lang.String r0 = "getLinkInfoByContent, config = "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lee
            r1.append(r8)     // Catch: java.lang.Throwable -> Lee
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lee
            com.byted.cast.common.Logger.d(r2, r0)     // Catch: java.lang.Throwable -> Lee
            if (r8 == 0) goto L3a
            java.lang.String r2 = r8.getProjectId()     // Catch: java.lang.Throwable -> Lee
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> Lee
            if (r0 != 0) goto L3a
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lee
            java.lang.String r0 = "&ProjectID="
            r1.append(r0)     // Catch: java.lang.Throwable -> Lee
            r1.append(r2)     // Catch: java.lang.Throwable -> Lee
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lee
        L3a:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lee
            java.lang.String r0 = r6.hostName     // Catch: java.lang.Throwable -> Lee
            r1.append(r0)     // Catch: java.lang.Throwable -> Lee
            java.lang.String r0 = "?"
            r1.append(r0)     // Catch: java.lang.Throwable -> Lee
            r1.append(r4)     // Catch: java.lang.Throwable -> Lee
            java.lang.String r0 = "&Number="
            r1.append(r0)     // Catch: java.lang.Throwable -> Lee
            r1.append(r7)     // Catch: java.lang.Throwable -> Lee
            r1.append(r3)     // Catch: java.lang.Throwable -> Lee
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lee
            java.lang.String r2 = "QRPinNetWork"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lee
            java.lang.String r0 = "getLinkInfoByContent url : "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lee
            r1.append(r5)     // Catch: java.lang.Throwable -> Lee
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lee
            com.byted.cast.common.Logger.i(r2, r0)     // Catch: java.lang.Throwable -> Lee
            r4 = 0
        L70:
            com.byted.cast.common.api.IHttpNetWork r2 = r6.httpNetWork     // Catch: java.lang.Exception -> Le1 java.lang.Throwable -> Lee
            java.lang.String r1 = ""
            java.util.Map r0 = java.util.Collections.emptyMap()     // Catch: java.lang.Exception -> Le1 java.lang.Throwable -> Lee
            com.byted.cast.common.api.Response r3 = r2.doPost(r5, r1, r0)     // Catch: java.lang.Exception -> Le1 java.lang.Throwable -> Lee
            java.lang.String r2 = "QRPinNetWork"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Le1 java.lang.Throwable -> Lee
            java.lang.String r0 = "getLinkInfoByContent response : "
            r1.append(r0)     // Catch: java.lang.Exception -> Le1 java.lang.Throwable -> Lee
            r1.append(r3)     // Catch: java.lang.Exception -> Le1 java.lang.Throwable -> Lee
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> Le1 java.lang.Throwable -> Lee
            com.byted.cast.common.Logger.i(r2, r0)     // Catch: java.lang.Exception -> Le1 java.lang.Throwable -> Lee
            int r4 = r4 + 1
            int r2 = r3.code     // Catch: java.lang.Exception -> Le1 java.lang.Throwable -> Lee
            r1 = 200(0xc8, float:2.8E-43)
            if (r2 == r1) goto L9e
            r0 = 3
            if (r4 <= r0) goto L70
            if (r2 != r1) goto Leb
        L9e:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> Le1 java.lang.Throwable -> Lee
            java.lang.String r0 = r3.body     // Catch: java.lang.Exception -> Le1 java.lang.Throwable -> Lee
            r1.<init>(r0)     // Catch: java.lang.Exception -> Le1 java.lang.Throwable -> Lee
            java.lang.String r0 = "Result"
            org.json.JSONObject r1 = r1.optJSONObject(r0)     // Catch: java.lang.Exception -> Le1 java.lang.Throwable -> Lee
            if (r1 == 0) goto Leb
            java.lang.String r0 = "Data"
            java.lang.String r1 = r1.optString(r0)     // Catch: java.lang.Exception -> Le1 java.lang.Throwable -> Lee
            java.lang.String r3 = new java.lang.String     // Catch: java.lang.Exception -> Le1 java.lang.Throwable -> Lee
            r0 = 2
            byte[] r0 = android.util.Base64.decode(r1, r0)     // Catch: java.lang.Exception -> Le1 java.lang.Throwable -> Lee
            r3.<init>(r0)     // Catch: java.lang.Exception -> Le1 java.lang.Throwable -> Lee
            java.lang.String r2 = "QRPinNetWork"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Le1 java.lang.Throwable -> Lee
            java.lang.String r0 = "getLinkInfoByContent data : "
            r1.append(r0)     // Catch: java.lang.Exception -> Le1 java.lang.Throwable -> Lee
            r1.append(r3)     // Catch: java.lang.Exception -> Le1 java.lang.Throwable -> Lee
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> Le1 java.lang.Throwable -> Lee
            com.byted.cast.common.Logger.i(r2, r0)     // Catch: java.lang.Exception -> Le1 java.lang.Throwable -> Lee
            com.google.gson.Gson r1 = new com.google.gson.Gson     // Catch: java.lang.Exception -> Le1 java.lang.Throwable -> Lee
            r1.<init>()     // Catch: java.lang.Exception -> Le1 java.lang.Throwable -> Lee
            java.lang.Class<com.byted.cast.common.bean.SinkInfoBean> r0 = com.byted.cast.common.bean.SinkInfoBean.class
            java.lang.Object r0 = r1.fromJson(r3, r0)     // Catch: java.lang.Exception -> Le1 java.lang.Throwable -> Lee
            com.byted.cast.common.bean.SinkInfoBean r0 = (com.byted.cast.common.bean.SinkInfoBean) r0     // Catch: java.lang.Exception -> Le1 java.lang.Throwable -> Lee
            monitor-exit(r6)
            return r0
        Le1:
            r0 = move-exception
            java.lang.String r1 = "QRPinNetWork"
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lee
            com.byted.cast.common.Logger.e(r1, r0)     // Catch: java.lang.Throwable -> Lee
        Leb:
            monitor-exit(r6)
            r0 = 0
            return r0
        Lee:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.cast.common.pin.QRPinNetWork.getLinkInfoByContent(java.lang.String, com.byted.cast.common.config.Config):com.byted.cast.common.bean.SinkInfoBean");
    }
}
