package com.bytedance.android.live.profit.vote.toolbar;

import X.AbstractC1934707bC;
import X.C07VH;
import X.C0C6R;
import X.C0PBC;
import X.C1460060nzN;
import X.C1487260ohF;
import X.C1621630sBy;
import X.C1636860saX;
import X.C1647320srP;
import X.C17GM;
import X.C17NW;
import X.C17NY;
import X.C17O1;
import X.C17OL;
import X.C17OO;
import X.C17QT;
import X.C1934107b6;
import X.C20470514we;
import X.C21075617St;
import X.C21075717Su;
import X.C21198317qk;
import X.C658270Pl8;
import X.InterfaceC1640520sgR;
import X.InterfaceC1642330sjM;
import X.InterfaceC20938116ps;
import android.view.View;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.vote.VoteUtilsKt;
import com.bytedance.android.livesdk.revenue.room.RevRoomPermission;
import com.bytedance.android.livesdk.revenue.toolbar.RevRedDot;
import com.bytedance.android.livesdk.revenue.toolbar.RevToolbarButton;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;

/* loaded from: classes39.dex */
public final class VoteToolbarBehavior extends AbstractC1934707bC implements C07VH {
    public final C1636860saX b;
    public final C17QT c;
    public final C17NY d;
    public final InterfaceC1642330sjM e;
    public final C17NW f;
    public Disposable g;
    public C21075617St h;

    @Override // X.InterfaceC1933107aw
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
    }

    @Override // X.InterfaceC1933107aw
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
    }

    @Override // X.AbstractC1934707bC, X.InterfaceC1933107aw
    public final RevRedDot q() {
        return RevRedDot.AudienceRoomMoreVote;
    }

    @Override // X.C07VH
    public final void onStart() {
        ((InterfaceC1640520sgR) C658270Pl8.LIZ(InterfaceC1640520sgR.class)).ok1().LIZ(RevToolbarButton.Vote, this);
    }

    @Override // X.C07VH
    public final void onStop() {
        ((InterfaceC1640520sgR) C658270Pl8.LIZ(InterfaceC1640520sgR.class)).ok1().LIZLLL(RevToolbarButton.Vote, this);
        this.g.dispose();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1934707bC, X.InterfaceC1933107aw
    public final boolean showRedDot() {
        if (!this.f.JK0() || ((Boolean) C17GM.LIZIZ.getValue(null, C17GM.LIZ[0])).booleanValue()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1933107aw
    public final void onClick(View view) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!C21075717Su.LIZ(new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.live.profit.vote.toolbar.VoteToolbarBehavior.onClick.1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((VoteToolbarBehavior) this.receiver).h;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((VoteToolbarBehavior) this.receiver).h = (C21075617St) obj;
            }
        }, new C21075617St(500L))) {
            return;
        }
        this.g.dispose();
        if (this.f.JK0() && !((Boolean) C17GM.LIZIZ.getValue(null, C17GM.LIZ[0])).booleanValue()) {
            C17GM.LIZIZ.setValue(null, C17GM.LIZ[0], Boolean.TRUE);
            ((InterfaceC1640520sgR) C658270Pl8.LIZ(InterfaceC1640520sgR.class)).zt0().LIZJ(RevToolbarButton.InteractGame, C1934107b6.LIZ);
        }
        if (((Boolean) C20470514we.LIZJ.getValue(null, C20470514we.LIZ[1])).booleanValue() && !this.e.k6().getRoomAuthStatus().isEnableGift()) {
            C21198317qk.LIZIZ("本场直播不支持送礼", 0);
            return;
        }
        InterfaceC20938116ps interfaceC20938116ps = (InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class);
        if (interfaceC20938116ps.getCurrentScene() == 10) {
            C21198317qk.LIZ(R.string.__res_0x7f116389, 0);
            return;
        }
        C1647320srP c1647320srPRX0 = interfaceC20938116ps.RX0();
        if (c1647320srPRX0 != null && c1647320srPRX0.LIZJ()) {
            C21198317qk.LIZ(R.string.__res_0x7f11a185, 0);
            return;
        }
        C1460060nzN adventureService = interfaceC20938116ps.getAdventureService();
        if (adventureService != null && adventureService.LIZ()) {
            C21198317qk.LIZ(R.string.__res_0x7f11a184, 0);
            return;
        }
        C0C6R c0c6rAY = interfaceC20938116ps.AY();
        if (c0c6rAY != null && c0c6rAY.LJ()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C21198317qk.LIZIZ(C1621630sBy.LJJIIJ(R.string.__res_0x7f11b0e1, C1621630sBy.LJJIII(R.string.__res_0x7f11a03e)), 0);
            return;
        }
        C1487260ohF c1487260ohFCG = interfaceC20938116ps.CG();
        if (c1487260ohFCG != null && c1487260ohFCG.LIZIZ()) {
            C21198317qk.LIZIZ(C1621630sBy.LJJIIJ(R.string.__res_0x7f119fa2, C1621630sBy.LJJIII(R.string.__res_0x7f11a03e)), 0);
            return;
        }
        C17O1 c17o1 = (C17O1) C658270Pl8.LIZ(C17O1.class);
        if (!this.e.isAnchor() && c17o1.Ze0() && !c17o1.vS0(RevRoomPermission.GiftVote)) {
            C21198317qk.LIZ(R.string.__res_0x7f11b16e, 0);
            return;
        }
        C17OO c17oo = (C17OO) C0PBC.LIZIZ(this.c.a);
        if (c17oo != null && C17OL.LIZ(c17oo)) {
            if (VoteUtilsKt.LJFF(c17oo)) {
                this.d.LIZ(null);
                return;
            } else {
                C21198317qk.LIZ(R.string.__res_0x7f11b294, 0);
                return;
            }
        }
        this.g = RxUtilKt.LJIIIIZZ(this.b.LIZIZ(), new ALambdaS927S0100000_43(this, 260));
    }

    public VoteToolbarBehavior(C1636860saX apiClient, C17QT repo, C17NY panelHandler, InterfaceC1642330sjM roomDataService, C17NW ktvRoomService) {
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(panelHandler, "panelHandler");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(ktvRoomService, "ktvRoomService");
        this.b = apiClient;
        this.c = repo;
        this.d = panelHandler;
        this.e = roomDataService;
        this.f = ktvRoomService;
        EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed(...)");
        this.g = emptyDisposable;
        this.h = C21075617St.g;
    }
}
