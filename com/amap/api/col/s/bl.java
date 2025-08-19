package com.amap.api.col.s;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.amap.api.col.s.dc;
import com.amap.api.col.s.df;
import com.byted.cast.linkcommon.cybergarage.upnp.UPnP;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.mark.proxy.DeviceInfoProxy;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppbrandHostConstants;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class bl {
    public static volatile boolean C = false;
    public static int a = -1;
    public static String b = "";
    public static Context c = null;
    public static String k = "6";
    public static String l = "4";

    /* renamed from: m, reason: collision with root package name */
    public static String f5144m = "9";
    public static String n = "8";
    public static volatile boolean o = true;
    public static Vector<e> p = new Vector<>();
    public static Map<String, Integer> q = new HashMap();
    public static String r = null;
    public static long s = 0;
    public static volatile boolean d = false;

    /* renamed from: t, reason: collision with root package name */
    public static volatile ConcurrentHashMap<String, Long> f5145t = new ConcurrentHashMap<>(8);
    public static volatile ConcurrentHashMap<String, Long> u = new ConcurrentHashMap<>(8);
    public static volatile ConcurrentHashMap<String, d> v = new ConcurrentHashMap<>(8);
    public static boolean w = false;
    public static int e = 5000;
    public static boolean f = true;
    public static boolean g = false;
    public static int x = 3;
    public static boolean h = true;
    public static boolean i = false;
    public static int y = 3;
    public static boolean j = false;
    public static ConcurrentHashMap<String, Boolean> z = new ConcurrentHashMap<>();
    public static ConcurrentHashMap<String, Boolean> A = new ConcurrentHashMap<>();
    public static ArrayList<dc.a> B = new ArrayList<>();
    public static Queue<dc.c> D = new LinkedList();

    public interface a {
        void a(b bVar);
    }

    public static class f {
        public static boolean a = true;
        public static boolean b = false;
        public static boolean c = true;
        public static int d;
        public static boolean e;
        public static int f;
    }

    public static boolean a(String str, boolean z2) {
        try {
            if (TextUtils.isEmpty(str)) {
                return z2;
            }
            String[] strArrSplit = URLDecoder.decode(str).split("/");
            return strArrSplit[strArrSplit.length - 1].charAt(4) % 2 == 1;
        } catch (Throwable unused) {
            return z2;
        }
    }

    public static void a(Context context, bv bvVar, Throwable th) {
        a(context, bvVar, th.getMessage());
    }

    public static void a(String str, boolean z2, boolean z3, boolean z4) {
        if (TextUtils.isEmpty(str) || c == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("url", str);
        map.put("downLevel", String.valueOf(z2));
        map.put("ant", bo.n(c) == 0 ? "0" : ProfileManager.VERSION);
        if (z4) {
            map.put("type", z2 ? f5144m : n);
        } else {
            map.put("type", z2 ? k : l);
        }
        map.put("status", z3 ? "0" : ProfileManager.VERSION);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map));
        if (TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
            return;
        }
        try {
            dl dlVar = new dl(c, "core", "2.0", "O002");
            dlVar.a(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            dm.a(dlVar, c);
        } catch (bj unused) {
        }
    }

    public static void a(dc.c cVar) {
        if (cVar == null || c == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("serverip", cVar.c);
        map.put("hostname", cVar.e);
        map.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, cVar.d);
        map.put("csid", cVar.a);
        map.put("degrade", String.valueOf(cVar.b.a()));
        map.put("errorcode", String.valueOf(cVar.f5160m));
        map.put("errorsubcode", String.valueOf(cVar.n));
        map.put("connecttime", String.valueOf(cVar.h));
        map.put("writetime", String.valueOf(cVar.i));
        map.put("readtime", String.valueOf(cVar.j));
        map.put("datasize", String.valueOf(cVar.l));
        map.put("totaltime", String.valueOf(cVar.f));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map));
        "--埋点--".concat(String.valueOf(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
        dc.a();
        if (TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
            return;
        }
        try {
            dl dlVar = new dl(c, "core", "2.0", "O008");
            dlVar.a(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            dm.a(dlVar, c);
        } catch (bj unused) {
        }
    }

    public static void a(Context context, bv bvVar, String str) {
        HashMap map = new HashMap();
        map.put("amap_sdk_auth_fail", ProfileManager.VERSION);
        map.put("amap_sdk_auth_fail_type", str);
        map.put("amap_sdk_name", bvVar.b());
        map.put("amap_sdk_version", bvVar.d());
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map));
        if (TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
            return;
        }
        try {
            dl dlVar = new dl(context, "core", "2.0", "O001");
            dlVar.a(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            dm.a(dlVar, context);
        } catch (bj unused) {
        }
    }

    public static boolean a() {
        e eVarA;
        if (c != null) {
            h();
            if (!b()) {
                return false;
            }
            if (i()) {
                return true;
            }
        }
        return o && (eVarA = a(c, "IPV6_CONFIG_NAME", "open_common")) != null && eVarA.a() < 5;
    }

    public static void a(Context context, String str, String str2, e eVar) {
        if (eVar == null || TextUtils.isEmpty(eVar.a)) {
            return;
        }
        String strB = eVar.b();
        if (TextUtils.isEmpty(strB) || context == null) {
            return;
        }
        SharedPreferences.Editor editorA = co.a(context, str2);
        editorA.putString(str, strB);
        co.a(editorA);
    }

    public static synchronized void a(Context context, bv bvVar, String str, a aVar) {
        if (context == null || bvVar == null) {
            return;
        }
        try {
            if (c == null) {
                c = context.getApplicationContext();
            }
            String strB = bvVar.b();
            if (TextUtils.isEmpty(strB)) {
                return;
            }
            a(bvVar);
            if (v == null) {
                v = new ConcurrentHashMap<>(8);
            }
            if (u == null) {
                u = new ConcurrentHashMap<>(8);
            }
            if (f5145t == null) {
                f5145t = new ConcurrentHashMap<>(8);
            }
            if (!v.containsKey(strB)) {
                d dVar = new d((byte) 0);
                dVar.a = bvVar;
                dVar.b = str;
                dVar.c = aVar;
                v.put(strB, dVar);
                f5145t.put(strB, Long.valueOf(co.b(c, "open_common", strB)));
                d(c);
            }
        } catch (Throwable th) {
            ci.a(th, "at", "rglc");
        }
    }

    public static void a(String str, String str2) {
        e eVarA = a(c, str, str2);
        String strA = bw.a(System.currentTimeMillis(), "yyyyMMdd");
        if (!strA.equals(eVarA.b)) {
            eVarA.a(strA);
            eVarA.c.set(0);
        }
        eVarA.c.incrementAndGet();
        a(c, str, str2, eVarA);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006c A[Catch: all -> 0x0080, LOOP:0: B:22:0x0066->B:24:0x006c, LOOP_END, TryCatch #0 {, blocks: (B:8:0x000b, B:9:0x0011, B:11:0x0017, B:13:0x0027, B:15:0x0031, B:17:0x0037, B:19:0x003d, B:20:0x0044, B:21:0x005a, B:22:0x0066, B:24:0x006c, B:25:0x007b, B:26:0x007e), top: B:32:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(boolean r6, com.amap.api.col.s.dc.a r7) {
        /*
            boolean r0 = com.amap.api.col.s.bl.C
            if (r0 == 0) goto L83
            if (r7 == 0) goto L83
            java.util.ArrayList<com.amap.api.col.s.dc$a> r5 = com.amap.api.col.s.bl.B
            monitor-enter(r5)
            if (r6 == 0) goto L5a
            java.util.ArrayList<com.amap.api.col.s.dc$a> r0 = com.amap.api.col.s.bl.B     // Catch: java.lang.Throwable -> L80
            java.util.Iterator r4 = r0.iterator()     // Catch: java.lang.Throwable -> L80
        L11:
            boolean r0 = r4.hasNext()     // Catch: java.lang.Throwable -> L80
            if (r0 == 0) goto L5a
            java.lang.Object r3 = r4.next()     // Catch: java.lang.Throwable -> L80
            com.amap.api.col.s.dc$a r3 = (com.amap.api.col.s.dc.a) r3     // Catch: java.lang.Throwable -> L80
            java.lang.String r1 = r3.b     // Catch: java.lang.Throwable -> L80
            java.lang.String r0 = r7.b     // Catch: java.lang.Throwable -> L80
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L80
            if (r0 == 0) goto L11
            java.lang.String r1 = r3.e     // Catch: java.lang.Throwable -> L80
            java.lang.String r0 = r7.e     // Catch: java.lang.Throwable -> L80
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L80
            if (r0 == 0) goto L11
            int r1 = r3.f     // Catch: java.lang.Throwable -> L80
            int r0 = r7.f     // Catch: java.lang.Throwable -> L80
            if (r1 != r0) goto L11
            java.util.concurrent.atomic.AtomicInteger r1 = r3.j     // Catch: java.lang.Throwable -> L80
            java.util.concurrent.atomic.AtomicInteger r0 = r7.j     // Catch: java.lang.Throwable -> L80
            if (r1 != r0) goto L44
            r4.remove()     // Catch: java.lang.Throwable -> L80
            com.amap.api.col.s.dc.a()     // Catch: java.lang.Throwable -> L80
            goto L11
        L44:
            java.util.concurrent.atomic.AtomicInteger r2 = r3.j     // Catch: java.lang.Throwable -> L80
            java.util.concurrent.atomic.AtomicInteger r0 = r3.j     // Catch: java.lang.Throwable -> L80
            int r1 = r0.get()     // Catch: java.lang.Throwable -> L80
            java.util.concurrent.atomic.AtomicInteger r0 = r7.j     // Catch: java.lang.Throwable -> L80
            int r0 = r0.get()     // Catch: java.lang.Throwable -> L80
            int r1 = r1 - r0
            r2.set(r1)     // Catch: java.lang.Throwable -> L80
            com.amap.api.col.s.dc.a()     // Catch: java.lang.Throwable -> L80
            goto L11
        L5a:
            r0 = 0
            com.amap.api.col.s.bl.C = r0     // Catch: java.lang.Throwable -> L80
            java.util.ArrayList<com.amap.api.col.s.dc$a> r0 = com.amap.api.col.s.bl.B     // Catch: java.lang.Throwable -> L80
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> L80
            com.amap.api.col.s.dc.a()     // Catch: java.lang.Throwable -> L80
        L66:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L80
            if (r0 == 0) goto L7b
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> L80
            com.amap.api.col.s.dc$a r0 = (com.amap.api.col.s.dc.a) r0     // Catch: java.lang.Throwable -> L80
            java.util.concurrent.atomic.AtomicInteger r0 = r0.j     // Catch: java.lang.Throwable -> L80
            java.util.Objects.toString(r0)     // Catch: java.lang.Throwable -> L80
            com.amap.api.col.s.dc.a()     // Catch: java.lang.Throwable -> L80
            goto L66
        L7b:
            com.amap.api.col.s.dc.a()     // Catch: java.lang.Throwable -> L80
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L80
            return
        L80:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L80
            throw r0
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.s.bl.a(boolean, com.amap.api.col.s.dc$a):void");
    }

    public static synchronized e a(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            for (int i2 = 0; i2 < p.size(); i2++) {
                e eVar = p.get(i2);
                if (eVar != null && str.equals(eVar.a)) {
                    return eVar;
                }
            }
        }
        if (context == null) {
            return null;
        }
        e eVarB = e.b(co.b(context, str2, str, ""));
        String strA = bw.a(System.currentTimeMillis(), "yyyyMMdd");
        if (eVarB == null) {
            eVarB = new e(str, strA, 0);
        }
        if (!strA.equals(eVarB.b)) {
            eVarB.a(strA);
            eVarB.c.set(0);
        }
        p.add(eVarB);
        return eVarB;
    }

    public static class c extends da {
        public String d;
        public Map<String, String> e;
        public String f;
        public String k;
        public String l;

        @Override // com.amap.api.col.s.da
        public final String d() {
            return UPnP.VERSION;
        }

        @Override // com.amap.api.col.s.br, com.amap.api.col.s.df
        public final String a() {
            return a("https://dualstack-arestapi.amap.com/v3/iasdkauth", this.k);
        }

        @Override // com.amap.api.col.s.df
        public final String h() {
            return a("https://restsdk.amap.com/v3/iasdkauth", this.f);
        }

        @Override // com.amap.api.col.s.df
        public final String i() {
            if (!TextUtils.isEmpty(this.l)) {
                return this.l;
            }
            return super.i();
        }

        @Override // com.amap.api.col.s.df
        public final Map<String, String> f() {
            if (!TextUtils.isEmpty(this.l)) {
                HashMap map = new HashMap();
                map.put("host", this.l);
                return map;
            }
            return null;
        }

        @Override // com.amap.api.col.s.da
        public final byte[] b() {
            String str;
            String strQ = bo.q(((da) this).a);
            if (!TextUtils.isEmpty(strQ)) {
                StringBuilder sb = new StringBuilder(strQ);
                sb.reverse();
                strQ = bs.a(sb.toString());
            }
            HashMap map = new HashMap();
            if (TextUtils.isEmpty(this.d)) {
                str = "";
            } else {
                str = this.d;
            }
            map.put("authkey", str);
            map.put("plattype", "android");
            map.put("product", ((da) this).b.b());
            map.put("version", ((da) this).b.c());
            map.put("output", "json");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(Build.VERSION.SDK_INT);
            map.put("androidversion", StringBuilderCache.release(sb2));
            map.put("deviceId", strQ);
            map.put("manufacture", Build.MANUFACTURER);
            Map<String, String> map2 = this.e;
            if (map2 != null && !map2.isEmpty()) {
                map.putAll(this.e);
            }
            map.put("abitype", bw.a(((da) this).a));
            map.put("ext", ((da) this).b.e());
            return bw.a(bw.a(map));
        }

        public static String a(String str, String str2) {
            try {
                if (!TextUtils.isEmpty(str2)) {
                    return Uri.parse(str).buildUpon().encodedAuthority(str2).build().toString();
                }
                return str;
            } catch (Throwable unused) {
                return str;
            }
        }

        public c(Context context, bv bvVar, String str, String str2, String str3, String str4) {
            super(context, bvVar);
            this.d = str;
            this.f = str2;
            this.k = str3;
            this.l = str4;
            a(df.c.HTTPS);
            a(df.a.FIX);
        }
    }

    /* loaded from: classes37.dex */
    public static class e {
        public String a;
        public String b;
        public AtomicInteger c;

        public final int a() {
            AtomicInteger atomicInteger = this.c;
            if (atomicInteger == null) {
                return 0;
            }
            return atomicInteger.get();
        }

        public final String b() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("a", this.a);
                jSONObject.put("f", this.b);
                jSONObject.put("h", this.c.get());
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } catch (Throwable unused) {
                return "";
            }
        }

        public final void a(String str) {
            this.b = str;
        }

        public static e b(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new e(jSONObject.optString("a"), jSONObject.optString("f"), jSONObject.optInt("h"));
            } catch (Throwable unused) {
                return null;
            }
        }

        public e(String str, String str2, int i) {
            this.a = str;
            this.b = str2;
            this.c = new AtomicInteger(i);
        }
    }

    public static dc.c f() {
        synchronized (D) {
            dc.c cVarPoll = D.poll();
            if (cVarPoll != null) {
                return cVarPoll;
            }
            return null;
        }
    }

    public static dc.a e() {
        if (C) {
            return null;
        }
        synchronized (B) {
            if (C) {
                return null;
            }
            Collections.sort(B);
            if (B.size() <= 0) {
                return null;
            }
            dc.a aVarClone = B.get(0).clone();
            C = true;
            return aVarClone;
        }
    }

    public static boolean i() {
        Integer num;
        Context context = c;
        if (context == null) {
            return false;
        }
        String strP = bo.p(context);
        if (TextUtils.isEmpty(strP) || (num = q.get(strP.toUpperCase())) == null || num.intValue() != 2) {
            return false;
        }
        return true;
    }

    public static void d() {
        if (d) {
            return;
        }
        try {
            Context context = c;
            if (context == null) {
                return;
            }
            d = true;
            bq.a().a(context);
            b(context);
            c(context);
            f.a = co.a(context, "open_common", "ucf", f.a);
            f.b = co.a(context, "open_common", "fsv2", f.b);
            f.c = co.a(context, "open_common", "usc", f.c);
            f.d = co.a(context, "open_common", "umv", f.d);
            f.e = co.a(context, "open_common", "ust", f.e);
            f.f = co.a(context, "open_common", "ustv", f.f);
        } catch (Throwable unused) {
        }
    }

    public static void c() {
        try {
            e eVarA = a(c, "IPV6_CONFIG_NAME", "open_common");
            String strA = bw.a(System.currentTimeMillis(), "yyyyMMdd");
            if (!strA.equals(eVarA.b)) {
                eVarA.a(strA);
                eVarA.c.set(0);
            }
            eVarA.c.incrementAndGet();
            a(c, "IPV6_CONFIG_NAME", "open_common", eVarA);
        } catch (Throwable unused) {
        }
    }

    public static void h() {
        try {
            Context context = c;
            if (context != null) {
                String strP = bo.p(context);
                if (!TextUtils.isEmpty(r) && !TextUtils.isEmpty(strP) && r.equals(strP) && System.currentTimeMillis() - s < 60000) {
                    return;
                }
                if (!TextUtils.isEmpty(strP)) {
                    r = strP;
                }
            } else if (System.currentTimeMillis() - s < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                return;
            }
            s = System.currentTimeMillis();
            q.clear();
            Iterator it = Collections.list(DeviceInfoProxy.getNetworkInterfaces(TokenCert.with("bpea-auto_create_com_amap_api_col_s_bl_h_java_net_NetworkInterface_getNetworkInterfaces"))).iterator();
            while (it.hasNext()) {
                NetworkInterface networkInterface = (NetworkInterface) it.next();
                if (!networkInterface.getInterfaceAddresses().isEmpty()) {
                    String displayName = networkInterface.getDisplayName();
                    Iterator<InterfaceAddress> it2 = networkInterface.getInterfaceAddresses().iterator();
                    int i2 = 0;
                    while (it2.hasNext()) {
                        InetAddress address = it2.next().getAddress();
                        if (address instanceof Inet6Address) {
                            if (!a((Inet6Address) address)) {
                                i2 |= 2;
                            }
                        } else if (address instanceof Inet4Address) {
                            Inet4Address inet4Address = (Inet4Address) address;
                            if (!a(inet4Address) && !DeviceInfoProxy.getHostAddress(inet4Address, (Cert) TokenCert.with("bpea-auto_create_com_amap_api_col_s_bl_h_java_net_Inet4Address_getHostAddress")).startsWith(bw.c("FMTkyLjE2OC40My4"))) {
                                i2 |= 1;
                            }
                        }
                    }
                    if (i2 != 0 && displayName != null) {
                        if (displayName.startsWith("wlan")) {
                            q.put("WIFI", Integer.valueOf(i2));
                        } else if (displayName.startsWith("rmnet")) {
                            q.put("MOBILE", Integer.valueOf(i2));
                        }
                    }
                }
            }
        } catch (Throwable th) {
            ci.a(th, "at", "ipstack");
        }
    }

    public static boolean b() {
        Integer num;
        Context context = c;
        if (context == null) {
            return false;
        }
        String strP = bo.p(context);
        if (TextUtils.isEmpty(strP) || (num = q.get(strP.toUpperCase())) == null || num.intValue() < 2) {
            return false;
        }
        return true;
    }

    public static class d {
        public bv a;
        public String b;
        public a c;

        public d() {
        }

        public /* synthetic */ d(byte b) {
            this();
        }
    }

    public static void a(Context context) {
        if (context != null) {
            c = context.getApplicationContext();
        }
    }

    public static void b(Context context) {
        if (context == null) {
            return;
        }
        o = co.a(context, "open_common", "a2", true);
    }

    public static boolean a(InetAddress inetAddress) {
        if (!inetAddress.isLoopbackAddress() && !inetAddress.isLinkLocalAddress() && !inetAddress.isAnyLocalAddress()) {
            return false;
        }
        return true;
    }

    public static void c(dc.c cVar) {
        if (cVar == null || !j) {
            return;
        }
        synchronized (D) {
            D.offer(cVar);
            dc.a();
        }
    }

    public static void d(Context context) {
        try {
            if (w) {
                return;
            }
            cf.d = co.a(context, "open_common", "a4", true);
            cf.e = co.a(context, "open_common", "a5", true);
            w = true;
        } catch (Throwable unused) {
        }
    }

    public static void a(bv bvVar) {
        if (bvVar != null) {
            try {
                if (TextUtils.isEmpty(bvVar.b())) {
                    return;
                }
                String strD = bvVar.d();
                if (TextUtils.isEmpty(strD)) {
                    strD = bvVar.c();
                }
                if (TextUtils.isEmpty(strD)) {
                    return;
                }
                cf.a(bvVar.b(), strD);
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void b(String str) {
        if (u == null) {
            return;
        }
        if (u.containsKey(str)) {
            u.remove(str);
        }
    }

    public static synchronized long c(String str) {
        try {
            if (f5145t == null) {
                f5145t = new ConcurrentHashMap<>(8);
            }
            if (f5145t.containsKey(str)) {
                return f5145t.get(str).longValue();
            }
        } catch (Throwable th) {
            ci.a(th, "at", "glcut");
        }
        return 0L;
    }

    public static boolean d(String str) {
        e eVarA;
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            if (!f || z.get(str) != null) {
                return false;
            }
            Context context = c;
            if (context == null || (eVarA = a(context, b(str, "a14"), "open_common")) == null) {
                return true;
            }
            if (eVarA.a() < x) {
                return true;
            }
            return false;
        } catch (Throwable unused) {
            return true;
        }
    }

    public static void c(Context context) {
        if (context == null) {
            return;
        }
        f = co.a(context, "open_common", "a13", true);
        h = co.a(context, "open_common", "a6", true);
        g = co.a(context, "open_common", "a7", false);
        e = co.a(context, "open_common", "a8", 5000);
        x = co.a(context, "open_common", "a9", 3);
        i = co.a(context, "open_common", "a10", false);
        y = co.a(context, "open_common", "a11", 3);
        j = co.a(context, "open_common", "a12", false);
    }

    public static boolean e(String str) {
        e eVarA;
        if (TextUtils.isEmpty(str) || !i || A.get(str) != null) {
            return false;
        }
        Context context = c;
        if (context == null || (eVarA = a(context, b(str, "a15"), "open_common")) == null) {
            return true;
        }
        if (eVarA.a() >= y) {
            return false;
        }
        return true;
    }

    public static synchronized boolean a(String str) {
        try {
        } catch (Throwable th) {
            ci.a(th, "at", "cslct");
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (v == null) {
            return false;
        }
        if (u == null) {
            u = new ConcurrentHashMap<>(8);
        }
        if (v.containsKey(str) && !u.containsKey(str)) {
            u.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
            return true;
        }
        return false;
    }

    public static void b(dc.c cVar) {
        synchronized (B) {
            boolean z2 = false;
            for (int i2 = 0; i2 < B.size(); i2++) {
                dc.a aVar = B.get(i2);
                if (cVar.c.equals(aVar.b) && cVar.d.equals(aVar.e)) {
                    int i3 = cVar.f5160m;
                    int i4 = aVar.f;
                    if (i3 == i4) {
                        z2 = true;
                        if (i4 == 1) {
                            aVar.i = ((aVar.j.get() * aVar.i) + cVar.f) / (aVar.j.get() + 1);
                        }
                        aVar.j.getAndIncrement();
                    }
                }
            }
            if (!z2) {
                B.add(new dc.a(cVar));
            }
            dc.a();
        }
    }

    public static class b {
        public JSONObject a;
        public JSONObject b;
        public String c;
        public int d = -1;
        public long e;
        public JSONObject f;
        public a g;
        public C0040b h;
        public boolean i;

        public static class a {
            public boolean a;
            public boolean b;
            public JSONObject c;
        }

        /* renamed from: com.amap.api.col.s.bl$b$b, reason: collision with other inner class name */
        public static class C0040b {
            public boolean a;
        }
    }

    public static synchronized void b(String str, boolean z2) {
        a(str, z2, (String) null, (String) null, (String) null);
    }

    public static synchronized void b(String str, long j2) {
        try {
            if (v != null && v.containsKey(str)) {
                if (f5145t == null) {
                    f5145t = new ConcurrentHashMap<>(8);
                }
                f5145t.put(str, Long.valueOf(j2));
                Context context = c;
                if (context != null) {
                    SharedPreferences.Editor editorA = co.a(context, "open_common");
                    co.a(editorA, str, j2);
                    co.a(editorA);
                }
            }
        } catch (Throwable th) {
            ci.a(th, "at", "ucut");
        }
    }

    public static String b(String str, String str2) {
        String strA = bs.a(str.getBytes());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append("_");
        sb.append(strA);
        return StringBuilderCache.release(sb);
    }

    public static void a(boolean z2, String str) {
        try {
            "--markHostNameFailed---hostname=".concat(String.valueOf(str));
            dc.a();
            if (!f && !z2) {
                return;
            }
            if ((!i && z2) || TextUtils.isEmpty(str)) {
                return;
            }
            if (!z2) {
                if (z.get(str) != null) {
                    return;
                }
                z.put(str, Boolean.TRUE);
                a(b(str, "a14"), "open_common");
                return;
            }
            if (A.get(str) != null) {
                return;
            }
            A.put(str, Boolean.TRUE);
            a(b(str, "a15"), "open_common");
        } catch (Throwable unused) {
        }
    }

    public static synchronized boolean a(String str, long j2) {
        long jLongValue;
        boolean z2 = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (j2 > c(str)) {
            if (u != null && u.containsKey(str)) {
                jLongValue = u.get(str).longValue();
            } else {
                jLongValue = 0;
            }
            if (SystemClock.elapsedRealtime() - jLongValue > 30000) {
                z2 = true;
            }
        }
        return z2;
    }

    public static synchronized void a(final String str, boolean z2, final String str2, final String str3, final String str4) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (u == null) {
                u = new ConcurrentHashMap<>(8);
            }
            u.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
            if (v == null) {
                return;
            }
            if (!v.containsKey(str)) {
                return;
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (z2) {
                db.a(true, str);
            }
            ed.a().b(new ee() { // from class: com.amap.api.col.s.bl.1
                public CallbackRunnable _d_p;

                @Override // com.amap.api.col.s.ee
                public final void a() {
                    d dVar = (d) bl.v.get(str);
                    if (dVar == null) {
                        return;
                    }
                    a aVar = dVar.c;
                    b bVarA = bl.a(bl.c, dVar.a, dVar.b, str2, str3, str4);
                    if (bVarA != null && aVar != null) {
                        aVar.a(bVarA);
                    }
                }
            });
        } catch (Throwable th) {
            ci.a(th, "at", "lca");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x02a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x028c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(android.content.Context r20, com.amap.api.col.s.bv r21, java.lang.String r22, com.amap.api.col.s.bl.b r23, org.json.JSONObject r24) {
        /*
            Method dump skipped, instructions count: 730
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.s.bl.a(android.content.Context, com.amap.api.col.s.bv, java.lang.String, com.amap.api.col.s.bl$b, org.json.JSONObject):void");
    }

    public static b a(Context context, bv bvVar, String str, String str2, String str3, String str4) {
        return b(context, bvVar, str, str2, str3, str4);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x014e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x016f A[Catch: all -> 0x020a, TryCatch #7 {all -> 0x020a, blocks: (B:86:0x0164, B:88:0x016f, B:90:0x0176, B:110:0x01cb, B:112:0x01d3, B:109:0x01c8, B:94:0x0181, B:95:0x0185, B:97:0x0191, B:98:0x0197, B:100:0x019f, B:101:0x01a3, B:103:0x01b1, B:105:0x01b6, B:107:0x01be), top: B:129:0x0164, inners: #6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.amap.api.col.s.bl.b b(android.content.Context r21, com.amap.api.col.s.bv r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 527
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.col.s.bl.b(android.content.Context, com.amap.api.col.s.bv, java.lang.String, java.lang.String, java.lang.String, java.lang.String):com.amap.api.col.s.bl$b");
    }
}
