package com.alibaba.alibclinkpartner.simple;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.alibclinkpartner.simple.a.b;
import com.alibaba.alibclinkpartner.simple.data.ALSLSimpleUri;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.AppJumpProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.ta.utdid2.device.UTDevice;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public class AppLinkCenter {
    public String appkey;
    public Context mContext;

    public static class a {
        public static AppLinkCenter a = new AppLinkCenter();
    }

    public AppLinkCenter() {
    }

    private String a(ALSLSimpleUri aLSLSimpleUri, String str) {
        HashMap map = new HashMap();
        StringBuffer stringBuffer = new StringBuffer();
        map.put("h5Url", aLSLSimpleUri.url);
        map.put("backURL", aLSLSimpleUri.backUrl);
        map.put("appkey", this.appkey);
        map.put("appName", b.a(this.mContext));
        map.put("packageName", aLSLSimpleUri.packageName);
        map.put("v", "4.0.0.mini");
        map.put("source", "alsl.mini");
        map.put("action", "ali.open.nav");
        map.put("module", aLSLSimpleUri.module);
        map.put("sdkName", "linkPartner");
        map.put("bc_fl_src", aLSLSimpleUri.bcFlSrc);
        map.put("bootImage", "0");
        Map<String, Object> map2 = aLSLSimpleUri.extraParam;
        if (map2 != null && map2.size() > 0) {
            String str2 = (String) aLSLSimpleUri.extraParam.get("tag");
            String str3 = (String) aLSLSimpleUri.extraParam.get("utdid");
            if (!TextUtils.isEmpty(str2)) {
                map.put("tag", str2);
            }
            if (TextUtils.isEmpty(str3)) {
                map.put("utdid", UTDevice.getUtdid(this.mContext));
            } else {
                map.put("utdid", str3);
            }
            aLSLSimpleUri.extraParam.remove("tag");
            aLSLSimpleUri.extraParam.remove("utdid");
        }
        for (Map.Entry entry : map.entrySet()) {
            if (!TextUtils.isEmpty((CharSequence) entry.getKey()) && !TextUtils.isEmpty((CharSequence) entry.getValue())) {
                try {
                    String strEncode = URLEncoder.encode((String) entry.getKey(), "UTF-8");
                    String strEncode2 = URLEncoder.encode((String) entry.getValue(), "UTF-8");
                    stringBuffer.append(strEncode);
                    stringBuffer.append("=");
                    stringBuffer.append(strEncode2);
                    stringBuffer.append("&");
                } catch (Throwable unused) {
                }
            }
        }
        if (aLSLSimpleUri.extraParam.size() > 0) {
            stringBuffer.append("params=");
            stringBuffer.append(b.a(aLSLSimpleUri.extraParam));
        }
        if (stringBuffer.toString().endsWith("&")) {
            stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        }
        if (str.contains("?")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("&");
            sb.append(stringBuffer.toString());
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("?");
        sb2.append(stringBuffer.toString());
        return StringBuilderCache.release(sb2);
    }

    public static AppLinkCenter instance() {
        return a.a;
    }

    public void init(Context context, String str) {
        this.mContext = context;
        this.appkey = str;
        com.alibaba.alibclinkpartner.simple.a.a.a(context, "smart_link_sp");
    }

    public int openUrl(Context context, ALSLSimpleUri aLSLSimpleUri) {
        if (aLSLSimpleUri == null) {
            return 2001;
        }
        if (!b.a(context, aLSLSimpleUri.packageName)) {
            return 2002;
        }
        String strA = a(aLSLSimpleUri, "tbopen://m.taobao.com/tbopen/index.html");
        com.alibaba.alibclinkpartner.simple.a.a.a(aLSLSimpleUri.packageName, strA);
        Intent intent = new Intent();
        intent.setData(Uri.parse(strA));
        intent.setPackage(aLSLSimpleUri.packageName);
        intent.setAction(aLSLSimpleUri.action);
        intent.setFlags(805339136);
        try {
            AppJumpProxy.startActivity(context, intent, TokenCert.with("bpea-auto_create_com_alibaba_alibclinkpartner_simple_AppLinkCenter_openUrl_android_content_Context_startActivity"));
            return 1001;
        } catch (Exception unused) {
            return 2003;
        }
    }
}
