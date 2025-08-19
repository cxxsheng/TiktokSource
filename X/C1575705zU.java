package X;

import Y.AConsumerS91S0100000_3;
import Y.ATListenerS614S0100000_3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.delegate.ViewLayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.viewproxy.ViewProxy;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.ClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenLogUtils;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils;
import com.bytedance.android.livesdk.log.MobLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils;
import com.bytedance.android.livesdk.widget.GestureDetectLayout;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.LiveComponentStrategySwitch;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.distribution.EXTERNAL_CONFIG_TYPE;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05zU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1575705zU extends GestureWidget {
    public boolean A;
    public boolean B;
    public LiveVerticalViewPager C;
    public Disposable D;
    public View.OnTouchListener y = new ATListenerS614S0100000_3(this, 9);
    public double z = 1.0d;

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget
    public final void Th() {
        this.y = null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget
    public final View.OnTouchListener wh() {
        return this.y;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget
    public final void Mh() {
        float fLIZLLL;
        View viewXh = xh();
        if (viewXh == null) {
            return;
        }
        float x = viewXh.getX();
        float width = viewXh.getWidth();
        C060E c060e = C1576505zc.LIZ;
        if (c060e.LIZIZ()) {
            fLIZLLL = c060e.LIZLLL();
        } else {
            fLIZLLL = 2.0f;
        }
        if (x >= width / fLIZLLL) {
            bi(CameraPositionSearchWaitTime.DEFAULT, 0.0f);
        } else {
            bi(-1.0f, 0.0f);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0058, code lost:
    
        if (r1.LJIILL(r5.dataCenter) != false) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean ei() {
        /*
            r5 = this;
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = r5.zh()
            r4 = 0
            if (r0 != 0) goto L8
            return r4
        L8:
            X.04Zt r0 = r0.getRoom()
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            boolean r0 = r0.isVrRoom()
            r3 = 1
            if (r0 != 0) goto L37
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r5.dataCenter
            if (r2 == 0) goto L45
            java.lang.String r1 = "cmd_current_camera_info"
            r0 = 0
            java.lang.Object r2 = r2.get(r1, r0)
            com.bytedance.android.live.multicamera.CameraInfo r2 = (com.bytedance.android.live.multicamera.CameraInfo) r2
            if (r2 == 0) goto L45
            int r0 = r2.getCameraScene()
            if (r0 != r3) goto L43
            r1 = 1
        L2f:
            int r0 = r2.getCameraType()
            if (r0 == r3) goto L45
            if (r1 == 0) goto L45
        L37:
            X.05x5 r0 = com.bytedance.android.livesdk.chatroom.tetris.vr.viewmodel.LiveVrContext.z
            r0.getClass()
            X.06VI r0 = X.C1560805x5.LIZ()
            if (r0 != 0) goto L5b
            return r4
        L43:
            r1 = 0
            goto L2f
        L45:
            X.07Go r0 = X.C1756906nc.LJIIJJI()
            if (r0 == 0) goto L9b
            X.07Go r1 = X.C1756906nc.LJIIJJI()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r5.dataCenter
            boolean r0 = r1.LJIILL(r0)
            if (r0 == 0) goto L9b
            goto L37
        L5b:
            X.04Zt r0 = r0.aw0()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r3 = r0.booleanValue()
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r5.dataCenter
            if (r2 == 0) goto L99
            java.lang.String r1 = "data_hide_screen"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r2.get(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L99
            r2 = 1
        L7e:
            boolean r0 = com.bytedance.android.livesdk.utils.SettingKeyUtils.LJI()
            if (r0 == 0) goto L96
            boolean r0 = com.bytedance.android.livesdk.utils.SettingKeyUtils.LJFF()
            if (r0 == 0) goto L96
            r1 = 1
            if (r2 != 0) goto L97
            r0 = 1
        L8e:
            if (r3 == 0) goto L92
            if (r1 == 0) goto L95
        L92:
            if (r0 != 0) goto L95
            r4 = 1
        L95:
            return r4
        L96:
            r1 = 0
        L97:
            r0 = 0
            goto L8e
        L99:
            r2 = 0
            goto L7e
        L9b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1575705zU.ei():boolean");
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        RoomContext roomContextZh = zh();
        LiveVerticalViewPager liveVerticalViewPagerYh = null;
        if (roomContextZh != null) {
            this.D = roomContextZh.io1().onEvent().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 523), 303), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(369), 303));
            List<C1575905zW> list = roomContextZh.z9;
            roomContextZh.z9 = null;
            if (list != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ci(list.get(i));
                }
            }
        }
        super.onCreate();
        Double value = C1577205zj.LIZ.getValue();
        if (value.doubleValue() > 0.0d && value.doubleValue() < 180.0d) {
            Intrinsics.checkNotNull(value);
            this.z = Math.tan(Math.toRadians(90.0d - (value.doubleValue() / 2)));
            this.A = true;
            GestureDetectLayout gestureDetectLayout = this.d;
            if (gestureDetectLayout != null) {
                liveVerticalViewPagerYh = Yh(gestureDetectLayout);
            }
            this.C = liveVerticalViewPagerYh;
        }
    }

    public static LiveVerticalViewPager Yh(ViewGroup viewGroup) {
        if (viewGroup instanceof LiveVerticalViewPager) {
            return (LiveVerticalViewPager) viewGroup;
        }
        ViewParent parent = viewGroup.getParent();
        if (parent != null && (parent instanceof View)) {
            return Yh((ViewGroup) parent);
        }
        return null;
    }

    public final void ci(C1575905zW c1575905zW) {
        C06OH c06oh;
        GestureDetectLayout gestureDetectLayout;
        if (c1575905zW != null && (c06oh = c1575905zW.LIZIZ) != null && (gestureDetectLayout = this.d) != null) {
            int i = c1575905zW.LIZ;
            if (i != 1) {
                if (i == 2) {
                    gestureDetectLayout.LIZLLL(c06oh);
                    return;
                }
                return;
            }
            gestureDetectLayout.LIZ(c06oh);
        }
    }

    public static void ai(View view) {
        if (view == null) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        if (ClearScreenHelper.LIZLLL()) {
            viewPropertyAnimatorAnimate.alpha(1.0f);
        } else {
            viewPropertyAnimatorAnimate.x(0.0f);
        }
        viewPropertyAnimatorAnimate.setDuration(200L).setInterpolator(new C1576205zZ()).start();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget
    public final boolean C8(MotionEvent e) {
        InterfaceC1573905zC interfaceC1573905zCLJIIIZ;
        InterfaceC1573905zC interfaceC1573905zCLJIIIZ2;
        Intrinsics.checkNotNullParameter(e, "e");
        LayerContext componentContext = getComponentContext();
        if (componentContext != null && (interfaceC1573905zCLJIIIZ = C1572805z1.LJIIIZ(componentContext)) != null && interfaceC1573905zCLJIIIZ.oB(e)) {
            ALogger.e("GestureWidget", "onDiggTap isMagicClick is true ");
            LayerContext componentContext2 = getComponentContext();
            if (componentContext2 != null && (interfaceC1573905zCLJIIIZ2 = C1572805z1.LJIIIZ(componentContext2)) != null) {
                interfaceC1573905zCLJIIIZ2.Ur0();
            }
            return false;
        }
        return super.C8(e);
    }

    public final void Zh(View view) {
        if (view == null) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        if (ClearScreenHelper.LIZLLL()) {
            viewPropertyAnimatorAnimate.alpha(0.0f);
        } else {
            Intrinsics.checkNotNull(xh());
            viewPropertyAnimatorAnimate.x(r0.getWidth());
        }
        viewPropertyAnimatorAnimate.setDuration(200L).setInterpolator(new C1576205zZ()).start();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget
    public final void th(float f, float f2) {
        InterfaceC1576105zY interfaceC1576105zYVh;
        if (f > 0.0f && (interfaceC1576105zYVh = vh()) != null) {
            interfaceC1576105zYVh.Wx0(f2);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget, X.InterfaceC1560405x1
    public final void lh(boolean z, boolean z2) {
        Fragment fragment;
        View viewAt0;
        View viewAt02;
        Element<?> elementAd0;
        InterfaceC1560205wz interfaceC1560205wz;
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        View viewTK0 = null;
        if (interfaceC1540405tn != null) {
            fragment = interfaceC1540405tn.getFragment();
        } else {
            fragment = null;
        }
        Intrinsics.checkNotNull(fragment);
        Intrinsics.checkNotNull(xh());
        if (z) {
            if (CleanScreenABUtils.enableNewClear(Boolean.valueOf(isAnchor())) && !C06WE.LJI()) {
                InterfaceC1554905w8 interfaceC1554905w8 = this.c;
                if (interfaceC1554905w8 != null && (elementAd0 = interfaceC1554905w8.Ad0(MiddlewareBaseLayerContext.MiddlewareElements.LIZ.getClearScreenWater())) != null && (interfaceC1560205wz = (InterfaceC1560205wz) elementAd0.LJFF(InterfaceC1560205wz.class)) != null) {
                    interfaceC1560205wz.LJIJI();
                }
                C06WE.LJFF((C1567305y8) getComponentContext());
            }
            ((C15874063h) ViewModelProviders.of(fragment).get(C15874063h.class)).a.setValue(new AnonymousClass0639(r5.getWidth(), false, z2));
            InterfaceC1558805wl interfaceC1558805wl = this.b;
            if (interfaceC1558805wl != null) {
                viewAt02 = interfaceC1558805wl.At0();
            } else {
                viewAt02 = null;
            }
            Zh(viewAt02);
            InterfaceC1558805wl interfaceC1558805wl2 = this.b;
            if (interfaceC1558805wl2 != null) {
                viewTK0 = interfaceC1558805wl2.tK0();
            }
            Zh(viewTK0);
            return;
        }
        ((C15874063h) ViewModelProviders.of(fragment).get(C15874063h.class)).a.setValue(new AnonymousClass0639(0.0f, true, z2));
        InterfaceC1558805wl interfaceC1558805wl3 = this.b;
        if (interfaceC1558805wl3 != null) {
            viewAt0 = interfaceC1558805wl3.At0();
        } else {
            viewAt0 = null;
        }
        ai(viewAt0);
        InterfaceC1558805wl interfaceC1558805wl4 = this.b;
        if (interfaceC1558805wl4 != null) {
            viewTK0 = interfaceC1558805wl4.tK0();
        }
        ai(viewTK0);
    }

    public final boolean bi(float f, float f2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Element<?> elementAd0;
        InterfaceC1560205wz interfaceC1560205wz;
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        InterfaceC1549305vE interfaceC1549305vE;
        InterfaceC1572905z2 interfaceC1572905z2LIZ2;
        InterfaceC1549305vE interfaceC1549305vE2;
        InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl1;
        C078C value;
        Element<?> elementAd02;
        InterfaceC1560205wz interfaceC1560205wz2;
        InterfaceC1572905z2 interfaceC1572905z2LIZ3;
        InterfaceC1549305vE interfaceC1549305vE3;
        InterfaceC1572905z2 interfaceC1572905z2LIZ4;
        InterfaceC1549305vE interfaceC1549305vE4;
        InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl12;
        C078C value2;
        if (((Boolean) this.dataCenter.get("live_zoom_and_lock_notify", (String) Boolean.FALSE)).booleanValue() || C1713006gX.LIZLLL().LJ().isRecording()) {
            return false;
        }
        if (Jh() && isPortraitView() && LiveComponentStrategySwitch.enableVSStrategy() && !Kh()) {
            return false;
        }
        boolean zLIZ = C1639130seC.LIZ(getContext());
        View viewXh = xh();
        Intrinsics.checkNotNull(viewXh);
        Room room = getRoom();
        Intrinsics.checkNotNull(room);
        RoomContext roomContextZh = zh();
        int width = viewXh.getWidth();
        if (zLIZ) {
            width = -width;
        }
        if (!zLIZ ? f <= 0.0f : f >= 0.0f) {
            z = false;
        } else {
            z = true;
        }
        if (f2 == 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAudienceFling, isFromActionUp: ");
        sb.append(z2);
        sb.append(", flingRight: ");
        sb.append(z);
        ALogger.d("LiveDrawerContainerDialog", StringBuilderCache.release(sb));
        if (!z && viewXh.getTranslationX() > 0.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (Uh()) {
            float f3 = width;
            if (viewXh.getX() != f3) {
                lh(true, false);
                viewXh.setX(f3);
            }
            return false;
        }
        if (!z && viewXh.getTranslationX() == 0.0f) {
            z4 = true;
        } else {
            z4 = false;
        }
        boolean zEi = ei();
        if ((!z4 && (!CleanScreenABUtils.enableCleanScreen(Boolean.valueOf(isAnchor())) || ClearScreenHelper.LIZ())) || zEi) {
            return false;
        }
        if (z) {
            if (Fh() && CleanScreenABUtils.enableLinkGuestOptimize(Boolean.valueOf(isAnchor()))) {
                ToastUtil.centerToast(R.string.__res_0x7f1199d0);
                ALogger.e("GestureWidget", "rejected screen clean for pure clean mode");
                bi(-1.0f, 0.0f);
                return true;
            }
            if (roomContextZh != null && (interfaceC1162704ZyIl12 = roomContextZh.Il1()) != null && (value2 = interfaceC1162704ZyIl12.getValue()) != null && value2.f6(EXTERNAL_CONFIG_TYPE.Gesture, "rightScroll")) {
                return false;
            }
            if (!z2 && Math.abs(f) < CameraPositionSearchWaitTime.DEFAULT) {
                return false;
            }
            float f4 = width;
            if (viewXh.getX() != f4) {
                lh(true, false);
                MobLogger.with(uh()).send("live_drawing_left_right", "right", room.getId(), 0L);
                viewXh.animate().x(f4).setDuration(C1576505zc.LIZ()).setInterpolator(new C1576205zZ()).setListener(new AnimatorListenerAdapter() { // from class: X.05wr
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        RxBus.LIZJ().LIZ(new ClearScreenEvent(true));
                    }
                }).start();
                if (!isHideInteractLayout()) {
                    LayerContext componentContext = getComponentContext();
                    if (componentContext != null && (interfaceC1572905z2LIZ4 = componentContext.LIZ()) != null && (interfaceC1549305vE4 = (InterfaceC1549305vE) interfaceC1572905z2LIZ4.getAbility(InterfaceC1549305vE.class)) != null) {
                        interfaceC1549305vE4.Ok1(true);
                    }
                    ClearScreenLogUtils.Companion.LIZLLL(this.dataCenter, "draw", null);
                    String str = C1534205sn.LIZ;
                    C1534205sn.LIZIZ = System.currentTimeMillis();
                }
                LayerContext componentContext2 = getComponentContext();
                if (componentContext2 != null && (interfaceC1572905z2LIZ3 = componentContext2.LIZ()) != null && (interfaceC1549305vE3 = (InterfaceC1549305vE) interfaceC1572905z2LIZ3.getAbility(InterfaceC1549305vE.class)) != null) {
                    interfaceC1549305vE3.zk0(8);
                }
                InterfaceC1554905w8 interfaceC1554905w8 = this.c;
                if (interfaceC1554905w8 != null && (elementAd02 = interfaceC1554905w8.Ad0(MiddlewareBaseLayerContext.MiddlewareElements.LIZ.getClearScreenWater())) != null && (interfaceC1560205wz2 = (InterfaceC1560205wz) elementAd02.LJFF(InterfaceC1560205wz.class)) != null) {
                    if (!CleanScreenABUtils.enableNewClear(Boolean.valueOf(isAnchor()))) {
                        interfaceC1560205wz2.LJIIIIZZ(0);
                    } else {
                        interfaceC1560205wz2.LJIILLIIL();
                    }
                }
                this.dataCenter.lambda$put$1("data_hide_screen", Boolean.valueOf(isHideInteractLayout()));
                PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_IS_CLEAR_SCREEN_OPTIMIZE;
                Boolean boolValueOf = Boolean.valueOf(isHideInteractLayout());
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, boolValueOf);
                return true;
            }
        }
        if (z3) {
            if (!z2 && Math.abs(f) < CameraPositionSearchWaitTime.DEFAULT) {
                return false;
            }
            if (roomContextZh != null && (interfaceC1162704ZyIl1 = roomContextZh.Il1()) != null && (value = interfaceC1162704ZyIl1.getValue()) != null && value.f6(EXTERNAL_CONFIG_TYPE.Gesture, "rightScroll")) {
                return false;
            }
            if (viewXh.getX() != 0) {
                lh(false, false);
                MobLogger.with(uh()).send("live_drawing_left_right", "left", room.getId(), 0L);
                viewXh.animate().x(0.0f).setDuration(C1576505zc.LIZ()).setInterpolator(new C1576205zZ()).setListener(new AnimatorListenerAdapter() { // from class: X.05ws
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        RxBus.LIZJ().LIZ(new ClearScreenEvent(false));
                    }
                }).start();
                if (isHideInteractLayout()) {
                    LayerContext componentContext3 = getComponentContext();
                    if (componentContext3 != null && (interfaceC1572905z2LIZ2 = componentContext3.LIZ()) != null && (interfaceC1549305vE2 = (InterfaceC1549305vE) interfaceC1572905z2LIZ2.getAbility(InterfaceC1549305vE.class)) != null) {
                        interfaceC1549305vE2.Ok1(false);
                    }
                    ClearScreenLogUtils.Companion.LJFF(this.dataCenter, "draw", null);
                    String str2 = C1534205sn.LIZ;
                    C06WD.LIZ("draw");
                }
                LayerContext componentContext4 = getComponentContext();
                if (componentContext4 != null && (interfaceC1572905z2LIZ = componentContext4.LIZ()) != null && (interfaceC1549305vE = (InterfaceC1549305vE) interfaceC1572905z2LIZ.getAbility(InterfaceC1549305vE.class)) != null) {
                    interfaceC1549305vE.zk0(0);
                }
                InterfaceC1554905w8 interfaceC1554905w82 = this.c;
                if (interfaceC1554905w82 != null && (elementAd0 = interfaceC1554905w82.Ad0(MiddlewareBaseLayerContext.MiddlewareElements.LIZ.getClearScreenWater())) != null && (interfaceC1560205wz = (InterfaceC1560205wz) elementAd0.LJFF(InterfaceC1560205wz.class)) != null) {
                    if (!CleanScreenABUtils.enableNewClear(Boolean.valueOf(isAnchor()))) {
                        interfaceC1560205wz.LJIIIIZZ(8);
                    } else {
                        interfaceC1560205wz.LJIILLIIL();
                    }
                }
                this.dataCenter.lambda$put$1("data_hide_screen", Boolean.valueOf(isHideInteractLayout()));
                PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_IS_CLEAR_SCREEN_OPTIMIZE;
                Boolean boolValueOf2 = Boolean.valueOf(isHideInteractLayout());
                pluginProperty2.getClass();
                C289910BHu.LJ(pluginProperty2, boolValueOf2);
                return true;
            }
        }
        InterfaceC1576105zY interfaceC1576105zYVh = vh();
        if (interfaceC1576105zYVh != null && interfaceC1576105zYVh.kr0(viewXh.getTranslationX(), f, z)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget
    public final boolean Nh(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        if (!((Boolean) this.dataCenter.get("live_zoom_and_lock_notify", (String) Boolean.FALSE)).booleanValue() && motionEvent != null && motionEvent2 != null) {
            float x = motionEvent2.getX() - motionEvent.getX();
            float y = motionEvent2.getY() - motionEvent.getY();
            float f3 = 100;
            if (Math.abs(x) >= f3 && Math.abs(f) >= f3) {
                z = true;
            } else {
                z = false;
            }
            if (Math.abs(y) >= f3) {
                Math.abs(f2);
            }
            if (z) {
                return bi(x, f);
            }
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget
    public final void Lh(float f, float f2, float f3, float f4, float f5, float f6) {
        boolean z;
        boolean z2;
        InterfaceC1540405tn interfaceC1540405tn;
        boolean z3;
        View viewTK0;
        View viewAt0;
        InterfaceC1554905w8 interfaceC1554905w8;
        ViewLayerDelegate<? extends LayerContext> viewLayerDelegateJX0;
        ViewProxy viewProxyLJIIJJI;
        ViewLayerDelegate<? extends LayerContext> viewLayerDelegateJt0;
        ViewProxy viewProxyLJIIJJI2;
        ViewLayerDelegate<? extends LayerContext> viewLayerDelegateG20;
        ViewProxy viewProxyLJIIJJI3;
        Element<?> elementAd0;
        InterfaceC1560205wz interfaceC1560205wz;
        InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl1;
        C078C value;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDn1;
        InterfaceC1162204Zt<Integer> cleanMode;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIn1;
        InterfaceC1540405tn interfaceC1540405tn2;
        if (((Boolean) this.dataCenter.get("live_zoom_and_lock_notify", (String) Boolean.FALSE)).booleanValue()) {
            return;
        }
        float f7 = f3 - f;
        float f8 = f5 - f;
        float f9 = f6 - f2;
        LiveVerticalViewPager liveVerticalViewPager = this.C;
        RoomContext roomContextZh = zh();
        View viewXh = xh();
        Intrinsics.checkNotNull(viewXh);
        if (liveVerticalViewPager != null && liveVerticalViewPager.P) {
            z = true;
        } else {
            z = false;
        }
        C060E c060e = C1576505zc.LIZ;
        if (c060e.LIZIZ() && c060e.LIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && liveVerticalViewPager != null) {
            if (this.A && (((interfaceC1540405tn2 = this.a) == null || !interfaceC1540405tn2.isNestedOutside()) && !z && f7 < 0.0f && Math.abs(f9) >= Math.abs(f8) * liveVerticalViewPager.getTanValue())) {
                return;
            }
        } else if (this.A && (((interfaceC1540405tn = this.a) == null || !interfaceC1540405tn.isNestedOutside()) && !z && f7 < 0.0f && Math.abs(f9) >= Math.abs(f8) * this.z)) {
            return;
        }
        if (Jh() && isPortraitView() && LiveComponentStrategySwitch.enableVSStrategy() && !Kh()) {
            return;
        }
        if (C18510076r.LJ(getRoom(), this.dataCenter)) {
            ALogger.i("AudiencePortraitInteractionFragment", "onAudienceScroll return by slide clean mode");
            return;
        }
        boolean zEi = ei();
        if (ClearScreenHelper.LJII() && roomContextZh != null && (interfaceC1162204ZtIn1 = roomContextZh.In1()) != null && !interfaceC1162204ZtIn1.getValue().booleanValue() && C04NB.LIZ.getValue().booleanValue()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (CleanScreenABUtils.enableFlingExit() && !zEi && (((roomContextZh != null && (cleanMode = roomContextZh.getCleanMode()) != null && cleanMode.getValue().intValue() == 2) || (z3 && roomContextZh != null)) && (interfaceC1162204ZtDn1 = roomContextZh.Dn1()) != null && !interfaceC1162204ZtDn1.getValue().booleanValue())) {
            float f10 = f - f5;
            float f11 = f2 - f6;
            if (f10 > viewXh.getWidth() / 2.0d && Math.abs(f10) > Math.abs(f11) && !this.B) {
                if (C1697606e3.LIZLLL(6, this.dataCenter)) {
                    return;
                }
                C1143804Sr.LIZIZ = true;
                RxBus.LIZJ().LIZ(new LiveEvent(6));
                HashMap map = new HashMap();
                map.put("leave_type", "draw");
                map.put("is_clear_mode", ProfileManager.VERSION);
                C16027069e.LIZLLL(map);
                C2359291HGy.LIZLLL().sendLog("live_leave", map, C274780Aj3.class, Room.class);
                this.B = true;
            }
        }
        if (C1713006gX.LIZLLL().LJ().isRecording()) {
            return;
        }
        if (Fh() && f7 <= 0.0f && CleanScreenABUtils.enableLinkGuestOptimize(Boolean.valueOf(isAnchor()))) {
            return;
        }
        if (roomContextZh != null && (interfaceC1162704ZyIl1 = roomContextZh.Il1()) != null && (value = interfaceC1162704ZyIl1.getValue()) != null && value.f6(EXTERNAL_CONFIG_TYPE.Gesture, "rightScroll")) {
            return;
        }
        boolean zEi2 = ei();
        if (CleanScreenABUtils.enableCleanScreen(Boolean.valueOf(isAnchor())) && !zEi2) {
            if (f7 <= 0.0f && ClearScreenHelper.LIZ()) {
                return;
            }
            int width = viewXh.getWidth();
            if (viewXh.getX() != 0.0f || f7 <= 0.0f) {
                if (viewXh.getX() == viewXh.getWidth() && f7 < 0.0f) {
                    return;
                }
                if (Uh()) {
                    float f12 = width;
                    if (viewXh.getX() != f12) {
                        lh(true, false);
                        viewXh.setX(f12);
                        return;
                    }
                    return;
                }
                float fMin = Math.min(Math.max(0.0f, viewXh.getX() - f7), viewXh.getWidth());
                if (isHideInteractLayout()) {
                    InterfaceC1558805wl interfaceC1558805wl = this.b;
                    if (interfaceC1558805wl != null && interfaceC1558805wl.getRootView() != null) {
                        float f13 = width;
                        float fMin2 = Math.min(1.0f, Math.max(0.0f, (fMin - (f13 / 2.0f)) / (f13 * 0.5f)));
                        InterfaceC1554905w8 interfaceC1554905w82 = this.c;
                        if (interfaceC1554905w82 != null && (elementAd0 = interfaceC1554905w82.Ad0(MiddlewareBaseLayerContext.MiddlewareElements.LIZ.getClearScreenWater())) != null && (interfaceC1560205wz = (InterfaceC1560205wz) elementAd0.LJFF(InterfaceC1560205wz.class)) != null && CleanScreenABUtils.enterWithSimpleMode()) {
                            interfaceC1560205wz.LJIIJ(fMin2);
                        }
                    } else {
                        return;
                    }
                }
                viewXh.setX(fMin);
                if (!CleanScreenABUtils.enterWithPureMode() && !CleanScreenABUtils.enterWithOriginMode() && !CleanScreenABUtils.enterWithSimpleMode()) {
                    InterfaceC1554905w8 interfaceC1554905w83 = this.c;
                    if (interfaceC1554905w83 != null && (viewLayerDelegateG20 = interfaceC1554905w83.g20()) != null && (viewProxyLJIIJJI3 = viewLayerDelegateG20.LJIIJJI()) != null) {
                        viewProxyLJIIJJI3.setX(fMin);
                    }
                    InterfaceC1554905w8 interfaceC1554905w84 = this.c;
                    if (interfaceC1554905w84 != null && (viewLayerDelegateJt0 = interfaceC1554905w84.Jt0()) != null && (viewProxyLJIIJJI2 = viewLayerDelegateJt0.LJIIJJI()) != null) {
                        viewProxyLJIIJJI2.setX(fMin);
                    }
                } else {
                    if (AnonymousClass0606.LIZIZ) {
                        Iterator<ViewProxy> it = AnonymousClass0606.LIZ.iterator();
                        while (it.hasNext()) {
                            it.next().setX(fMin);
                        }
                    }
                    if (!isAnchor()) {
                        ClearScreenUtils.LJIILL(fMin);
                    }
                    String str = C1534205sn.LIZ;
                }
                if (!CleanScreenABUtils.enableNewClear(Boolean.valueOf(isAnchor())) && (interfaceC1554905w8 = this.c) != null && (viewLayerDelegateJX0 = interfaceC1554905w8.JX0()) != null && (viewProxyLJIIJJI = viewLayerDelegateJX0.LJIIJJI()) != null) {
                    viewProxyLJIIJJI.setX(fMin);
                }
                InterfaceC1558805wl interfaceC1558805wl2 = this.b;
                if (interfaceC1558805wl2 != null && (viewAt0 = interfaceC1558805wl2.At0()) != null) {
                    viewAt0.setX(fMin);
                }
                InterfaceC1558805wl interfaceC1558805wl3 = this.b;
                if (interfaceC1558805wl3 != null && (viewTK0 = interfaceC1558805wl3.tK0()) != null) {
                    viewTK0.setX(fMin);
                }
            }
        }
    }
}
