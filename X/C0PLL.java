package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.liveexternalcast.LiveExternalByteSinkManager;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PLL, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PLL extends LiveRecyclableWidget {
    public LiveExternalByteSinkManager c;
    public final String a = "LiveExternalCameraWidget";
    public final CompositeDisposable b = new CompositeDisposable();
    public C647520PLf d = new AbstractC1419370mvk() { // from class: X.0PLf
        @Override // X.AbstractC1419370mvk
        public final Map<String, BaseStatefulMethod.Provider> LJ(InterfaceC945780abt manager) {
            Intrinsics.checkNotNullParameter(manager, "manager");
            return MapsKt__MapsKt.mapOf(TuplesKt.to("live.operateExternalCameraApp", new BaseStatefulMethod.Provider() { // from class: X.0PLd
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C0PLP();
                }
            }), TuplesKt.to("live.getExternalCameraInfo", new BaseStatefulMethod.Provider() { // from class: X.0PLh
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1448160ngB();
                }
            }));
        }
    };

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        ALogger.i(this.a, "onUnload");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        LiveExternalByteSinkManager liveExternalByteSinkManager = this.c;
        if (liveExternalByteSinkManager != null) {
            liveExternalByteSinkManager.onResume();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        ALogger.i(this.a, "onDestroy");
        LiveExternalByteSinkManager liveExternalByteSinkManager = this.c;
        if (liveExternalByteSinkManager != null) {
            liveExternalByteSinkManager.onDestroy();
        }
        this.b.dispose();
        this.c = null;
        this.d = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        ALogger.i(this.a, "onPause");
        LiveExternalByteSinkManager liveExternalByteSinkManager = this.c;
        if (liveExternalByteSinkManager != null) {
            liveExternalByteSinkManager.onPause();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        ALogger.i(this.a, "onInit");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        ALogger.i(this.a, "onLoad");
        int i = LiveExternalByteSinkManager.LJIILL;
        if (C0PLN.LIZIZ()) {
            LiveExternalByteSinkManager liveExternalByteSinkManagerLIZ = C0PLN.LIZ();
            this.c = liveExternalByteSinkManagerLIZ;
            if (liveExternalByteSinkManagerLIZ != null) {
                liveExternalByteSinkManagerLIZ.LIZIZ = new C0PLG() { // from class: X.06KH
                    @Override // X.C0PLG
                    public final DataCenter getDataCenter() {
                        return this.LIZ.getDataCenter();
                    }

                    @Override // X.C0PLG
                    public final Context getSceneContext() {
                        return this.LIZ.getContext();
                    }

                    @Override // X.C0PLG
                    public final InterfaceC639450Ovs LJIIIZ() {
                        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
                        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                        if (roomContextLIZLLL == null || (liveStream = roomContextLIZLLL.getLiveStream()) == null) {
                            return null;
                        }
                        return liveStream.getValue();
                    }
                };
            }
        }
        LiveExternalByteSinkManager liveExternalByteSinkManager = this.c;
        if (liveExternalByteSinkManager != null) {
            liveExternalByteSinkManager.onCreate();
        }
        C647520PLf c647520PLf = this.d;
        if (c647520PLf != null) {
            DisposableKt.bind(((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerExternalMethodFactory(c647520PLf).subscribe(), this.b);
        }
    }
}
