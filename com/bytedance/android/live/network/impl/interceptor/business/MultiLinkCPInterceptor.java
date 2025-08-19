package com.bytedance.android.live.network.impl.interceptor.business;

import X.C1486180ofV;
import X.InterfaceC962530b2u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS125S1000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class MultiLinkCPInterceptor implements InterfaceC962530b2u {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(300));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(301));

    @Override // X.InterfaceC962530b2u
    public final void LIZ(String url, Map<String, String> paramMapInOut) {
        Regex regexLIZIZ;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(paramMapInOut, "paramMapInOut");
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS125S1000000_30(url, 1));
        if (((Boolean) this.LIZ.getValue()).booleanValue() && (!((List) this.LIZIZ.getValue()).isEmpty())) {
            List list = (List) this.LIZIZ.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                C1486180ofV c1486180ofV = (C1486180ofV) obj;
                if (c1486180ofV.LIZJ() && (!StringsKt__StringsKt.isBlank(c1486180ofV.LIZ())) && (!StringsKt__StringsKt.isBlank(c1486180ofV.LIZLLL())) && (!StringsKt__StringsKt.isBlank(c1486180ofV.LJ())) && (regexLIZIZ = c1486180ofV.LIZIZ()) != null && regexLIZIZ.containsMatchIn((String) lazy.getValue())) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C1486180ofV c1486180ofV2 = (C1486180ofV) it.next();
                paramMapInOut.put(c1486180ofV2.LIZLLL(), c1486180ofV2.LJ());
            }
        }
    }
}
