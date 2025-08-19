package com.amap.api.mapcore2d;

import android.text.TextUtils;
import java.net.Proxy;
import java.util.Map;

/* loaded from: classes41.dex */
public abstract class ew {
    public int c = 20000;
    public int d = 20000;
    public Proxy e;

    public byte[] a_() {
        return null;
    }

    public abstract Map<String, String> f();

    public abstract Map<String, String> g();

    public abstract String h();

    public String m() {
        return "";
    }

    public boolean o() {
        return false;
    }

    public boolean n() {
        return !TextUtils.isEmpty(m());
    }

    public byte[] p() {
        byte[] bArrA_ = a_();
        if (bArrA_ == null || bArrA_.length == 0) {
            String strA = eu.a(g());
            if (!TextUtils.isEmpty(strA)) {
                return db.a(strA);
            }
            return bArrA_;
        }
        return bArrA_;
    }

    public String l() {
        byte[] bArrA_ = a_();
        if (bArrA_ != null && bArrA_.length != 0) {
            Map<String, String> mapG = g();
            if (mapG == null) {
                return h();
            }
            String strA = eu.a(mapG);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(h());
            stringBuffer.append("?");
            stringBuffer.append(strA);
            return stringBuffer.toString();
        }
        return h();
    }

    public final void a(int i) {
        this.c = i;
    }

    public final void b(int i) {
        this.d = i;
    }

    public final void a(Proxy proxy) {
        this.e = proxy;
    }
}
