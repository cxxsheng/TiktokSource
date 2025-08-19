package com.amap.api.col.s;

import android.content.Context;

/* loaded from: classes41.dex */
public final class eb extends ea {
    public Context a;
    public boolean b;

    @Override // com.amap.api.col.s.ea
    public final boolean a() {
        if (bo.n(this.a) == 1 || this.b) {
            return true;
        }
        return false;
    }

    public eb(Context context) {
        this.a = context;
    }
}
