package com.bytedance.android.livesdk.ceremony.view;

import X.C068O;
import X.C1566805y3;
import X.C1626650sK4;
import X.C1626780sKH;
import X.C1633706Lc;
import X.C406290Fpg;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702506eq;
import Y.AObjectS169S0100000_32;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdk.ceremony.viewmodel.CeremonyViewModel;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.VSDataContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomBorderInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class CeremonyBorderWidget extends C068O {
    public CeremonyViewModel b;
    public Disposable e;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 73));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 74));
    public C1626780sKH f = new C1626780sKH();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d38c8;
    }

    @Override // X.C068O, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final StaticBorderView Ig() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (StaticBorderView) value;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        C1626780sKH c1626780sKH = this.f;
        if (c1626780sKH != null) {
            c1626780sKH.LIZ();
        }
        this.f = null;
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        ViewModel viewModel;
        CeremonyViewModel ceremonyViewModel;
        InterfaceC1702506eq interfaceC1702506eq;
        Room room;
        RoomBorderInfo roomBorderInfo;
        NextLiveData<C406290Fpg> nextLiveData;
        NextLiveData<C1626650sK4> nextLiveData2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        C1566805y3 c1566805y3 = VSDataContext.f6253m;
        DataCenter dataCenter = this.dataCenter;
        c1566805y3.getClass();
        VSDataContext vSDataContextLIZIZ = C1566805y3.LIZIZ(dataCenter);
        if (vSDataContextLIZIZ != null && (((interfaceC1162204ZtCl1 = vSDataContextLIZIZ.cl1()) != null && interfaceC1162204ZtCl1.getValue().booleanValue()) || (((interfaceC1162204ZtAl1 = vSDataContextLIZIZ.al1()) != null && interfaceC1162204ZtAl1.getValue().booleanValue()) || ((interfaceC1162204ZtBl1 = vSDataContextLIZIZ.bl1()) != null && interfaceC1162204ZtBl1.getValue().booleanValue())))) {
            ceremonyViewModel = (CeremonyViewModel) ((InterfaceC1702506eq) vSDataContextLIZIZ.i.LIZ(vSDataContextLIZIZ, VSDataContext.n[10])).getValue();
        } else {
            RoomContext roomContext = this.a;
            if (roomContext != null && (interfaceC1702506eq = (InterfaceC1702506eq) roomContext.o3.LIZ(roomContext, MiddlewareRoomContext.z8[71])) != null) {
                viewModel = (ViewModel) interfaceC1702506eq.getValue();
            } else {
                viewModel = null;
            }
            ceremonyViewModel = (CeremonyViewModel) viewModel;
        }
        this.b = ceremonyViewModel;
        if (ceremonyViewModel != null) {
            ceremonyViewModel.bl1();
        }
        CeremonyViewModel ceremonyViewModel2 = this.b;
        if (ceremonyViewModel2 != null && (nextLiveData2 = ceremonyViewModel2.d) != null) {
            nextLiveData2.observe(this, new AObjectS169S0100000_32(this, 2));
        }
        CeremonyViewModel ceremonyViewModel3 = this.b;
        if (ceremonyViewModel3 != null && (nextLiveData = ceremonyViewModel3.e) != null) {
            nextLiveData.observe(this, new AObjectS169S0100000_32(this, 3));
        }
        CeremonyViewModel ceremonyViewModel4 = this.b;
        if (ceremonyViewModel4 != null && (room = ceremonyViewModel4.i) != null && (roomBorderInfo = room.borderInfo) != null) {
            ceremonyViewModel4.al1(roomBorderInfo);
        }
    }
}
