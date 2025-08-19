package com.alibaba.a.a.f;

/* loaded from: classes13.dex */
public class a {
    public static int a(String str) {
        if (!b.a(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }
}
