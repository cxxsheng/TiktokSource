package com.bytedance.android.live.revlink.link.biz.component;

import X.C17AR;
import X.C20894116im;
import X.C20900316jm;
import X.InterfaceC20523115Cg;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MultiLastResultComponent implements InterfaceC20523115Cg {
    public final InterfaceC20901616jz a;
    public final C20894116im b;
    public final String c;
    public final CompositeDisposable d;
    public final Map<String, Integer> e;
    public final List<IAnchorLinkUser> f;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkBaseComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    public final PkBaseDataContext LIZ() {
        return this.b.h.i;
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        this.d.clear();
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        DisposableKt.bind(C17AR.LIZLLL(this.b.h.i.y, new MultiLastResultComponent$attach$1(this)), this.d);
        DisposableKt.bind(C20900316jm.LJJIIZ(this).LJ(new MultiLastResultComponent$attach$2(this)), this.d);
        DisposableKt.bind(C17AR.LIZLLL(this.b.h.v, new MultiLastResultComponent$attach$3(this)), this.d);
    }

    public MultiLastResultComponent(InterfaceC20901616jz context, C20894116im pkContextHolder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkContextHolder, "pkContextHolder");
        this.a = context;
        this.b = pkContextHolder;
        this.c = "MultiLastResultComponent";
        this.d = new CompositeDisposable();
        this.e = new LinkedHashMap();
        this.f = new ArrayList();
    }
}
