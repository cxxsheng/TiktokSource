package cn.com.chinatelecom.account.api.e;

import android.content.Context;
import cn.com.chinatelecom.account.api.CtAuth;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class f {
    public static final String a = "f";
    public static int b = 0;
    public static Map<String, e> c = new HashMap();
    public static List<e> d = new ArrayList();
    public static e e = null;

    public static synchronized e a(String str) {
        e eVar;
        try {
            if (!c.containsKey(str) || (eVar = c.get(str)) == null) {
                eVar = new e(str);
                c.put(str, eVar);
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return new e(str);
        }
        return eVar;
    }

    public static void a(Context context, String str) {
        cn.com.chinatelecom.account.a.c.a(context, str);
    }

    public static synchronized void a(String str, JSONObject jSONObject, String str2) {
        try {
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (c.containsKey(str)) {
            c.get(str).g(str2);
            return;
        }
        if (d.size() > 0) {
            for (e eVar : d) {
                if (eVar.a() != null && eVar.a().equals(str) && jSONObject != null) {
                    jSONObject.remove("data");
                    eVar.g(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    eVar.g(str2);
                }
            }
        }
    }

    public static void b(Context context) {
        if (context == null) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            synchronized (f.class) {
                e eVar = e;
                if (eVar != null) {
                    arrayList.add(eVar.toString());
                    e = null;
                }
                Iterator<e> it = d.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().toString());
                }
                b = 0;
                d.clear();
            }
            if (arrayList.isEmpty()) {
                return;
            }
            cn.com.chinatelecom.account.a.c.a(context, arrayList);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static synchronized void b(String str) {
        try {
            if (c.containsKey(str)) {
                e eVar = c.get(str);
                e = eVar;
                eVar.b();
                c.remove(str);
            }
        } finally {
        }
    }

    public static void b(String str, JSONObject jSONObject, String str2) {
        try {
            int iOptInt = jSONObject.optInt("result");
            String strOptString = jSONObject.optString("msg");
            if (iOptInt == 0) {
                e eVarA = a(str);
                eVarA.a(iOptInt);
                eVarA.e(strOptString);
            } else {
                e eVarA2 = a(str);
                eVarA2.a(iOptInt);
                eVarA2.e(strOptString);
                eVarA2.d(str2);
            }
        } catch (Exception e2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public static void c(String str) {
        try {
            synchronized (f.class) {
                if (c.containsKey(str)) {
                    e eVar = c.get(str);
                    eVar.b();
                    d.add(eVar);
                    c.remove(str);
                }
                if (b == 1 || d.isEmpty()) {
                    return;
                }
                b = 1;
                new PthreadTimer("count/api/e/f").schedule(new TransmitTimerTask() { // from class: cn.com.chinatelecom.account.api.e.f.1
                    public CallbackRunnable _d_p;

                    public void cn_com_chinatelecom_account_api_e_f$1_fork_by_async_run() {
                        f.b(CtAuth.mContext);
                    }

                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        try {
                            StackCarrier.replay(this);
                            cn_com_chinatelecom_account_api_e_f$1_fork_by_async_run();
                        } finally {
                            StackCarrier.restore(this);
                        }
                    }
                }, 8000L);
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
