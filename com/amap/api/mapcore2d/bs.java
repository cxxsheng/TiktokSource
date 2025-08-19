package com.amap.api.mapcore2d;

import android.graphics.PointF;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes41.dex */
public class bs implements Cloneable {
    public int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final boolean f;
    public PointF g;
    public int h = -1;
    public boolean i;
    public String j;

    public String c() {
        return this.j;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public bs clone() {
        return new bs(this);
    }

    public int hashCode() {
        return (this.b * 7) + (this.c * 11) + (this.d * 13) + this.e;
    }

    public void b() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(this.c);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(this.d);
        if (this.f && q.i == 1) {
            sb.append(GeckoXAdapter.INVALID_BUCKET_ID);
        }
        this.j = sb.toString();
    }

    public String toString() {
        return this.b + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.c + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.d + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.e;
    }

    public bs(bs bsVar) {
        this.b = bsVar.b;
        this.c = bsVar.c;
        this.d = bsVar.d;
        this.e = bsVar.e;
        this.g = bsVar.g;
        this.a = bsVar.a;
        this.f = !cl.a(r3, r2, r1);
        b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bs)) {
            return false;
        }
        bs bsVar = (bs) obj;
        if (this.b == bsVar.b && this.c == bsVar.c && this.d == bsVar.d && this.e == bsVar.e) {
            return true;
        }
        return false;
    }

    public bs(int i, int i2, int i3, int i4) {
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = !cl.a(i, i2, i3);
        b();
    }
}
