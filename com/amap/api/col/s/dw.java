package com.amap.api.col.s;

import java.io.File;

/* loaded from: classes41.dex */
public final class dw extends ea {
    public int a;
    public String b;

    @Override // com.amap.api.col.s.ea
    public final boolean a() {
        if (a(this.b) < this.a) {
            return false;
        }
        return true;
    }

    public static int a(String str) {
        int length = 0;
        try {
            File file = new File(str);
            if (!file.exists()) {
                return 0;
            }
            length = file.list().length;
            return length;
        } catch (Throwable th) {
            cl.c(th, "fus", "gfn");
            return length;
        }
    }

    public dw(String str, ea eaVar) {
        super(eaVar);
        this.a = 30;
        this.b = str;
    }
}
