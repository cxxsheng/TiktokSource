package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.alipay.sdk.m.m.a;
import com.alipay.sdk.m.s.a;
import com.alipay.sdk.m.s.b;
import com.alipay.sdk.m.u.h;
import com.alipay.sdk.m.u.l;
import com.alipay.sdk.m.u.n;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.AppJumpProxy;
import com.coremedia.iso.boxes.AuthorBox;
import java.util.List;
import java.util.Map;

/* loaded from: classes21.dex */
public class AuthTask {
    public static final Object c = h.class;
    public Activity a;
    public com.alipay.sdk.m.x.a b;

    public class a implements h.g {
        @Override // com.alipay.sdk.m.u.h.g
        public void b() {
        }

        @Override // com.alipay.sdk.m.u.h.g
        public void a() {
            AuthTask.this.a();
        }

        public a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        com.alipay.sdk.m.x.a aVar = this.b;
        if (aVar != null) {
            aVar.a();
        }
    }

    private h.g b() {
        return new a();
    }

    private void c() {
        com.alipay.sdk.m.x.a aVar = this.b;
        if (aVar != null) {
            aVar.d();
        }
    }

    public AuthTask(Activity activity) {
        this.a = activity;
        b.d().a(this.a);
        this.b = new com.alipay.sdk.m.x.a(activity, "去支付宝授权");
    }

    public synchronized String auth(String str, boolean z) {
        return innerAuth(new com.alipay.sdk.m.s.a(this.a, str, AuthorBox.TYPE), str, z);
    }

    public synchronized Map<String, String> authV2(String str, boolean z) {
        com.alipay.sdk.m.s.a aVar;
        aVar = new com.alipay.sdk.m.s.a(this.a, str, "authV2");
        return l.a(aVar, innerAuth(aVar, str, z));
    }

    private String a(com.alipay.sdk.m.s.a aVar, com.alipay.sdk.m.r.b bVar) {
        String[] strArrC = bVar.c();
        Bundle bundle = new Bundle();
        bundle.putString("url", strArrC[0]);
        Intent intent = new Intent(this.a, (Class<?>) H5AuthActivity.class);
        intent.putExtras(bundle);
        a.C0032a.a(aVar, intent);
        AppJumpProxy.startActivity(this.a, intent, (Cert) TokenCert.with("bpea-auto_create_com_alipay_sdk_app_AuthTask_a_android_app_Activity_startActivity"));
        Object obj = c;
        synchronized (obj) {
            try {
                obj.wait();
            } catch (InterruptedException unused) {
                return com.alipay.sdk.m.j.b.a();
            }
        }
        String strD = com.alipay.sdk.m.j.b.d();
        if (TextUtils.isEmpty(strD)) {
            return com.alipay.sdk.m.j.b.a();
        }
        return strD;
    }

