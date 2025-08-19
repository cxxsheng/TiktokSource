package com.amap.api.mapcore2d;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.cast.linkcommon.cybergarage.upnp.UPnP;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.unity3d.player.api.BuildConfig;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class cr {
    public static int a = -1;
    public static String b = "";

    public static class b extends es {
        public String f;
        public Map<String, String> g;
        public boolean h;

        @Override // com.amap.api.mapcore2d.es
        public byte[] b() {
            return null;
        }

        @Override // com.amap.api.mapcore2d.es
        public String d() {
            return UPnP.VERSION;
        }

        @Override // com.amap.api.mapcore2d.ew
        public Map<String, String> f() {
            return null;
        }

        public boolean a() {
            return this.h;
        }

        @Override // com.amap.api.mapcore2d.es
        public byte[] c() {
            return db.a(db.a(q()));
        }

        @Override // com.amap.api.mapcore2d.ew
        public String h() {
            if (this.h) {
                return "https://restapi.amap.com/v3/iasdkauth";
            }
            return "http://restapi.amap.com/v3/iasdkauth";
        }

        private Map<String, String> q() {
            String strV = cu.v(this.a);
            if (TextUtils.isEmpty(strV)) {
                strV = cu.i(this.a);
            }
            if (!TextUtils.isEmpty(strV)) {
                StringBuilder sb = new StringBuilder(strV);
                sb.reverse();
                strV = cx.b(sb.toString());
            }
            HashMap map = new HashMap();
            map.put("authkey", this.f);
            map.put("plattype", "android");
            map.put("product", this.b.a());
            map.put("version", this.b.b());
            map.put("output", "json");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(Build.VERSION.SDK_INT);
            sb2.append("");
            map.put("androidversion", StringBuilderCache.release(sb2));
            map.put("deviceId", strV);
            map.put("manufacture", Build.MANUFACTURER);
            Map<String, String> map2 = this.g;
            if (map2 != null && !map2.isEmpty()) {
                map.putAll(this.g);
            }
            map.put("abitype", db.a(this.a));
            map.put("ext", this.b.e());
            return map;
        }

        public b(Context context, da daVar, String str, Map<String, String> map) {
            super(context, daVar);
            this.f = str;
            this.g = map;
            this.h = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fb  */
    /* JADX WARN: Type inference failed for: r28v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r28v3 */
    /* JADX WARN: Type inference failed for: r28v4 */
    /* JADX WARN: Type inference failed for: r28v5 */
    /* JADX WARN: Type inference failed for: r28v6 */
    /* JADX WARN: Type inference failed for: r28v7 */
    /* JADX WARN: Type inference failed for: r28v8, types: [com.amap.api.mapcore2d.da] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.amap.api.mapcore2d.cr.a a(android.content.Context r28, com.amap.api.mapcore2d.da r29, java.lang.String r30, java.util.Map<java.lang.String, java.lang.String> r31, boolean r32) throws com.amap.api.mapcore2d.cp {
        /*
            Method dump skipped, instructions count: 738
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.mapcore2d.cr.a(android.content.Context, com.amap.api.mapcore2d.da, java.lang.String, java.util.Map, boolean):com.amap.api.mapcore2d.cr$a");
    }

    public static void a(JSONObject jSONObject, a.e eVar) {
        if (eVar == null || jSONObject == null) {
            return;
        }
        eVar.a = a(jSONObject.optString("able"), false);
    }

    public static void a(a aVar, JSONObject jSONObject) {
        try {
            if (db.a(jSONObject, "11B")) {
                aVar.h = JSONObjectProtectorUtils.getJSONObject(jSONObject, "11B");
            }
            if (db.a(jSONObject, "11C")) {
                aVar.k = JSONObjectProtectorUtils.getJSONObject(jSONObject, "11C");
            }
            if (db.a(jSONObject, "11I")) {
                aVar.l = JSONObjectProtectorUtils.getJSONObject(jSONObject, "11I");
            }
            if (db.a(jSONObject, "11H")) {
                aVar.f5186m = JSONObjectProtectorUtils.getJSONObject(jSONObject, "11H");
            }
            if (db.a(jSONObject, "11E")) {
                aVar.n = JSONObjectProtectorUtils.getJSONObject(jSONObject, "11E");
            }
            if (db.a(jSONObject, "11F")) {
                aVar.o = JSONObjectProtectorUtils.getJSONObject(jSONObject, "11F");
            }
            if (db.a(jSONObject, "13A")) {
                aVar.q = JSONObjectProtectorUtils.getJSONObject(jSONObject, "13A");
            }
            if (db.a(jSONObject, "13J")) {
                aVar.i = JSONObjectProtectorUtils.getJSONObject(jSONObject, "13J");
            }
            if (db.a(jSONObject, "11G")) {
                aVar.p = JSONObjectProtectorUtils.getJSONObject(jSONObject, "11G");
            }
            if (db.a(jSONObject, "006")) {
                aVar.r = JSONObjectProtectorUtils.getJSONObject(jSONObject, "006");
            }
            if (db.a(jSONObject, "010")) {
                aVar.s = JSONObjectProtectorUtils.getJSONObject(jSONObject, "010");
            }
            if (db.a(jSONObject, "11Z")) {
                JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "11Z");
                a.b bVar = new a.b();
                a(jSONObject2, bVar);
                aVar.C = bVar;
            }
            if (db.a(jSONObject, "135")) {
                aVar.j = JSONObjectProtectorUtils.getJSONObject(jSONObject, "135");
            }
            if (db.a(jSONObject, "13S")) {
                aVar.g = JSONObjectProtectorUtils.getJSONObject(jSONObject, "13S");
            }
            if (db.a(jSONObject, "121")) {
                JSONObject jSONObject3 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "121");
                a.b bVar2 = new a.b();
                a(jSONObject3, bVar2);
                aVar.D = bVar2;
            }
            if (db.a(jSONObject, "122")) {
                JSONObject jSONObject4 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "122");
                a.b bVar3 = new a.b();
                a(jSONObject4, bVar3);
                aVar.E = bVar3;
            }
            if (db.a(jSONObject, BuildConfig.VERSION_CODE)) {
                JSONObject jSONObject5 = JSONObjectProtectorUtils.getJSONObject(jSONObject, BuildConfig.VERSION_CODE);
                a.b bVar4 = new a.b();
                a(jSONObject5, bVar4);
                aVar.F = bVar4;
            }
            if (db.a(jSONObject, "011")) {
                aVar.c = JSONObjectProtectorUtils.getJSONObject(jSONObject, "011");
            }
            if (db.a(jSONObject, "012")) {
                aVar.d = JSONObjectProtectorUtils.getJSONObject(jSONObject, "012");
            }
            if (db.a(jSONObject, "013")) {
                aVar.e = JSONObjectProtectorUtils.getJSONObject(jSONObject, "013");
            }
            if (db.a(jSONObject, "014")) {
                aVar.f = JSONObjectProtectorUtils.getJSONObject(jSONObject, "014");
            }
            if (db.a(jSONObject, "145")) {
                aVar.f5187t = JSONObjectProtectorUtils.getJSONObject(jSONObject, "145");
            }
            if (db.a(jSONObject, "14B")) {
                aVar.u = JSONObjectProtectorUtils.getJSONObject(jSONObject, "14B");
            }
            if (db.a(jSONObject, "14D")) {
                aVar.v = JSONObjectProtectorUtils.getJSONObject(jSONObject, "14D");
            }
        } catch (Throwable th) {
            Cdo.c(th, "at", "pe");
        }
    }

    public static class a {
        public c A;
        public c B;
        public b C;
        public b D;
        public b E;
        public b F;
        public f G;
        public boolean H;
        public String a;
        public int b = -1;
        public JSONObject c;
        public JSONObject d;
        public JSONObject e;
        public JSONObject f;
        public JSONObject g;
        public JSONObject h;
        public JSONObject i;
        public JSONObject j;
        public JSONObject k;
        public JSONObject l;

        /* renamed from: m, reason: collision with root package name */
        public JSONObject f5186m;
        public JSONObject n;
        public JSONObject o;
        public JSONObject p;
        public JSONObject q;
        public JSONObject r;
        public JSONObject s;

        /* renamed from: t, reason: collision with root package name */
        public JSONObject f5187t;
        public JSONObject u;
        public JSONObject v;
        public JSONObject w;
        public C0044a x;
        public d y;
        public e z;

        /* renamed from: com.amap.api.mapcore2d.cr$a$a, reason: collision with other inner class name */
        public static class C0044a {
            public boolean a;
            public boolean b;
            public JSONObject c;
        }

        public static class b {
            public boolean a;
            public String b;
            public String c;
            public String d;
            public boolean e;
        }

        public static class c {
            public String a;
            public String b;
        }

        public static class d {
            public String a;
            public String b;
            public String c;
        }

        public static class e {
            public boolean a;
        }

        public static class f {
            public boolean a;
            public boolean b;
            public boolean c;
            public String d;
            public String e;
            public String f;
        }

        public boolean a() {
            return this.H;
        }
    }

    public static void a(JSONObject jSONObject, a.c cVar) {
        if (jSONObject != null) {
            try {
                String strA = a(jSONObject, "md5");
                String strA2 = a(jSONObject, "url");
                cVar.b = strA;
                cVar.a = strA2;
            } catch (Throwable th) {
                dl.a(th, "at", "psc");
            }
        }
    }

    public static void a(JSONObject jSONObject, a.b bVar) {
        if (bVar != null) {
            try {
                String strA = a(jSONObject, "m");
                String strA2 = a(jSONObject, "u");
                String strA3 = a(jSONObject, "v");
                String strA4 = a(jSONObject, "able");
                String strA5 = a(jSONObject, "on");
                bVar.c = strA;
                bVar.b = strA2;
                bVar.d = strA3;
                bVar.a = a(strA4, false);
                bVar.e = a(strA5, true);
            } catch (Throwable th) {
                dl.a(th, "at", "pe");
            }
        }
    }

    public static void a(JSONObject jSONObject, a.f fVar) {
        if (fVar != null) {
            try {
                String strA = a(jSONObject, "md5");
                String strA2 = a(jSONObject, "md5info");
                String strA3 = a(jSONObject, "url");
                String strA4 = a(jSONObject, "able");
                String strA5 = a(jSONObject, "on");
                String strA6 = a(jSONObject, "mobileable");
                fVar.e = strA;
                fVar.f = strA2;
                fVar.d = strA3;
                fVar.a = a(strA4, false);
                fVar.b = a(strA5, false);
                fVar.c = a(strA6, false);
            } catch (Throwable th) {
                dl.a(th, "at", "pes");
            }
        }
    }

    public static String a(JSONObject jSONObject, String str) {
        if (jSONObject == null || !jSONObject.has(str) || JSONObjectProtectorUtils.getString(jSONObject, str).equals("[]")) {
            return "";
        }
        return jSONObject.optString(str);
    }

    public static void a(Context context, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "15K");
            boolean zA = a(jSONObject2.optString("isTargetAble"), false);
            if (!a(jSONObject2.optString("able"), false)) {
                cw.a().b(context);
            } else {
                cw.a().a(context, zA);
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void a(JSONObject jSONObject, a.d dVar) {
        if (jSONObject != null) {
            try {
                String strA = a(jSONObject, "md5");
                String strA2 = a(jSONObject, "url");
                String strA3 = a(jSONObject, "sdkversion");
                if (!TextUtils.isEmpty(strA) && !TextUtils.isEmpty(strA2) && !TextUtils.isEmpty(strA3)) {
                    dVar.a = strA2;
                    dVar.b = strA;
                    dVar.c = strA3;
                }
            } catch (Throwable th) {
                dl.a(th, "at", "psu");
            }
        }
    }

    public static boolean a(String str, boolean z) {
        try {
            if (TextUtils.isEmpty(str)) {
                return z;
            }
            String[] strArrSplit = URLDecoder.decode(str).split("/");
            if (strArrSplit[strArrSplit.length - 1].charAt(4) % 2 == 1) {
                return true;
            }
            return false;
        } catch (Throwable unused) {
            return z;
        }
    }

    public static a a(Context context, da daVar, String str, Map<String, String> map) {
        return a(context, daVar, str, map, false);
    }
}
