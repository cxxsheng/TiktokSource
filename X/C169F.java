package X;

import android.view.ViewGroup;
import com.ss.android.ugc.aweme.base.ui.anchor.AnchorIconInjectSupport;
import com.ss.android.ugc.aweme.poi.anchor.IEvent;
import com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiViewModelV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.169F, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C169F implements AnonymousClass1689<C207715169u>, AnchorIconInjectSupport {
    public final ViewGroup a;
    public final C169A b;
    public final PoiViewModelV2 c;
    public final C169T d;

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.AnchorIconInjectSupport
    public final void setAnchorIconInjector(InterfaceC1030230co6 interfaceC1030230co6) {
    }

    @Override // X.AnonymousClass1689
    public final void reset() {
        this.d.LIZ();
    }

    @Override // X.AnonymousClass1689
    public final void LIZIZ(AnonymousClass1688 anonymousClass1688) {
        C207715169u state = (C207715169u) anonymousClass1688;
        Intrinsics.checkNotNullParameter(state, "state");
        this.d.LIZIZ(state.LIZ);
    }

    public C169F(ViewGroup origin, C169A anchor, PoiViewModelV2 vm, IEvent et) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(et, "et");
        this.a = origin;
        this.b = anchor;
        this.c = vm;
        this.d = new C169T(this, anchor, vm, et);
    }
}
