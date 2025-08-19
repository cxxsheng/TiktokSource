package com.alibaba.a.a.b;

import android.content.Context;
import com.GlobalProxyLancet;
import com.alibaba.a.a.a.f;
import com.alibaba.a.a.a.h;
import com.alibaba.a.a.c.d;
import com.alibaba.a.a.c.e;
import com.alibaba.a.a.f.c;
import com.coremedia.iso.boxes.MetaBox;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class b {
    public static void a(Context context, Throwable th) {
        if (th != null) {
            try {
                h hVar = (h) com.alibaba.a.a.c.a.a().a(h.class, new Object[0]);
                f fVar = f.ALARM;
                hVar.b = fVar.a();
                HashMap map = new HashMap();
                map.put(MetaBox.TYPE, com.alibaba.a.a.f.a());
                d dVar = (d) com.alibaba.a.a.c.a.a().a(d.class, new Object[0]);
                dVar.put(b(context, th));
                map.put("data", dVar);
                hVar.f.put(fVar.d(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)));
                hVar.c = "APPMONITOR";
                hVar.d = "sdk-exception";
                c.a(hVar);
                com.alibaba.a.a.c.a.a().a((com.alibaba.a.a.c.a) dVar);
            } catch (Throwable th2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            }
        }
    }

    public static void a(Throwable th) {
        a(null, th);
    }

    public static String b(Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append(th.getClass().getName());
        StackTraceElement[] stackTrace = th.getStackTrace();
        if (stackTrace != null) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                sb.append(stackTraceElement.toString());
            }
        }
        String string = sb.toString();
        return com.alibaba.a.a.f.b.b(string) ? th.toString() : string;
    }

    public static JSONObject b(Context context, Throwable th) throws JSONException {
        JSONObject jSONObject = (JSONObject) com.alibaba.a.a.c.a.a().a(e.class, new Object[0]);
        if (context != null) {
            try {
                jSONObject.put("pname", com.alibaba.a.b.d.b.b(context));
            } catch (Exception unused) {
            }
        }
        jSONObject.put("page", "APPMONITOR");
        jSONObject.put("monitorPoint", "sdk-exception");
        jSONObject.put("arg", th.getClass().getSimpleName());
        jSONObject.put("successCount", 0);
        jSONObject.put("failCount", 1);
        ArrayList arrayList = new ArrayList();
        String strB = b(th);
        if (strB != null) {
            JSONObject jSONObject2 = (JSONObject) com.alibaba.a.a.c.a.a().a(e.class, new Object[0]);
            jSONObject2.put("errorCode", strB);
            jSONObject2.put("errorCount", 1);
            arrayList.add(jSONObject2);
        }
        jSONObject.put("errors", arrayList);
        return jSONObject;
    }
}
