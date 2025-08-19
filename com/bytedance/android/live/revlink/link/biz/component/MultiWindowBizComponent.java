package com.bytedance.android.live.revlink.link.biz.component;

import X.C17AR;
import X.C20908916lA;
import X.C20951716s4;
import X.InterfaceC1487320ohL;
import X.InterfaceC20523115Cg;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20951616s3;
import com.bytedance.android.live.revlink.link.domain.service.RevLinkDomainAnchorService;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MultiWindowBizComponent implements InterfaceC20523115Cg {
    public final InterfaceC20901616jz a;
    public final InterfaceC1487320ohL b;
    public final InterfaceC20951616s3 c;
    public final RevLinkDomainAnchorService d;
    public final CompositeDisposable e;
    public final String f;
    public List<C20908916lA> g;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkBaseComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.f;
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
    public final void LIZIZ() {
        DisposableKt.bind(C17AR.LJIIIIZZ(this.a.W1(), new MultiWindowBizComponent$attach$1(this)), this.e);
        this.a.getCommonService().LJI().LIZ(7);
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        this.e.clear();
        Iterator<T> it = this.g.iterator();
        while (it.hasNext()) {
            ((C20908916lA) it.next()).detach();
        }
        this.g = CollectionsKt__CollectionsKt.emptyList();
        this.a.getCommonService().LJI().LIZJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x003f A[EDGE_INSN: B:30:0x003f->B:18:0x003f BREAK  A[LOOP:0: B:9:0x001a->B:31:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[LOOP:0: B:9:0x001a->B:31:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLynxMicInteractionEvent(int r6) {
        /*
            r5 = this;
            r0 = 1
            if (r6 == r0) goto L14
            r0 = 2
            if (r6 != r0) goto L13
            X.16jz r0 = r5.a
            X.16nC r0 = r0.getCommonService()
            X.16zJ r0 = r0.LJI()
            r0.LIZIZ()
        L13:
            return
        L14:
            java.util.List<X.16lA> r0 = r5.g
            java.util.Iterator r4 = r0.iterator()
        L1a:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L59
            java.lang.Object r3 = r4.next()
            r0 = r3
            X.16lA r0 = (X.C20908916lA) r0
            java.lang.String r2 = r0.b
            X.16jz r1 = r5.a
            boolean r0 = r1 instanceof X.InterfaceC20900716jq
            if (r0 == 0) goto L47
            X.16ib r0 = X.C20900316jm.LIZ(r5)
            if (r0 == 0) goto L56
            java.lang.String r0 = X.C20900316jm.LJJIIZI(r0)
        L39:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L1a
        L3f:
            X.16lA r3 = (X.C20908916lA) r3
            if (r3 == 0) goto L13
            r3.LJFF()
            return
        L47:
            boolean r0 = r1 instanceof X.InterfaceC20900516jo
            if (r0 == 0) goto L56
            X.16ia r0 = X.C20900316jm.LIZIZ(r5)
            if (r0 == 0) goto L56
            java.lang.String r0 = X.C20900316jm.LJJIJ(r0)
            goto L39
        L56:
            java.lang.String r0 = ""
            goto L39
        L59:
            r3 = 0
            goto L3f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.link.biz.component.MultiWindowBizComponent.onLynxMicInteractionEvent(int):void");
    }

    public MultiWindowBizComponent(InterfaceC20901616jz context, InterfaceC1487320ohL roomService, C20951716s4 muteManager, RevLinkDomainAnchorService domainService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(muteManager, "muteManager");
        Intrinsics.checkNotNullParameter(domainService, "domainService");
        this.a = context;
        this.b = roomService;
        this.c = muteManager;
        this.d = domainService;
        this.e = new CompositeDisposable();
        this.f = "MultiWindowBizComponent";
        this.g = CollectionsKt__CollectionsKt.emptyList();
    }
}
