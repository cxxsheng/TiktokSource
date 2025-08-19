package com.bytedance.android.ec.sdk.log;

import X.C20216113wi;
import X.C20216213wj;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ECLogService {
    public static final ECLogService INSTANCE = new ECLogService();
    public static final C20216213wj LIZ = new C20216213wj();

    /* loaded from: classes.dex */
    public interface ECLogger extends ILogger {
    }

    public final ECLogger tag(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        C20216213wj c20216213wj = LIZ;
        c20216213wj.getClass();
        C20216113wi c20216113wi = c20216213wj.LIZ;
        c20216113wi.getClass();
        c20216113wi.LIZIZ.set(tag);
        return c20216213wj;
    }
}
