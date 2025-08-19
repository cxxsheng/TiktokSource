package com.bytedance.android.livesdk.chatroom.vs.widget.landscape;

import X.AnonymousClass0569;
import X.AnonymousClass0701;
import X.C061V;
import X.C067R;
import X.C06XK;
import X.C06YB;
import X.C1621630sBy;
import X.C1629106Ji;
import X.C1729706jE;
import X.C1729806jF;
import X.C21600719Ys;
import X.InterfaceC1162204Zt;
import android.content.Context;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.RelativeLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.ui.lanscape.gesture.IGestureViewManager;
import com.bytedance.android.livesdk.chatroom.vs.gesture.VSGestureViewManagerHelper;
import com.bytedance.android.livesdk.chatroom.vs.widget.landscape.MatchRoomLandscapeGestureWidget;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.widget.gesture.BrightnessView;
import com.bytedance.android.livesdk.widget.gesture.IndicatorView;
import com.bytedance.android.livesdk.widget.gesture.VolumeView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class MatchRoomLandscapeGestureWidget extends LiveRecyclableWidget implements Observer<KVData>, View.OnTouchListener, AnonymousClass0569 {
    public static final int E = C1621630sBy.LIZJ(15.0f);
    public boolean A;
    public boolean B;
    public double C;
    public long D;
    public IRoom a;
    public IndicatorView b;
    public C1729806jF c;
    public VelocityTracker d;
    public boolean e;
    public int f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f6395m;
    public long n;
    public BrightnessView o;
    public VolumeView p;
    public RelativeLayout q;
    public GestureDetector r;
    public C06XK s;

    /* renamed from: t, reason: collision with root package name */
    public WeakReference<View> f6396t;
    public WeakReference<View> u;
    public boolean x;
    public IGestureViewManager z;
    public final C1629106Ji v = new GestureDetector.SimpleOnGestureListener() { // from class: X.06Ji
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onSingleTapConfirmed(MotionEvent e) {
            IVSPlayerService iVSPlayerService;
            C06XK c06xkProvideVSPlayerViewControlService;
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
            if (Intrinsics.areEqual(AnonymousClass0701.LIZIZ().LJIILIIL(this.a.dataCenter), Boolean.FALSE) && !Intrinsics.areEqual(value2, Boolean.TRUE) && (iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class)) != null && (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(this.a.dataCenter)) != null) {
                c06xkProvideVSPlayerViewControlService.changeVisibilityStatus();
                if (c06xkProvideVSPlayerViewControlService.getVisibilityStatus()) {
                    c06xkProvideVSPlayerViewControlService.markVisibilityStatusChangeByUser();
                }
            }
            return false;
        }
    };
    public final boolean w = true;
    public final C1729706jE y = new C067R<C061V>() { // from class: X.06jE
        @Override // X.C067R
        public final Class<? extends C067Q<C061V>> LIZIZ() {
            return C067N.class;
        }

        /* JADX WARN: Code restructure failed: missing block: B:58:0x00c0, code lost:
        
            if (r5.B == false) goto L32;
         */
        @Override // X.C067R
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean LIZ(X.C061V r9) {
            /*
                Method dump skipped, instructions count: 272
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1729706jE.LIZ(java.lang.Object):boolean");
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3f32;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AnonymousClass0569
    public final Set<C067R<?>> H2() {
        return SetsKt__SetsJVMKt.setOf(this.y);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        VSGestureViewManagerHelper.LIZIZ();
        this.z = null;
        VolumeView volumeView = this.p;
        if (volumeView != null) {
            volumeView.hide();
        }
        BrightnessView brightnessView = this.o;
        if (brightnessView != null) {
            brightnessView.hide();
        }
    }

    @Override // androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
    }

    public static double Ig(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() == 2) {
            float x = motionEvent.getX(0) - motionEvent.getX(1);
            float y = motionEvent.getY(0) - motionEvent.getY(1);
            return Math.sqrt((x * x) + (y * y));
        }
        return 0.0d;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        C06XK c06xkProvideVSPlayerViewControlService;
        IRoom iRoom;
        View view;
        View view2;
        C06YB c06ybProvideContext;
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        View contentView = this.contentView;
        Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
        this.c = new C1729806jF(context, contentView, dataCenter);
        IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
        IGestureViewManager iGestureViewManagerLIZ = null;
        interfaceC1162204ZtBl1 = null;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1 = null;
        iGestureViewManagerLIZ = null;
        if (iVSPlayerService != null) {
            c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(this.dataCenter);
        } else {
            c06xkProvideVSPlayerViewControlService = null;
        }
        this.s = c06xkProvideVSPlayerViewControlService;
        this.q = (RelativeLayout) findViewById(R.id._45s_res_0x7f0ac9ab);
        BrightnessView brightnessView = (BrightnessView) findViewById(R.id._43w_res_0x7f0ac95b);
        this.o = brightnessView;
        if (brightnessView != null) {
            Window window = C21600719Ys.LIZIZ(getContext()).getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
            brightnessView.LJII(window);
        }
        BrightnessView brightnessView2 = this.o;
        if (brightnessView2 != null) {
            DataCenter dataCenter2 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
            brightnessView2.LJI(dataCenter2);
        }
        this.p = (VolumeView) findViewById(R.id._47g_res_0x7f0ac9f3);
        this.r = new GestureDetector(this.context, this.v);
        VolumeView volumeView = this.p;
        if (volumeView != null) {
            TimonTransmit.android_view_View_post(volumeView, new Runnable() { // from class: X.06bJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C06XK c06xkProvideVSPlayerViewControlService2;
                    IVSPlayerService iVSPlayerService2 = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
                    if (iVSPlayerService2 != null && (c06xkProvideVSPlayerViewControlService2 = iVSPlayerService2.provideVSPlayerViewControlService(this.a.dataCenter)) != null) {
                        MatchRoomLandscapeGestureWidget matchRoomLandscapeGestureWidget = this.a;
                        BrightnessView brightnessView3 = matchRoomLandscapeGestureWidget.o;
                        VolumeView volumeView2 = matchRoomLandscapeGestureWidget.p;
                        if (brightnessView3 != null && volumeView2 != null) {
                            PlayerViewControl.KEY key = PlayerViewControl.KEY.BrightnessView;
                            PlayerViewControl.Type type = PlayerViewControl.Type.TOP;
                            PlayerViewControl.Style style = PlayerViewControl.Style.ATTACH;
                            c06xkProvideVSPlayerViewControlService2.LIZLLL(20.0f, brightnessView3, null, key, style, type, false, false, false);
                            c06xkProvideVSPlayerViewControlService2.LIZLLL(20.0f, volumeView2, null, PlayerViewControl.KEY.VolumeView, style, type, false, false, false);
                        }
                    }
                }
            });
        }
        AnonymousClass0701.LJFF().LJIIIZ(this, new AnonymousClass2(this));
        AnonymousClass0701.LJFF().LJIL(this.dataCenter);
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null && (iRoom = (IRoom) dataCenter3.get("data_room")) != null) {
            this.a = iRoom;
            BrightnessView brightnessView3 = this.o;
            if (brightnessView3 != null) {
                brightnessView3.k = iRoom;
            }
            if (LiveAccessibilityHelper.LJIIIZ(this.context)) {
                RelativeLayout relativeLayout = this.q;
                if (relativeLayout != null) {
                    relativeLayout.setFocusable(true);
                }
                LiveAccessibilityHelper.LIZIZ(this.q, C1621630sBy.LJJIII(R.string.__res_0x7f11ab26), true);
            }
            Pair<WeakReference<View>, WeakReference<View>> livePlayerView = AnonymousClass0701.LJIILL().getLivePlayerView();
            this.f6396t = livePlayerView.getFirst();
            WeakReference<View> second = livePlayerView.getSecond();
            this.u = second;
            if (second != null && (view = second.get()) != null) {
                DataCenter dataCenter4 = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter4, "dataCenter");
                Context context2 = this.context;
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                WeakReference<View> weakReference = this.f6396t;
                if (weakReference != null) {
                    view2 = weakReference.get();
                } else {
                    view2 = null;
                }
                Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
                ViewGroup viewGroup = (ViewGroup) view2;
                C06XK c06xk = this.s;
                if (c06xk != null && (c06ybProvideContext = c06xk.provideContext()) != null) {
                    interfaceC1162204ZtBl1 = c06ybProvideContext.bl1();
                }
                iGestureViewManagerLIZ = VSGestureViewManagerHelper.LIZ(dataCenter4, context2, view, viewGroup, interfaceC1162204ZtBl1);
            }
            this.z = iGestureViewManagerLIZ;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0191  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r16, android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 641
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.vs.widget.landscape.MatchRoomLandscapeGestureWidget.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    /* renamed from: com.bytedance.android.livesdk.chatroom.vs.widget.landscape.MatchRoomLandscapeGestureWidget$onLoad$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function3<Integer, Integer, KeyEvent, Unit> {
        public AnonymousClass2(Object obj) {
            super(3, obj, MatchRoomLandscapeGestureWidget.class, "onActivityKeyEvent", "onActivityKeyEvent(IILandroid/view/KeyEvent;)V", 0);
        }

        public final void invoke(int i, int i2, KeyEvent p2) {
            Intrinsics.checkNotNullParameter(p2, "p2");
            ((MatchRoomLandscapeGestureWidget) this.receiver).onActivityKeyEvent(i, i2, p2);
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
                VolumeView volumeView = this.p;
                if (volumeView != null) {
                    volumeView.LIZIZ();
                }
                VolumeView volumeView2 = this.p;
                if (volumeView2 != null) {
                    volumeView2.LIZLLL();
                    return;
                }
                return;
            }
            return;
        }
        VolumeView volumeView3 = this.p;
        if (volumeView3 != null) {
            volumeView3.LIZ();
        }
        VolumeView volumeView4 = this.p;
        if (volumeView4 == null) {
            return;
        }
        volumeView4.LIZLLL();
    }
}
