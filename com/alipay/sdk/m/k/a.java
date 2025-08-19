package com.alipay.sdk.m.k;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.m.u.j;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;

/* loaded from: classes21.dex */
public class a {

    /* renamed from: com.alipay.sdk.m.k.a$a, reason: collision with other inner class name */
    public static final class C0021a {

        /* renamed from: com.alipay.sdk.m.k.a$a$a, reason: collision with other inner class name */
        public static final class C0022a {
            public final LinkedHashMap<String, String> a = new LinkedHashMap<>();

            public C0022a() {
            }

            public String a() {
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (Map.Entry<String, String> entry : this.a.entrySet()) {
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(entry.getKey()).put(entry.getValue());
                        jSONArray.put(jSONArray2);
                    }
                    return jSONArray.toString();
                } catch (Throwable th) {
                    com.alipay.sdk.m.u.e.a(th);
                    return new JSONArray().toString();
                }
            }

            public C0022a(String str) {
                try {
                    JSONArray jSONArray = new JSONArray(str);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                        this.a.put(jSONArray2.getString(0), jSONArray2.getString(1));
                    }
                } catch (Throwable th) {
                    com.alipay.sdk.m.u.e.a(th);
                }
            }
        }

        public static synchronized C0022a a(Context context) {
            try {
                String strA = j.a(null, context, "alipay_cashier_statistic_record", null);
                if (TextUtils.isEmpty(strA)) {
                    return new C0022a();
                }
                return new C0022a(strA);
            } catch (Throwable th) {
                com.alipay.sdk.m.u.e.a(th);
                return new C0022a();
            }
        }

        public static synchronized String b(Context context) {
            com.alipay.sdk.m.u.e.b("RecordPref", "stat peek");
            if (context == null) {
                return null;
            }
            C0022a c0022aA = a(context);
            if (c0022aA.a.isEmpty()) {
                return null;
            }
            try {
                return c0022aA.a.entrySet().iterator().next().getValue();
            } catch (Throwable th) {
                com.alipay.sdk.m.u.e.a(th);
                return null;
            }
        }

        public static synchronized void a(Context context, C0022a c0022a) {
            if (c0022a == null) {
                try {
                    c0022a = new C0022a();
                } catch (Throwable th) {
                    com.alipay.sdk.m.u.e.a(th);
                }
            }
            j.b(null, context, "alipay_cashier_statistic_record", c0022a.a());
        }

        public static synchronized int a(Context context, String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stat remove ");
            sb.append(str);
            com.alipay.sdk.m.u.e.b("RecordPref", StringBuilderCache.release(sb));
            if (context == null || TextUtils.isEmpty(str)) {
                return 0;
            }
            C0022a c0022aA = a(context);
            if (c0022aA.a.isEmpty()) {
                return 0;
            }
            try {
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, String> entry : c0022aA.a.entrySet()) {
                    if (str.equals(entry.getValue())) {
                        arrayList.add(entry.getKey());
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    c0022aA.a.remove((String) it.next());
                }
                a(context, c0022aA);
                return arrayList.size();
            } catch (Throwable th) {
                com.alipay.sdk.m.u.e.a(th);
                int size = c0022aA.a.size();
                a(context, new C0022a());
                return size;
            }
        }

        public static synchronized String a(Context context, String str, String str2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stat append ");
            sb.append(str2);
            sb.append(" , ");
            sb.append(str);
            com.alipay.sdk.m.u.e.b("RecordPref", StringBuilderCache.release(sb));
            if (context != null && !TextUtils.isEmpty(str)) {
                if (TextUtils.isEmpty(str2)) {
                    str2 = UUID.randomUUID().toString();
                }
                C0022a c0022aA = a(context);
                if (c0022aA.a.size() > 20) {
                    c0022aA.a.clear();
                }
                c0022aA.a.put(str2, str);
                a(context, c0022aA);
                return str2;
            }
            return null;
        }
    }

    public static final class b {

        /* renamed from: com.alipay.sdk.m.k.a$b$a, reason: collision with other inner class name */
        public static class RunnableC0023a implements Runnable {
            public CallbackRunnable _d_p;
            public final /* synthetic */ String a;
            public final /* synthetic */ Context b;

            @Override // java.lang.Runnable
            public void run() {
                if (!TextUtils.isEmpty(this.a) && !b.b(this.b, this.a)) {
                    return;
                }
                int i = 0;
                do {
                    String strB = C0021a.b(this.b);
                    if (!TextUtils.isEmpty(strB) && b.b(this.b, strB)) {
                        i++;
                    } else {
                        return;
                    }
                } while (i < 4);
            }

            public RunnableC0023a(String str, Context context) {
                this.a = str;
                this.b = context;
            }
        }

        public static synchronized void a(Context context) {
            a(context, null, null);
        }

        public static synchronized boolean b(Context context, String str) {
            com.alipay.sdk.m.p.e eVar;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stat sub ");
            sb.append(str);
            com.alipay.sdk.m.u.e.b("mspl", StringBuilderCache.release(sb));
            if (com.alipay.sdk.m.m.a.D().e()) {
                eVar = new com.alipay.sdk.m.q.d();
            } else {
                eVar = new com.alipay.sdk.m.q.e();
            }
            try {
                if (eVar.a((com.alipay.sdk.m.s.a) null, context, str) == null) {
                    return false;
                }
                C0021a.a(context, str);
                return true;
            } catch (Throwable th) {
                com.alipay.sdk.m.u.e.a(th);
                return false;
            }
        }

        public static synchronized void a(Context context, String str, String str2) {
            if (context == null) {
                return;
            }
            if (!TextUtils.isEmpty(str)) {
                C0021a.a(context, str, str2);
            }
            ThreadMethodProxy.start(new TransmitThread(new RunnableC0023a(str, context)));
        }

        public static synchronized void a(Context context, com.alipay.sdk.m.k.b bVar, String str, String str2) {
            if (context != null && bVar != null && str != null) {
                a(context, bVar.a(str), str2);
            }
        }
    }

    public static final class c {
        public static synchronized long a(Context context) {
            return d.a(context, "alipay_cashier_ap_seq_v");
        }
    }

    public static final class e {
        public static synchronized long a(Context context) {
            return d.a(context, "alipay_cashier_statistic_v");
        }
    }

    public static synchronized void a(Context context) {
        b.a(context);
    }

    public static final class d {
        public static synchronized long a(Context context, String str) {
            long j;
            long j2;
            String strA;
            try {
                strA = j.a(null, context, str, null);
            } catch (Throwable unused) {
            }
            if (!TextUtils.isEmpty(strA)) {
                j = Long.parseLong(strA);
            } else {
                j = 0;
            }
            j2 = j + 1;
            try {
                j.b(null, context, str, Long.toString(j2));
            } catch (Throwable unused2) {
            }
            return j2;
        }
    }

    public static void a(com.alipay.sdk.m.s.a aVar, String str, String str2) {
        if (aVar == null) {
            return;
        }
        aVar.l.a(str, str2);
    }

    public static void a(com.alipay.sdk.m.s.a aVar, String str, Throwable th) {
        if (aVar != null && th != null) {
            aVar.l.a(str, th.getClass().getSimpleName(), th);
        }
    }

    public static void b(com.alipay.sdk.m.s.a aVar, String str, String str2, String str3) {
        if (aVar == null) {
            return;
        }
        aVar.l.b(str, str2, str3);
    }

    public static void a(com.alipay.sdk.m.s.a aVar, String str, String str2, String str3) {
        if (aVar == null) {
            return;
        }
        aVar.l.a(str, str2, str3);
    }

    public static synchronized void b(Context context, com.alipay.sdk.m.s.a aVar, String str, String str2) {
        if (context != null && aVar != null) {
            b.a(context, aVar.l, str, str2);
        }
    }

    public static void a(com.alipay.sdk.m.s.a aVar, String str, String str2, Throwable th) {
        if (aVar == null) {
            return;
        }
        aVar.l.a(str, str2, th);
    }

    public static synchronized void a(Context context, com.alipay.sdk.m.s.a aVar, String str, String str2) {
        if (context != null && aVar != null) {
            try {
                C0021a.a(context, aVar.l.a(str), str2);
            } catch (Throwable th) {
                com.alipay.sdk.m.u.e.a(th);
            }
        }
    }

    public static void a(com.alipay.sdk.m.s.a aVar, String str, String str2, Throwable th, String str3) {
        if (aVar == null) {
            return;
        }
        aVar.l.a(str, str2, th, str3);
    }
}
