package com.amap.api.mapcore2d;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Locale;
import java.util.Random;

/* loaded from: classes41.dex */
public class ax {
    public static ax b;
    public String a = "http://tm.amap.com";

    public String c() {
        return this.a;
    }

    public static synchronized ax a() {
        if (b == null) {
            b = new ax();
        }
        return b;
    }

    public String d() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("http://grid.amap.com/grid/%d/%d/%d?ds=");
        sb.append(q.i);
        return StringBuilderCache.release(sb);
    }

    public String e() {
        return String.format(Locale.US, "http://mst0%d.is.autonavi.com", Integer.valueOf((new Random(System.currentTimeMillis()).nextInt(100000) % 4) + 1));
    }

    public String b() {
        String str;
        int iNextInt = new Random(System.currentTimeMillis()).nextInt(100000) % 4;
        if (q.f5216m == 2) {
            str = String.format(Locale.US, "http://wprd0%d.is.autonavi.com", Integer.valueOf(iNextInt + 1));
        } else {
            str = String.format(Locale.US, "http://webrd0%d.is.autonavi.com", Integer.valueOf(iNextInt + 1));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(q.a());
        return StringBuilderCache.release(sb);
    }
}
