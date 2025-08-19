package X;

import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1444930nay extends AbstractC1444960nb1<InterfaceC1443210nYC> {
    public final InterfaceC1444970nb2 LIZ;

    @Override // X.C0QKM
    public final C0QKL LIZIZ() {
        return new C0QKL() { // from class: X.0naz
            @Override // X.C0QKL
            public final boolean LIZIZ() {
                return this.LIZ.LIZ.LIZIZ();
            }

            @Override // X.C0QKL
            public final <T extends InterfaceC1445080nbD> Widget LIZ(T t2) {
                return this.LIZ.LIZ.LIZJ();
            }
        };
    }

    @Override // X.AbstractC1444980nb3
    public final String LIZJ() {
        return this.LIZ.getIdentity();
    }

    @Override // X.AbstractC1444980nb3
    public final Integer LJ() {
        return this.LIZ.getContainerId();
    }

    public C1444930nay(InterfaceC1444970nb2 oldConfig) {
        Intrinsics.checkNotNullParameter(oldConfig, "oldConfig");
        this.LIZ = oldConfig;
    }

    @Override // X.InterfaceC1444540naL
    public final InterfaceC1443210nYC LIZLLL(InterfaceC1442890nXg env) {
        Intrinsics.checkNotNullParameter(env, "env");
        InterfaceC1444970nb2 interfaceC1444970nb2 = this.LIZ;
        if (interfaceC1444970nb2 instanceof InterfaceC1444540naL) {
            return ((InterfaceC1444540naL) interfaceC1444970nb2).LIZLLL(env);
        }
        return null;
    }
}
