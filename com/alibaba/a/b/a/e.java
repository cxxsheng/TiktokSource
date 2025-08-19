package com.alibaba.a.b.a;

import android.text.TextUtils;
import com.alibaba.a.b.d.i;
import com.alibaba.a.b.d.s;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class e {
    public static int a() {
        JSONObject jSONObject;
        String strF = a.f();
        if (TextUtils.isEmpty(strF)) {
            return 0;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(strF);
            if (jSONObject2.has("SYSTEM") && (jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "SYSTEM")) != null && jSONObject.has("cdb")) {
                return JSONObjectProtectorUtils.getInt(jSONObject, "cdb");
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("SYSTEM")) {
                i.a("SystemConfig", "server system config ", str);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("SYSTEM");
                if (jSONObjectOptJSONObject != null) {
                    try {
                        if (jSONObjectOptJSONObject.has("bg_interval")) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(JSONObjectProtectorUtils.getInt(jSONObjectOptJSONObject, "bg_interval"));
                            sb.append("");
                            a.c(StringBuilderCache.release(sb));
                        }
                    } catch (Throwable unused) {
                    }
                    try {
                        if (jSONObjectOptJSONObject.has("fg_interval")) {
                            a.d(JSONObjectProtectorUtils.getInt(jSONObjectOptJSONObject, "fg_interval") + "");
                        }
                    } catch (Throwable unused2) {
                    }
                    i.a("SystemConfig", "UTDC.bSendToNewLogStore:", Boolean.valueOf(com.alibaba.a.b.a.h));
                    i.a("SystemConfig", "Config.BACKGROUND_PERIOD:", Long.valueOf(a.e()));
                    i.a("SystemConfig", "Config.FOREGROUND_PERIOD:", Long.valueOf(a.d()));
                    try {
                        if (jSONObjectOptJSONObject.has("discard")) {
                            int i = JSONObjectProtectorUtils.getInt(jSONObjectOptJSONObject, "discard");
                            if (i == 1) {
                                a.c = true;
                                com.alibaba.a.b.g.a.a().d();
                            } else if (i == 0) {
                                a.c = false;
                                com.alibaba.a.b.g.a.a().b();
                            }
                        } else if (a.c) {
                            a.c = false;
                            com.alibaba.a.b.g.a.a().b();
                        }
                    } catch (Throwable unused3) {
                    }
                    try {
                        if (!jSONObjectOptJSONObject.has("cdb") || JSONObjectProtectorUtils.getInt(jSONObjectOptJSONObject, "cdb") <= a()) {
                            return;
                        }
                        s.a().a(new Runnable() { // from class: com.alibaba.a.b.a.e.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                com.alibaba.a.b.c.c.a().c();
                            }
                        });
                    } catch (Throwable unused4) {
                    }
                }
            }
        } catch (Throwable th) {
            i.a("SystemConfig", "updateconfig", th);
        }
    }
}
