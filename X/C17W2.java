package X;

import Y.ARunnableS379S0100000_43;
import com.bytedance.android.live.core.utils.AnchorMainPostOptUtils;
import com.bytedance.android.livesdk.config.AnchorRoomLoadOptConfig;
import com.bytedance.android.scope.ServiceTransformer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17W2, reason: invalid class name */
/* loaded from: classes39.dex */
public abstract class C17W2 implements C07VH, ServiceTransformer, C17W3 {
    public final List<C17W3> a = new ArrayList();

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        ((ArrayList) this.a).clear();
    }

    @Override // X.C17W3
    public final void LIZ() {
        Iterator<C17W3> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    @Override // X.C17W3
    public final void onP0WidgetLoaded() {
        Iterator<C17W3> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onP0WidgetLoaded();
        }
    }

    @Override // X.C17W3
    public final void onWidgetLoaded() {
        Iterator<C17W3> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onWidgetLoaded();
        }
    }

    @Override // X.C17W3
    public final void LJIILL() {
        for (C17W3 c17w3 : this.a) {
            if (AnchorRoomLoadOptConfig.openOpt()) {
                AnchorMainPostOptUtils.post(new ARunnableS379S0100000_43(c17w3, 4), "RevRoomReady", false);
            } else {
                c17w3.LJIILL();
            }
        }
    }

    @Override // com.bytedance.android.scope.MetaService
    public final boolean isInheritable(InterfaceC1530005s7 interfaceC1530005s7, InterfaceC1530005s7 interfaceC1530005s72) {
        return ServiceTransformer.DefaultImpls.isInheritable(this, interfaceC1530005s7, interfaceC1530005s72);
    }

    @Override // com.bytedance.android.scope.ServiceTransformer
    public final <T extends C07VH> T LIZJ(T serviceInst, Class<? extends T> serviceCls) {
        Intrinsics.checkNotNullParameter(serviceInst, "serviceInst");
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        if (serviceInst instanceof C17W3) {
            ((ArrayList) this.a).add(serviceInst);
        }
        return serviceInst;
    }
}
