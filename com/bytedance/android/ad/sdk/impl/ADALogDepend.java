package com.bytedance.android.ad.sdk.impl;

import X.InterfaceC21360518bo;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.utils.StackTraceUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS176S1100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class ADALogDepend implements InterfaceC21360518bo {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(1));

    @Override // com.bytedance.android.ad.sdk.api.IALogDepend
    public final void d(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LIZ(str, new ALambdaS176S1100000_52(this, tag, 0));
    }

    @Override // com.bytedance.android.ad.sdk.api.IALogDepend
    public final void i(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LIZ(str, new ALambdaS176S1100000_52(this, tag, 2));
    }

    @Override // com.bytedance.android.ad.sdk.api.IALogDepend
    public final void v(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LIZ(str, new ALambdaS176S1100000_52(this, tag, 3));
    }

    public static void LIZ(String str, Function1 function1) {
        String[] strArrLJFF = ExtensionsKt.LJFF(str);
        int iMin = Math.min(strArrLJFF.length, 20);
        for (int i = 0; i < iMin; i++) {
            function1.invoke(strArrLJFF[i]);
        }
    }

    @Override // com.bytedance.android.ad.sdk.api.IALogDepend
    public final void e(String tag, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (th != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('\n');
            sb.append(StackTraceUtils.getStackTraceString(th));
            str = StringBuilderCache.release(sb);
        }
        LIZ(str, new ALambdaS176S1100000_52(this, tag, 1));
    }

    @Override // com.bytedance.android.ad.sdk.api.IALogDepend
    public final void w(String tag, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (th != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('\n');
            sb.append(StackTraceUtils.getStackTraceString(th));
            str = StringBuilderCache.release(sb);
        }
        LIZ(str, new ALambdaS176S1100000_52(this, tag, 4));
    }
}
