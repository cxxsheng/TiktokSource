package com.alipay.sdk.m.m;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.alipay.sdk.m.u.e;
import com.alipay.sdk.m.u.j;
import com.alipay.sdk.m.u.n;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class a {
    public static a K0;
    public JSONObject A;
    public int a = 10000;
    public boolean b = false;
    public String c = "https://h5.m.taobao.com/mlapp/olist.html";
    public int d = 10;
    public boolean e = false;
    public boolean f = true;
    public boolean g = false;
    public boolean h = false;
    public boolean i = false;
    public boolean j = true;
    public boolean k = true;
    public String l = "";

    /* renamed from: m, reason: collision with root package name */
    public boolean f5137m = false;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public boolean q = true;
    public String r = "";
    public String s = "";

    /* renamed from: t, reason: collision with root package name */
    public boolean f5138t = false;
    public boolean u = false;
    public boolean v = false;
    public boolean w = false;
    public boolean x = false;
    public int y = 1000;
    public boolean z = false;
    public boolean B = true;
    public List<b> C = null;
    public int D = -1;

    private int C() {
        return this.y;
    }

    public boolean A() {
        return this.x;
    }

    public boolean B() {
        return this.p;
    }

    public JSONObject a() {
        return this.A;
    }

    public boolean b() {
        return this.f5137m;
    }

    public String c() {
        return this.s;
    }

    public int d() {
        return this.d;
    }

    public boolean e() {
        return this.i;
    }

    public boolean f() {
        return this.j;
    }

    public String g() {
        return this.l;
    }

    public boolean h() {
        return this.f;
    }

    public boolean i() {
        return this.e;
    }

    public String j() {
        return this.r;
    }

    public List<b> l() {
        return this.C;
    }

    public boolean m() {
        return this.k;
    }

    public boolean n() {
        return this.n;
    }

    public boolean o() {
        return this.w;
    }

    public boolean p() {
        return this.o;
    }

    public boolean q() {
        return this.f5138t;
    }

    public String r() {
        return this.c;
    }

    public boolean s() {
        return this.q;
    }

    public boolean u() {
        return this.v;
    }

    public boolean v() {
        return this.z;
    }

    public boolean w() {
        return this.u;
    }

    public boolean x() {
        return this.B;
    }

    public boolean y() {
        return this.b;
    }

    public boolean z() {
        return this.g;
    }

    public static final class b {
        public final String a;
        public final int b;
        public final String c;

        public String toString() {
            return String.valueOf(a(this));
        }

        public static b a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            return new b(jSONObject.optString("pn"), jSONObject.optInt("v", 0), jSONObject.optString("pk"));
        }

        public static List<b> a(JSONArray jSONArray) {
            if (jSONArray == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                b bVarA = a(jSONArray.optJSONObject(i));
                if (bVarA != null) {
                    arrayList.add(bVarA);
                }
            }
            return arrayList;
        }

        public static JSONObject a(b bVar) throws JSONException {
            if (bVar == null) {
                return null;
            }
            try {
                return new JSONObject().put("pn", bVar.a).put("v", bVar.b).put("pk", bVar.c);
            } catch (JSONException e) {
                e.a(e);
                return null;
            }
        }

        public static JSONArray a(List<b> list) {
            if (list == null) {
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            Iterator<b> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(a(it.next()));
            }
            return jSONArray;
        }

        public b(String str, int i, String str2) {
            this.a = str;
            this.b = i;
            this.c = str2;
        }
    }

    public static a D() {
        if (K0 == null) {
            a aVar = new a();
            K0 = aVar;
            aVar.t();
        }
        return K0;
    }

    public int k() {
        int i = this.a;
        if (i >= 1000 && i <= 20000) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("time = ");
            sb.append(this.a);
            e.b("DynCon", StringBuilderCache.release(sb));
            return this.a;
        }
        e.b("DynCon", "time(def) = 10000");
        return 10000;
    }

    public void t() {
        Context contextB = com.alipay.sdk.m.s.b.d().b();
        String strA = j.a(com.alipay.sdk.m.s.a.h(), contextB, "alipay_cashier_dynamic_config", null);
        try {
            this.D = Integer.parseInt(j.a(com.alipay.sdk.m.s.a.h(), contextB, "utdid_factor", GeckoXAdapter.INVALID_BUCKET_ID));
        } catch (Exception unused) {
        }
        a(strA);
    }

    /* renamed from: com.alipay.sdk.m.m.a$a, reason: collision with other inner class name */
    public class RunnableC0027a implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ com.alipay.sdk.m.s.a a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ int d;

        @Override // java.lang.Runnable
        public void run() {
            try {
                com.alipay.sdk.m.p.b bVarA = new com.alipay.sdk.m.q.b().a(this.a, this.b);
                if (bVarA == null) {
                    return;
                }
                a.this.a(this.a, bVarA.a());
                a.this.a(com.alipay.sdk.m.s.a.h());
                com.alipay.sdk.m.s.a aVar = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("offcfg|");
                sb.append(this.c);
                sb.append("|");
                sb.append(this.d);
                com.alipay.sdk.m.k.a.a(aVar, "biz", StringBuilderCache.release(sb));
            } catch (Throwable th) {
                e.a(th);
            }
        }

        public RunnableC0027a(com.alipay.sdk.m.s.a aVar, Context context, boolean z, int i) {
            this.a = aVar;
            this.b = context;
            this.c = z;
            this.d = i;
        }
    }

    private JSONObject E() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("timeout", k());
        jSONObject.put("h5_port_degrade", y());
        jSONObject.put("tbreturl", r());
        jSONObject.put("configQueryInterval", d());
        jSONObject.put("launchAppSwitch", b.a(l()));
        jSONObject.put("scheme_pay_2", i());
        jSONObject.put("intercept_batch", h());
        jSONObject.put("deg_log_mcgw", e());
        jSONObject.put("deg_start_srv_first", f());
        jSONObject.put("prev_jump_dual", m());
        jSONObject.put("use_sc_only", g());
        jSONObject.put("bind_use_imp", b());
        jSONObject.put("retry_bnd_once", n());
        jSONObject.put("skip_trans", p());
        jSONObject.put("start_trans", B());
        jSONObject.put("up_before_pay", s());
        jSONObject.put("use_sc_lck_a", o());
        jSONObject.put("lck_k", j());
        jSONObject.put("bind_with_startActivity", c());
        jSONObject.put("startActivity_InsteadOf_Scheme", q());
        jSONObject.put("retry_aidl_activity_not_start", A());
        jSONObject.put("cfg_max_time", C());
        jSONObject.put("get_oa_id", x());
        jSONObject.put("notifyFailApp", v());
        jSONObject.put("enableStartActivityFallback", w());
        jSONObject.put("enableBindExFallback", u());
        jSONObject.put("startactivity_in_ui_thread", z());
        jSONObject.put("ap_args", a());
        return jSONObject;
    }

    public void a(boolean z) {
        this.h = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.alipay.sdk.m.s.a aVar) {
        try {
            JSONObject jSONObjectE = E();
            j.b(aVar, com.alipay.sdk.m.s.b.d().b(), "alipay_cashier_dynamic_config", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectE));
        } catch (Exception e) {
            e.a(e);
        }
    }

    private void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            a(new JSONObject(str));
        } catch (Throwable th) {
            e.a(th);
        }
    }

    private void a(JSONObject jSONObject) {
        this.a = jSONObject.optInt("timeout", 10000);
        this.b = jSONObject.optBoolean("h5_port_degrade", false);
        this.c = jSONObject.optString("tbreturl", "https://h5.m.taobao.com/mlapp/olist.html").trim();
        this.d = jSONObject.optInt("configQueryInterval", 10);
        this.C = b.a(jSONObject.optJSONArray("launchAppSwitch"));
        this.e = jSONObject.optBoolean("scheme_pay_2", false);
        this.f = jSONObject.optBoolean("intercept_batch", true);
        this.i = jSONObject.optBoolean("deg_log_mcgw", false);
        this.j = jSONObject.optBoolean("deg_start_srv_first", true);
        this.k = jSONObject.optBoolean("prev_jump_dual", true);
        this.l = jSONObject.optString("use_sc_only", "");
        this.f5137m = jSONObject.optBoolean("bind_use_imp", false);
        this.n = jSONObject.optBoolean("retry_bnd_once", false);
        this.o = jSONObject.optBoolean("skip_trans", false);
        this.p = jSONObject.optBoolean("start_trans", false);
        this.q = jSONObject.optBoolean("up_before_pay", true);
        this.r = jSONObject.optString("lck_k", "");
        this.w = jSONObject.optBoolean("use_sc_lck_a", false);
        this.x = jSONObject.optBoolean("retry_aidl_activity_not_start", false);
        this.z = jSONObject.optBoolean("notifyFailApp", false);
        this.s = jSONObject.optString("bind_with_startActivity", "");
        this.f5138t = jSONObject.optBoolean("startActivity_InsteadOf_Scheme", false);
        this.y = jSONObject.optInt("cfg_max_time", 1000);
        this.B = jSONObject.optBoolean("get_oa_id", true);
        this.u = jSONObject.optBoolean("enableStartActivityFallback", false);
        this.v = jSONObject.optBoolean("enableBindExFallback", false);
        this.g = jSONObject.optBoolean("startactivity_in_ui_thread", false);
        this.A = jSONObject.optJSONObject("ap_args");
    }

    public boolean a(Context context, int i) {
        if (this.D == -1) {
            this.D = n.a();
            j.b(com.alipay.sdk.m.s.a.h(), context, "utdid_factor", String.valueOf(this.D));
        }
        if (this.D < i) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.alipay.sdk.m.s.a aVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("st_sdk_config");
            com.alipay.sdk.m.u.a.a(aVar, jSONObjectOptJSONObject, com.alipay.sdk.m.u.a.a(aVar, jSONObject));
            if (jSONObjectOptJSONObject != null) {
                a(jSONObjectOptJSONObject);
            } else {
                e.e("DynCon", "empty config");
            }
        } catch (Throwable th) {
            e.a(th);
        }
    }

    public void a(com.alipay.sdk.m.s.a aVar, Context context, boolean z, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("oncfg|");
        sb.append(z);
        sb.append("|");
        sb.append(i);
        com.alipay.sdk.m.k.a.a(aVar, "biz", StringBuilderCache.release(sb));
        RunnableC0027a runnableC0027a = new RunnableC0027a(aVar, context, z, i);
        if (z && !n.h()) {
            int iC = C();
            if (!n.a(iC, runnableC0027a, "AlipayDCPBlok")) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("");
                sb2.append(iC);
                com.alipay.sdk.m.k.a.b(aVar, "biz", "LogAppFetchConfigTimeout", StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        TransmitThread transmitThread = new TransmitThread(runnableC0027a);
        ThreadMethodProxy.setName(transmitThread, "AlipayDCP");
        ThreadMethodProxy.start(transmitThread);
    }
}
