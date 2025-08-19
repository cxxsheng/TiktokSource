package X;

import Y.AObjectS13S0000000_3;
import com.lynx.react.bridge.JavaOnlyMap;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Zp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21093417Zp implements InterfaceC654300Pej, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC654300Pej
    public final Disposable LIZ(final InterfaceC21135817gf aioBridgeExternal) {
        Intrinsics.checkNotNullParameter(aioBridgeExternal, "aioBridgeExternal");
        return C21093217Zn.LIZIZ(new InterfaceC21135617gd() { // from class: X.17gW
            @Override // X.InterfaceC21135617gd
            public final void LIZJ(String methodName, C21134817gV method) {
                Intrinsics.checkNotNullParameter(methodName, "methodName");
                Intrinsics.checkNotNullParameter(method, "method");
            }

            @Override // X.InterfaceC21135617gd
            public final void LIZIZ(C21136417gl data) {
                Intrinsics.checkNotNullParameter(data, "data");
                aioBridgeExternal.sendJsEvent("rpcChannelMessage", data);
            }

            @Override // X.InterfaceC21135617gd
            public final void LIZLLL(JavaOnlyMap data) {
                Intrinsics.checkNotNullParameter(data, "data");
                aioBridgeExternal.sendJsEvent("rpcChannelMessageV2", data);
            }

            @Override // X.InterfaceC21135617gd
            public final void LIZ(String methodName, C21134817gV method) {
                Intrinsics.checkNotNullParameter(methodName, "methodName");
                Intrinsics.checkNotNullParameter(method, "method");
                aioBridgeExternal.LIZ(methodName, new C21135317ga(method));
            }
        }, null, null, new AObjectS13S0000000_3(0)).getFirst();
    }
}
