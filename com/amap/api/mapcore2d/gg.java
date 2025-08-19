package com.amap.api.mapcore2d;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.autonavi.amap.mapcore2d.Inner_3dMap_location;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class gg extends Inner_3dMap_location {
    public boolean a;
    public String b;
    public String c;
    public int d;
    public String e;
    public String f;
    public JSONObject g;
    public String h;
    public String i;
    public long j;
    public String k;

    public gg(String str) {
        super(str);
        this.c = "";
        this.e = "";
        this.f = "new";
        this.h = "";
        this.a = true;
        this.i = "";
    }

    public final String a() {
        return this.b;
    }

    public final void a(String str) {
        this.b = str;
    }

    public final String b() {
        return this.c;
    }

    public final void b(String str) {
        this.c = str;
    }

    public final int c() {
        return this.d;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(java.lang.String r3) {
        /*
            r2 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L21
            java.lang.String r1 = r2.getProvider()
            java.lang.String r0 = "gps"
            boolean r0 = r1.equals(r0)
            r1 = 0
            if (r0 == 0) goto L16
            r2.d = r1
            return
        L16:
            java.lang.String r0 = "0"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L23
            r2.d = r1
            return
        L21:
            r0 = -1
            goto L2c
        L23:
            java.lang.String r0 = "1"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L21
            r0 = 1
        L2c:
            r2.d = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.mapcore2d.gg.c(java.lang.String):void");
    }

    public final String d() {
        return this.e;
    }

    public final void d(String str) {
        this.e = str;
    }

    public final JSONObject e() {
        return this.g;
    }

    public final void e(String str) {
        this.desc = str;
    }

    @Override // com.autonavi.amap.mapcore2d.Inner_3dMap_location
    public final void setFloor(String str) {
        if (!TextUtils.isEmpty(str)) {
            str = str.replace("F", "");
            try {
                Integer.parseInt(str);
            } catch (Throwable th) {
                gu.a(th, "MapLocationModel", "setFloor");
                str = null;
            }
        }
        this.floor = str;
    }

    @Override // com.autonavi.amap.mapcore2d.Inner_3dMap_location
    public final JSONObject toJson(int i) {
        try {
            JSONObject json = super.toJson(i);
            if (i == 1) {
                json.put("retype", this.e);
                json.put("cens", this.i);
                json.put("poiid", this.buildingId);
                json.put("floor", this.floor);
                json.put("coord", this.d);
                json.put("mcell", this.h);
                json.put("desc", this.desc);
                json.put("address", getAddress());
                if (this.g != null && gy.a(json, "offpct")) {
                    json.put("offpct", JSONObjectProtectorUtils.getString(this.g, "offpct"));
                }
            } else if (i != 2 && i != 3) {
                return json;
            }
            json.put("type", this.f);
            json.put("isReversegeo", this.a);
            return json;
        } catch (Throwable th) {
            gu.a(th, "MapLocationModel", "toStr");
            return null;
        }
    }

    @Override // com.autonavi.amap.mapcore2d.Inner_3dMap_location
    public final String toStr(int i) {
        JSONObject json;
        try {
            json = super.toJson(i);
            json.put("nb", this.k);
        } catch (Throwable th) {
            gu.a(th, "MapLocationModel", "toStr part2");
            json = null;
        }
        if (json == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json);
    }
}
