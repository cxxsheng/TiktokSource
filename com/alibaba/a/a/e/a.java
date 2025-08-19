package com.alibaba.a.a.e;

import com.alibaba.a.b.d.i;
import com.alibaba.a.b.d.t;
import java.util.Map;

/* loaded from: classes41.dex */
public class a {
    public static final String a = null;
    public static a b;

    public static synchronized a a() {
        if (b == null) {
            b = new a();
        }
        return b;
    }

    public void a(Map<String, String> map) {
        if (map == null) {
            return;
        }
        i.a(a, "[sendToUT]:", " args:", map);
        if (com.alibaba.a.b.a.h) {
            com.alibaba.a.b.a.a(map.get(com.alibaba.a.b.e.a.PAGE.toString()), map.get(com.alibaba.a.b.e.a.EVENTID.toString()), map.get(com.alibaba.a.b.e.a.ARG1.toString()), map.get(com.alibaba.a.b.e.a.ARG2.toString()), map.get(com.alibaba.a.b.e.a.ARG3.toString()), map);
        } else {
            map.put("_fuamf", "yes");
            t.a(map);
        }
    }
}
