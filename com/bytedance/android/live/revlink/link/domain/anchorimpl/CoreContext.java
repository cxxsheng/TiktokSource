package com.bytedance.android.live.revlink.link.domain.anchorimpl;

import X.AnonymousClass1700;
import X.C170P;
import X.C171M;
import X.C17AR;
import X.C183P;
import X.C20893616ih;
import X.C20973216vX;
import X.C20974716vm;
import X.C21223317um;
import X.InterfaceC1487320ohL;
import X.InterfaceC1628390sMs;
import X.InterfaceC1641590siA;
import X.InterfaceC20968816up;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS521S0100000_43;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.multianchor.dynamic.MultiDynamicManager;
import com.bytedance.android.live.revlink.impl.multianchor.dynamic.context.MultiDynamicContextImpl;
import com.bytedance.android.live.revlink.link.biz.component.MultiMuteManager;
import com.bytedance.android.live.revlink.link.core.service.AnchorUILayoutManager;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class CoreContext {
    public final C20974716vm LIZ;
    public final InterfaceC1487320ohL LIZIZ;
    public final InterfaceC1641590siA LIZJ;
    public final InterfaceC1628390sMs LIZLLL;
    public final AnchorUILayoutManager LJ;
    public final CompositeDisposable LJFF;
    public final PkBaseDataContext LJI;
    public final C20893616ih LJII;
    public final C20973216vX LJIIIIZZ;
    public final MultiDynamicContextImpl LJIIIZ;
    public final MultiDynamicManager LJIIJ;

    public final void LIZ() {
        this.LJIIIZ.LJIILIIL();
        this.LJIIJ.LJIILIIL();
        this.LIZ.LJJLJLI().LIZJ(4, "multi_anchor_link_widget_create");
        DisposableKt.bind(C17AR.LJIIIIZZ(this.LIZ.Xi(), new CoreContext$attach$1(this)), this.LJFF);
        this.LJII.getChannelId().setValue(Long.valueOf(this.LIZ.getChannelID()));
        DisposableKt.bind(this.LIZ.LJJIII().subscribe(new AConsumerS130S0100000_43((Function1) new CoreContext$attach$2(this), 888)), this.LJFF);
    }

    public CoreContext(C20974716vm context, InterfaceC1487320ohL revRoomService, InterfaceC1641590siA messageService, InterfaceC1628390sMs messageManagerService, AnchorUILayoutManager uiLayoutManager, MultiMuteManager muteManager) {
        C171M c171m;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(revRoomService, "revRoomService");
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        Intrinsics.checkNotNullParameter(messageManagerService, "messageManagerService");
        Intrinsics.checkNotNullParameter(uiLayoutManager, "uiLayoutManager");
        Intrinsics.checkNotNullParameter(muteManager, "muteManager");
        this.LIZ = context;
        this.LIZIZ = revRoomService;
        this.LIZJ = messageService;
        this.LIZLLL = messageManagerService;
        this.LJ = uiLayoutManager;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LJFF = compositeDisposable;
        PkBaseDataContext pkBaseDataContext = new PkBaseDataContext(new AObjectS521S0100000_43(this, 235), true, context.y(), context.LLJJIJIL(), revRoomService, context, messageService, context.LLLIIIIL(), context);
        DisposableKt.bind((Disposable) C183P.LIZ(new AObjectS521S0100000_43(pkBaseDataContext, 192)).getSecond(), compositeDisposable);
        context.LLLLIIIILLL("PkBaseDataContext", pkBaseDataContext);
        C21223317um.LIZJ(4, "xuzr_scope", "create pkContext and share", null);
        this.LJI = pkBaseDataContext;
        C20893616ih c20893616ih = new C20893616ih();
        this.LJII = c20893616ih;
        C20973216vX c20973216vX = new C20973216vX();
        this.LJIIIIZZ = c20973216vX;
        MultiDynamicContextImpl multiDynamicContextImpl = new MultiDynamicContextImpl(new AObjectS521S0100000_43(this, 236), context.y(), revRoomService, context, pkBaseDataContext, c20893616ih, context.LJJLJLI(), c20893616ih, c20973216vX, muteManager, context.Gc1(), 2048);
        this.LJIIIZ = multiDynamicContextImpl;
        AObjectS521S0100000_43 aObjectS521S0100000_43 = new AObjectS521S0100000_43(this, 237);
        InterfaceC20968816up interfaceC20968816upN0 = context.n0();
        if (AnonymousClass1700.LIZ.LJI()) {
            c171m = multiDynamicContextImpl.q;
        } else {
            c171m = multiDynamicContextImpl.p;
        }
        MultiDynamicManager multiDynamicManager = new MultiDynamicManager(aObjectS521S0100000_43, interfaceC20968816upN0, revRoomService, c171m, C170P.LIZIZ);
        multiDynamicContextImpl.l = multiDynamicManager;
        this.LJIIJ = multiDynamicManager;
    }
}
