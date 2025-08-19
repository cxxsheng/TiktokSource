package com.amap.api.mapcore2d;

import android.content.Context;

/* loaded from: classes41.dex */
public class fv extends fu {
    public Context b;
    public boolean c;

    @Override // com.amap.api.mapcore2d.fu
    public boolean a() {
        if (cu.r(this.b) == 1 || this.c) {
            return true;
        }
        return false;
    }

    public fv(Context context, boolean z) {
        this.b = context;
        this.c = z;
    }
}
