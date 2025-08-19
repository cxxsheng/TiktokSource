package com.alibaba.a.a;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public class f {
    public static final Map<String, String> a;

    static {
        HashMap map = new HashMap();
        a = map;
        map.put("sdk-version", "2.6.4.8_for_bc_dns");
    }

    public static Map<String, String> a() {
        com.alibaba.a.b.a.c();
        Map<String, String> map = a;
        if (!map.containsKey("sdk-version")) {
            map.put("sdk-version", "2.6.4.8_for_bc_dns");
        }
        return map;
    }
}
