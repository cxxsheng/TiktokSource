package com.alipay.sdk.m.h;

import java.io.UnsupportedEncodingException;

/* loaded from: classes21.dex */
public final class c extends b {
    public final String f;

    @Override // com.alipay.sdk.m.h.b
    public void a() throws UnsupportedEncodingException {
        this.a = (byte) 1;
        byte[] bytes = this.f.getBytes("UTF-8");
        this.c = bytes;
        this.b = (byte) bytes.length;
    }

    public c(String str) {
        this.f = str;
    }
}
