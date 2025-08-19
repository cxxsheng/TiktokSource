package com.bytedance.android.livesdk.castscreen.pad.controller;

import X.C07HG;
import X.C2212611Bc0;
import X.InterfaceC2213201Bcx;
import X.InterfaceC2213351BdC;
import com.byted.cast.common.api.ISendResultListener;
import com.ss.cast.source.api.ByteCastSource;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LivePadPlayController implements InterfaceC2213351BdC {
    public static final LivePadPlayController LIZIZ = new LivePadPlayController();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(8));
    public static final List<String> LIZLLL = CollectionsKt__CollectionsJVMKt.listOf("BDLink");

    @Override // X.InterfaceC2213351BdC
    public final void LIZ(C07HG serviceInfo, String message, final WeakReference<InterfaceC2213201Bcx> listenerRef) {
        C2212611Bc0 c2212611Bc0;
        ByteCastSource byteCastSource;
        Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(listenerRef, "listenerRef");
        if ((serviceInfo instanceof C2212611Bc0) && (c2212611Bc0 = (C2212611Bc0) serviceInfo) != null && (byteCastSource = (ByteCastSource) LIZJ.getValue()) != null) {
            byteCastSource.getMsg(c2212611Bc0.LIZ, message, new ISendResultListener() { // from class: X.1Bcv
                @Override // com.byted.cast.common.api.ISendResultListener
                public final void onSuccess() {
                    InterfaceC2213201Bcx interfaceC2213201Bcx = listenerRef.get();
                    if (interfaceC2213201Bcx != null) {
                        interfaceC2213201Bcx.onSuccess();
                    }
                }

                @Override // com.byted.cast.common.api.ISendResultListener
                public final void onReceive(String str) {
                    InterfaceC2213201Bcx interfaceC2213201Bcx = listenerRef.get();
                    if (interfaceC2213201Bcx != null) {
                        interfaceC2213201Bcx.onReceive(str);
                    }
                }

                @Override // com.byted.cast.common.api.ISendResultListener
                public final void onFailure(int i, String str) {
                    InterfaceC2213201Bcx interfaceC2213201Bcx = listenerRef.get();
                    if (interfaceC2213201Bcx != null) {
                        interfaceC2213201Bcx.onFailure(i, str);
                    }
                }
            });
        }
    }
}
