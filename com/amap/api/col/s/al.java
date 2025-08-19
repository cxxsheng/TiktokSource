package com.amap.api.col.s;

import O.O;
import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.bytedance.common.profilesdk.ProfileManager;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class al extends a<String, String> {
    public String k;

    @Override // com.amap.api.col.s.a
    public final String a_() {
        return null;
    }

    @Override // com.amap.api.col.s.df
    public final String h() {
        return h.f();
    }

    @Override // com.amap.api.col.s.a, com.amap.api.col.s.df
    public final Map<String, String> e() {
        byte[] bArrA;
        String strC = O.C("&address=", URLEncoder.encode(this.k));
        StringBuffer stringBuffer = new StringBuffer("open_api1");
        stringBuffer.append(this.k);
        stringBuffer.append("@8UbJH6N2szojnTHONAWzB6K7N1kaj7Y0iUMarxac");
        try {
            bArrA = au.a(O.C("channel=open_api&flag=1", strC, "&sign=", bs.a(stringBuffer.toString()).toUpperCase(Locale.US), "&output=json").getBytes("utf-8"), "Yaynpa84IKOfasFx".getBytes("utf-8"));
        } catch (UnsupportedEncodingException e) {
            i.a(e, "ShareUrlSearchHandler", "getParams");
            bArrA = null;
        }
        HashMap map = new HashMap();
        map.put("ent", "2");
        map.put("in", bp.b(bArrA));
        map.put("keyt", "openapi");
        return map;
    }

    @Override // com.amap.api.col.s.a
    public final /* synthetic */ String a(String str) {
        return b(str);
    }

    public static String b(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strA = q.a(jSONObject, "code");
            String strA2 = q.a(jSONObject, "message");
            if (ProfileManager.VERSION.equals(strA)) {
                return q.a(jSONObject, "transfer_url");
            }
            if (!"0".equals(strA)) {
                if (!"2".equals(strA)) {
                    if (!"3".equals(strA)) {
                        if (!"4".equals(strA)) {
                            if ("5".equals(strA)) {
                                throw new AMapException("短串分享认证失败", 0, strA2);
                            }
                            return null;
                        }
                        throw new AMapException("用户签名未通过", 0, strA2);
                    }
                    throw new AMapException("请求参数非法", 0, strA2);
                }
                throw new AMapException("短串请求失败", 0, strA2);
            }
            throw new AMapException("其他未知错误", 0, strA2);
        } catch (JSONException e) {
            i.a(e, "ShareUrlSearchHandler", "paseJSON");
            return null;
        }
    }

    public al(Context context, String str) {
        super(context, str);
        this.k = str;
    }
}
