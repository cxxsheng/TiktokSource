package com.amap.api.mapcore2d;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: classes41.dex */
public class ft extends fu {
    public int b;
    public long c;
    public String d;
    public Context e;

    @Override // com.amap.api.mapcore2d.fu
    public boolean a() {
        if (this.c == 0) {
            this.c = a(this.d);
        }
        if (System.currentTimeMillis() - this.c < this.b) {
            return false;
        }
        return true;
    }

    @Override // com.amap.api.mapcore2d.fu
    public void a(boolean z) {
        super.a(z);
        if (z) {
            a(this.d, System.currentTimeMillis());
        }
    }

    private long a(String str) {
        String strA = dm.a(this.e, str);
        if (TextUtils.isEmpty(strA)) {
            return 0L;
        }
        return Long.parseLong(strA);
    }

    private void a(String str, long j) {
        this.c = j;
        dm.a(this.e, str, String.valueOf(j));
    }

    public ft(Context context, int i, String str, fu fuVar) {
        super(fuVar);
        this.b = i;
        this.d = str;
        this.e = context;
    }
}
