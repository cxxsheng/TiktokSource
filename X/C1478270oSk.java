package X;

import com.bytedance.android.live.xplay.basic.XplaySimpleTask;
import com.bytedance.android.live.xplay.basic.XplayTaskBuilderScopeImpl;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS967S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oSk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1478270oSk implements InterfaceC1477900oS9 {
    public final Function2<C1478270oSk, List<? extends InterfaceC1477970oSG>, InterfaceC1477970oSG> LIZ;
    public final List<InterfaceC1477970oSG> LIZIZ;
    public final List<Function2<InterfaceC1477950oSE, AbstractC1484320ocV, Unit>> LIZJ;

    @Override // X.InterfaceC1477910oSA
    public final void LIZIZ(Function2<? super InterfaceC1477950oSE, ? super AbstractC1484320ocV, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((ArrayList) this.LIZJ).add(callback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1478270oSk(Function2<? super C1478270oSk, ? super List<? extends InterfaceC1477970oSG>, ? extends InterfaceC1477970oSG> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ = builder;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new ArrayList();
    }

    @Override // X.InterfaceC1477900oS9
    public final void LIZ(String name, Function1<? super InterfaceC1477940oSD, Unit> block) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(block, "block");
        List<InterfaceC1477970oSG> list = this.LIZIZ;
        XplayTaskBuilderScopeImpl xplayTaskBuilderScopeImpl = new XplayTaskBuilderScopeImpl(name);
        block.invoke(xplayTaskBuilderScopeImpl);
        ArrayList arrayList = (ArrayList) list;
        arrayList.add(new XplaySimpleTask(xplayTaskBuilderScopeImpl.LIZ, xplayTaskBuilderScopeImpl.LIZIZ, new ALambdaS967S0100000_30(xplayTaskBuilderScopeImpl, 101)));
    }
}
