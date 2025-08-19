package X;

import com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DoJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2271201DoJ extends AbstractC2271081Do7<IECExternalView, InterfaceC1447650nfM> {
    public static final C2271201DoJ LIZIZ = new C2271201DoJ();

    @Override // X.AbstractC2271081Do7
    public final InterfaceC1447650nfM LIZJ(IECExternalView iECExternalView) {
        final IECExternalView source = iECExternalView;
        Intrinsics.checkNotNullParameter(source, "source");
        return new InterfaceC1447650nfM(source) { // from class: X.15cg
            public final IECExternalView a;

            {
                Intrinsics.checkNotNullParameter(source, "realView");
                this.a = source;
            }
        };
    }
}
