package com.bytedance.android.live.revlink.link.biz.component;

import X.C17AR;
import X.C20888416hr;
import X.C20888516hs;
import X.C20899516je;
import X.C20900316jm;
import X.C20971516vG;
import X.C20977616wF;
import X.InterfaceC20888816hv;
import X.InterfaceC20900716jq;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20923716nY;
import com.bytedance.android.live.revlink.link.core.service.AnchorUILayoutManager;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MultiRoomStateDispatchAnchorComponent implements InterfaceC20888816hv {
    public final InterfaceC20900716jq a;
    public final InterfaceC20923716nY b;
    public final AnchorUILayoutManager c;
    public final C20899516je d;
    public final CompositeDisposable e;
    public final String f;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAnchorComponent";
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

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        DisposableKt.bind(C17AR.LJIIIIZZ(this.a.W1(), new MultiRoomStateDispatchAnchorComponent$attach$1(this)), this.e);
        DisposableKt.bind(C20900316jm.LJJIIZ(this).LJ(new MultiRoomStateDispatchAnchorComponent$attach$2(this)), this.e);
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        if (!this.d.r) {
            C20888416hr c20888416hr = new C20888416hr();
            c20888416hr.LJ = 2;
            this.a.LLJJIJIL().Kh1(c20888416hr);
            this.a.y().qj1().setValue(c20888416hr);
        }
        this.e.clear();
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

    public MultiRoomStateDispatchAnchorComponent(InterfaceC20900716jq context, InterfaceC20923716nY rtcManager, AnchorUILayoutManager uiLayoutManager, C20899516je bizDataContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rtcManager, "rtcManager");
        Intrinsics.checkNotNullParameter(uiLayoutManager, "uiLayoutManager");
        Intrinsics.checkNotNullParameter(bizDataContext, "bizDataContext");
        this.a = context;
        this.b = rtcManager;
        this.c = uiLayoutManager;
        this.d = bizDataContext;
        this.e = new CompositeDisposable();
        this.f = "MultiRoomStateDispatchAnchorComponent";
    }
}
