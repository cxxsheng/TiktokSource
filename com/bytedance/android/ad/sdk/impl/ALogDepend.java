package com.bytedance.android.ad.sdk.impl;

import com.bytedance.android.ad.sdk.api.IALogDepend;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class ALogDepend implements IALogDepend {
    @Override // com.bytedance.android.ad.sdk.api.IALogDepend
    public final void d(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ALog.d(tag, str);
    }

    @Override // com.bytedance.android.ad.sdk.api.IALogDepend
    public final void i(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ALog.i(tag, str);
    }

    @Override // com.bytedance.android.ad.sdk.api.IALogDepend
    public final void v(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ALog.v(tag, str);
    }

    @Override // com.bytedance.android.ad.sdk.api.IALogDepend
    public final void e(String tag, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ALog.e(tag, str, th);
    }

    @Override // com.bytedance.android.ad.sdk.api.IALogDepend
    public final void w(String tag, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        ALog.w(tag, str, th);
    }
}
