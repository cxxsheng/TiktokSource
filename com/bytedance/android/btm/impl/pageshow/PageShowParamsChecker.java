package com.bytedance.android.btm.impl.pageshow;

import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

/* loaded from: classes17.dex */
public final class PageShowParamsChecker {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(5));

    public static void LIZ(int i, String str, PageInfo pageInfo, Object obj) {
        BtmMonitor.LJFF(BtmMonitor.LIZJ, i, str, obj, pageInfo, true, false, null, false, null, null, 992);
    }
}
