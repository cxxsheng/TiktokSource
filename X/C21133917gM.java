package X;

import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.LynxView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17gM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21133917gM implements InterfaceC21135617gd {
    public final InterfaceC1641160shT LIZ;
    public final Function0<LynxView> LIZIZ;

    @Override // X.InterfaceC21135617gd
    public final void LIZJ(String methodName, C21134817gV method) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(method, "method");
    }

    @Override // X.InterfaceC21135617gd
    public final void LIZIZ(C21136417gl data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ.sendJsEvent("rpcChannelMessage", data);
    }

    @Override // X.InterfaceC21135617gd
    public final void LIZLLL(JavaOnlyMap data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LynxView lynxViewInvoke = this.LIZIZ.invoke();
        if (lynxViewInvoke != null) {
            lynxViewInvoke.sendGlobalEvent("rpcChannelMessageV2", JavaOnlyArray.of(data));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cannot get lynx view, data: ");
        sb.append(data);
        C21223317um.LIZJ(4, "RpcAioBridgeImpl", StringBuilderCache.release(sb), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C21133917gM(InterfaceC1641160shT manager, Function0<? extends LynxView> getLynxView) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(getLynxView, "getLynxView");
        this.LIZ = manager;
        this.LIZIZ = getLynxView;
    }

    @Override // X.InterfaceC21135617gd
    public final void LIZ(String methodName, final C21134817gV method) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(method, "method");
        this.LIZ.registerMethod(methodName, new BaseStatefulMethod.Provider() { // from class: X.17gY
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                InterfaceC21135417gb interfaceC21135417gb = method;
                Intrinsics.checkNotNullParameter(interfaceC21135417gb, "<this>");
                return new C21135317ga(interfaceC21135417gb);
            }
        });
    }
}
