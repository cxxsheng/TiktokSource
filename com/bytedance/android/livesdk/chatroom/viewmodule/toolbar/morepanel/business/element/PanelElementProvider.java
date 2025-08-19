package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.element;

import X.C07DV;
import X.C1871807Er;
import X.C1872507Ey;
import X.InterfaceC1867507Da;
import X.InterfaceC1872607Ez;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PanelElementProvider implements InterfaceC1872607Ez {
    public static final PanelElementProvider LIZ = new PanelElementProvider();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(220));

    @Override // X.InterfaceC1872607Ez
    public final C07DV<? extends InterfaceC1867507Da<Object>> LIZ(C1871807Er params) {
        C07DV<? extends InterfaceC1867507Da<Object>> c07dvLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC1872607Ez interfaceC1872607Ez = (InterfaceC1872607Ez) ((Map) LIZIZ.getValue()).get(params.LIZ);
        if (interfaceC1872607Ez == null || (c07dvLIZ = interfaceC1872607Ez.LIZ(params)) == null) {
            return C1872507Ey.LIZ.LIZ(params);
        }
        return c07dvLIZ;
    }
}
