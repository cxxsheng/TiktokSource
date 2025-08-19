package X;

import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.setting.AnchorPerformanceConfig;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0np6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1453690np6 implements C07VH, InterfaceC1454030npe {
    public final C1453630np0 a;
    public final C1453840npL b;
    public final CompositeDisposable c;
    public boolean d;

    @Override // X.InterfaceC1454030npe
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1454030npe
    public final void LLLLLLLZIL(InterfaceC639050OvE liveStreamCtr) {
        Intrinsics.checkNotNullParameter(liveStreamCtr, "liveStreamCtr");
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07VH
    public final void onStart() {
        ALogger.i("BroadcastInLiveInstanceScope", "CommonNodeObserveService onStart");
        Room room = this.a.d;
        if (room != null) {
            LIZ(room);
        }
    }

    @Override // X.InterfaceC1454030npe
    public final void LIZ(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        if (this.d) {
            return;
        }
        this.d = true;
        ALogger.i("BroadcastInLiveInstanceScope", "CommonNodeObserveService onRoomReady");
        if (AnchorPerformanceConfig.open()) {
            boolean z = this.b.LIZIZ().LIZ;
            IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
            if (iPerformanceManager != null) {
                iPerformanceManager.startMkStallMonitorForAnchor(room.getRoomId(), z);
            }
        }
        if (AnonymousClass0632.LIZ.getValue().getEnable()) {
            RxUtilKt.LIZIZ(Single.timer(15L, TimeUnit.SECONDS).observeOn(Schedulers.single()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1063), 461)), this.c);
        }
    }

    public C1453690np6(C1453840npL envInitService, C1453630np0 roomServiceRoomStatusService) {
        Intrinsics.checkNotNullParameter(roomServiceRoomStatusService, "roomServiceRoomStatusService");
        Intrinsics.checkNotNullParameter(envInitService, "envInitService");
        this.a = roomServiceRoomStatusService;
        this.b = envInitService;
        this.c = new CompositeDisposable();
    }
}
