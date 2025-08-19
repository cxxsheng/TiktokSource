package com.android.ttcjpaysdk.base.ktextension;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class CJJsonValidResult {
    public final boolean LIZ;
    public final Throwable LIZIZ;

    public final Throwable getThrowable() {
        return this.LIZIZ;
    }

    public final boolean isValid() {
        return this.LIZ;
    }

    public CJJsonValidResult(boolean z, JSONObject value, Throwable th) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = z;
        this.LIZIZ = th;
    }
}
