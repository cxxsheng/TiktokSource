package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0waD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790420waD implements InterfaceC1790430waE {
    @Override // X.InterfaceC1790810waq
    public final void LIZJ(C1790480waJ model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // X.InterfaceC1790810waq
    public final boolean LJI() {
        return false;
    }

    @Override // X.InterfaceC1790430waE
    public final void LJFF(InterfaceC1790950wb4 component) {
        Intrinsics.checkNotNullParameter(component, "component");
        C1790600waV c1790600waV = C1790600waV.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downgrade, ");
        sb.append(component.id());
        sb.append('.');
        c1790600waV.LIZJ("PzDowngradeStrategy", StringBuilderCache.release(sb));
    }
}
