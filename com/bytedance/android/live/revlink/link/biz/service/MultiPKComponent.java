package com.bytedance.android.live.revlink.link.biz.service;

import X.C17AR;
import X.C20900316jm;
import X.InterfaceC1487320ohL;
import X.InterfaceC20523115Cg;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20912116lg;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.live.revlink.link.biz.component.MultiNativeComponent;
import com.bytedance.android.live.revlink.link.biz.multipkcomponent.MultiAnchorPkComponent;
import com.bytedance.android.live.revlink.link.biz.multipkcomponent.MultiAnchorTeamPkComponent;
import com.bytedance.android.live.revlink.link.biz.multipkcomponent.MultiBreakThroughComponent;
import com.bytedance.android.live.revlink.link.biz.multipkcomponent.MultiSurvivalBattleComponent;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MultiPKComponent implements InterfaceC20523115Cg {
    public final InterfaceC20901616jz a;
    public final InterfaceC1487320ohL b;
    public final MultiNativeComponent c;
    public final String d;
    public final CompositeDisposable e;
    public InterfaceC20523115Cg f;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkBaseComponent";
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

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        this.e.clear();
        InterfaceC20523115Cg interfaceC20523115Cg = this.f;
        if (interfaceC20523115Cg != null) {
            interfaceC20523115Cg.detach();
        }
        this.f = null;
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        MutableLiveData teamMode;
        Disposable disposableLIZLLL;
        InterfaceC20912116lg interfaceC20912116lgLJJL = C20900316jm.LJJL(this);
        if (interfaceC20912116lgLJJL != null && (teamMode = interfaceC20912116lgLJJL.getTeamMode()) != null && (disposableLIZLLL = C17AR.LIZLLL(teamMode, new MultiPKComponent$attach$1(this))) != null) {
            DisposableKt.bind(disposableLIZLLL, this.e);
        }
    }

    public final void LIZ(PlayMode playMode) {
        InterfaceC20523115Cg interfaceC20523115Cg = this.f;
        if (interfaceC20523115Cg != null && (((interfaceC20523115Cg instanceof MultiAnchorPkComponent) || (interfaceC20523115Cg instanceof MultiSurvivalBattleComponent) || (interfaceC20523115Cg instanceof MultiBreakThroughComponent)) && playMode != PlayMode.PERSONAL_PK)) {
            interfaceC20523115Cg.detach();
            this.f = null;
        }
        InterfaceC20523115Cg interfaceC20523115Cg2 = this.f;
        if (interfaceC20523115Cg2 != null && (interfaceC20523115Cg2 instanceof MultiAnchorTeamPkComponent) && playMode != PlayMode.TEAM_PK) {
            interfaceC20523115Cg2.detach();
            this.f = null;
        }
    }

    public MultiPKComponent(InterfaceC20901616jz context, InterfaceC1487320ohL roomService, MultiNativeComponent nativeComponent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(nativeComponent, "nativeComponent");
        this.a = context;
        this.b = roomService;
        this.c = nativeComponent;
        this.d = "MultiPKComponent";
        this.e = new CompositeDisposable();
    }
}
