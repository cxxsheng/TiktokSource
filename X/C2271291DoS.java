package X;

import com.bytedance.android.ec.adapter.api.handler.viewinterface.ECExternalViewGroupAction;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalViewGroup;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.ExternalViewGroupAction;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalViewGroup;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DoS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2271291DoS extends AbstractC2271081Do7<Function3<? super IECExternalViewGroup, ? super IECExternalView, ? super ECExternalViewGroupAction, ? extends Unit>, Function3<? super IExternalViewGroup, ? super InterfaceC1447650nfM, ? super ExternalViewGroupAction, ? extends Unit>> {
    public static final C2271291DoS LIZIZ = new C2271291DoS();

    @Override // X.AbstractC2271081Do7
    public final Function3<? super IExternalViewGroup, ? super InterfaceC1447650nfM, ? super ExternalViewGroupAction, ? extends Unit> LIZJ(Function3<? super IECExternalViewGroup, ? super IECExternalView, ? super ECExternalViewGroupAction, ? extends Unit> function3) {
        final Function3<? super IECExternalViewGroup, ? super IECExternalView, ? super ECExternalViewGroupAction, ? extends Unit> source = function3;
        Intrinsics.checkNotNullParameter(source, "source");
        return new Function3<IExternalViewGroup, InterfaceC1447650nfM, ExternalViewGroupAction, Unit>() { // from class: X.1DoT
            @Override // kotlin.jvm.functions.Function3
            public final Unit invoke(IExternalViewGroup p1, InterfaceC1447650nfM p2, ExternalViewGroupAction externalViewGroupAction) {
                ECExternalViewGroupAction eCExternalViewGroupAction;
                ExternalViewGroupAction p3 = externalViewGroupAction;
                Intrinsics.checkNotNullParameter(p1, "p1");
                Intrinsics.checkNotNullParameter(p2, "p2");
                Intrinsics.checkNotNullParameter(p3, "p3");
                Function3<IECExternalViewGroup, IECExternalView, ECExternalViewGroupAction, Unit> function32 = source;
                IECExternalViewGroup iECExternalViewGroupLIZ = C2271321DoV.LIZIZ.LIZ(p1);
                IECExternalView iECExternalViewLIZLLL = C2271201DoJ.LIZIZ.LIZLLL(p2);
                int i = C1448590ngs.LIZ[p3.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        eCExternalViewGroupAction = ECExternalViewGroupAction.Remove;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    eCExternalViewGroupAction = ECExternalViewGroupAction.Add;
                }
                function32.invoke(iECExternalViewGroupLIZ, iECExternalViewLIZLLL, eCExternalViewGroupAction);
                return Unit.INSTANCE;
            }
        };
    }
}
