package X;

import com.bytedance.android.live.revlink.link.domain.streammix.NormalStreamMixStrategy;
import com.bytedance.android.livesdk.revenue.service.livecore.IRegion;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16vD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20971216vD extends AbstractC643770P6u implements C07VH {
    public final InterfaceC20923716nY b;
    public final C20974716vm c;
    public NormalStreamMixStrategy d;
    public boolean e;
    public InterfaceC20972916vU f;
    public boolean g;

    public final void LJJIFFI() {
        this.b.LIZLLL();
    }

    public final void LJJII() {
        this.b.LIZLLL();
    }

    public final void LJJJ() {
        if (this.f == null) {
            this.f = this.b.LJJII();
        }
    }

    @Override // X.C07VH
    public void onStop() {
        InterfaceC20972916vU interfaceC20972916vU = this.f;
        if (interfaceC20972916vU != null) {
            this.g = false;
            interfaceC20972916vU.dispose();
        }
    }

    @Override // X.C07VH
    public void onStart() {
        if (!this.e) {
            this.e = true;
            this.b.LJJJIL(new C20993716yq(this));
            this.b.LIZLLL();
        }
        LJJJ();
    }

    public final void LJJIIZI(NormalStreamMixStrategy strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.d = strategy;
    }

    public final void LJJ(List<? extends IRegion> list) {
        AbstractC284170AyC abstractC284170AyC;
        Intrinsics.checkNotNullParameter(list, "list");
        if (this.f != null) {
            if (!list.isEmpty()) {
                InterfaceC20972916vU interfaceC20972916vU = this.f;
                if (interfaceC20972916vU != null) {
                    AbstractC20975316vs value = this.c.getUiLayout().getValue();
                    if (value != null) {
                        abstractC284170AyC = value.LIZ;
                    } else {
                        abstractC284170AyC = null;
                    }
                    interfaceC20972916vU.LIZ(Intrinsics.areEqual(abstractC284170AyC, C212677184q.LJ));
                }
                if (!this.g) {
                    InterfaceC20972916vU interfaceC20972916vU2 = this.f;
                    if (interfaceC20972916vU2 != null) {
                        InterfaceC20972916vU.LIZ.getClass();
                        interfaceC20972916vU2.LIZIZ("rtc_init");
                    }
                    this.g = true;
                    return;
                }
                return;
            }
            if (!this.g) {
                return;
            }
            InterfaceC20972916vU interfaceC20972916vU3 = this.f;
            if (interfaceC20972916vU3 != null) {
                interfaceC20972916vU3.dispose();
            }
            this.g = false;
        }
    }

    @Override // X.AbstractC643770P6u
    public boolean LJIL(InterfaceC643860P7d interfaceC643860P7d, InterfaceC20993016yj interfaceC20993016yj) {
        NormalStreamMixStrategy normalStreamMixStrategy = this.d;
        if (normalStreamMixStrategy == null || !normalStreamMixStrategy.LJIL(interfaceC643860P7d, interfaceC20993016yj)) {
            return false;
        }
        return true;
    }

    public final void LJJJIL(String interactId, boolean z) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        NormalStreamMixStrategy normalStreamMixStrategy = this.d;
        if (normalStreamMixStrategy != null) {
            normalStreamMixStrategy.LJJJLIIL(interactId, z);
        }
    }

    public C20971216vD(InterfaceC20923716nY rtcManager, C20974716vm context) {
        Intrinsics.checkNotNullParameter(rtcManager, "rtcManager");
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = rtcManager;
        this.c = context;
    }

    @Override // X.AbstractC643770P6u
    public String LJIJJ(int i, int i2, List<? extends IRegion> regions) {
        String strLJIJJ;
        Intrinsics.checkNotNullParameter(regions, "regions");
        LJJ(regions);
        NormalStreamMixStrategy normalStreamMixStrategy = this.d;
        if (normalStreamMixStrategy == null || (strLJIJJ = normalStreamMixStrategy.LJIJJ(i, i2, regions)) == null) {
            return "";
        }
        return strLJIJJ;
    }
}
