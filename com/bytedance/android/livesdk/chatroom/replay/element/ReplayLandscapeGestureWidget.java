package com.bytedance.android.livesdk.chatroom.replay.element;

import X.AnonymousClass0701;
import X.C06YM;
import X.C1666306Xq;
import X.C1704906fE;
import X.C1730506jM;
import X.C1754106nA;
import X.C21600719Ys;
import X.InterfaceC1669606Yx;
import X.InterfaceC1730406jL;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.widget.gesture.BrightnessView;
import com.bytedance.android.livesdk.widget.gesture.VolumeView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayLandscapeGestureWidget extends ReplayBaseGestureWidget implements Observer<KVData>, View.OnTouchListener {
    public IRoom l;

    /* renamed from: m, reason: collision with root package name */
    public BrightnessView f6291m;
    public VolumeView n;
    public View o;
    public GestureDetector p;
    public C06YM q;
    public final C1666306Xq r = new GestureDetector.SimpleOnGestureListener() { // from class: X.06Xq
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onSingleTapConfirmed(MotionEvent e) {
            Boolean value;
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
            boolean z;
            Integer value2;
            InterfaceC1702406ep<C1640906Nw> interfaceC1702406epRl1;
            C1640906Nw value3;
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
            Intrinsics.checkNotNullParameter(e, "e");
            C1704406f9 c1704406f9 = ReplayDataContext.Q;
            DataCenter dataCenter = this.a.dataCenter;
            c1704406f9.getClass();
            ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
            C06YM c06ymProvideVSPlayerViewControlService = null;
            if (replayDataContextLIZIZ != null && (interfaceC1702406epRl1 = replayDataContextLIZIZ.rl1()) != null && (value3 = interfaceC1702406epRl1.getValue()) != null && (interfaceC1162204ZtZk1 = value3.Zk1()) != null) {
                value = interfaceC1162204ZtZk1.getValue();
            } else {
                value = null;
            }
            Boolean boolLJJIFFI = AnonymousClass0701.LIZIZ().LJJIFFI(this.a.dataCenter);
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(boolLJJIFFI, bool) && !Intrinsics.areEqual(value, bool)) {
                InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
                if (interfaceC1669606YxLJ != null) {
                    c06ymProvideVSPlayerViewControlService = interfaceC1669606YxLJ.provideVSPlayerViewControlService(this.a.dataCenter);
                }
                C07F3.LIZLLL().getClass();
                if (!C07F3.LJ() && c06ymProvideVSPlayerViewControlService != null) {
                    C06YB c06ybProvideContext = c06ymProvideVSPlayerViewControlService.provideContext();
                    if (c06ybProvideContext != null && (interfaceC1162204ZtFl1 = c06ybProvideContext.fl1()) != null && interfaceC1162204ZtFl1.getValue().booleanValue()) {
                        PlayerViewControl.KEY key = PlayerViewControl.KEY.PlayerViewLock;
                        NextLiveData<Integer> nextLiveDataLJI = c06ymProvideVSPlayerViewControlService.LJI(key);
                        if (nextLiveDataLJI != null && (value2 = nextLiveDataLJI.getValue()) != null && value2.intValue() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c06ymProvideVSPlayerViewControlService.LIZ(key, true ^ z);
                    } else {
                        c06ymProvideVSPlayerViewControlService.changeVisibilityStatus();
                        if (c06ymProvideVSPlayerViewControlService.getVisibilityStatus()) {
                            c06ymProvideVSPlayerViewControlService.markVisibilityStatusChangeByUser();
                            return false;
                        }
                    }
                }
            }
            return false;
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
        VolumeView volumeView = this.n;
        if (volumeView != null) {
            volumeView.hide();
        }
        BrightnessView brightnessView = this.f6291m;
        if (brightnessView != null) {
            brightnessView.hide();
        }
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
        IRoom iRoom;
        C06YM c06ymProvideVSPlayerViewControlService2;
        super.onLoad(objArr);
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        C1730506jM.LIZ(dataCenter).a.add(this);
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        if (interfaceC1669606YxLJ != null) {
            c06ymProvideVSPlayerViewControlService = interfaceC1669606YxLJ.provideVSPlayerViewControlService(this.dataCenter);
        } else {
            c06ymProvideVSPlayerViewControlService = null;
        }
        this.q = c06ymProvideVSPlayerViewControlService;
        this.o = findViewById(R.id.v03);
        BrightnessView brightnessView = (BrightnessView) findViewById(R.id.v0e);
        this.f6291m = brightnessView;
        if (brightnessView != null) {
            brightnessView.setStepCount(100);
        }
        BrightnessView brightnessView2 = this.f6291m;
        if (brightnessView2 != null) {
            Window window = C21600719Ys.LIZIZ(getContext()).getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
            brightnessView2.LJII(window);
        }
        BrightnessView brightnessView3 = this.f6291m;
        if (brightnessView3 != null) {
            DataCenter dataCenter2 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
            brightnessView3.LJI(dataCenter2);
        }
        this.n = (VolumeView) findViewById(R.id.v1f);
        this.p = new GestureDetector(this.context, this.r);
        InterfaceC1669606Yx interfaceC1669606YxLJ2 = C1704906fE.LJ();
        if (interfaceC1669606YxLJ2 != null && (c06ymProvideVSPlayerViewControlService2 = interfaceC1669606YxLJ2.provideVSPlayerViewControlService(this.dataCenter)) != null) {
            BrightnessView brightnessView4 = this.f6291m;
            VolumeView volumeView = this.n;
            if (brightnessView4 != null && volumeView != null) {
                PlayerViewControl.KEY key = PlayerViewControl.KEY.BrightnessView;
                PlayerViewControl.Type type = PlayerViewControl.Type.TOP;
                PlayerViewControl.Style style = PlayerViewControl.Style.ATTACH;
                c06ymProvideVSPlayerViewControlService2.LIZLLL(20.0f, brightnessView4, null, key, style, type, false, false, false);
                c06ymProvideVSPlayerViewControlService2.LIZLLL(20.0f, volumeView, null, PlayerViewControl.KEY.VolumeView, style, type, false, false, false);
            }
        }
        AnonymousClass0701.LJFF().LJIIIZ(this, new AnonymousClass2(this));
        AnonymousClass0701.LJFF().LJIL(this.dataCenter);
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null && (iRoom = (IRoom) dataCenter3.get("data_room")) != null) {
            this.l = iRoom;
            BrightnessView brightnessView5 = this.f6291m;
            if (brightnessView5 != null) {
                brightnessView5.k = iRoom;
            }
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent event) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC1730406jL interfaceC1730406jLLIZ = C1754106nA.LIZ(this.dataCenter, this);
        if (interfaceC1730406jLLIZ != null && interfaceC1730406jLLIZ.LIZLLL(view, event, this.f6291m, this.n)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onTouchEvent Event action");
            sb.append(event.getAction());
            sb.append(",vsPlayerGestureService");
            ALogger.d("LandscapeGestureWidget", StringBuilderCache.release(sb));
            return true;
        }
        GestureDetector gestureDetector = this.p;
        if (gestureDetector != null) {
            gestureDetector.onTouchEvent(event);
        }
        return true;
    }

    /* renamed from: com.bytedance.android.livesdk.chatroom.replay.element.ReplayLandscapeGestureWidget$onLoad$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function3<Integer, Integer, KeyEvent, Unit> {
        public AnonymousClass2(Object obj) {
            super(3, obj, ReplayLandscapeGestureWidget.class, "onActivityKeyEvent", "onActivityKeyEvent(IILandroid/view/KeyEvent;)V", 0);
        }

        public final void invoke(int i, int i2, KeyEvent p2) {
            Intrinsics.checkNotNullParameter(p2, "p2");
            ((ReplayLandscapeGestureWidget) this.receiver).onActivityKeyEvent(i, i2, p2);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, KeyEvent keyEvent) {
            invoke(num.intValue(), num2.intValue(), keyEvent);
            return Unit.INSTANCE;
        }
    }

    public final void onActivityKeyEvent(int i, int i2, KeyEvent keyEvent) {
        if (i != 0) {
            return;
        }
        if (i2 != 24) {
            if (i2 == 25) {
                VolumeView volumeView = this.n;
                if (volumeView != null) {
                    volumeView.LIZIZ();
                }
                VolumeView volumeView2 = this.n;
                if (volumeView2 != null) {
                    volumeView2.LIZLLL();
                    return;
                }
                return;
            }
            return;
        }
        VolumeView volumeView3 = this.n;
        if (volumeView3 != null) {
            volumeView3.LIZ();
        }
        VolumeView volumeView4 = this.n;
        if (volumeView4 == null) {
            return;
        }
        volumeView4.LIZLLL();
    }
}
