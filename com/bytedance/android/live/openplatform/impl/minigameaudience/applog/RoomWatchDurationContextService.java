package com.bytedance.android.live.openplatform.impl.minigameaudience.applog;

import X.AbstractC1465370o7w;
import X.C1469110oDy;
import X.C1469120oDz;
import X.C1469130oE0;
import X.C268930AZc;
import X.InterfaceC1162204Zt;
import Y.AConsumerS117S0100000_30;
import android.os.SystemClock;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.minigameaudience.applog.RoomWatchDurationContextService;
import com.bytedance.android.live.openplatform.impl.minigamecommon.context.MiniGameContext;
import com.bytedance.android.live.openplatform.impl.minigamecommon.context.OnMiniGameLifecycleChangeListener;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class RoomWatchDurationContextService extends AbstractC1465370o7w {
    public final String a;
    public long b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final C1469110oDy f;

    @Override // X.AbstractC1465370o7w
    public final void onDestroy() {
        super.onDestroy();
        C268930AZc.LIZJ(this.a, "onDestroy");
        LJII();
        this.b = -1L;
        this.c = false;
        this.e = false;
    }

    public final void LJII() {
        if (this.b <= 0) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.b;
        this.b = -1L;
        AudienceMiniGameAppLogContextService audienceMiniGameAppLogContextService = (AudienceMiniGameAppLogContextService) getOpenPlatformContext().LIZIZ(AudienceMiniGameAppLogContextService.class);
        HashMap<String, String> map = new HashMap<>();
        map.put("duration", String.valueOf(jElapsedRealtime));
        audienceMiniGameAppLogContextService.LJIIIIZZ("mp_live_watch_duration", map);
    }

    public final void LJI() {
        InterfaceC1162204Zt interfaceC1162204Zt;
        Observable observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        Observable<Boolean> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        C1469120oDz.e.getClass();
        C1469120oDz c1469120oDzLIZ = C1469130oE0.LIZ();
        if (c1469120oDzLIZ != null && (interfaceC1162204ZtZk1 = c1469120oDzLIZ.Zk1()) != null && (observableOnValueChanged2 = interfaceC1162204ZtZk1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 971), 425))) != null) {
            autoDispose(disposableSubscribe2);
        }
        C1469120oDz c1469120oDzLIZ2 = C1469130oE0.LIZ();
        if (c1469120oDzLIZ2 != null && (interfaceC1162204Zt = (InterfaceC1162204Zt) c1469120oDzLIZ2.d.LIZ(c1469120oDzLIZ2, C1469120oDz.f[1])) != null && (observableOnValueChanged = interfaceC1162204Zt.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 972), 425))) != null) {
            autoDispose(disposableSubscribe);
        }
        OpenPlatformContext openPlatformContext = getOpenPlatformContext();
        Intrinsics.checkNotNull(openPlatformContext, "null cannot be cast to non-null type com.bytedance.android.live.openplatform.impl.minigamecommon.context.MiniGameContext");
        MiniGameContext miniGameContext = (MiniGameContext) openPlatformContext;
        C1469110oDy listener = this.f;
        miniGameContext.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) miniGameContext.k).add(listener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0oDy] */
    public RoomWatchDurationContextService(OpenPlatformContext miniGameContext) {
        super(miniGameContext);
        Intrinsics.checkNotNullParameter(miniGameContext, "miniGameContext");
        this.a = "RoomWatchDurationManager";
        this.b = -1L;
        this.f = new OnMiniGameLifecycleChangeListener() { // from class: X.0oDy
            @Override // com.bytedance.android.live.openplatform.impl.minigamecommon.context.OnMiniGameLifecycleChangeListener
            public final void LIZJ() {
                this.LIZ.c = true;
            }

            @Override // com.bytedance.android.live.openplatform.impl.minigamecommon.context.OnMiniGameLifecycleChangeListener
            public final void LIZLLL() {
                RoomWatchDurationContextService roomWatchDurationContextService = this.LIZ;
                roomWatchDurationContextService.c = false;
                roomWatchDurationContextService.e = false;
            }

            @Override // com.bytedance.android.live.openplatform.impl.minigamecommon.context.OnMiniGameLifecycleChangeListener
            public final void LJ() {
                RoomWatchDurationContextService roomWatchDurationContextService = this.LIZ;
                roomWatchDurationContextService.c = false;
                roomWatchDurationContextService.e = false;
            }

            @Override // com.bytedance.android.live.openplatform.impl.minigamecommon.context.OnMiniGameLifecycleChangeListener
            public final void LIZ() {
                RoomWatchDurationContextService roomWatchDurationContextService = this.LIZ;
                if (!roomWatchDurationContextService.e && roomWatchDurationContextService.c && roomWatchDurationContextService.d) {
                    roomWatchDurationContextService.LJII();
                }
            }

            @Override // com.bytedance.android.live.openplatform.impl.minigamecommon.context.OnMiniGameLifecycleChangeListener
            public final void LIZIZ() {
                RoomWatchDurationContextService roomWatchDurationContextService = this.LIZ;
                if (-1 == roomWatchDurationContextService.b && !roomWatchDurationContextService.e) {
                    roomWatchDurationContextService.b = SystemClock.elapsedRealtime();
                }
            }
        };
    }
}
