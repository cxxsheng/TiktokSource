package com.alipay.sdk.tid;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.alipay.sdk.m.s.b;
import com.alipay.sdk.m.t.a;
import com.alipay.sdk.m.u.c;
import com.alipay.sdk.m.u.e;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class TidHelper {
    public static void clearTID(Context context) {
        a.a(context).a();
    }

    public static void a(Context context) {
        if (context == null) {
            return;
        }
        b.d().a(context);
    }

    public static String getIMEI(Context context) {
        a(context);
        return c.b(context).b();
    }

    public static String getIMSI(Context context) {
        a(context);
        return c.b(context).c();
    }

    public static String getVirtualImei(Context context) {
        a(context);
        com.alipay.sdk.m.m.b.b();
        return com.alipay.sdk.m.m.b.f();
    }

    public static String getVirtualImsi(Context context) {
        a(context);
        com.alipay.sdk.m.m.b.b();
        return com.alipay.sdk.m.m.b.g();
    }

    public static synchronized String getTIDValue(Context context) {
        String tid;
        Tid tidLoadOrCreateTID = loadOrCreateTID(context);
        if (Tid.isEmpty(tidLoadOrCreateTID)) {
            tid = "";
        } else {
            tid = tidLoadOrCreateTID.getTid();
        }
        return tid;
    }

    public static Tid loadTID(Context context) {
        a(context);
        Tid tidA = a(context, a.a(context));
        if (tidA == null) {
            e.b("mspl", "load_tid null");
        }
        return tidA;
    }

    public static Tid b(Context context) {
        try {
            com.alipay.sdk.m.p.b bVarA = new com.alipay.sdk.m.q.c().a(com.alipay.sdk.m.s.a.h(), context);
            if (bVarA != null) {
                JSONObject jSONObject = new JSONObject(bVarA.a());
                a aVarA = a.a(context);
                String strOptString = jSONObject.optString("tid");
                String string = jSONObject.getString("client_key");
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(string)) {
                    aVarA.a(strOptString, string);
                }
                return a(context, aVarA);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static Tid loadLocalTid(Context context) {
        a aVarA = a.a(context);
        if (aVarA.h()) {
            return null;
        }
        return new Tid(aVarA.d(), aVarA.c(), aVarA.e().longValue());
    }

    public static synchronized Tid loadOrCreateTID(Context context) {
        e.b("mspl", "load_create_tid");
        a(context);
        Tid tidLoadTID = loadTID(context);
        if (Tid.isEmpty(tidLoadTID)) {
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                return null;
            }
            try {
                tidLoadTID = b(context);
            } catch (Throwable unused) {
            }
        }
        return tidLoadTID;
    }

    public static boolean resetTID(Context context) throws Exception {
        Tid tidB;
        e.b("mspl", "reset_tid");
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            a(context);
            clearTID(context);
            try {
                tidB = b(context);
            } catch (Throwable unused) {
                tidB = null;
            }
            if (Tid.isEmpty(tidB)) {
                return false;
            }
            return true;
        }
        throw new Exception("Must be called on worker thread");
    }

    public static Tid a(Context context, a aVar) {
        if (aVar != null && !aVar.i()) {
            return new Tid(aVar.d(), aVar.c(), aVar.e().longValue());
        }
        return null;
    }
}
