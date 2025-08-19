package com.alipay.sdk.m.j;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.alipay.sdk.m.m.a;
import com.alipay.sdk.m.u.n;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.AppJumpProxy;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class d {
    public static a b;

    public interface a {
        void a(boolean z, JSONObject jSONObject, String str);
    }

    public static boolean a(com.alipay.sdk.m.s.a aVar, Context context) {
        return n.a(aVar, context, (List<a.b>) Collections.singletonList(new a.b("com.taobao.taobao", 0, "")), false);
    }

    public static boolean a(com.alipay.sdk.m.s.a aVar, int i, int i2, Intent intent) {
        if (i != 1010 || intent == null) {
            return false;
        }
        a aVar2 = b;
        if (aVar2 == null) {
            return true;
        }
        b = null;
        if (i2 != -1) {
            if (i2 != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(i2);
                com.alipay.sdk.m.k.a.b(aVar, "biz", "TbUnknown", StringBuilderCache.release(sb));
                return true;
            }
            com.alipay.sdk.m.k.a.a(aVar, "biz", "TbCancel", intent.toUri(1));
            aVar2.a(false, null, "CANCELED");
            return true;
        }
        com.alipay.sdk.m.k.a.a(aVar, "biz", "TbOk", intent.toUri(1));
        aVar2.a(true, n.a(intent), "OK");
        return true;
    }

    public static boolean a(com.alipay.sdk.m.s.a aVar, Activity activity, int i, String str, String str2, a aVar2) {
        try {
            com.alipay.sdk.m.k.a.a(aVar, "biz", "TbStart");
            AppJumpProxy.startActivityForResult(activity, new Intent(str2, Uri.parse(str)), i, TokenCert.with("bpea-auto_create_com_alipay_sdk_m_j_d_a_android_app_Activity_startActivityForResult"));
            b = aVar2;
            return true;
        } catch (Throwable th) {
            aVar2.a(false, null, "UNKNOWN_ERROR");
            com.alipay.sdk.m.k.a.a(aVar, "biz", "TbActFail", th);
            return false;
        }
    }
}
