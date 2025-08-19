package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes41.dex */
public final class dx extends ea {
    public String a = "iKey";
    public Context b;
    public boolean d;
    public int e;
    public int f;
    public int g;

    @Override // com.amap.api.col.s.ea
    public final int b() {
        int i;
        if ((bo.n(this.b) == 1 || (i = this.e) <= 0) && ((i = this.g) <= 0 || i >= Integer.MAX_VALUE)) {
            i = UserPublishActiveness.INVALID_VALUE;
        }
        ea eaVar = this.c;
        if (eaVar != null) {
            return Math.max(i, eaVar.b());
        }
        return i;
    }

    @Override // com.amap.api.col.s.ea
    public final boolean a() {
        if (bo.n(this.b) == 1) {
            return true;
        }
        if (!this.d) {
            return false;
        }
        String strA = cj.a(this.b, this.a);
        if (TextUtils.isEmpty(strA)) {
            return true;
        }
        String[] strArrSplit = strA.split("\\|");
        if (strArrSplit != null && strArrSplit.length >= 2) {
            if (!bw.a(System.currentTimeMillis(), "yyyyMMdd").equals(strArrSplit[0]) || Integer.parseInt(strArrSplit[1]) < this.f) {
                return true;
            }
            return false;
        }
        cj.b(this.b, this.a);
        return true;
    }

    @Override // com.amap.api.col.s.ea
    public final void a(int i) {
        if (bo.n(this.b) == 1) {
            return;
        }
        String strA = bw.a(System.currentTimeMillis(), "yyyyMMdd");
        String strA2 = cj.a(this.b, this.a);
        if (!TextUtils.isEmpty(strA2)) {
            String[] strArrSplit = strA2.split("\\|");
            if (strArrSplit != null && strArrSplit.length >= 2) {
                if (strA.equals(strArrSplit[0])) {
                    i += Integer.parseInt(strArrSplit[1]);
                }
            } else {
                cj.b(this.b, this.a);
            }
        }
        cj.a(this.b, this.a, strA + "|" + i);
    }

    public dx(Context context, boolean z, int i, int i2, String str, int i3) {
        a(context, z, i, i2, str, i3);
    }

    private void a(Context context, boolean z, int i, int i2, String str, int i3) {
        this.b = context;
        this.d = z;
        this.e = i;
        this.f = i2;
        this.a = str;
        this.g = i3;
    }
}
