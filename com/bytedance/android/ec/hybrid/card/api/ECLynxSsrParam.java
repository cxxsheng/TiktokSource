package com.bytedance.android.ec.hybrid.card.api;

import java.util.Map;

/* loaded from: classes7.dex */
public final class ECLynxSsrParam implements Cloneable {
    public static final /* synthetic */ int d = 0;
    public final byte[] a;
    public final Map<String, Object> b;
    public final String c;

    public final Object clone() {
        return super.clone();
    }

    public ECLynxSsrParam(byte[] bArr, Map<String, ? extends Object> map, String str) {
        this.a = bArr;
        this.b = map;
        this.c = str;
    }
}
