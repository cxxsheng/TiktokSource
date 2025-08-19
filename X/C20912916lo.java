package X;

import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.link.biz.component.MultiBizLifeControlComponent;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16lo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20912916lo implements InterfaceC20888816hv {
    public final InterfaceC20900716jq a;
    public final InterfaceC1487320ohL b;
    public final MultiBizLifeControlComponent c;
    public final PkBaseDataContext d;
    public final C20926816o3 e;
    public final C20899516je f;
    public final String g;
    public final CompositeDisposable h;
    public C1479660oUz i;

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAnchorComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.g;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        this.h.clear();
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.a;
    }

    public C20912916lo(InterfaceC20900716jq context, InterfaceC1487320ohL roomService, MultiBizLifeControlComponent bizLifeControlComponent, PkBaseDataContext pkBaseDataContext, C20926816o3 multiPKLauncher, C20899516je bizDataContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(bizLifeControlComponent, "bizLifeControlComponent");
        Intrinsics.checkNotNullParameter(pkBaseDataContext, "pkBaseDataContext");
        Intrinsics.checkNotNullParameter(multiPKLauncher, "multiPKLauncher");
        Intrinsics.checkNotNullParameter(bizDataContext, "bizDataContext");
        this.a = context;
        this.b = roomService;
        this.c = bizLifeControlComponent;
        this.d = pkBaseDataContext;
        this.e = multiPKLauncher;
        this.f = bizDataContext;
        this.g = "DoubleLaunchDataCompactComponent";
        this.h = new CompositeDisposable();
    }
}
