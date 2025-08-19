package X;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.tencent.open.b.c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.0IG8, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IG8 {
    public static C0IG8 LJIIJJI;
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJ = "";
    public String LJFF = "";
    public String LJI = "";
    public final List<Serializable> LJII = Collections.synchronizedList(new ArrayList());
    public final List<Serializable> LJIIIIZZ = Collections.synchronizedList(new ArrayList());
    public final C0IGK LJIIIZ;
    public boolean LJIIJ;

    public static synchronized C0IG8 LIZ() {
        if (LJIIJJI == null) {
            LJIIJJI = new C0IG8();
        }
        return LJIIJJI;
    }

    public C0IG8() {
        TransmitThreadPoolExecutor transmitThreadPoolExecutor = C0IGM.LIZ;
        this.LJIIIZ = new C0IGK();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0094, code lost:
    
        r5.add(r6);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(X.C0IG8 r8) {
        /*
            r8.getClass()
            java.lang.String r0 = "attaReportAtSubThread"
            java.lang.String r4 = "AttaReporter"
            X.C0IFT.LJFF(r4, r0)
            boolean r0 = r8.LJIIJ
            if (r0 != 0) goto L44
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r1 = java.util.Collections.synchronizedList(r0)
            boolean r0 = r1.isEmpty()
            r8.LJIIJ = r0
            java.util.List<java.io.Serializable> r0 = r8.LJII
            r0.addAll(r1)
            java.util.Iterator r3 = r1.iterator()
        L26:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L44
            java.lang.Object r2 = r3.next()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "attaReportAtSubThread from db = "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0IFT.LJFF(r4, r0)
            goto L26
        L44:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
        L49:
            java.util.List<java.io.Serializable> r0 = r8.LJII
            boolean r0 = r0.isEmpty()
            r1 = 1
            r6 = 0
            if (r0 != 0) goto L98
            java.util.List<java.io.Serializable> r0 = r8.LJII
            java.lang.Object r6 = r0.remove(r6)
            com.tencent.open.b.c r6 = (com.tencent.open.b.c) r6
            r7 = 0
        L5c:
            int r7 = r7 + 1
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = "doAttaReportItem post "
            r1.append(r0)     // Catch: java.lang.Exception -> L86
            r1.append(r6)     // Catch: java.lang.Exception -> L86
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L86
            X.C0IFT.LJFF(r4, r0)     // Catch: java.lang.Exception -> L86
            X.0IGC r2 = X.C0IGC.LIZ()     // Catch: java.lang.Exception -> L86
            java.lang.String r1 = "https://h.trace.qq.com/kv"
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r6.a     // Catch: java.lang.Exception -> L86
            X.0IGS r0 = r2.LIZJ(r1, r0)     // Catch: java.lang.Exception -> L86
            int r1 = r0.d()     // Catch: java.lang.Exception -> L86
            r0 = 200(0xc8, float:2.8E-43)
            if (r1 != r0) goto L94
            goto L49
        L86:
            r3 = move-exception
            X.0IFT r2 = X.C0IFT.LJ()
            r1 = 4
            java.lang.String r0 = "Exception"
            r2.LIZ(r1, r4, r0, r3)
            r0 = 2
            if (r7 < r0) goto L5c
        L94:
            r5.add(r6)
            goto L49
        L98:
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto Ldc
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "attaReportAtSubThread fail size="
            r1.append(r0)
            int r0 = r5.size()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0IFT.LJFF(r4, r0)
            java.util.Iterator r3 = r5.iterator()
        Lb9:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Ld9
            java.lang.Object r2 = r3.next()
            java.io.Serializable r2 = (java.io.Serializable) r2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "attaReportAtSubThread fail cache to db, "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0IFT.LJFF(r4, r0)
            goto Lb9
        Ld9:
            r8.LJIIJ = r6
            return
        Ldc:
            boolean r0 = r8.LJIIJ
            if (r0 != 0) goto Le7
            java.lang.String r0 = "attaReportAtSubThread clear db"
            X.C0IFT.LJFF(r4, r0)
            r8.LJIIJ = r1
        Le7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0IG8.LIZJ(X.0IG8):void");
    }

    public final void LIZIZ(String str, String str2, Object obj) {
        String string;
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map = new HashMap();
        map.put("attaid", "09400051119");
        map.put("token", "9389887874");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(jCurrentTimeMillis);
        sb.append("_");
        sb.append(this.LIZ);
        sb.append("_");
        sb.append(this.LIZJ);
        map.put("time_appid_openid", StringBuilderCache.release(sb));
        map.put("time", String.valueOf(jCurrentTimeMillis));
        map.put("openid", this.LIZJ);
        map.put("appid", this.LIZ);
        map.put("app_name", this.LIZIZ);
        map.put("app_ver", this.LIZLLL);
        map.put("pkg_name", this.LJ);
        map.put("os", "AND");
        map.put("os_ver", Build.VERSION.RELEASE);
        map.put("sdk_ver", "3.5.15.lite");
        map.put("mn", C467600IFf.LJJIIJ(C0IGT.LIZ.LIZIZ));
        map.put("interface_name", str);
        map.put("interface_data", str2);
        if (obj == null) {
            string = "";
        } else {
            string = obj.toString();
        }
        map.put("interface_result", string);
        map.put("qq_install", this.LJFF);
        map.put("qq_ver", this.LJI);
        final c cVar = new c((HashMap<String, String>) map);
        Context context = null;
        if (!TextUtils.isEmpty(this.LIZ) && !TextUtils.isEmpty(this.LIZIZ) && C0IFY.LIZ != null) {
            this.LJIIIZ.execute(new Runnable() { // from class: X.0IGE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.LJII.add(cVar);
                    Context context2 = C0IFY.LIZ;
                    if (context2 == null) {
                        context2 = null;
                    }
                    if (!C467600IFf.LJIILJJIL(context2)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("attaReport net disconnect, ");
                        sb2.append(cVar);
                        C0IFT.LJFF("AttaReporter", StringBuilderCache.release(sb2));
                        return;
                    }
                    try {
                        C0IG8.LIZJ(this.b);
                    } catch (Exception e) {
                        C0IFT.LIZLLL("AttaReporter", "Exception", e);
                    }
                }
            });
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("attaReport cancel appid=");
        sb2.append(this.LIZ);
        sb2.append(", mAppName=");
        sb2.append(this.LIZIZ);
        sb2.append(", context=");
        Context context2 = C0IFY.LIZ;
        if (context2 != null) {
            context = context2;
        }
        sb2.append(context);
        sb2.append(", ");
        sb2.append(cVar);
        C0IFT.LJFF("AttaReporter", StringBuilderCache.release(sb2));
        this.LJIIIIZZ.add(cVar);
    }
}
