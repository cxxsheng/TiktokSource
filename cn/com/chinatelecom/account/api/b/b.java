package cn.com.chinatelecom.account.api.b;

import android.content.Context;
import android.net.Network;
import cn.com.chinatelecom.account.api.CtAuth;
import cn.com.chinatelecom.account.api.CtSetting;
import cn.com.chinatelecom.account.api.Helper;
import cn.com.chinatelecom.account.api.a.d;
import cn.com.chinatelecom.account.api.c.c;
import cn.com.chinatelecom.account.api.d.g;
import cn.com.chinatelecom.account.api.e.e;
import cn.com.chinatelecom.account.api.e.f;
import cn.com.chinatelecom.account.api.e.j;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class b {
    public c g;
    public static final String f = "b";
    public static final byte[] a = {122, 99, 122, 102};
    public static final byte[] b = {44, 104, 120, 99, 109, 75, 122, 122, 55};
    public static final byte[] c = {44, 121, 126, 55};
    public static final byte[] d = {44, 104, 126, 55};
    public static final byte[] e = {44, 107, Byte.MAX_VALUE, 126, 98, 94, 115, 122, 111, 55};

    /* renamed from: cn.com.chinatelecom.account.api.b.b$2, reason: invalid class name */
    public class AnonymousClass2 implements cn.com.chinatelecom.account.api.c.b {
        public final /* synthetic */ String a;
        public final /* synthetic */ int b;
        public final /* synthetic */ Context c;
        public final /* synthetic */ String d;
        public final /* synthetic */ String e;
        public final /* synthetic */ a f;

        public AnonymousClass2(String str, int i, Context context, String str2, String str3, a aVar) {
            this.a = str;
            this.b = i;
            this.c = context;
            this.d = str2;
            this.e = str3;
            this.f = aVar;
        }

        @Override // cn.com.chinatelecom.account.api.c.b
        public void a() throws JSONException {
            b.this.a(80800, d.a(j.o), this.a, 2500L, "Switching network timeout (4.x)", this.f);
        }

        @Override // cn.com.chinatelecom.account.api.c.b
        public void a(long j) throws JSONException {
            b.this.a(80801, d.a(j.p), this.a, j, "Switching network failed (4.x)", this.f);
        }

        @Override // cn.com.chinatelecom.account.api.c.b
        public void a(Network network, long j) throws JSONException {
            f.a(this.a).b(j);
            long j2 = this.b - j;
            if (j2 > 100) {
                b.this.a(this.c, this.d, this.e, network, j2, this.a, "preCodeByJs", this.f);
            } else {
                b.this.a(80000, d.a(j.a), this.a, j, "", this.f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject a(Context context, String str, String str2, Network network, String str3, String str4) {
        try {
            g.a aVar = new g.a();
            aVar.a(str4);
            aVar.a(false, cn.com.chinatelecom.account.api.d.c.a(), d.a(cn.com.chinatelecom.account.api.e.b.f));
            aVar.b(str3);
            aVar.a(network);
            aVar.a(CtSetting.getConnTimeout(null));
            aVar.b(CtSetting.getReadTimeout(null));
            HashMap map = new HashMap();
            map.put(d.a(a), Helper.dnprecohdjs());
            aVar.a(map);
            JSONObject jSONObjectA = cn.com.chinatelecom.account.api.e.a.a(context, new cn.com.chinatelecom.account.api.d.b(context).a(str2, "", 0, aVar.a()), str, network, true, str3);
            f.b(str3, jSONObjectA, str2);
            return jSONObjectA;
        } catch (Throwable th) {
            JSONObject jSONObjectG = j.g();
            e eVarA = f.a(str3);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("gpm ：");
            sb.append(th.getMessage());
            eVarA.g(StringBuilderCache.release(sb));
            eVarA.a(80102);
            eVarA.e(d.a(j.k));
            CtAuth.warn(f, "GPM Throwable", th);
            return jSONObjectG;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        c cVar = this.g;
        if (cVar != null) {
            cVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, String str, String str2, long j, String str3, a aVar) throws JSONException {
        e eVarA = f.a(str2);
        eVarA.a(i);
        eVarA.e(str);
        eVarA.b(j);
        eVarA.g(str3);
        f.c(str2);
        String strA = j.a(i, str, str2);
        if (aVar != null) {
            aVar.callbackPreCode(strA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final Context context, final String str, final String str2, final Network network, long j, final String str3, final String str4, final a aVar) {
        new cn.com.chinatelecom.account.api.c.d().a(new cn.com.chinatelecom.account.api.c.e(j) { // from class: cn.com.chinatelecom.account.api.b.b.3
            public CallbackRunnable _d_p;

            @Override // cn.com.chinatelecom.account.api.c.e
            public void a() {
                JSONObject jSONObjectA = b.this.a(context, str, str2, network, str3, str4);
                synchronized (this) {
                    if (!c()) {
                        a(true);
                        d();
                        if (aVar != null) {
                            try {
                                jSONObjectA.put("reqId", str3);
                            } catch (JSONException e2) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            }
                            aVar.callbackPreCode(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectA));
                        }
                        f.c(str3);
                    }
                }
                if (network != null) {
                    b.this.a();
                }
            }

            @Override // cn.com.chinatelecom.account.api.c.e
            public void b() {
                super.b();
                synchronized (this) {
                    if (!c()) {
                        a(true);
                        b.this.a(80000, d.a(j.a), str3, 0L, "", aVar);
                    }
                }
                if (network != null) {
                    b.this.a();
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(java.lang.String r9, cn.com.chinatelecom.account.api.b.a r10) {
        /*
            r8 = this;
            cn.com.chinatelecom.account.api.CtAuth r0 = cn.com.chinatelecom.account.api.CtAuth.getInstance()
            android.content.Context r3 = r0.getContext()
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            java.lang.String r7 = ""
            r6 = 0
            if (r0 != 0) goto L2c
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> L29
            r2.<init>(r9)     // Catch: org.json.JSONException -> L29
            java.lang.String r0 = "st"
            java.lang.String r7 = r2.optString(r0)     // Catch: org.json.JSONException -> L29
            java.lang.String r0 = "bt"
            java.lang.String r1 = r2.optString(r0)     // Catch: org.json.JSONException -> L29
            java.lang.String r0 = "authType"
            java.lang.String r6 = r2.optString(r0)     // Catch: org.json.JSONException -> L2e
            goto L32
        L29:
            r0 = move-exception
            r1 = r6
            goto L2f
        L2c:
            r5 = r6
            goto L34
        L2e:
            r0 = move-exception
        L2f:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L32:
            r5 = r6
            r6 = r1
        L34:
            long r1 = cn.com.chinatelecom.account.api.e.a.a(r3)
            java.lang.StringBuffer r4 = new java.lang.StringBuffer
            r4.<init>()
            byte[] r0 = cn.com.chinatelecom.account.api.b.b.b
            java.lang.String r0 = cn.com.chinatelecom.account.api.a.d.a(r0)
            r4.append(r0)
            java.lang.String r0 = cn.com.chinatelecom.account.api.CtAuth.mAppId
            r4.append(r0)
            byte[] r0 = cn.com.chinatelecom.account.api.b.b.c
            java.lang.String r0 = cn.com.chinatelecom.account.api.a.d.a(r0)
            r4.append(r0)
            r4.append(r7)
            byte[] r0 = cn.com.chinatelecom.account.api.b.b.d
            java.lang.String r0 = cn.com.chinatelecom.account.api.a.d.a(r0)
            r4.append(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 == 0) goto L68
            java.lang.String r6 = "tyx"
        L68:
            r4.append(r6)
            byte[] r0 = cn.com.chinatelecom.account.api.b.b.e
            java.lang.String r0 = cn.com.chinatelecom.account.api.a.d.a(r0)
            r4.append(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 == 0) goto L7c
            java.lang.String r5 = "2"
        L7c:
            r4.append(r5)
            java.lang.String r0 = r4.toString()
            java.lang.String r0 = cn.com.chinatelecom.account.api.e.h.a(r3, r1, r0)
            if (r10 == 0) goto L8c
            r10.callbackPreCodeParams(r0)
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.chinatelecom.account.api.b.b.a(java.lang.String, cn.com.chinatelecom.account.api.b.a):void");
    }

    public void a(String str, String str2, a aVar) {
        Context context = CtAuth.getInstance().getContext();
        int totalTimeout = CtSetting.getTotalTimeout(null);
        String strA = cn.com.chinatelecom.account.api.e.d.a();
        String strA2 = cn.com.chinatelecom.account.api.e.d.a(context);
        e eVarA = f.a(strA);
        eVarA.a(strA2);
        eVarA.c("preCodeByJs");
        eVarA.b(cn.com.chinatelecom.account.api.e.g.e(context));
        eVarA.f(cn.com.chinatelecom.account.api.e.g.i(context));
        a(context, str, str2, null, totalTimeout, strA, "preCodeByJs", aVar);
    }

    public void b(final String str, final String str2, final a aVar) {
        final Context context = CtAuth.getInstance().getContext();
        final int totalTimeout = CtSetting.getTotalTimeout(null);
        final String strA = cn.com.chinatelecom.account.api.e.d.a();
        String strA2 = cn.com.chinatelecom.account.api.e.d.a(context);
        e eVarA = f.a(strA);
        eVarA.a(strA2);
        eVarA.c("preCodeByJs");
        eVarA.b("BOTH");
        eVarA.f(cn.com.chinatelecom.account.api.e.g.i(context));
        c cVar = new c(context);
        this.g = cVar;
        cVar.a(new cn.com.chinatelecom.account.api.c.b() { // from class: cn.com.chinatelecom.account.api.b.b.1
            @Override // cn.com.chinatelecom.account.api.c.b
            public void a() throws JSONException {
                b.this.a();
                b.this.a(80800, d.a(j.o), strA, 2500L, "", aVar);
            }

            @Override // cn.com.chinatelecom.account.api.c.b
            public void a(long j) throws JSONException {
                b.this.a();
                b.this.a(80801, d.a(j.p), strA, j, "", aVar);
            }

            @Override // cn.com.chinatelecom.account.api.c.b
            public void a(Network network, long j) throws JSONException {
                f.a(strA).b(j);
                long j2 = totalTimeout - j;
                if (j2 > 100) {
                    b.this.a(context, str, str2, network, j2, strA, "preCodeByJs", aVar);
                } else {
                    b.this.a();
                    b.this.a(80000, d.a(j.a), strA, j, "", aVar);
                }
            }
        });
    }
}
