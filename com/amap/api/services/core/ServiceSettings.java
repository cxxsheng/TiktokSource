package com.amap.api.services.core;

import android.content.Context;
import com.amap.api.col.s.ao;
import com.amap.api.col.s.bm;
import com.amap.api.col.s.bq;
import com.amap.api.col.s.bt;
import com.amap.api.col.s.h;
import com.amap.api.col.s.i;

/* loaded from: classes41.dex */
public class ServiceSettings {
    public static ServiceSettings c;
    public String a = "zh-CN";
    public int b = 1;
    public int d = 20000;
    public int e = 20000;

    public int getConnectionTimeOut() {
        return this.d;
    }

    public String getLanguage() {
        return this.a;
    }

    public int getProtocol() {
        return this.b;
    }

    public int getSoTimeOut() {
        return this.e;
    }

    public static ServiceSettings getInstance() {
        if (c == null) {
            c = new ServiceSettings();
        }
        return c;
    }

    public void destroyInnerAsynThreadPool() {
        try {
            ao.b();
        } catch (Throwable th) {
            i.a(th, "ServiceSettings", "destroyInnerAsynThreadPool");
        }
    }

    public void setApiKey(String str) {
        bm.a(str);
    }

    public void setLanguage(String str) {
        this.a = str;
    }

    public void setConnectionTimeOut(int i) {
        if (i < 5000) {
            this.d = 5000;
        } else if (i > 30000) {
            this.d = 30000;
        } else {
            this.d = i;
        }
    }

    public void setProtocol(int i) {
        boolean z;
        this.b = i;
        bq bqVarA = bq.a();
        if (this.b == 2) {
            z = true;
        } else {
            z = false;
        }
        bqVarA.a(z);
    }

    public void setSoTimeOut(int i) {
        if (i < 5000) {
            this.e = 5000;
        } else if (i > 30000) {
            this.e = 30000;
        } else {
            this.e = i;
        }
    }

    public static synchronized void updatePrivacyAgree(Context context, boolean z) {
        bt.a(context, z, h.a(false));
    }

    public static synchronized void updatePrivacyShow(Context context, boolean z, boolean z2) {
        bt.a(context, z, z2, h.a(false));
    }
}
