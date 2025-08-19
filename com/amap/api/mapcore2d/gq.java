package com.amap.api.mapcore2d;

import O.O;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;
import java.util.Locale;

/* loaded from: classes41.dex */
public final class gq {
    public static gq b;
    public er a;
    public Context c;
    public int d;
    public int e = gu.f;
    public boolean f;
    public int g;

    public gq(Context context) {
        try {
            cw.a().a(context);
        } catch (Throwable unused) {
        }
        this.c = context;
        this.a = er.a();
    }

    public static gq a(Context context) {
        if (b == null) {
            b = new gq(context);
        }
        return b;
    }

    public final ey a(gr grVar) throws cp {
        long jB = gy.b();
        ey eyVarA = this.a.a(grVar, this.f || gy.e(this.c));
        this.d = Long.valueOf(gy.b() - jB).intValue();
        return eyVarA;
    }

    public final gr a(Context context, byte[] bArr, String str) {
        String str2;
        try {
            HashMap map = new HashMap(16);
            gr grVar = new gr(context, gu.b());
            try {
                map.put("Content-Type", "application/octet-stream");
                map.put("Accept-Encoding", "gzip");
                map.put("gzipped", ProfileManager.VERSION);
                map.put("Connection", "Keep-Alive");
                map.put("User-Agent", "AMAP_Location_SDK_Android 4.7.0");
                map.put("KEY", cq.f(context));
                map.put("enginever", "5.1");
                String strA = ct.a();
                String strA2 = ct.a(context, strA, O.C("key=", cq.f(context)));
                map.put("ts", strA);
                map.put("scode", strA2);
                map.put("encr", ProfileManager.VERSION);
                grVar.b(map);
                grVar.r();
                grVar.a(String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s&loc_channel=%s", "4.7.0", "loc", 3));
                grVar.q();
                grVar.b(str);
                grVar.b(gy.a(bArr));
                grVar.a(cy.a(context));
                HashMap map2 = new HashMap(16);
                map2.put("output", "bin");
                map2.put("policy", "3103");
                int i = this.g;
                if (i == 0) {
                    map2.remove("custom");
                } else {
                    if (i != 1) {
                        str2 = i == 2 ? "language:en" : "language:cn";
                        map2.remove("custom");
                    }
                    map2.put("custom", str2);
                }
                grVar.a(map2);
                grVar.a(this.e);
                grVar.b(this.e);
                if ((!this.f && !gy.e(context)) || !str.startsWith("http:")) {
                    return grVar;
                }
                grVar.b(grVar.h().replace("https:", "https:"));
                return grVar;
            } catch (Throwable unused) {
                return grVar;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public final void a(long j, boolean z) {
        try {
            this.f = z;
            try {
                cw.a().a(z);
            } catch (Throwable unused) {
            }
            this.e = Long.valueOf(j).intValue();
            this.g = 0;
        } catch (Throwable th) {
            gu.a(th, "LocNetManager", "setOption");
        }
    }
}
