package com.bytedance.android.ec.yata.common.log;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public interface IYataLogInterface {
    void LIZ(Map<String, ? extends Object> map);

    void LIZIZ(String str, Throwable th);

    void LIZJ(JSONObject jSONObject);

    void d(String str, String str2);

    void e(String str, String str2);

    void e(String str, String str2, Throwable th);

    void ensureNotReachHere(Throwable th, String str);

    void i(String str, String str2);

    void v(String str, String str2);

    void w(String str, String str2);
}
