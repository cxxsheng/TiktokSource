package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.chatroom.widget.degrade.LiveAnchorPerformanceStrategyTask;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.focus.IFocusContext;
import com.bytedance.android.livesdkapi.performance.IPerformanceStrategyManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.player.IAVPlayer;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0627, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0627 extends MiddlewareRoomWidget {
    public final CompositeDisposable a = new CompositeDisposable();
    public InterfaceC639450Ovs b;
    public LiveMode c;

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        if (!this.a.isDisposed()) {
            this.a.dispose();
        }
        C1633706Lc.LIZLLL(this);
        this.b = null;
        this.c = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC639450Ovs liveStream;
        LiveMode liveMode;
        InterfaceC1588630rKk interfaceC1588630rKk;
        MiddlewareRoomContext middlewareRoomContext;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epZm1;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(getComponentContext());
        Object obj = null;
        if (interfaceC1540405tnLIZIZ != null) {
            liveStream = interfaceC1540405tnLIZIZ.getLiveStream();
        } else {
            liveStream = null;
        }
        this.b = liveStream;
        InterfaceC1540405tn interfaceC1540405tnLIZIZ2 = C1572805z1.LIZIZ(getComponentContext());
        if (interfaceC1540405tnLIZIZ2 != null) {
            liveMode = interfaceC1540405tnLIZIZ2.getLiveMode();
        } else {
            liveMode = null;
        }
        this.c = liveMode;
        C1627510sLS c1627510sLS = this.dataContext;
        if ((c1627510sLS instanceof RoomContext) && (middlewareRoomContext = (MiddlewareRoomContext) c1627510sLS) != null && (interfaceC1702406epZm1 = middlewareRoomContext.Zm1()) != null) {
            obj = (ViewModel) interfaceC1702406epZm1.getValue();
        }
        if ((obj instanceof InterfaceC1588630rKk) && (interfaceC1588630rKk = (InterfaceC1588630rKk) obj) != null) {
            interfaceC1588630rKk.wg0(new InterfaceC2350821GtR() { // from class: X.063D
                @Override // X.InterfaceC2350821GtR
                public final void LIZ() {
                    InterfaceC639450Ovs liveStream2;
                    LiveCore liveCore;
                    InterfaceC1540405tn interfaceC1540405tnLIZIZ3 = C1572805z1.LIZIZ(this.LIZ.getComponentContext());
                    if (interfaceC1540405tnLIZIZ3 != null && (liveStream2 = interfaceC1540405tnLIZIZ3.getLiveStream()) != null && (liveCore = liveStream2.getLiveCore()) != null) {
                        liveCore.startAudioPlayer();
                    }
                }

                @Override // X.InterfaceC2350821GtR
                public final C0P8U createPlayer() {
                    LiveCore liveCore;
                    IAVPlayer iAVPlayerCreatePlayer;
                    InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ.b;
                    if (interfaceC639450Ovs == null || (liveCore = interfaceC639450Ovs.getLiveCore()) == null || (iAVPlayerCreatePlayer = liveCore.createPlayer()) == null) {
                        return null;
                    }
                    return new C0P8U(iAVPlayerCreatePlayer);
                }
            });
        }
        if (!C062U.LIZ.getValue().booleanValue() && this.c == LiveMode.VIDEO) {
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
            Intrinsics.checkNotNull(roomContextLIZLLL);
            IFocusContext value = roomContextLIZLLL.go1().getValue();
            InterfaceC639450Ovs interfaceC639450Ovs = this.b;
            if (interfaceC639450Ovs != null && value != null) {
                InterfaceC637670Ot0 interfaceC637670Ot0LJFF = interfaceC639450Ovs.LJFF();
                if (value instanceof C639420Ovp) {
                    ((C639420Ovp) value).Zk1(interfaceC637670Ot0LJFF);
                }
            }
        }
        LiveMode liveMode2 = this.c;
        if ((liveMode2 == LiveMode.VIDEO || liveMode2 == LiveMode.MEDIA) && C062W.LIZ.getValue().booleanValue()) {
            CompositeDisposable compositeDisposable = this.a;
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            LiveAnchorPerformanceStrategyTask liveAnchorPerformanceStrategyTask = new LiveAnchorPerformanceStrategyTask(compositeDisposable, dataCenter);
            liveAnchorPerformanceStrategyTask.LIZIZ = new InterfaceC15858062r() { // from class: X.062P
                @Override // X.InterfaceC15858062r
                public final void LIZ(int i, String reason) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    InterfaceC639450Ovs interfaceC639450Ovs2 = this.LIZ.b;
                    if (interfaceC639450Ovs2 != null) {
                        interfaceC639450Ovs2.a0(i, reason);
                    }
                }
            };
            IPerformanceStrategyManager iPerformanceStrategyManager = (IPerformanceStrategyManager) ServiceManager.getService(IPerformanceStrategyManager.class);
            if (iPerformanceStrategyManager != null) {
                iPerformanceStrategyManager.registerPerformanceStrategyTask(100, liveAnchorPerformanceStrategyTask);
            }
        }
    }
}
