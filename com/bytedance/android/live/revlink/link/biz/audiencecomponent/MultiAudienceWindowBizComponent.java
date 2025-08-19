package com.bytedance.android.live.revlink.link.biz.audiencecomponent;

import X.C17AR;
import X.C20889716i4;
import X.C20894116im;
import X.C20900316jm;
import X.InterfaceC20883516h4;
import X.InterfaceC20900516jo;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MultiAudienceWindowBizComponent implements InterfaceC20883516h4 {
    public final InterfaceC20900516jo a;
    public final C20894116im b;
    public final String c;
    public final CompositeDisposable d;
    public List<C20889716i4> e;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAudienceComponent";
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

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900516jo getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        this.d.clear();
        this.a.getCommonService().LJI().LIZJ();
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        DisposableKt.bind(C17AR.LJIIIIZZ(this.a.W1(), new MultiAudienceWindowBizComponent$attach$1(this)), this.d);
        this.a.getCommonService().LJI().LIZ(7);
    }

    public final void onLynxMicInteractionEvent(int i) {
        Object next;
        if (i != 1) {
            if (i == 2) {
                this.a.getCommonService().LJI().LIZIZ();
                return;
            }
            return;
        }
        Iterator<T> it = this.e.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C20889716i4) next).b, C20900316jm.LJJIJ(this))) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C20889716i4 c20889716i4 = (C20889716i4) next;
        if (c20889716i4 == null) {
            return;
        }
        c20889716i4.LIZ();
    }

    public MultiAudienceWindowBizComponent(InterfaceC20900516jo context, C20894116im pkContextHolder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkContextHolder, "pkContextHolder");
        this.a = context;
        this.b = pkContextHolder;
        this.c = "MultiAudienceWindowBizComponent";
        this.d = new CompositeDisposable();
        this.e = CollectionsKt__CollectionsKt.emptyList();
    }
}
