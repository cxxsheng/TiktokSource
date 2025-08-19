package com.alibaba.a.a.a;

import com.alibaba.a.b.d.i;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes41.dex */
public enum f {
    ALARM(65501, 30, "alarmData", 5000),
    COUNTER(65502, 30, "counterData", 5000),
    OFFLINE_COUNTER(65133, 30, "counterData", 5000),
    STAT(65503, 30, "statData", 5000);

    public static String e = "EventType";
    public int f;
    public int h;
    public String i;
    public int l;
    public int j = 25;
    public int k = 180;
    public boolean g = true;

    f(int i, int i2, String str, int i3) {
        this.f = i;
        this.h = i2;
        this.i = str;
        this.l = i3;
    }

    public static f b(int i) {
        for (f fVar : values()) {
            if (fVar != null && fVar.a() == i) {
                return fVar;
            }
        }
        return null;
    }

    public int a() {
        return this.f;
    }

    public void a(int i) {
        String str = e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append("");
        i.a(str, "[setTriggerCount]", this.i, StringBuilderCache.release(sb));
        this.h = i;
    }

    public void a(boolean z) {
        this.g = z;
    }

    public boolean b() {
        return this.g;
    }

    public int c() {
        return this.h;
    }

    public void c(int i) {
        this.j = i;
        this.k = i;
    }

    public String d() {
        return this.i;
    }

    public void d(int i) {
        this.l = i;
    }

    public int e() {
        return this.j;
    }

    public int f() {
        return this.k;
    }

    public int g() {
        return this.l;
    }
}
