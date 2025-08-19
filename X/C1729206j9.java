package X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.ui.lanscape.gesture.IGestureViewManager;
import com.bytedance.android.livesdk.chatroom.vs.gesture.VSGestureViewManagerHelper;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.ReplayConfigSettingKeys;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.videoshop.context.VideoContext;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.06j9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1729206j9 implements InterfaceC1730406jL, C07VH {
    public static final float v = C1621630sBy.LIZJ(15.0f);
    public final DataCenter a;
    public C1729106j8 b;
    public int c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public VelocityTracker j;
    public float k;
    public InterfaceC1729406jB l;

    /* renamed from: m, reason: collision with root package name */
    public float f1220m;
    public boolean n;
    public Function0<? extends View> o;
    public WeakReference<ViewGroup> p;
    public Context q;
    public GestureDetector r;
    public IGestureViewManager s;

    /* renamed from: t, reason: collision with root package name */
    public final C1729306jA f1221t;
    public final ArrayList<InterfaceC1729606jD> u;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.InterfaceC1730406jL
    public final void LIZ() {
        this.o = null;
        this.p = null;
        VSGestureViewManagerHelper.LIZIZ();
    }

    @Override // X.C07VH
    public final void onStop() {
        this.s = null;
        this.o = null;
        this.p = null;
        this.u.clear();
    }

    public final boolean LJIIJ() {
        C06YM c06ymProvideVSPlayerViewControlService = C1704906fE.LJ().provideVSPlayerViewControlService(this.a);
        if (c06ymProvideVSPlayerViewControlService == null || !c06ymProvideVSPlayerViewControlService.getLockStatus()) {
            return false;
        }
        return true;
    }

    public final IGestureViewManager LJIIIZ() {
        View viewInvoke;
        ViewGroup viewGroup;
        C06YB c06ybProvideContext;
        if (this.s == null) {
            Function0<? extends View> function0 = this.o;
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1 = null;
            if (function0 != null) {
                viewInvoke = function0.invoke();
            } else {
                viewInvoke = null;
            }
            WeakReference<ViewGroup> weakReference = this.p;
            if (weakReference != null) {
                viewGroup = weakReference.get();
            } else {
                viewGroup = null;
            }
            if (viewInvoke != null && viewGroup != null) {
                C06YM c06ymProvideVSPlayerViewControlService = C1704906fE.LJ().provideVSPlayerViewControlService(this.a);
                if (c06ymProvideVSPlayerViewControlService != null && (c06ybProvideContext = c06ymProvideVSPlayerViewControlService.provideContext()) != null) {
                    interfaceC1162204ZtBl1 = c06ybProvideContext.bl1();
                }
                DataCenter dataCenter = this.a;
                Context context = viewInvoke.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                this.s = VSGestureViewManagerHelper.LIZ(dataCenter, context, viewInvoke, viewGroup, interfaceC1162204ZtBl1);
            }
        }
        return this.s;
    }

    public static boolean LJIIIIZZ(int i) {
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        return ((C06JY) ReplayRoomFragmentScopeUtil.LIZ(C06JY.class)).LJIILL(i);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.06jA] */
    public C1729206j9(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = dataCenter;
        this.f1220m = 1.0f;
        this.f1221t = new GestureDetector.SimpleOnGestureListener() { // from class: X.06jA
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent e) {
                PaidSceneState value;
                Intrinsics.checkNotNullParameter(e, "e");
                if (this.a.LJIIJ()) {
                    return super.onDoubleTap(e);
                }
                InterfaceC1162204Zt<PaidSceneState> interfaceC1162204ZtNg = C07NN.LIZLLL(this.a.a).ng(PaidSceneEnum.ALL);
                if (interfaceC1162204ZtNg != null && (value = interfaceC1162204ZtNg.getValue()) != null && value.isTempWatchEnd()) {
                    return false;
                }
                this.a.getClass();
                if (!C1729206j9.LJIIIIZZ(6)) {
                    this.a.getClass();
                    if (!C1729206j9.LJIIIIZZ(7)) {
                        return super.onDoubleTap(e);
                    }
                }
                VideoContext videoContext = VideoContext.getVideoContext(this.a.q);
                if (videoContext.isPlaying()) {
                    this.a.LJII(6);
                    videoContext.pause();
                } else {
                    this.a.LJII(7);
                    videoContext.play();
                }
                return super.onDoubleTap(e);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent e) {
                float fFloatValue;
                InterfaceC1162204Zt<Float> interfaceC1162204ZtQl1;
                Intrinsics.checkNotNullParameter(e, "e");
                if (this.a.LJIIJ()) {
                    super.onLongPress(e);
                    return;
                }
                this.a.getClass();
                if (!C1729206j9.LJIIIIZZ(5)) {
                    super.onLongPress(e);
                    return;
                }
                C1729206j9 c1729206j9 = this.a;
                int i = c1729206j9.c;
                if (i == 0 || i == 4) {
                    c1729206j9.LJII(5);
                }
                C1729206j9 c1729206j92 = this.a;
                if (c1729206j92.c != 5) {
                    super.onLongPress(e);
                    return;
                }
                C1704406f9 c1704406f9 = ReplayDataContext.Q;
                DataCenter dataCenter2 = c1729206j92.a;
                c1704406f9.getClass();
                ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter2);
                if (replayDataContextLIZIZ != null && (interfaceC1162204ZtQl1 = replayDataContextLIZIZ.ql1()) != null) {
                    fFloatValue = interfaceC1162204ZtQl1.getValue().floatValue();
                } else {
                    fFloatValue = 1.0f;
                }
                c1729206j92.f1220m = fFloatValue;
                C1729206j9 c1729206j93 = this.a;
                Context context = c1729206j93.q;
                if (context != null) {
                    DataCenter dataCenter3 = c1729206j93.a;
                    Float value = ReplayConfigSettingKeys.REPLAY_FAST_FORWARD_SPEED.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    C1734106jw.LIZ(context, dataCenter3, value.floatValue(), 2);
                }
                C1729106j8 c1729106j8 = this.a.b;
                if (c1729106j8 != null) {
                    c1729106j8.LIZIZ();
                }
                super.onLongPress(e);
            }
        };
        this.u = new ArrayList<>();
    }

    @Override // X.InterfaceC1730406jL
    public final void LIZIZ(InterfaceC1729606jD listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.u.contains(listener)) {
            return;
        }
        this.u.remove(listener);
    }

    @Override // X.InterfaceC1730406jL
    public final void LIZJ(InterfaceC1729606jD listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.u.contains(listener)) {
            return;
        }
        this.u.add(listener);
    }

    public final void LJII(int i) {
        Context context;
        if (i == 5 && !VideoContext.getVideoContext(this.q).isPlaying()) {
            return;
        }
        int i2 = this.c;
        if (i2 != i) {
            if (i2 != 2 && i2 != 3) {
                if (i2 == 5 && (context = this.q) != null) {
                    C1734106jw.LIZ(context, this.a, this.f1220m, 2);
                }
            } else {
                InterfaceC1729406jB interfaceC1729406jB = this.l;
                if (interfaceC1729406jB != null) {
                    interfaceC1729406jB.LIZLLL();
                }
            }
        }
        Iterator<InterfaceC1729606jD> it = this.u.iterator();
        while (it.hasNext()) {
            it.next().c8(this.c, i);
        }
        this.c = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set GestureType:");
        sb.append(i);
        ALogger.d("VSPlayerGestureService", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1730406jL
    public final void LJFF(Context context, ViewGroup containerView, Function0 getTargetViewFun) {
        Intrinsics.checkNotNullParameter(getTargetViewFun, "getTargetViewFun");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(context, "context");
        this.o = getTargetViewFun;
        this.p = new WeakReference<>(containerView);
    }

    @Override // X.InterfaceC1730406jL
    public final boolean LIZLLL(View view, MotionEvent motionEvent, InterfaceC1729406jB interfaceC1729406jB, InterfaceC1729406jB interfaceC1729406jB2) {
        InterfaceC1819206xf interfaceC1819206xfLIZJ;
        Long currentDisplayTimeInContext;
        InterfaceC1702406ep<InterfaceC1732506jg> interfaceC1702406epEl1;
        InterfaceC1732506jg value;
        String str;
        IGestureViewManager iGestureViewManagerLJIIIZ;
        IGestureViewManager iGestureViewManagerLJIIIZ2;
        IReplayInnerProgressService iReplayInnerProgressService;
        InterfaceC1702406ep<InterfaceC1732506jg> interfaceC1702406epEl12;
        InterfaceC1732506jg value2;
        float f;
        C1729106j8 c1729106j8;
        int i;
        boolean zBooleanValue;
        C06YB c06ybProvideContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        if (view == null || motionEvent == null) {
            return false;
        }
        Context context = view.getContext();
        this.q = context;
        if (context == null) {
            return false;
        }
        view.getWidth();
        if (this.r == null) {
            this.r = new GestureDetector(view.getContext(), this.f1221t);
        }
        if (this.b == null) {
            this.b = new C1729106j8(null, this.a);
        }
        GestureDetector gestureDetector = this.r;
        if (gestureDetector != null && gestureDetector.onTouchEvent(motionEvent)) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            C06YM c06ymProvideVSPlayerViewControlService = C1704906fE.LJ().provideVSPlayerViewControlService(this.a);
            if (c06ymProvideVSPlayerViewControlService != null && (c06ybProvideContext = c06ymProvideVSPlayerViewControlService.provideContext()) != null && (interfaceC1162204ZtBl1 = c06ybProvideContext.bl1()) != null) {
                zBooleanValue = interfaceC1162204ZtBl1.getValue().booleanValue();
            } else {
                zBooleanValue = false;
            }
            this.n = zBooleanValue;
        }
        int width = view.getWidth() / 2;
        int action = motionEvent.getAction();
        long jLongValue = 0;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        return false;
                    }
                } else {
                    if (LJIIJ()) {
                        return false;
                    }
                    if (!this.n && motionEvent.getPointerCount() == 1) {
                        this.f = motionEvent.getX() - this.d;
                        this.g = motionEvent.getY() - this.e;
                        this.i = motionEvent.getX() - this.h;
                        this.h = motionEvent.getX();
                        if (this.c == 0) {
                            float fAbs = Math.abs(this.g);
                            float f2 = v;
                            if (fAbs < f2 && Math.abs(this.f) < f2) {
                                return false;
                            }
                        }
                        if (this.c == 0) {
                            if (Math.abs(this.f) > Math.abs(this.g)) {
                                i = 1;
                            } else if (motionEvent.getX() < width) {
                                this.l = interfaceC1729406jB;
                                i = 2;
                            } else {
                                this.l = interfaceC1729406jB2;
                                i = 3;
                            }
                            LJII(i);
                        }
                        if (!LJIIIIZZ(this.c)) {
                            LJII(0);
                        }
                        if (this.c != 1 && (c1729106j8 = this.b) != null) {
                            c1729106j8.LIZIZ();
                        }
                        int i2 = this.c;
                        if (i2 != 1) {
                            if (i2 != 2 && i2 != 3) {
                                return false;
                            }
                            int height = view.getHeight();
                            if (this.c == 2) {
                                f = height * 0.006f;
                            } else {
                                f = v;
                            }
                            if (Math.abs(this.g - this.k) <= f) {
                                return false;
                            }
                            if (this.g - this.k < 0.0f) {
                                InterfaceC1729406jB interfaceC1729406jB3 = this.l;
                                if (interfaceC1729406jB3 != null) {
                                    interfaceC1729406jB3.LIZ();
                                }
                            } else {
                                InterfaceC1729406jB interfaceC1729406jB4 = this.l;
                                if (interfaceC1729406jB4 != null) {
                                    interfaceC1729406jB4.LIZIZ();
                                }
                            }
                            this.k = this.g;
                            return false;
                        }
                        if (this.j == null) {
                            this.j = VelocityTracker.obtain();
                        }
                        VelocityTracker velocityTracker = this.j;
                        if (velocityTracker == null) {
                            return false;
                        }
                        velocityTracker.computeCurrentVelocity(1000);
                        velocityTracker.addMovement(motionEvent);
                        C1729106j8 c1729106j82 = this.b;
                        if (c1729106j82 == null) {
                            return false;
                        }
                        float f3 = this.i;
                        float xVelocity = velocityTracker.getXVelocity();
                        float fLIZIZ = C1621630sBy.LIZIZ(1.0f);
                        int iLIZ = (int) (c1729106j82.LIZ() / 60);
                        c1729106j82.LIZLLL = (c1729106j82.LIZLLL + (f3 / fLIZIZ)) % 0.1f;
                        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost((int) (((Math.pow(((int) (r9 / 0.1d)) * (xVelocity / fLIZIZ), 2.0d) / 2000000) + 3) * 20), iLIZ);
                        long j = c1729106j82.LIZJ;
                        if (f3 <= 0.0f) {
                            iCoerceAtMost = -iCoerceAtMost;
                        }
                        long j2 = iCoerceAtMost + j;
                        c1729106j82.LIZJ = j2;
                        c1729106j82.LIZJ = RangesKt___RangesKt.coerceIn(j2, 0L, RangesKt___RangesKt.coerceAtLeast(c1729106j82.LIZ(), 0L));
                        InterfaceC1819206xf interfaceC1819206xfLIZJ2 = C1704906fE.LIZJ();
                        if (interfaceC1819206xfLIZJ2 != null && !interfaceC1819206xfLIZJ2.LJIJ(c1729106j82.LIZ, PaidInteractEntry.CONTROL_ENTRY_GESTURE)) {
                            return false;
                        }
                        C1704406f9 c1704406f9 = ReplayDataContext.Q;
                        DataCenter dataCenter = c1729106j82.LIZ;
                        c1704406f9.getClass();
                        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
                        if ((replayDataContextLIZIZ != null && (interfaceC1702406epEl12 = replayDataContextLIZIZ.el1()) != null && (value2 = interfaceC1702406epEl12.getValue()) != null && value2.LIZJ(Boolean.FALSE, Boolean.FALSE, false)) || (iReplayInnerProgressService = (IReplayInnerProgressService) c1729106j82.LJ.getValue()) == null) {
                            return false;
                        }
                        iReplayInnerProgressService.onProgressGestureTracking(c1729106j82.LIZJ, c1729106j82.LIZ());
                        return false;
                    }
                    if ((this.n || motionEvent.getPointerCount() == 2) && LJIIIIZZ(4)) {
                        if (this.c == 0) {
                            this.f = motionEvent.getX() - this.d;
                            float y = motionEvent.getY() - this.e;
                            this.g = y;
                            float fAbs2 = Math.abs(y);
                            float f4 = v;
                            if (fAbs2 < f4 && Math.abs(this.f) < f4) {
                                return false;
                            }
                            LJII(4);
                        }
                        if (this.c == 4 && C07NN.LIZLLL(this.a).hg(PaidInteractEntry.CONTROL_ENTRY_PLAYER_SCALE_GESTURE) && (iGestureViewManagerLJIIIZ2 = LJIIIZ()) != null) {
                            iGestureViewManagerLJIIIZ2.handleOnTouchEvent(motionEvent);
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
            }
            C1729106j8 c1729106j83 = this.b;
            if (c1729106j83 != null) {
                c1729106j83.LIZIZ();
            }
            int i3 = this.c;
            if (i3 != 1) {
                if (i3 != 2 && i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            this.l = null;
                            return false;
                        }
                        Context context2 = this.q;
                        if (context2 != null) {
                            C1734106jw.LIZ(context2, this.a, this.f1220m, 2);
                        }
                        LJII(0);
                        return true;
                    }
                    if (C07NN.LIZLLL(this.a).hg(PaidInteractEntry.CONTROL_ENTRY_PLAYER_SCALE_GESTURE) && (iGestureViewManagerLJIIIZ = LJIIIZ()) != null) {
                        iGestureViewManagerLJIIIZ.handleOnTouchEvent(motionEvent);
                    }
                    LJII(0);
                    return true;
                }
                HashMap map = new HashMap();
                map.put("vs_screen_type", "landscape");
                if (this.c == 3) {
                    str = "voice_adjust_gesture";
                } else {
                    str = "bright_adjust_gesture";
                }
                C1721806hx.LIZ(this.a).LIZLLL(str, map, new Object[0]);
                InterfaceC1729406jB interfaceC1729406jB5 = this.l;
                if (interfaceC1729406jB5 != null) {
                    interfaceC1729406jB5.LIZLLL();
                }
                LJII(0);
                return true;
            }
            LJII(0);
            return true;
        }
        LJII(0);
        this.d = motionEvent.getX();
        this.e = motionEvent.getY();
        this.k = 0.0f;
        this.h = motionEvent.getX();
        this.l = null;
        if (motionEvent.getX() < width) {
            if (interfaceC1729406jB2 != null) {
                interfaceC1729406jB2.hide();
            }
        } else if (interfaceC1729406jB != null) {
            interfaceC1729406jB.hide();
        }
        C1729106j8 c1729106j84 = this.b;
        if (c1729106j84 != null && ((interfaceC1819206xfLIZJ = C1704906fE.LIZJ()) == null || interfaceC1819206xfLIZJ.LJIJ(c1729106j84.LIZ, PaidInteractEntry.CONTROL_ENTRY_GESTURE))) {
            C1704406f9 c1704406f92 = ReplayDataContext.Q;
            DataCenter dataCenter2 = c1729106j84.LIZ;
            c1704406f92.getClass();
            ReplayDataContext replayDataContextLIZIZ2 = C1704406f9.LIZIZ(dataCenter2);
            if (replayDataContextLIZIZ2 == null || (interfaceC1702406epEl1 = replayDataContextLIZIZ2.el1()) == null || (value = interfaceC1702406epEl1.getValue()) == null || !value.LIZJ(Boolean.FALSE, Boolean.FALSE, false)) {
                IReplayInnerProgressService iReplayInnerProgressService2 = (IReplayInnerProgressService) c1729106j84.LJ.getValue();
                if (iReplayInnerProgressService2 != null && (currentDisplayTimeInContext = iReplayInnerProgressService2.getCurrentDisplayTimeInContext()) != null) {
                    jLongValue = currentDisplayTimeInContext.longValue();
                }
                c1729106j84.LIZJ = jLongValue;
                IReplayInnerProgressService iReplayInnerProgressService3 = (IReplayInnerProgressService) c1729106j84.LJ.getValue();
                if (iReplayInnerProgressService3 != null) {
                    iReplayInnerProgressService3.onProgressGestureStartTouch();
                }
            }
        }
        IGestureViewManager iGestureViewManagerLJIIIZ3 = LJIIIZ();
        if (iGestureViewManagerLJIIIZ3 != null) {
            iGestureViewManagerLJIIIZ3.handleOnTouchEvent(motionEvent);
            return false;
        }
        return false;
    }
}
