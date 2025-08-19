package com.bytedance.android.ecom.arch.expr.error;

import X.C1896100zKf;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes32.dex */
public final class SlcExprException extends RuntimeException {
    public static final C1896100zKf Companion = new Object() { // from class: X.0zKf
    };
    public final String code;

    public final String getCode() {
        return this.code;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SlcExprException(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(':');
        sb.append(str2);
        super(StringBuilderCache.release(sb));
        this.code = str;
    }
}
