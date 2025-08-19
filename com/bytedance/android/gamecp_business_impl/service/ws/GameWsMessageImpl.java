package com.bytedance.android.gamecp_business_impl.service.ws;

import X.C11LM;
import X.C19762212Dp;
import X.InterfaceC19762112Do;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GameWsMessageImpl implements InterfaceC19762112Do {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(174));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(173));

    @Override // X.InterfaceC19762112Do
    public final Pair<PsmIdentifier, WsDataReceiveListener> LIZ() {
        Lazy lazy = GameWsManager.LIZ;
        if (C19762212Dp.LIZ.LJFF()) {
            return ((InterfaceC19762112Do) this.a.getValue()).LIZ();
        }
        return null;
    }

    @Override // X.InterfaceC19762112Do
    public final void LIZIZ(C11LM callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Lazy lazy = GameWsManager.LIZ;
        if (C19762212Dp.LIZ.LJFF()) {
            ((InterfaceC19762112Do) this.a.getValue()).LIZIZ(callback);
        } else {
            ((InterfaceC19762112Do) this.b.getValue()).LIZIZ(callback);
        }
    }
}
