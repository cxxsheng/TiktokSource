package com.bytedance.android.annie.xbridge.mix;

import X.C1429390nBu;

/* loaded from: classes25.dex */
public final class Jsb2TerminateException extends Exception {
    public static final C1429390nBu Companion = new Object() { // from class: X.0nBu
    };
    public int code;

    public final int getCode() {
        return this.code;
    }

    public final void setCode(int i) {
        this.code = i;
    }

    public Jsb2TerminateException(int i) {
        this.code = i;
    }
}
