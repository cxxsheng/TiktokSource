package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: classes41.dex */
public final class dz extends ea {
    public int a;
    public long b;
    public String d;
    public Context e;

    @Override // com.amap.api.col.s.ea
    public final boolean a() throws NumberFormatException {
        long j = 0;
        if (this.b == 0) {
            String strA = cj.a(this.e, this.d);
            if (!TextUtils.isEmpty(strA)) {
                j = Long.parseLong(strA);
            }
            this.b = j;
        }
        if (System.currentTimeMillis() - this.b < this.a) {
            return false;
        }
        return true;
    }

    @Override // com.amap.api.col.s.ea
    public final void a(boolean z) {
        super.a(z);
        if (z) {
            String str = this.d;
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.b = jCurrentTimeMillis;
            cj.a(this.e, str, String.valueOf(jCurrentTimeMillis));
        }
    }

    public dz(Context context, int i, String str, ea eaVar) {
        super(eaVar);
        this.a = i;
        this.d = str;
        this.e = context;
    }
}
