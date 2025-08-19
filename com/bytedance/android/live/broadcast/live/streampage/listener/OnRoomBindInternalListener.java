package com.bytedance.android.live.broadcast.live.streampage.listener;

import X.C0PH9;
import X.C0QJP;
import X.InterfaceC1447900nfl;
import X.InterfaceC639050OvE;
import android.view.SurfaceView;
import com.bytedance.android.live.broadcast.preview.inter.BroadcastLiveStreamPool;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class OnRoomBindInternalListener implements C0QJP {
    public final DataCenter a;
    public final LiveMode b;
    public final InterfaceC1447900nfl c;
    public final CompositeDisposable d;

    @Override // X.C0QJP
    public final void onDestroy() {
        this.d.clear();
    }

    @Override // X.C0QJP
    public final void LIZ(InterfaceC639050OvE controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
    }

    @Override // X.C0QJP
    public final void LIZIZ(SurfaceView view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.C0QJP
    public final void LJJLIIIJJIZ(C0PH9 roomDelegate) {
        Disposable disposableLJI;
        Intrinsics.checkNotNullParameter(roomDelegate, "roomDelegate");
        InterfaceC639050OvE interfaceC639050OvELIZIZ = BroadcastLiveStreamPool.LIZIZ();
        if (interfaceC639050OvELIZIZ != null && (disposableLJI = interfaceC639050OvELIZIZ.LJI(new ALambdaS488S0200000_15(roomDelegate, this, 9))) != null) {
            RxUtilKt.LIZIZ(disposableLJI, this.d);
        }
    }

    public OnRoomBindInternalListener(DataCenter dataCenter, LiveMode liveMode, InterfaceC1447900nfl broadcastCommonService) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        Intrinsics.checkNotNullParameter(broadcastCommonService, "broadcastCommonService");
        this.a = dataCenter;
        this.b = liveMode;
        this.c = broadcastCommonService;
        this.d = new CompositeDisposable();
    }
}
