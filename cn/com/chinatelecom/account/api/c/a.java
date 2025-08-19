package cn.com.chinatelecom.account.api.c;

import android.content.Context;
import android.net.Network;
import cn.com.chinatelecom.account.api.CtAuth;
import cn.com.chinatelecom.account.api.CtSetting;
import cn.com.chinatelecom.account.api.ResultListener;
import cn.com.chinatelecom.account.api.d.g;
import cn.com.chinatelecom.account.api.e.f;
import cn.com.chinatelecom.account.api.e.g;
import cn.com.chinatelecom.account.api.e.h;
import cn.com.chinatelecom.account.api.e.j;
import com.amap.api.col.s.cj;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public final class a {
    public static final String a = "a";
    public boolean b;
    public Context c;
    public String d;
    public String e;
    public c f;

    /* renamed from: cn.com.chinatelecom.account.api.c.a$2, reason: invalid class name */
    public class AnonymousClass2 implements b {
        public final /* synthetic */ int a;
        public final /* synthetic */ String b;
        public final /* synthetic */ CtSetting c;
        public final /* synthetic */ ResultListener d;
        public final /* synthetic */ String e;
        public final /* synthetic */ String f;
        public final /* synthetic */ int g;

        public AnonymousClass2(int i, String str, CtSetting ctSetting, ResultListener resultListener, String str2, String str3, int i2) {
            this.a = i;
            this.b = str;
            this.c = ctSetting;
            this.d = resultListener;
            this.e = str2;
            this.f = str3;
            this.g = i2;
        }

        @Override // cn.com.chinatelecom.account.api.c.b
        public void a() throws JSONException {
            a.this.a(80800, cn.com.chinatelecom.account.api.a.d.a(j.o), this.e, 2500L, "Switching network timeout (4.x)", this.d);
        }

        @Override // cn.com.chinatelecom.account.api.c.b
        public void a(long j) throws JSONException {
            a.this.a(80801, cn.com.chinatelecom.account.api.a.d.a(j.p), this.e, j, "Switching network failed (4.x)", this.d);
        }

        @Override // cn.com.chinatelecom.account.api.c.b
        public void a(Network network, long j) {
            long j2 = this.a - j;
            if (j2 > 100) {
                a.this.a(this.b, this.c, null, this.d, j2, this.e, this.f, this.g);
            } else {
                CtAuth.postResultOnMainThread(this.e, j.c(), this.d);
            }
            f.a(this.e).b(j);
        }
    }

    public a(Context context, String str, String str2) {
        this.c = context;
        this.d = str;
        this.e = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject a(Context context, String str, String str2, String str3, CtSetting ctSetting, Network network, String str4, String str5, int i) {
        String strB;
        String strB2;
        boolean z;
        try {
            long jA = cn.com.chinatelecom.account.api.e.a.a(context);
            if (i == cn.com.chinatelecom.account.api.a.d) {
                strB = h.a();
                strB2 = h.a(context, str, str2, str3, jA, "");
            } else {
                strB = h.b();
                strB2 = h.b(context, str, str2, str3, jA, "");
            }
            if (g.a() != null) {
                strB = strB.replace(cn.com.chinatelecom.account.api.a.d.a(cn.com.chinatelecom.account.api.e.b.f), g.a());
            }
            JSONObject jSONObject = new JSONObject(strB2);
            String strOptString = jSONObject.optString("p");
            String strOptString2 = jSONObject.optString(cj.k);
            g.a aVar = new g.a();
            aVar.a(str5);
            aVar.a(false, cn.com.chinatelecom.account.api.d.c.a(), cn.com.chinatelecom.account.api.a.d.a(cn.com.chinatelecom.account.api.e.b.f));
            aVar.b(str4);
            aVar.a(network);
            aVar.a(CtSetting.getConnTimeout(ctSetting));
            aVar.b(CtSetting.getReadTimeout(ctSetting));
            cn.com.chinatelecom.account.api.d.g gVarA = aVar.a();
            cn.com.chinatelecom.account.api.d.b bVar = new cn.com.chinatelecom.account.api.d.b(context);
            cn.com.chinatelecom.account.api.d.h hVarA = bVar.a(strB, strOptString, 1, gVarA);
            if (hVarA.d) {
                synchronized (this) {
                    z = this.b;
                }
                if (!z) {
                    aVar.a(true);
                    aVar.a(false, "", "");
                    hVarA = bVar.a(strB, strOptString, 1, aVar.a());
                    f.a(str4).b(1);
                }
            }
            JSONObject jSONObjectA = cn.com.chinatelecom.account.api.e.a.a(context, hVarA, strOptString2, network, true, str4);
            f.b(str4, jSONObjectA, strOptString);
            return jSONObjectA;
        } catch (Throwable th) {
            JSONObject jSONObjectG = j.g();
            cn.com.chinatelecom.account.api.e.e eVarA = f.a(str4);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("gpm ：");
            sb.append(th.getMessage());
            eVarA.g(StringBuilderCache.release(sb));
            eVarA.a(80102);
            eVarA.e(cn.com.chinatelecom.account.api.a.d.a(j.k));
            CtAuth.warn(a, "GPM Throwable", th);
            return jSONObjectG;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        c cVar = this.f;
        if (cVar != null) {
            cVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, String str, String str2, long j, String str3, ResultListener resultListener) throws JSONException {
        cn.com.chinatelecom.account.api.e.e eVarA = f.a(str2);
        eVarA.a(i);
        eVarA.e(str);
        eVarA.b(j);
        eVarA.g(str3);
        f.c(str2);
        String strA = j.a(i, str, str2);
        if (resultListener != null) {
            resultListener.onResult(strA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final String str, final CtSetting ctSetting, final Network network, final ResultListener resultListener, long j, final String str2, final String str3, final int i) {
        new d().a(new e(j) { // from class: cn.com.chinatelecom.account.api.c.a.3
            public CallbackRunnable _d_p;

            @Override // cn.com.chinatelecom.account.api.c.e
            public void a() {
                a aVar = a.this;
                JSONObject jSONObjectA = aVar.a(aVar.c, a.this.d, a.this.e, str, ctSetting, network, str2, str3, i);
                synchronized (this) {
                    if (!c()) {
                        a(true);
                        d();
                        CtAuth.postResultOnMainThread(str2, jSONObjectA, resultListener);
                    }
                }
                if (network != null) {
                    a.this.a();
                }
            }

            @Override // cn.com.chinatelecom.account.api.c.e
            public void b() {
                super.b();
                synchronized (a.this) {
                    a.this.b = true;
                }
                synchronized (this) {
                    if (!c()) {
                        a(true);
                        a.this.a(80000, cn.com.chinatelecom.account.api.a.d.a(j.a), str2, 0L, "", resultListener);
                    }
                }
                if (network != null) {
                    a.this.a();
                }
            }
        });
    }

    public void a(String str, CtSetting ctSetting, int i, ResultListener resultListener) {
        int totalTimeout = CtSetting.getTotalTimeout(ctSetting);
        String strA = cn.com.chinatelecom.account.api.e.d.a();
        String strA2 = cn.com.chinatelecom.account.api.e.d.a(this.c);
        String strA3 = cn.com.chinatelecom.account.api.e.a.a(i);
        cn.com.chinatelecom.account.api.e.e eVarA = f.a(strA);
        eVarA.a(strA2);
        eVarA.c(strA3);
        eVarA.b(cn.com.chinatelecom.account.api.e.g.e(this.c));
        eVarA.f(cn.com.chinatelecom.account.api.e.g.i(this.c));
        a(str, ctSetting, null, resultListener, totalTimeout, strA, strA3, i);
    }

    public void b(final String str, final CtSetting ctSetting, final int i, final ResultListener resultListener) {
        final int totalTimeout = CtSetting.getTotalTimeout(ctSetting);
        final String strA = cn.com.chinatelecom.account.api.e.d.a();
        String strA2 = cn.com.chinatelecom.account.api.e.d.a(this.c);
        final String strA3 = cn.com.chinatelecom.account.api.e.a.a(i);
        cn.com.chinatelecom.account.api.e.e eVarA = f.a(strA);
        eVarA.a(strA2);
        eVarA.c(strA3);
        eVarA.b("BOTH");
        eVarA.f(cn.com.chinatelecom.account.api.e.g.i(this.c));
        c cVar = new c(this.c);
        this.f = cVar;
        cVar.a(new b() { // from class: cn.com.chinatelecom.account.api.c.a.1
            @Override // cn.com.chinatelecom.account.api.c.b
            public void a() throws JSONException {
                a.this.a();
                a.this.a(80800, cn.com.chinatelecom.account.api.a.d.a(j.o), strA, 2500L, "", resultListener);
            }

            @Override // cn.com.chinatelecom.account.api.c.b
            public void a(long j) throws JSONException {
                a.this.a();
                a.this.a(80801, cn.com.chinatelecom.account.api.a.d.a(j.p), strA, j, "", resultListener);
            }

            @Override // cn.com.chinatelecom.account.api.c.b
            public void a(Network network, long j) {
                long j2 = totalTimeout - j;
                if (j2 > 100) {
                    a.this.a(str, ctSetting, network, resultListener, j2, strA, strA3, i);
                } else {
                    a.this.a();
                    CtAuth.postResultOnMainThread(strA, j.c(), resultListener);
                }
                f.a(strA).b(j);
            }
        });
    }
}