    private String a(Activity activity, String str, com.alipay.sdk.m.s.a aVar) {
        String strA = aVar.a(str);
        List<a.b> listL = com.alipay.sdk.m.m.a.D().l();
        if (!com.alipay.sdk.m.m.a.D().h || listL == null) {
            listL = com.alipay.sdk.m.j.a.d;
        }
        if (n.a(aVar, (Context) this.a, listL, true)) {
            h hVar = new h(activity, aVar, b());
            String strA2 = hVar.a(strA, false);
            hVar.a();
            if (!TextUtils.equals(strA2, "failed") && !TextUtils.equals(strA2, "scheme_failed")) {
                if (TextUtils.isEmpty(strA2)) {
                    return com.alipay.sdk.m.j.b.a();
                }
                return strA2;
            }
            com.alipay.sdk.m.k.a.a(aVar, "biz", "LogBindCalledH5");
            return b(activity, strA, aVar);
        }
        com.alipay.sdk.m.k.a.a(aVar, "biz", "LogCalledH5");
        return b(activity, strA, aVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String b(android.app.Activity r6, java.lang.String r7, com.alipay.sdk.m.s.a r8) {
        /*
            r5 = this;
            r5.c()
            r1 = 0
            com.alipay.sdk.m.q.a r0 = new com.alipay.sdk.m.q.a     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L58
            r0.<init>()     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L58
            com.alipay.sdk.m.p.b r0 = r0.a(r8, r6, r7)     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L58
            org.json.JSONObject r2 = r0.c()     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L58
            java.lang.String r0 = "form"
            org.json.JSONObject r2 = r2.optJSONObject(r0)     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L58
            java.lang.String r0 = "onload"
            org.json.JSONObject r0 = r2.optJSONObject(r0)     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L58
            java.util.List r4 = com.alipay.sdk.m.r.b.a(r0)     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L58
            r5.a()     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L58
            r3 = 0
        L25:
            int r0 = r4.size()     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L58
            if (r3 >= r0) goto L4b
            java.lang.Object r0 = r4.get(r3)     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L58
            com.alipay.sdk.m.r.b r0 = (com.alipay.sdk.m.r.b) r0     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L58
            com.alipay.sdk.m.r.a r2 = r0.a()     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L58
            com.alipay.sdk.m.r.a r0 = com.alipay.sdk.m.r.a.WapPay     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L58
            if (r2 != r0) goto L44
            java.lang.Object r0 = r4.get(r3)     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L58
            com.alipay.sdk.m.r.b r0 = (com.alipay.sdk.m.r.b) r0     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L58
            java.lang.String r0 = r5.a(r8, r0)     // Catch: java.lang.Throwable -> L4f java.io.IOException -> L58
            goto L47
        L44:
            int r3 = r3 + 1
            goto L25
        L47:
            r5.a()
            return r0
        L4b:
            r5.a()
            goto L6b
        L4f:
            r3 = move-exception
            java.lang.String r2 = "biz"
            java.lang.String r0 = "H5AuthDataAnalysisError"
            com.alipay.sdk.m.k.a.a(r8, r2, r0, r3)     // Catch: java.lang.Throwable -> L86
            goto L68
        L58:
            r2 = move-exception
            com.alipay.sdk.m.j.c r0 = com.alipay.sdk.m.j.c.NETWORK_ERROR     // Catch: java.lang.Throwable -> L86
            int r0 = r0.b()     // Catch: java.lang.Throwable -> L86
            com.alipay.sdk.m.j.c r1 = com.alipay.sdk.m.j.c.b(r0)     // Catch: java.lang.Throwable -> L86
            java.lang.String r0 = "net"
            com.alipay.sdk.m.k.a.a(r8, r0, r2)     // Catch: java.lang.Throwable -> L86
        L68:
            r5.a()
        L6b:
            if (r1 != 0) goto L77
            com.alipay.sdk.m.j.c r0 = com.alipay.sdk.m.j.c.FAILED
            int r0 = r0.b()
            com.alipay.sdk.m.j.c r1 = com.alipay.sdk.m.j.c.b(r0)
        L77:
            int r2 = r1.b()
            java.lang.String r1 = r1.a()
            java.lang.String r0 = ""
            java.lang.String r0 = com.alipay.sdk.m.j.b.a(r2, r1, r0)
            return r0
        L86:
            r0 = move-exception
            r5.a()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.AuthTask.b(android.app.Activity, java.lang.String, com.alipay.sdk.m.s.a):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00bc A[Catch: all -> 0x012e, PHI: r4
      0x00bc: PHI (r4v5 java.lang.String) = (r4v1 java.lang.String), (r4v6 java.lang.String) binds: [B:12:0x0073, B:14:0x00ba] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {, blocks: (B:5:0x0009, B:6:0x000c, B:13:0x0074, B:15:0x00bc, B:16:0x00c5, B:10:0x002b, B:20:0x00d2, B:22:0x011a, B:23:0x0123, B:24:0x012d, B:7:0x0020, B:9:0x0028), top: B:31:0x0009, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized java.lang.String innerAuth(com.alipay.sdk.m.s.a r10, java.lang.String r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.AuthTask.innerAuth(com.alipay.sdk.m.s.a, java.lang.String, boolean):java.lang.String");
    }
}
