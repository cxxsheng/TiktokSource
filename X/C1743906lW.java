package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06lW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1743906lW extends LiveRecyclableWidget {
    public C1744006lX a;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InterfaceC1669606Yx interfaceC1669606Yx;
        IReplayInnerProgressService iReplayInnerProgressServiceProvideVSProgressService;
        C1744006lX c1744006lX = this.a;
        if (c1744006lX != null && (interfaceC1669606Yx = c1744006lX.LIZJ) != null && (iReplayInnerProgressServiceProvideVSProgressService = interfaceC1669606Yx.provideVSProgressService(c1744006lX.LIZ)) != null) {
            iReplayInnerProgressServiceProvideVSProgressService.removeProgressChangeListener(c1744006lX.LIZLLL);
        }
        C1744006lX c1744006lX2 = this.a;
        if (c1744006lX2 != null) {
            C1744206lZ videoPlayListener = C07YZ.LJ;
            Intrinsics.checkNotNullParameter(videoPlayListener, "videoPlayListener");
            c1744006lX2.LIZIZ.remove(videoPlayListener);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        C1744006lX c1744006lX = new C1744006lX(context, dataCenter);
        this.a = c1744006lX;
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter2 = this.dataCenter;
        c1704406f9.getClass();
        C1704406f9.LIZIZ(dataCenter2);
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        if (interfaceC1669606YxLJ != null) {
            c1744006lX.LIZJ = interfaceC1669606YxLJ;
            IReplayInnerProgressService iReplayInnerProgressServiceProvideVSProgressService = interfaceC1669606YxLJ.provideVSProgressService(c1744006lX.LIZ);
            if (iReplayInnerProgressServiceProvideVSProgressService != null) {
                iReplayInnerProgressServiceProvideVSProgressService.addProgressChangeListener(c1744006lX.LIZLLL);
            }
        }
        C1744006lX c1744006lX2 = this.a;
        if (c1744006lX2 != null) {
            C1744206lZ videoPlayListener = C07YZ.LJ;
            Intrinsics.checkNotNullParameter(videoPlayListener, "videoPlayListener");
            c1744006lX2.LIZIZ.add(videoPlayListener);
        }
    }
}
