package com.bytedance.android.ec.core.imagex.opt;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class ECDomainOperateTools {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZ;
    public String LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    public ECDomainOperateTools(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new ALambdaS846S0100000_15(this, 0));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 1));
    }
}
