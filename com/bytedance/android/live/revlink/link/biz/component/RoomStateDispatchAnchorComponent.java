package com.bytedance.android.live.revlink.link.biz.component;

import X.C17AR;
import X.C20888516hs;
import X.C20899516je;
import X.C20900316jm;
import X.C20971516vG;
import X.C20977616wF;
import X.InterfaceC1487320ohL;
import X.InterfaceC20888816hv;
import X.InterfaceC20900716jq;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20923716nY;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.link.core.service.AnchorUILayoutManager;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class RoomStateDispatchAnchorComponent implements InterfaceC20888816hv {
    public final InterfaceC20900716jq a;
    public final InterfaceC20923716nY b;
    public final AnchorUILayoutManager c;
    public final C20899516je d;
    public final InterfaceC1487320ohL e;
    public final PkBaseDataContext f;
    public final CompositeDisposable g;
    public final String h;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAnchorComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.h;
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
    public final InterfaceC20900716jq getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        DisposableKt.bind(C17AR.LJIIIIZZ(this.a.W1(), new RoomStateDispatchAnchorComponent$attach$1(this)), this.g);
        DisposableKt.bind(C20900316jm.LJJIIZ(this).LJ(new RoomStateDispatchAnchorComponent$attach$2(this)), this.g);
        DisposableKt.bind(this.a.m5().subscribe(new AConsumerS130S0100000_43((Function1) new RoomStateDispatchAnchorComponent$attach$3(this), 527)), this.g);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0186  */
    @Override // X.InterfaceC20523115Cg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void detach() {
        /*
            Method dump skipped, instructions count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.link.biz.component.RoomStateDispatchAnchorComponent.detach():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.16sM] */
    public final void LIZ(C20977616wF c20977616wF) {
        ?? EmptyList;
        List<C20971516vG> list;
        ?? LJLI = C20900316jm.LJLI(this);
        if (c20977616wF != null && (list = c20977616wF.LIZ) != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                EmptyList.add(new C20888516hs((C20971516vG) it.next()));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        LJLI.LIZ(EmptyList);
    }

    public RoomStateDispatchAnchorComponent(InterfaceC20900716jq context, InterfaceC20923716nY rtcManager, AnchorUILayoutManager uiLayoutManager, C20899516je bizDataContext, InterfaceC1487320ohL roomService, PkBaseDataContext pkBaseDataContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rtcManager, "rtcManager");
        Intrinsics.checkNotNullParameter(uiLayoutManager, "uiLayoutManager");
        Intrinsics.checkNotNullParameter(bizDataContext, "bizDataContext");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(pkBaseDataContext, "pkBaseDataContext");
        this.a = context;
        this.b = rtcManager;
        this.c = uiLayoutManager;
        this.d = bizDataContext;
        this.e = roomService;
        this.f = pkBaseDataContext;
        this.g = new CompositeDisposable();
        this.h = "RoomStateDispatchAnchorComponent";
    }
}
