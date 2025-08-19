package com.alipay.sdk.m.n0;

import android.content.Context;
import java.util.zip.Adler32;

/* loaded from: classes41.dex */
public class c {
    public static b a;
    public static final Object b = new Object();

    public static synchronized b b(Context context) {
        b bVar = a;
        if (bVar != null) {
            return bVar;
        }
        if (context != null) {
            b bVarA = a(context);
            a = bVarA;
            return bVarA;
        }
        return null;
    }

    public static long a(b bVar) {
        if (bVar != null) {
            String str = String.format("%s%s%s%s%s", bVar.c(), bVar.d(), Long.valueOf(bVar.a()), bVar.e(), bVar.b());
            if (!com.alipay.sdk.m.l0.f.m176a(str)) {
                Adler32 adler32 = new Adler32();
                adler32.reset();
                adler32.update(str.getBytes());
                return adler32.getValue();
            }
            return 0L;
        }
        return 0L;
    }

    public static b a(Context context) {
        if (context != null) {
            synchronized (b) {
                String strB = d.a(context).b();
                if (!com.alipay.sdk.m.l0.f.m176a(strB)) {
                    if (strB.endsWith("\n")) {
                        strB = strB.substring(0, strB.length() - 1);
                    }
                    b bVar = new b();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String strA = com.alipay.sdk.m.l0.d.a(context);
                    String strB2 = com.alipay.sdk.m.l0.d.b(context);
                    bVar.c(strA);
                    bVar.a(strA);
                    bVar.b(jCurrentTimeMillis);
                    bVar.b(strB2);
                    bVar.d(strB);
                    bVar.a(a(bVar));
                    return bVar;
                }
                return null;
            }
        }
        return null;
    }
}
