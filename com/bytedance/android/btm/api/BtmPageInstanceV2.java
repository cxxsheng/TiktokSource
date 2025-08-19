package com.bytedance.android.btm.api;

import java.lang.ref.WeakReference;

/* loaded from: classes20.dex */
public class BtmPageInstanceV2<T> {
    public final boolean auto;
    public final String btm;
    public final T page;
    public final boolean reuse;
    public final boolean singleton;
    public final String sourceBtmToken;

    public final BtmPageInstance trans2BtmPageInstance() {
        return new BtmPageInstance(new WeakReference(this.page), this.btm, this.auto, this.singleton, this.reuse, this.sourceBtmToken);
    }

    public BtmPageInstanceV2(T t2, String str, boolean z, boolean z2, boolean z3, String str2) {
        this.page = t2;
        this.btm = str;
        this.auto = z;
        this.singleton = z2;
        this.reuse = z3;
        this.sourceBtmToken = str2;
    }
}
