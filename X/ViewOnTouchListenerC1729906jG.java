package X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.chatroom.replay.element.ReplayBaseGestureWidget;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06jG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class ViewOnTouchListenerC1729906jG extends ReplayBaseGestureWidget implements Observer<KVData>, View.OnTouchListener {
    public GestureDetector l;

    /* renamed from: m, reason: collision with root package name */
    public View f1222m;
    public C06YM n;
    public final C1666206Xp o = new GestureDetector.SimpleOnGestureListener() { // from class: X.06Xp
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onSingleTapConfirmed(MotionEvent e) {
            InterfaceC1669606Yx interfaceC1669606YxLJ;
            C06YM c06ymProvideVSPlayerViewControlService;
            C06YB c06ybProvideContext;
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
            InterfaceC1702406ep<C1640906Nw> interfaceC1702406epRl1;
            C1640906Nw value;
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
            Intrinsics.checkNotNullParameter(e, "e");
            C1704406f9 c1704406f9 = ReplayDataContext.Q;
            DataCenter dataCenter = this.a.dataCenter;
            c1704406f9.getClass();
            ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
            Boolean value2 = null;
            if (replayDataContextLIZIZ != null && (interfaceC1702406epRl1 = replayDataContextLIZIZ.rl1()) != null && (value = interfaceC1702406epRl1.getValue()) != null && (interfaceC1162204ZtZk1 = value.Zk1()) != null) {
                value2 = interfaceC1162204ZtZk1.getValue();
            }
            if (!Intrinsics.areEqual(value2, Boolean.TRUE) && (interfaceC1669606YxLJ = C1704906fE.LJ()) != null && (c06ymProvideVSPlayerViewControlService = interfaceC1669606YxLJ.provideVSPlayerViewControlService(this.a.dataCenter)) != null && ((c06ybProvideContext = c06ymProvideVSPlayerViewControlService.provideContext()) == null || (interfaceC1162204ZtFl1 = c06ybProvideContext.fl1()) == null || !interfaceC1162204ZtFl1.getValue().booleanValue())) {
                c06ymProvideVSPlayerViewControlService.changeVisibilityStatus();
                if (c06ymProvideVSPlayerViewControlService.getVisibilityStatus()) {
                    c06ymProvideVSPlayerViewControlService.markVisibilityStatusChangeByUser();
                    return true;
                }
            }
            return true;
        }
    };

    @Override // com.bytedance.android.livesdk.chatroom.replay.element.ReplayBaseGestureWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.element.ReplayBaseGestureWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.element.ReplayBaseGestureWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        super.onUnload();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            C1730506jM.LIZ(dataCenter).a.remove(this);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay.element.ReplayBaseGestureWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        C06YM c06ymProvideVSPlayerViewControlService;
        super.onLoad(objArr);
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        new C1729106j8(this.contentView, dataCenter);
        this.f1222m = findViewById(R.id.v03);
        this.l = new GestureDetector(this.context, this.o);
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        if (interfaceC1669606YxLJ != null) {
            c06ymProvideVSPlayerViewControlService = interfaceC1669606YxLJ.provideVSPlayerViewControlService(this.dataCenter);
        } else {
            c06ymProvideVSPlayerViewControlService = null;
        }
        this.n = c06ymProvideVSPlayerViewControlService;
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            C1730506jM.LIZ(dataCenter2).a.add(this);
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        InterfaceC1730406jL interfaceC1730406jLLIZ = C1754106nA.LIZ(this.dataCenter, this);
        if ((interfaceC1730406jLLIZ != null && interfaceC1730406jLLIZ.LIZLLL(view, motionEvent, null, null)) || motionEvent == null) {
            return true;
        }
        if (motionEvent.getAction() != 1) {
            motionEvent.getAction();
        }
        GestureDetector gestureDetector = this.l;
        if (gestureDetector == null) {
            return true;
        }
        return gestureDetector.onTouchEvent(motionEvent);
    }
}
