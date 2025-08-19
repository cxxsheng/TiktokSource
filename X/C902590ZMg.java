package X;

import Y.AConsumerS109S0100000_22;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZMg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C902590ZMg extends RoomRecyclableWidget {
    public C902580ZMf a;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        IPlayerProgressService iPlayerProgressServiceProvideVSProgressService;
        C902580ZMf c902580ZMf = this.a;
        if (c902580ZMf != null) {
            IVSPlayerService iVSPlayerService = c902580ZMf.LIZJ;
            if (iVSPlayerService != null && (iPlayerProgressServiceProvideVSProgressService = iVSPlayerService.provideVSProgressService(c902580ZMf.LIZ)) != null) {
                iPlayerProgressServiceProvideVSProgressService.removeProgressChangeListener(c902580ZMf.LJFF);
            }
            Disposable disposable = c902580ZMf.LJ;
            if (disposable != null) {
                disposable.dispose();
            }
            c902580ZMf.LJ = null;
        }
        C902580ZMf c902580ZMf2 = this.a;
        if (c902580ZMf2 != null) {
            C902610ZMi onFirstShowPlayListener = C07YZ.LIZJ;
            Intrinsics.checkNotNullParameter(onFirstShowPlayListener, "onFirstShowPlayListener");
            c902580ZMf2.LIZIZ.remove(onFirstShowPlayListener);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        IPlayerProgressService iPlayerProgressServiceProvideVSProgressService;
        C1718006hL c1718006hLProvideContext;
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        C902580ZMf c902580ZMf = new C902580ZMf(context, dataCenter);
        this.a = c902580ZMf;
        c902580ZMf.LIZLLL = getRoomContext();
        IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
        if (iVSPlayerService != null) {
            c902580ZMf.LIZJ = iVSPlayerService;
            IPlayerProgressService iPlayerProgressServiceProvideVSProgressService2 = iVSPlayerService.provideVSProgressService(c902580ZMf.LIZ);
            if (iPlayerProgressServiceProvideVSProgressService2 != null) {
                iPlayerProgressServiceProvideVSProgressService2.addProgressChangeListener(c902580ZMf.LJFF);
            }
            RoomContext roomContext = c902580ZMf.LIZLLL;
            if (roomContext != null && roomContext.x0()) {
                c902580ZMf.LJII = C902570ZMe.LIZ(c902580ZMf.LIZ);
                IVSPlayerService iVSPlayerService2 = c902580ZMf.LIZJ;
                if (iVSPlayerService2 != null && (iPlayerProgressServiceProvideVSProgressService = iVSPlayerService2.provideVSProgressService(c902580ZMf.LIZ)) != null && (c1718006hLProvideContext = iPlayerProgressServiceProvideVSProgressService.provideContext(c902580ZMf.LIZ)) != null) {
                    c902580ZMf.LJ = c1718006hLProvideContext.gl1().onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(c902580ZMf, 241), 107));
                }
            }
        }
        C902580ZMf c902580ZMf2 = this.a;
        if (c902580ZMf2 != null) {
            C902610ZMi onFirstShowPlayListener = C07YZ.LIZJ;
            Intrinsics.checkNotNullParameter(onFirstShowPlayListener, "onFirstShowPlayListener");
            c902580ZMf2.LIZIZ.add(onFirstShowPlayListener);
        }
    }
}
