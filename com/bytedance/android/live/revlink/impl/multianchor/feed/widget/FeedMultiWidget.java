package com.bytedance.android.live.revlink.impl.multianchor.feed.widget;

import X.AnonymousClass1700;
import X.AnonymousClass1702;
import X.AnonymousClass1703;
import X.AnonymousClass1764;
import X.C1486800ogV;
import X.C1621630sBy;
import X.C171M;
import X.C171T;
import X.C171Z;
import X.C172M;
import X.C17AI;
import X.C17AJ;
import X.C17AV;
import X.C17B1;
import X.C17BK;
import X.C17BR;
import X.C17CY;
import X.C17D9;
import X.C17EZ;
import X.C20911216lX;
import X.C20956516sq;
import X.C21028017Al;
import X.C21028117Am;
import X.C21029017Av;
import X.C21031517Bu;
import X.C21032617Cf;
import X.C21223317um;
import X.InterfaceC21036817Dv;
import Y.AObjectS285S0000000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import Y.AObjectS521S0100000_43;
import Y.ARunnableS379S0100000_43;
import android.content.Context;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.revlink.impl.LynxCentralManager;
import com.bytedance.android.live.revlink.impl.multianchor.dynamic.MultiDynamicManager;
import com.bytedance.android.live.revlink.impl.multianchor.feed.bridge.FeedMultiBridgePresenter;
import com.bytedance.android.live.revlink.impl.multianchor.feed.widget.FeedMultiWidget;
import com.bytedance.android.live.revlink.impl.multianchor.feed.wm.FeedMultiWindowManager;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class FeedMultiWidget implements C17EZ, C172M, C17AJ {
    public static final /* synthetic */ int s = 0;
    public final C21029017Av a;
    public final boolean b;
    public final InterfaceC21036817Dv c;
    public AnonymousClass1764 d;
    public final C17BR e;
    public final C21028017Al f;
    public final C21028117Am g;
    public final FeedMultiWindowManager h;
    public final C17AV i;
    public C171Z j;
    public MultiDynamicManager k;
    public final HashMap<String, BaseStatefulMethod.Provider> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6096m;
    public boolean n;
    public IRoom o;
    public final Lazy p;
    public final AObjectS285S0000000_43 q;
    public final C21032617Cf r;

    @Override // X.C172M
    public final void G6(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    @Override // X.C172M
    public final void H6(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    public final void LJ() {
        MultiDynamicManager multiDynamicManager = this.k;
        if (multiDynamicManager != null) {
            multiDynamicManager.LJIILL();
        }
        this.k = null;
        C171Z c171z = this.j;
        if (c171z != null) {
            c171z.e.clear();
        }
    }

    public final void LIZIZ() {
        if (this.f6096m && this.n) {
            if (this.d != null && AnonymousClass1700.LIZ.LIZLLL() > 0) {
                AnonymousClass1764 anonymousClass1764 = this.d;
                if (anonymousClass1764 != null) {
                    anonymousClass1764.LIZIZ(new ARunnableS379S0100000_43(this, 22));
                    return;
                }
                return;
            }
            LIZ();
        }
    }

    public final void LIZ() {
        MultiDynamicManager multiDynamicManager;
        if (this.f6096m && this.n) {
            if (!((Boolean) this.p.getValue()).booleanValue()) {
                LJ();
                C171Z c171z = this.j;
                if (c171z != null) {
                    c171z.LJ();
                }
                this.k = LIZLLL();
            } else {
                C171Z c171z2 = this.j;
                if (c171z2 != null) {
                    c171z2.LJ();
                }
                if (this.k == null) {
                    this.k = LIZLLL();
                }
            }
            C171Z c171z3 = this.j;
            if (c171z3 != null) {
                c171z3.h = this.k;
            }
            MultiDynamicManager multiDynamicManager2 = this.k;
            if (multiDynamicManager2 != null) {
                multiDynamicManager2.LJIILIIL();
            }
            IRoom iRoom = this.o;
            if (iRoom != null && (multiDynamicManager = this.k) != null) {
                multiDynamicManager.p = iRoom;
                multiDynamicManager.LJIILJJIL();
            }
        }
    }

    public final MultiDynamicManager LIZLLL() {
        boolean z;
        if (!this.b && AnonymousClass1702.LIZ.LIZ().getFeedHubLoadEnable()) {
            z = true;
        } else {
            z = false;
        }
        C171M c171m = null;
        if (!z) {
            return null;
        }
        LynxCentralManager lynxCentralManager = new LynxCentralManager(this.a.LIZIZ, (C17AI) C1486800ogV.LIZ(C17AI.class));
        AObjectS46S0000000_43 aObjectS46S0000000_43 = new AObjectS46S0000000_43(268);
        C171Z c171z = this.j;
        if (c171z != null) {
            if (AnonymousClass1700.LIZ.LJI()) {
                c171m = c171z.j;
            } else {
                c171m = c171z.i;
            }
        }
        return new MultiDynamicManager(aObjectS46S0000000_43, lynxCentralManager, null, c171m, C171T.LIZIZ);
    }

    public final void LJFF() {
        C171Z c171z;
        C17B1 c17b1 = this.e.LIZLLL;
        c17b1.LIZ.LIZLLL.observeForever(c17b1.LJIIL);
        c17b1.LIZ.LJFF.observeForever(c17b1.LJIILIIL);
        C21028117Am c21028117Am = this.g;
        C17BR c17br = c21028117Am.LIZ;
        C17BK c17bk = c17br.LIZIZ;
        c17bk.LJFF = c21028117Am;
        c17bk.LJI = c21028117Am;
        c17bk.LJII = c21028117Am;
        c17br.LIZLLL.LJIIJJI = c21028117Am;
        FeedMultiBridgePresenter feedMultiBridgePresenter = c21028117Am.LIZJ;
        feedMultiBridgePresenter.getClass();
        feedMultiBridgePresenter.LIZJ = c21028117Am;
        boolean z = true;
        feedMultiBridgePresenter.LIZIZ = true;
        C17D9 c17d9 = feedMultiBridgePresenter.LIZ.LJ;
        if (c17d9 != null) {
            feedMultiBridgePresenter.LIZ(c17d9);
        }
        feedMultiBridgePresenter.LIZ.LJFF.observeForever(feedMultiBridgePresenter.LJFF);
        C21028017Al c21028017Al = this.f;
        FeedMultiWindowManager wm = this.h;
        c21028017Al.getClass();
        Intrinsics.checkNotNullParameter(wm, "wm");
        c21028017Al.LIZIZ = wm;
        C21028017Al c21028017Al2 = this.f;
        C17AV c17av = this.i;
        c21028017Al2.LIZJ = c17av;
        this.h.s = c17av;
        if (this.b || !AnonymousClass1702.LIZ.LIZ().getFeedHubLoadEnable()) {
            z = false;
        }
        if (z) {
            C21028117Am c21028117Am2 = this.g;
            FeedMultiWindowManager feedMultiWindowManager = this.h;
            c171z = new C171Z(c21028117Am2, feedMultiWindowManager, this, feedMultiWindowManager, new FeedMultiWidget$onCreate$1(this));
        } else {
            c171z = null;
        }
        this.j = c171z;
        this.h.q = c171z;
        if (c171z != null) {
            c171z.i.j = c171z;
            c171z.j.i = c171z;
        }
        if (C20956516sq.LIZ.LIZ()) {
            this.g.LJIIIZ.observeForever(this.r);
        }
        C21223317um.LIZJ(4, "FeedMultiWidget", "onCreate", null);
    }

    @Override // X.C17AJ
    public final void LIZJ(List<? extends IAnchorLinkUser> list) {
        C171Z c171z = this.j;
        if (c171z != null) {
            c171z.LIZJ(list);
        }
    }

    @Override // X.C172M
    public final void F6(C20911216lX params) {
        Intrinsics.checkNotNullParameter(params, "params");
        FeedMultiWindowManager feedMultiWindowManager = this.h;
        String str = params.LIZ;
        String str2 = params.LIZIZ;
        C17CY c17cy = feedMultiWindowManager.h;
        c17cy.getClass();
        if (!AnonymousClass1703.LIZ.LIZ() || !Intrinsics.areEqual(str, c17cy.LIZLLL) || !Intrinsics.areEqual(str2, c17cy.LJ)) {
            HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c17cy.LIZ, R.id._1aq_res_0x7f0ab1de);
            HSImageView hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c17cy.LIZ, R.id._1ao_res_0x7f0ab1dc);
            ImageLoader.LJIIJ(hSImageView, str);
            ImageLoader.LJIIJ(hSImageView2, str2);
            c17cy.LIZLLL = str;
            c17cy.LJ = str2;
        }
        c17cy.LIZIZ = str;
        c17cy.LIZJ = str2;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.17Cf] */
    public FeedMultiWidget(C21031517Bu scope, C21029017Av feedMultiLayout, boolean z, InterfaceC21036817Dv interfaceC21036817Dv) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(feedMultiLayout, "feedMultiLayout");
        this.a = feedMultiLayout;
        this.b = z;
        this.c = interfaceC21036817Dv;
        C17BR c17br = new C17BR(scope, new AObjectS332S0100000_43(this, 242), this);
        this.e = c17br;
        C21028017Al c21028017Al = new C21028017Al(new AObjectS521S0100000_43(this, 126));
        this.f = c21028017Al;
        this.g = new C21028117Am(scope, c17br, c21028017Al);
        this.h = new FeedMultiWindowManager(scope.LIZIZ, feedMultiLayout, c17br, z);
        Context contextLJI = C1621630sBy.LJI();
        Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
        this.i = new C17AV(contextLJI, scope);
        this.l = new HashMap<>();
        this.n = true;
        this.p = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(267));
        this.q = new AObjectS285S0000000_43(1);
        this.r = new Observer() { // from class: X.17Cf
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FeedMultiWidget feedMultiWidget = this.a;
                ((Integer) obj).intValue();
                feedMultiWidget.h.LIZ();
            }
        };
    }
}
