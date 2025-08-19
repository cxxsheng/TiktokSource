package com.amap.api.mapcore2d;

import android.content.Context;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes41.dex */
public class fr extends fu {
    public Context b;
    public boolean c;
    public int d;
    public int e;

    @Override // com.amap.api.mapcore2d.fu
    public int b() {
        int i;
        if (cu.r(this.b) == 1 || (i = this.d) <= 0) {
            i = UserPublishActiveness.INVALID_VALUE;
        }
        fu fuVar = this.a;
        if (fuVar != null) {
            return Math.max(i, fuVar.b());
        }
        return i;
    }

    @Override // com.amap.api.mapcore2d.fu
    public boolean a() {
        if (cu.r(this.b) == 1) {
            return true;
        }
        if (!this.c) {
            return false;
        }
        String strA = dm.a(this.b, "iKey");
        if (TextUtils.isEmpty(strA)) {
            return true;
        }
        String[] strArrSplit = strA.split("\\|");
        if (strArrSplit != null && strArrSplit.length >= 2) {
            if (!db.a(System.currentTimeMillis(), "yyyyMMdd").equals(strArrSplit[0]) || Integer.parseInt(strArrSplit[1]) < this.e) {
                return true;
            }
            return false;
        }
        dm.b(this.b, "iKey");
        return true;
    }

    @Override // com.amap.api.mapcore2d.fu
    public void a(int i) {
        if (cu.r(this.b) == 1) {
            return;
        }
        String strA = db.a(System.currentTimeMillis(), "yyyyMMdd");
        String strA2 = dm.a(this.b, "iKey");
        if (!TextUtils.isEmpty(strA2)) {
            String[] strArrSplit = strA2.split("\\|");
            if (strArrSplit != null && strArrSplit.length >= 2) {
                if (strA.equals(strArrSplit[0])) {
                    i += Integer.parseInt(strArrSplit[1]);
                }
            } else {
                dm.b(this.b, "iKey");
            }
        }
        dm.a(this.b, "iKey", strA + "|" + i);
    }

    public fr(Context context, boolean z, int i, int i2) {
        this.b = context;
        this.c = z;
        this.d = i;
        this.e = i2;
    }
}
