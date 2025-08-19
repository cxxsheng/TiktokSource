package com.bytedance.android.ec.hybrid.data.utils;

import X.C5643021u;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS111S1000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECHybridChunkedApiHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(79));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(80));

    public static List LIZ(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return (List) C5643021u.LIZ(null, new ALambdaS111S1000000_14(pageName, 1));
    }

    public static boolean LIZIZ(ECHybridNetworkVO networkVO) {
        Intrinsics.checkNotNullParameter(networkVO, "networkVO");
        return ((Boolean) C5643021u.LIZ(Boolean.FALSE, new ALambdaS845S0100000_14(networkVO, 24))).booleanValue();
    }
}
