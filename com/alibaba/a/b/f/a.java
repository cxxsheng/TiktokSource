package com.alibaba.a.b.f;

import com.alibaba.a.b.d.i;
import com.alibaba.a.b.d.j;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes41.dex */
public class a implements b {
    public String a;
    public String b;
    public boolean c;

    public a(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    @Override // com.alibaba.a.b.f.b
    public String a() {
        return this.a;
    }

    @Override // com.alibaba.a.b.f.b
    public String a(String str) {
        if (this.a == null || this.b == null) {
            i.a("BaseRequestAuth", "There is no appkey,please check it!");
            return null;
        }
        if (str == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(this.b);
        return j.a(j.c(StringBuilderCache.release(sb).getBytes()));
    }

    public boolean b() {
        return this.c;
    }
}
