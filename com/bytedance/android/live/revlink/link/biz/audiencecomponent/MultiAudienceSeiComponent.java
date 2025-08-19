package com.bytedance.android.live.revlink.link.biz.audiencecomponent;

import X.AbstractC20871316f6;
import X.C17AR;
import X.C20871116f4;
import X.C20871216f5;
import X.C20871416f7;
import X.C20871616f9;
import X.C20879016gL;
import X.C20883016gz;
import X.C20886616hZ;
import X.C20887116he;
import X.C20888516hs;
import X.C20893216id;
import X.C20900316jm;
import X.C20971516vG;
import X.C20977616wF;
import X.InterfaceC20883516h4;
import X.InterfaceC20900516jo;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.revenue.common.player.vendor.link.RevSeiFrame;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MultiAudienceSeiComponent implements InterfaceC20883516h4 {
    public final InterfaceC20900516jo a;
    public final C20893216id b;
    public final C20883016gz c;
    public final String d;
    public final CompositeDisposable e;
    public final C20879016gL f;
    public final C20887116he g;
    public final C20886616hZ h;
    public boolean i;
    public final long j;
    public RevSeiFrame k;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAudienceComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.d;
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
        this.e.clear();
        this.h.LIZ();
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        DisposableKt.bind(C17AR.LJIIIIZZ(this.a.KJ0(), new MultiAudienceSeiComponent$attach$1(this)), this.e);
        DisposableKt.bind(C17AR.LJIIIIZZ(this.a.W1(), new MultiAudienceSeiComponent$attach$2(this)), this.e);
        DisposableKt.bind(C20900316jm.LJJIIZ(this).LJ(new MultiAudienceSeiComponent$attach$3(this)), this.e);
        DisposableKt.bind(this.a.b30().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 238), 473)), this.e);
        DisposableKt.bind(C17AR.LIZLLL(this.a.Ta0(), new MultiAudienceSeiComponent$attach$5(this)), this.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.16sM] */
    public final void LIZJ(C20977616wF c20977616wF) {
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

    /* JADX WARN: Removed duplicated region for block: B:100:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.live.revenue.common.player.vendor.link.RevSeiFrame r20) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.link.biz.audiencecomponent.MultiAudienceSeiComponent.LIZ(com.bytedance.android.live.revenue.common.player.vendor.link.RevSeiFrame):void");
    }

    public MultiAudienceSeiComponent(InterfaceC20900516jo context, C20893216id linkContext, C20883016gz bizDataContext) {
        AbstractC20871316f6 abstractC20871316f6;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(linkContext, "linkContext");
        Intrinsics.checkNotNullParameter(bizDataContext, "bizDataContext");
        this.a = context;
        this.b = linkContext;
        this.c = bizDataContext;
        this.d = "MultiAudienceSeiComponent";
        this.e = new CompositeDisposable();
        this.f = new C20879016gL(context, 7);
        this.g = new C20887116he(context);
        int i = 1;
        C20886616hZ c20886616hZ = new C20886616hZ(context, true);
        C20871616f9 c20871616f9LJJJI = C20900316jm.LJJJI(this);
        if (c20871616f9LJJJI != null) {
            abstractC20871316f6 = c20871616f9LJJJI.LIZIZ;
        } else {
            abstractC20871316f6 = null;
        }
        if (!Intrinsics.areEqual(abstractC20871316f6, C20871116f4.LIZIZ)) {
            if (Intrinsics.areEqual(abstractC20871316f6, C20871216f5.LIZIZ)) {
                i = 2;
            } else if (Intrinsics.areEqual(abstractC20871316f6, C20871416f7.LIZIZ)) {
                i = 3;
            } else {
                i = 0;
            }
        }
        c20886616hZ.LIZLLL(i);
        this.h = c20886616hZ;
        this.j = System.currentTimeMillis();
    }
}
