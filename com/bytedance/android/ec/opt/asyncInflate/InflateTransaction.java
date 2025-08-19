package com.bytedance.android.ec.opt.asyncInflate;

/* loaded from: classes53.dex */
public interface InflateTransaction {
    InflateTransaction addTarget(int i);

    InflateTransaction addTarget(int i, int i2);

    InflateTransaction addTarget(int i, int i2, String str);

    InflateTransaction addTarget(int i, String str);

    void commit();
}
