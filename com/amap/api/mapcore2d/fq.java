package com.amap.api.mapcore2d;

import java.io.File;

/* loaded from: classes41.dex */
public class fq extends fu {
    public int b;
    public String c;

    @Override // com.amap.api.mapcore2d.fu
    public boolean a() {
        if (a(this.c) < this.b) {
            return false;
        }
        return true;
    }

    public int a(String str) {
        int length = 0;
        try {
            File file = new File(str);
            if (!file.exists()) {
                return 0;
            }
            length = file.list().length;
            return length;
        } catch (Throwable th) {
            Cdo.c(th, "fus", "gfn");
            return length;
        }
    }

    public fq(int i, String str, fu fuVar) {
        super(fuVar);
        this.b = i;
        this.c = str;
    }
}
