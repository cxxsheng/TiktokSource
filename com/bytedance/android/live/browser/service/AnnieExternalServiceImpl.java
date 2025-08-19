package com.bytedance.android.live.browser.service;

import X.InterfaceC1429010nBI;
import X.InterfaceC1429040nBL;
import com.bytedance.android.live.utility.ServiceManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AnnieExternalServiceImpl implements InterfaceC1429010nBI {
    public static final /* synthetic */ int LIZIZ = 0;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(263));

    @Override // X.InterfaceC1429010nBI
    public final void O2(List<Pattern> patterns) {
        Intrinsics.checkNotNullParameter(patterns, "patterns");
    }

    @Override // X.InterfaceC1429010nBI
    public final String N2() {
        return ((InterfaceC1429040nBL) ServiceManager.LJIIJ(InterfaceC1429040nBL.class)).N2();
    }

    @Override // X.InterfaceC1429010nBI
    public final void P2() {
        ((InterfaceC1429040nBL) ServiceManager.LJIIJ(InterfaceC1429040nBL.class)).LIZ();
    }

    @Override // X.InterfaceC1429010nBI
    public final List<String> LJIIIZ() {
        ArrayList arrayList = new ArrayList();
        List<String> listLJIIIZ = ((InterfaceC1429040nBL) ServiceManager.LJIIJ(InterfaceC1429040nBL.class)).LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(listLJIIIZ, "getSafeJsbHostList(...)");
        arrayList.addAll(listLJIIIZ);
        return arrayList;
    }

    @Override // X.InterfaceC1429010nBI
    public final Map<String, String> M2(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new LinkedHashMap();
    }
}
