package com.bytedance.android.livesdk.chatroom.tetris.portrait;

import X.AnonymousClass0620;
import X.AnonymousClass0639;
import X.C04YG;
import X.C060M;
import X.C06AF;
import X.C06VI;
import X.C06VK;
import X.C06WD;
import X.C06WE;
import X.C06WT;
import X.C06WU;
import X.C06ZS;
import X.C06ZT;
import X.C078C;
import X.C0C7H;
import X.C1119704Jk;
import X.C1139804Rd;
import X.C1288604uH;
import X.C1486650ogG;
import X.C1534205sn;
import X.C1560805x5;
import X.C1567205y7;
import X.C1567305y8;
import X.C1576005zX;
import X.C1576205zZ;
import X.C15874063h;
import X.C15882063p;
import X.C1618306Fe;
import X.C1619206Fn;
import X.C1621630sBy;
import X.C1662306Wc;
import X.C1662406Wd;
import X.C1662906Wi;
import X.C1663406Wn;
import X.C1699506eM;
import X.C270180Abd;
import X.C277990AoE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1560205wz;
import X.InterfaceC1663606Wp;
import X.InterfaceC1698806eF;
import X.InterfaceC20897416jJ;
import X.InterfaceC21047317Hw;
import X.RunnableC1663306Wm;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$InteractType;
import com.bytedance.android.livesdk.chatroom.tetris.portrait.ClearScreenWaterTetris;
import com.bytedance.android.livesdk.chatroom.tetris.vr.viewmodel.LiveVrContext;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.clearscreen.ZoomType;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenLogUtils;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenUtils;
import com.bytedance.android.livesdk.config.LIVE_LINK_GUEST_CLEAN_SCREEN_OPTIMIZE;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.SettingKeyUtils;
import com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ClearScreenWaterTetris extends LiveTetris implements InterfaceC1560205wz, Observer<KVData> {
    public ViewGroup A;
    public LinearLayout B;
    public LottieAnimationView C;
    public C06ZS D;
    public AnimatorSet E;
    public final CompositeDisposable F = new CompositeDisposable();
    public final CompositeDisposable G = new CompositeDisposable();
    public final List<C06VK> H = new ArrayList();
    public final C15882063p I = new InterfaceC1698806eF() { // from class: X.063p
        @Override // X.InterfaceC1698806eF
        public final void onChanged(Object obj) {
            RoomContext roomContextLIZLLL;
            InterfaceC1162204Zt<Integer> cleanMode;
            int linkMode;
            Integer num = (Integer) obj;
            if (num != null && num.intValue() == 2 && (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null && (cleanMode = roomContextLIZLLL.getCleanMode()) != null && cleanMode.getValue().intValue() == ClearScreenConst$InteractType.PURE_CLEAR.getId()) {
                Lazy lazy = ClearScreenHelper.LIZ;
                IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService != null) {
                    linkMode = iInteractService.getLinkMode();
                } else {
                    linkMode = 0;
                }
                if (C270180Abd.LIZ(linkMode, 8) || C270180Abd.LIZ(linkMode, 32) || C270180Abd.LIZ(linkMode, 2)) {
                    ALogger.w("ClearScreenWaterTetris", "cancel clear screen from ClearScreenWaterTetris");
                    ToastUtil.centerToast(R.string.__res_0x7f119118);
                    this.a.LJJJIL();
                }
            }
        }
    };

    /* renamed from: J, reason: collision with root package name */
    public C06WT f6331J;
    public C06WU K;
    public RunnableC1663306Wm L;
    public View o;
    public DataCenter p;
    public ImageView q;
    public View r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public View f6332t;
    public TextView u;
    public ImageView v;
    public View w;
    public ImageView x;
    public TextView y;
    public ViewGroup z;

    @Override // X.InterfaceC1560205wz
    public final void LJIILLIIL() {
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final boolean LJJJJ() {
        InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl1;
        C078C value;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.p, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyIl1 = roomContextLIZLLL.Il1()) != null && (value = interfaceC1162704ZyIl1.getValue()) != null && value.bc()) {
            return true;
        }
        return false;
    }

    public final boolean LJJJJJ() {
        IRoom iRoom;
        Map<String, Long> linkMap;
        DataCenter dataCenter = this.p;
        if (dataCenter != null && (iRoom = (IRoom) dataCenter.get("data_room", (String) null)) != null && (linkMap = iRoom.getLinkMap()) != null && linkMap.get("7") != null) {
            return true;
        }
        return false;
    }

    public final boolean LJJJJJL() {
        int linkMode = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
        if (!C270180Abd.LIZ(linkMode, 2) && !C270180Abd.LIZ(linkMode, 8) && !C270180Abd.LIZ(linkMode, 32)) {
            return false;
        }
        return true;
    }

    public final void LJJJJLI() {
        ImageRecognitionButton imageRecognitionButton;
        this.G.clear();
        LJJJJLL(false);
        ((ArrayList) this.H).clear();
        View view = this.w;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageRecognitionContainer");
            view = null;
        }
        Object tag = view.getTag();
        if ((tag instanceof ImageRecognitionButton) && (imageRecognitionButton = (ImageRecognitionButton) tag) != null) {
            imageRecognitionButton.onHide();
            View view2 = this.w;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageRecognitionContainer");
                view2 = null;
            }
            view2.setTag(null);
        }
    }

    public final void LJJJLL() {
        if (C1662306Wc.LIZ.getValue().booleanValue()) {
            C06ZS c06zs = this.D;
            if (c06zs != null) {
                c06zs.LJIIZILJ();
            }
            C06ZS c06zs2 = this.D;
            if (c06zs2 != null) {
                c06zs2.LJJIJ.clear();
                C1576005zX.LIZIZ(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter(), c06zs2);
            }
            this.D = null;
            LJJJJZ();
        }
    }

    public final void LJJJLZIJ() {
        TextView textView = this.u;
        ImageView imageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exitClearViewText");
            textView = null;
        }
        textView.setVisibility(8);
        ImageView imageView2 = this.v;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mExitClearIcon");
            imageView2 = null;
        }
        ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.leftMargin = C1621630sBy.LIZJ(6.0f);
        ImageView imageView3 = this.v;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mExitClearIcon");
        } else {
            imageView = imageView3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
    }

    public final void LJJJJI() {
        ((ArrayList) this.H).clear();
        List<C06VK> list = this.H;
        ImageView imageView = this.q;
        View view = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeLiveView");
            imageView = null;
        }
        ((ArrayList) list).add(new C06VK(new WeakReference(imageView), false));
        List<C06VK> list2 = this.H;
        View view2 = this.r;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exitClearView");
            view2 = null;
        }
        ((ArrayList) list2).add(new C06VK(new WeakReference(view2), false));
        List<C06VK> list3 = this.H;
        View view3 = this.f6332t;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exitClearViewV2");
            view3 = null;
        }
        ((ArrayList) list3).add(new C06VK(new WeakReference(view3), false));
        List<C06VK> list4 = this.H;
        View view4 = this.w;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageRecognitionContainer");
        } else {
            view = view4;
        }
        ((ArrayList) list4).add(new C06VK(new WeakReference(view), false));
    }

    public final boolean LJJJJL() {
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Room> room;
        Room value;
        Map<String, Long> map;
        InterfaceC1162204Zt<Room> room2;
        Room value2;
        if (C1662406Wd.LIZ.getValue().booleanValue()) {
            InterfaceC1663606Wp pkService = ((InterfaceC21047317Hw) C1486650ogG.LIZJ(InterfaceC20897416jJ.class)).getPkService();
            if (pkService != null && pkService.LJFF() != 0) {
                return true;
            }
            return false;
        }
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if ((roomContextLIZLLL2 != null && (room2 = roomContextLIZLLL2.getRoom()) != null && (value2 = room2.getValue()) != null && value2.getLinkMicInfo() != null) || ((roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3)) != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && (map = value.linkMap) != null && map.containsKey(ProfileManager.VERSION))) {
            return true;
        }
        return false;
    }

    public final void LJJJZ() {
        TextView textView = this.u;
        ImageView imageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exitClearViewText");
            textView = null;
        }
        textView.setVisibility(0);
        ImageView imageView2 = this.v;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mExitClearIcon");
            imageView2 = null;
        }
        ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.leftMargin = C1621630sBy.LIZJ(14.0f);
        ImageView imageView3 = this.v;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mExitClearIcon");
        } else {
            imageView = imageView3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
        Disposable disposableSubscribe = Observable.timer(new SSettingKey<Integer>() { // from class: X.04UJ
        }.getValue().intValue(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS886S0100000_2(this, 81), 219));
        RxUtilKt.LIZIZ(disposableSubscribe, this.G);
        RxUtilKt.LIZIZ(disposableSubscribe, this.F);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onStart() {
        MiddlewareRoomContext middlewareRoomContextLJIIJJI;
        InterfaceC1162204Zt<Integer> cleanMode;
        super.onStart();
        if (ClearScreenUtils.LJIILIIL && !C06AF.LIZ((MiddlewareBaseLayerContext) LJJIJIIJI()) && (middlewareRoomContextLJIIJJI = C1619206Fn.LJIIJJI((MiddlewareBaseLayerContext) LJJIJIIJI())) != null && (cleanMode = middlewareRoomContextLJIIJJI.getCleanMode()) != null && cleanMode.getValue().intValue() != ClearScreenConst$InteractType.SCROLL_CLEAR.getId()) {
            LJIJI();
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter(), 0L, 2);
            if (roomContextLIZLLL != null) {
                Boolean value = roomContextLIZLLL.LJI().getValue();
                if (!value.booleanValue()) {
                    value = null;
                }
                Boolean bool = value;
                if (bool != null) {
                    LJJJJIZL(bool.booleanValue());
                    bool.booleanValue();
                } else {
                    roomContextLIZLLL.LJI().setValue(Boolean.TRUE);
                }
            }
        }
    }

    @Override // X.InterfaceC1560205wz
    public final void LJIJI() {
        ClearScreenUtils.LIZIZ.clear();
        View view = null;
        if (!LJJJJ()) {
            ElementType elementType = new ElementType("T_CLOSE_LIVE", "");
            ImageView imageView = this.q;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeLiveView");
                imageView = null;
            }
            ClearScreenUtils.LJIILJJIL(elementType, imageView, (C1567305y8) LJJIJIIJI());
        }
        ElementType elementType2 = new ElementType("T_EXIT_CLEAR", "");
        View view2 = this.r;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exitClearView");
            view2 = null;
        }
        ClearScreenUtils.LJIILJJIL(elementType2, view2, (C1567305y8) LJJIJIIJI());
        ElementType elementType3 = new ElementType("T_EXIT_CLEAR_V2", "");
        View view3 = this.f6332t;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exitClearViewV2");
            view3 = null;
        }
        ClearScreenUtils.LJIILJJIL(elementType3, view3, (C1567305y8) LJJIJIIJI());
        ElementType elementType4 = new ElementType("T_IMAGE_RECOGNITION", "");
        View view4 = this.w;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageRecognitionContainer");
            view4 = null;
        }
        ClearScreenUtils.LJIILJJIL(elementType4, view4, (C1567305y8) LJJIJIIJI());
        ElementType elementType5 = new ElementType("T_WATER_MARK", "");
        View view5 = this.s;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("anchorInfoView");
        } else {
            view = view5;
        }
        ClearScreenUtils.LJIILJJIL(elementType5, view, (C1567305y8) LJJIJIIJI());
        LJJJJLL(true);
        LJJL();
    }

    public final void LJJJIL() {
        AnonymousClass0639 value = ((C15874063h) LJJIJIL(C15874063h.class)).a.getValue();
        if (value != null && value.LIZJ) {
            RxBus.LIZJ().LIZ(new C060M(true));
        } else {
            RxBus.LIZJ().LIZ(new C060M(false));
        }
        ClearScreenLogUtils.Companion.LJFF(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter(), "click_button", MapsKt__MapsKt.emptyMap());
        String str = C1534205sn.LIZ;
        C06WD.LIZ("click_button");
        View view = this.s;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("anchorInfoView");
            view = null;
        }
        UIUtils.setViewVisibility(view, 8);
        View view3 = this.r;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exitClearView");
            view3 = null;
        }
        UIUtils.setViewVisibility(view3, 8);
        View view4 = this.f6332t;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exitClearViewV2");
            view4 = null;
        }
        UIUtils.setViewVisibility(view4, 8);
        ImageView imageView = this.q;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeLiveView");
            imageView = null;
        }
        UIUtils.setViewVisibility(imageView, 8);
        ViewGroup viewGroup = this.z;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconContainer");
            viewGroup = null;
        }
        UIUtils.setViewVisibility(viewGroup, 8);
        View view5 = this.w;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageRecognitionContainer");
        } else {
            view2 = view5;
        }
        UIUtils.setViewVisibility(view2, 8);
        LJJJJLL(false);
    }

    public final void LJJL() {
        InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtKh0;
        Room roomLJIJ = C1618306Fe.LJIJ((C1567205y7) LJJIJIIJI());
        if (roomLJIJ == null || !roomLJIJ.isVrRoom() || !SettingKeyUtils.LJI()) {
            return;
        }
        Object value = SettingKeyUtils.LJIIZILJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (!((Boolean) value).booleanValue()) {
            return;
        }
        C1560805x5 c1560805x5 = LiveVrContext.z;
        c1560805x5.getClass();
        C06VI c06viLIZ = C1560805x5.LIZ();
        if (c06viLIZ != null && (interfaceC1162204ZtKh0 = c06viLIZ.kh0()) != null && !interfaceC1162204ZtKh0.getValue().booleanValue()) {
            c1560805x5.getClass();
            C06VI c06viLIZ2 = C1560805x5.LIZ();
            if (c06viLIZ2 != null && c06viLIZ2.oI()) {
                LinearLayout linearLayout = this.B;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
                LottieAnimationView lottieAnimationView = this.C;
                if (lottieAnimationView != null) {
                    lottieAnimationView.setImageAssetsFolder("swipe_leftRight/images");
                    lottieAnimationView.setAnimation("swipe_leftRight/swipeLeftRight.json");
                    lottieAnimationView.removeAllAnimatorListeners();
                    lottieAnimationView.addAnimatorListener(new AnonymousClass0620(false, lottieAnimationView, this, lottieAnimationView));
                    lottieAnimationView.playAnimation();
                }
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        RoomContext roomContextLIZIZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJI;
        MiddlewareBaseLayerContext middlewareBaseLayerContext = (MiddlewareBaseLayerContext) LJJIJIIJI();
        boolean z = true;
        if (middlewareBaseLayerContext == null || !middlewareBaseLayerContext.LJFF) {
            if (((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter() == null || !ClearScreenHelper.LJFF(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter()) || (roomContextLIZIZ = ((C1567205y7) LJJIJIIJI()).LIZIZ()) == null || (interfaceC1162204ZtLJI = roomContextLIZIZ.LJI()) == null || !interfaceC1162204ZtLJI.getValue().booleanValue()) {
                z = false;
            }
            ClearScreenUtils.LJIIZILJ(z);
        }
        LJJJJLI();
        C0C7H.LJIIJ().LJIIIZ(this.I);
        C06WE.LJ(ClearScreenConst$InteractType.INTERACT_SHOW);
        AnimatorSet animatorSet = this.E;
        if (animatorSet != null) {
            animatorSet.end();
        }
        AnimatorSet animatorSet2 = this.E;
        if (animatorSet2 != null) {
            animatorSet2.removeAllListeners();
        }
        AnimatorSet animatorSet3 = this.E;
        if (animatorSet3 != null) {
            animatorSet3.cancel();
        }
        this.F.clear();
        C06ZS c06zs = this.D;
        if (c06zs != null) {
            c06zs.LJJIJ.clear();
            C1576005zX.LIZIZ(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter(), c06zs);
        }
        this.f6331J = null;
        this.K = null;
        super.onDestroy();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJI;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        this.p = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJIJIIJIL(), R.id._49h_res_0x7f0aca44);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        LJJIL((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, C1288604uH.class, true, false, null);
        View view = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtLJI = roomContextLIZLLL.LJI()) != null && (observableOnValueChanged = interfaceC1162204ZtLJI.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 424), 219))) != null) {
            this.F.add(disposableSubscribe);
        }
        DataCenter dataCenter = this.p;
        if (dataCenter != null) {
            dataCenter.observe("data_link_state", this);
        }
        DataCenter dataCenter2 = this.p;
        if (dataCenter2 != null) {
            dataCenter2.observe("data_screen_orientation", this);
        }
        if (CleanScreenABUtils.enableNewClear(Boolean.valueOf(C06AF.LIZ((MiddlewareBaseLayerContext) LJJIJIIJI())))) {
            if (!CleanScreenABUtils.enterWithSimpleMode() && !CleanScreenABUtils.enterWithOriginMode()) {
                View view2 = this.s;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("anchorInfoView");
                    view2 = null;
                }
                view2.setVisibility(8);
            } else {
                View view3 = this.s;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("anchorInfoView");
                    view3 = null;
                }
                view3.setVisibility(0);
            }
            MiddlewareBaseLayerContext layerContext = (MiddlewareBaseLayerContext) LJJIJIIJI();
            AFLambdaS299S0000000_3 registerAddElement = AFLambdaS299S0000000_3.get$arr$(167);
            Intrinsics.checkNotNullParameter(layerContext, "layerContext");
            Intrinsics.checkNotNullParameter(registerAddElement, "registerAddElement");
            C06WE.LJII(ClearScreenUtils.LJII);
            C06WE.LJII(ClearScreenUtils.LJIIIIZZ);
            registerAddElement.invoke();
            if (CleanScreenABUtils.enableToolbarIcon()) {
                HashMap<ToolbarButton, Pair<ElementType, String>> map = C06WE.LJFF;
                map.put(ToolbarButton.COMMERCE, new Pair<>(layerContext.getElementList().getRightExternalCardPlaceHolder(), "live_cart"));
                map.put(ToolbarButton.GAME_PROMOTE_AUDIENCE, new Pair<>(layerContext.getElementList().getRightExternalCardPlaceHolder(), "game"));
                map.put(ToolbarButton.COMMERCE_LIVE_AD, new Pair<>(layerContext.getElementList().getRightExternalCardPlaceHolder(), "commercial"));
                map.put(ToolbarButton.OPEN_PLATFORM_MINI_APP, new Pair<>(layerContext.getElementList().getRightExternalCardPlaceHolder(), "mini_program"));
                map.put(ToolbarButton.TICKET_SALE, new Pair<>(layerContext.getElementList().getPaidLiveTicketCardPlaceHolder(), "paidlive"));
            }
            if (!LJJJJ()) {
                ImageView imageView = this.q;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("closeLiveView");
                    imageView = null;
                }
                ClearScreenUtils.LJIIIZ("T_CLOSE_LIVE", imageView, (C1567305y8) LJJIJIIJI());
            }
            View view4 = this.r;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("exitClearView");
                view4 = null;
            }
            ClearScreenUtils.LJIIIZ("T_EXIT_CLEAR", view4, (C1567305y8) LJJIJIIJI());
            View view5 = this.f6332t;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("exitClearViewV2");
                view5 = null;
            }
            ClearScreenUtils.LJIIIZ("T_EXIT_CLEAR_V2", view5, (C1567305y8) LJJIJIIJI());
            View view6 = this.w;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageRecognitionContainer");
                view6 = null;
            }
            ClearScreenUtils.LJIIIZ("T_IMAGE_RECOGNITION", view6, (C1567305y8) LJJIJIIJI());
            ViewGroup viewGroup = this.z;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iconContainer");
                viewGroup = null;
            }
            ClearScreenUtils.LJIIIZ("T_ICON_CONTAINER", viewGroup, (C1567305y8) LJJIJIIJI());
            View view7 = this.s;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("anchorInfoView");
            } else {
                view = view7;
            }
            ClearScreenUtils.LJIIIZ("T_WATER_MARK", view, (C1567305y8) LJJIJIIJI());
            if (LIVE_LINK_GUEST_CLEAN_SCREEN_OPTIMIZE.INSTANCE.getValue().booleanValue()) {
                C0C7H.LJIIJ().LJI(this.I);
            }
            if (CleanScreenABUtils.canZoom()) {
                LJJJJZ();
                LJJJJZI(C1663406Wn.class, new ClearScreenWaterTetris$onViewCreated$1(this));
            }
        }
        if (C1662306Wc.LIZ.getValue().booleanValue()) {
            LJJJJZI(C1139804Rd.class, new ClearScreenWaterTetris$onViewCreated$2(this));
        }
    }

    public final void LJJJJZ() {
        Room value;
        ILivePlatformPlayer iLivePlatformPlayerFindRoomPlayer;
        final LivePlayerView livePlayerView;
        DataCenter dataCenter;
        LivePlayerView livePlayerView2;
        Integer num;
        final LivePlayerView livePlayerView3;
        final DataCenter dataCenter2;
        Activity activity;
        Activity activity2;
        Object parent;
        Activity activity3;
        View viewFindViewById;
        InterfaceC1162204Zt<Room> room;
        C06ZS c06zt = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        int iHashCode = 0;
        boolean z = false;
        if (value != null) {
            iLivePlatformPlayerFindRoomPlayer = LivePlatformPlayerManager.findRoomPlayer(value.getId(), false);
        } else {
            iLivePlatformPlayerFindRoomPlayer = null;
        }
        final View viewFindViewById2 = null;
        if (!C1662306Wc.LIZ.getValue().booleanValue()) {
            if (C1662906Wi.LIZ.getValue().booleanValue()) {
                if (LJJJJL()) {
                    Context context = LJJIJIIJI().LIZ;
                    if ((context instanceof Activity) && (activity3 = (Activity) context) != null && (viewFindViewById = activity3.findViewById(R.id.tfa)) != null) {
                        parent = viewFindViewById.getParent();
                    } else {
                        parent = null;
                    }
                    if (parent instanceof View) {
                        viewFindViewById2 = (View) parent;
                    } else {
                        viewFindViewById2 = null;
                    }
                }
                if (LJJJJJ()) {
                    Context context2 = LJJIJIIJI().LIZ;
                    if ((context2 instanceof Activity) && (activity2 = (Activity) context2) != null) {
                        viewFindViewById2 = activity2.findViewById(R.id.rnj);
                    } else {
                        viewFindViewById2 = null;
                    }
                }
                if (LJJJJJL()) {
                    Context context3 = LJJIJIIJI().LIZ;
                    if ((context3 instanceof Activity) && (activity = (Activity) context3) != null) {
                        viewFindViewById2 = activity.findViewById(R.id.owp);
                    } else {
                        viewFindViewById2 = null;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("is null ? = ");
                if (viewFindViewById2 == null) {
                    z = true;
                }
                sb.append(z);
                ALogger.i("ClearScreenWaterTetris", StringBuilderCache.release(sb));
            }
            if (iLivePlatformPlayerFindRoomPlayer != null && (livePlayerView3 = iLivePlatformPlayerFindRoomPlayer.getLivePlayerView()) != null && (dataCenter2 = this.p) != null) {
                final Context context4 = LJJIJIIJI().LIZ;
                final ZoomType zoomType = ZoomType.NORMAL;
                c06zt = new C06ZS(livePlayerView3, dataCenter2, context4, viewFindViewById2, zoomType) { // from class: X.06ZU
                    public final C06VU LJJIJLIJ;

                    @Override // X.C06OH
                    public final C06OM getConfig() {
                        return this.LJJIJLIJ;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:32:0x0098 A[Catch: IllegalArgumentException -> 0x00b0, TryCatch #0 {IllegalArgumentException -> 0x00b0, blocks: (B:12:0x0067, B:24:0x007e, B:25:0x0082, B:27:0x0088, B:28:0x008d, B:31:0x0094, B:32:0x0098, B:34:0x009e, B:37:0x00a5, B:36:0x00a2, B:38:0x00a8), top: B:43:0x0067 }] */
                    @Override // X.C06ZS, X.C06OH
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean LIZ(android.view.MotionEvent r6, android.view.ViewGroup r7) {
                        /*
                            r5 = this;
                            java.lang.String r0 = "gestureDetectLayout"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                            java.lang.String r0 = "event"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                            boolean r0 = r5.LJI()
                            r4 = 0
                            if (r0 != 0) goto Ld1
                            boolean r0 = X.C06ZS.LJIILIIL()
                            if (r0 != 0) goto L23
                            boolean r0 = r5.LJIIL()
                            if (r0 != 0) goto L23
                            boolean r0 = X.C06ZS.LJIILJJIL()
                            if (r0 == 0) goto Ld1
                        L23:
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "isMultiLinkRoom == "
                            r1.append(r0)
                            boolean r0 = X.C06ZS.LJIILIIL()
                            r1.append(r0)
                            java.lang.String r0 = " __ isMultiInfoRoom == "
                            r1.append(r0)
                            boolean r0 = r5.LJIIL()
                            r1.append(r0)
                            java.lang.String r0 = " __ isPk == "
                            r1.append(r0)
                            boolean r0 = X.C06ZS.LJIILJJIL()
                            r1.append(r0)
                            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                            java.lang.String r0 = "GestureBaseBehavior"
                            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
                            X.06Wi r0 = X.C1662906Wi.LIZ
                            java.lang.Object r1 = r0.getValue()
                            java.lang.String r0 = "getValue(...)"
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                            java.lang.Boolean r1 = (java.lang.Boolean) r1
                            boolean r0 = r1.booleanValue()
                            if (r0 == 0) goto Ld1
                            int r0 = r6.getAction()     // Catch: java.lang.IllegalArgumentException -> Lb0
                            r3 = r0 & 255(0xff, float:3.57E-43)
                            if (r3 == 0) goto La8
                            r2 = 1
                            if (r3 == r2) goto L98
                            r1 = 2
                            if (r3 == r1) goto L94
                            r0 = 3
                            if (r3 == r0) goto L98
                            r0 = 5
                            if (r3 == r0) goto L82
                            r0 = 6
                            if (r3 != r0) goto Ld1
                            r5.LJIIIZ(r6)     // Catch: java.lang.IllegalArgumentException -> Lb0
                            goto Ld1
                        L82:
                            int r0 = r6.getPointerCount()     // Catch: java.lang.IllegalArgumentException -> Lb0
                            if (r0 != r1) goto L8d
                            r7.requestDisallowInterceptTouchEvent(r2)     // Catch: java.lang.IllegalArgumentException -> Lb0
                            r5.LJJIJIIJIL = r2     // Catch: java.lang.IllegalArgumentException -> Lb0
                        L8d:
                            boolean r0 = r5.LJII(r6, r7)     // Catch: java.lang.IllegalArgumentException -> Lb0
                            if (r0 == 0) goto Ld1
                            return r2
                        L94:
                            r5.LJIIIIZZ(r6)     // Catch: java.lang.IllegalArgumentException -> Lb0
                            goto Ld1
                        L98:
                            r5.LJJIJIIJI = r4     // Catch: java.lang.IllegalArgumentException -> Lb0
                            boolean r0 = r5.LJIIZILJ     // Catch: java.lang.IllegalArgumentException -> Lb0
                            if (r0 != 0) goto La2
                            boolean r0 = r5.LJIJ     // Catch: java.lang.IllegalArgumentException -> Lb0
                            if (r0 == 0) goto La5
                        La2:
                            r5.LJIJI()     // Catch: java.lang.IllegalArgumentException -> Lb0
                        La5:
                            r5.LJJIJIIJIL = r4     // Catch: java.lang.IllegalArgumentException -> Lb0
                            goto Ld1
                        La8:
                            X.06ZV r0 = new X.06ZV     // Catch: java.lang.IllegalArgumentException -> Lb0
                            r0.<init>(r6)     // Catch: java.lang.IllegalArgumentException -> Lb0
                            r5.LJJIFFI = r0     // Catch: java.lang.IllegalArgumentException -> Lb0
                            goto Ld1
                        Lb0:
                            r4 = move-exception
                            java.lang.String r3 = "c.b.a.li.cle3.NomalPinchZoomGestureBehavior"
                            java.lang.String r2 = "ointtoe"
                            java.lang.String r1 = "java/lang/IllegalArgumentException"
                            java.lang.String r0 = "1"
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "IllegalArgumentException error: "
                            r1.append(r0)
                            r1.append(r4)
                            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                            java.lang.String r0 = "NomalPinchZoomGestureBehavior"
                            com.bytedance.android.live.core.log.ALogger.e(r0, r1)
                        Ld1:
                            boolean r0 = r5.LJJIJIIJIL
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C06ZU.LIZ(android.view.MotionEvent, android.view.ViewGroup):boolean");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(livePlayerView3, dataCenter2, context4, viewFindViewById2, zoomType);
                        Intrinsics.checkNotNullParameter(livePlayerView3, "view");
                        Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
                        Intrinsics.checkNotNullParameter(context4, "context");
                        Intrinsics.checkNotNullParameter(zoomType, "zoomType");
                        this.LJJIJLIJ = C06VU.LIZJ;
                    }
                };
                C1576005zX.LIZ(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter(), c06zt);
            }
            this.D = c06zt;
            return;
        }
        if (LJJJJL() || LJJJJJ() || LJJJJJL() || ((dataCenter = this.p) != null && (num = (Integer) dataCenter.get("data_screen_orientation", (String) 1)) != null && num.intValue() == 0)) {
            if (iLivePlatformPlayerFindRoomPlayer != null && (livePlayerView = iLivePlatformPlayerFindRoomPlayer.getLivePlayerView()) != null) {
                ALogger.i("ClearScreenWaterTetris", "NomalPinchZoomGestureBehavior init");
                final DataCenter dataCenter3 = this.p;
                if (dataCenter3 != null) {
                    final Context context5 = LJJIJIIJI().LIZ;
                    final ZoomType zoomType2 = ZoomType.NORMAL;
                    c06zt = new C06ZS(livePlayerView, dataCenter3, context5, viewFindViewById2, zoomType2) { // from class: X.06ZU
                        public final C06VU LJJIJLIJ;

                        @Override // X.C06OH
                        public final C06OM getConfig() {
                            return this.LJJIJLIJ;
                        }

                        @Override // X.C06ZS, X.C06OH
                        public final boolean LIZ(MotionEvent v, ViewGroup v2) {
                            /*
                                this = this;
                                java.lang.String r0 = "gestureDetectLayout"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                                java.lang.String r0 = "event"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                                boolean r0 = r5.LJI()
                                r4 = 0
                                if (r0 != 0) goto Ld1
                                boolean r0 = X.C06ZS.LJIILIIL()
                                if (r0 != 0) goto L23
                                boolean r0 = r5.LJIIL()
                                if (r0 != 0) goto L23
                                boolean r0 = X.C06ZS.LJIILJJIL()
                                if (r0 == 0) goto Ld1
                            L23:
                                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                java.lang.String r0 = "isMultiLinkRoom == "
                                r1.append(r0)
                                boolean r0 = X.C06ZS.LJIILIIL()
                                r1.append(r0)
                                java.lang.String r0 = " __ isMultiInfoRoom == "
                                r1.append(r0)
                                boolean r0 = r5.LJIIL()
                                r1.append(r0)
                                java.lang.String r0 = " __ isPk == "
                                r1.append(r0)
                                boolean r0 = X.C06ZS.LJIILJJIL()
                                r1.append(r0)
                                java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                java.lang.String r0 = "GestureBaseBehavior"
                                com.bytedance.android.live.core.log.ALogger.i(r0, r1)
                                X.06Wi r0 = X.C1662906Wi.LIZ
                                java.lang.Object r1 = r0.getValue()
                                java.lang.String r0 = "getValue(...)"
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                java.lang.Boolean r1 = (java.lang.Boolean) r1
                                boolean r0 = r1.booleanValue()
                                if (r0 == 0) goto Ld1
                                int r0 = r6.getAction()     // Catch: java.lang.IllegalArgumentException -> Lb0
                                r3 = r0 & 255(0xff, float:3.57E-43)
                                if (r3 == 0) goto La8
                                r2 = 1
                                if (r3 == r2) goto L98
                                r1 = 2
                                if (r3 == r1) goto L94
                                r0 = 3
                                if (r3 == r0) goto L98
                                r0 = 5
                                if (r3 == r0) goto L82
                                r0 = 6
                                if (r3 != r0) goto Ld1
                                r5.LJIIIZ(r6)     // Catch: java.lang.IllegalArgumentException -> Lb0
                                goto Ld1
                            L82:
                                int r0 = r6.getPointerCount()     // Catch: java.lang.IllegalArgumentException -> Lb0
                                if (r0 != r1) goto L8d
                                r7.requestDisallowInterceptTouchEvent(r2)     // Catch: java.lang.IllegalArgumentException -> Lb0
                                r5.LJJIJIIJIL = r2     // Catch: java.lang.IllegalArgumentException -> Lb0
                            L8d:
                                boolean r0 = r5.LJII(r6, r7)     // Catch: java.lang.IllegalArgumentException -> Lb0
                                if (r0 == 0) goto Ld1
                                return r2
                            L94:
                                r5.LJIIIIZZ(r6)     // Catch: java.lang.IllegalArgumentException -> Lb0
                                goto Ld1
                            L98:
                                r5.LJJIJIIJI = r4     // Catch: java.lang.IllegalArgumentException -> Lb0
                                boolean r0 = r5.LJIIZILJ     // Catch: java.lang.IllegalArgumentException -> Lb0
                                if (r0 != 0) goto La2
                                boolean r0 = r5.LJIJ     // Catch: java.lang.IllegalArgumentException -> Lb0
                                if (r0 == 0) goto La5
                            La2:
                                r5.LJIJI()     // Catch: java.lang.IllegalArgumentException -> Lb0
                            La5:
                                r5.LJJIJIIJIL = r4     // Catch: java.lang.IllegalArgumentException -> Lb0
                                goto Ld1
                            La8:
                                X.06ZV r0 = new X.06ZV     // Catch: java.lang.IllegalArgumentException -> Lb0
                                r0.<init>(r6)     // Catch: java.lang.IllegalArgumentException -> Lb0
                                r5.LJJIFFI = r0     // Catch: java.lang.IllegalArgumentException -> Lb0
                                goto Ld1
                            Lb0:
                                r4 = move-exception
                                java.lang.String r3 = "c.b.a.li.cle3.NomalPinchZoomGestureBehavior"
                                java.lang.String r2 = "ointtoe"
                                java.lang.String r1 = "java/lang/IllegalArgumentException"
                                java.lang.String r0 = "1"
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                java.lang.String r0 = "IllegalArgumentException error: "
                                r1.append(r0)
                                r1.append(r4)
                                java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                java.lang.String r0 = "NomalPinchZoomGestureBehavior"
                                com.bytedance.android.live.core.log.ALogger.e(r0, r1)
                            Ld1:
                                boolean r0 = r5.LJJIJIIJIL
                                return r0
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C06ZU.LIZ(android.view.MotionEvent, android.view.ViewGroup):boolean");
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(livePlayerView, dataCenter3, context5, viewFindViewById2, zoomType2);
                            Intrinsics.checkNotNullParameter(livePlayerView, "view");
                            Intrinsics.checkNotNullParameter(dataCenter3, "dataCenter");
                            Intrinsics.checkNotNullParameter(context5, "context");
                            Intrinsics.checkNotNullParameter(zoomType2, "zoomType");
                            this.LJJIJLIJ = C06VU.LIZJ;
                        }
                    };
                    C1576005zX.LIZ(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter(), c06zt);
                }
            }
        } else if (iLivePlatformPlayerFindRoomPlayer != null && (livePlayerView2 = iLivePlatformPlayerFindRoomPlayer.getLivePlayerView()) != null) {
            ALogger.i("ClearScreenWaterTetris", "ZoomAndLockGestureBehavior init");
            DataCenter dataCenter4 = this.p;
            if (dataCenter4 != null) {
                c06zt = new C06ZT(livePlayerView2, dataCenter4, LJJIJIIJI().LIZ, ZoomType.LOCK);
                C1576005zX.LIZ(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter(), c06zt);
            }
        }
        this.D = c06zt;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Behavior HashCode ");
        C06ZS c06zs = this.D;
        if (c06zs != null) {
            iHashCode = c06zs.hashCode();
        }
        sb2.append(iHashCode);
        ALogger.i("ClearScreenWaterTetris", StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC1560205wz
    public final void LJIIJ(float f) {
        View view = this.s;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("anchorInfoView");
            view = null;
        }
        view.setAlpha(f);
    }

    public final void onFullEvent(C1139804Rd event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJJJJZ();
    }

    public final void LJJJJLL(boolean z) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNn1;
        if (!SettingKeyUtils.LJFF()) {
            return;
        }
        LJJJJI();
        if (z) {
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (interfaceC1162204ZtNn1 = roomContextLIZLLL.nn1()) != null && interfaceC1162204ZtNn1.getValue().booleanValue()) {
                VrUtils.LIZIZ(true, this.H, ((C1567205y7) LJJIJIIJI()).LIZIZ());
                return;
            }
            return;
        }
        VrUtils.LIZIZ(false, this.H, ((C1567205y7) LJJIJIIJI()).LIZIZ());
    }

    public final void onEvent(C1663406Wn c1663406Wn) {
        ZoomType zoomType;
        Boolean boolValueOf;
        boolean z;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJI;
        ViewGroup viewGroup = null;
        if (c1663406Wn != null) {
            zoomType = c1663406Wn.LIZIZ;
        } else {
            zoomType = null;
        }
        if (zoomType == ZoomType.NORMAL) {
            if (c1663406Wn != null) {
                boolValueOf = Boolean.valueOf(c1663406Wn.LIZ);
            } else {
                boolValueOf = null;
            }
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.p, 0L, 2);
            if (roomContextLIZLLL != null && (interfaceC1162204ZtLJI = roomContextLIZLLL.LJI()) != null && interfaceC1162204ZtLJI.getValue().booleanValue()) {
                z = true;
            } else {
                z = false;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                ClearScreenUtils.LJIIIIZZ(true);
            } else if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE) && z) {
                ClearScreenUtils.LJIIIIZZ(false);
            }
        }
        ViewGroup viewGroup2 = this.A;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGuideLayout");
            viewGroup2 = null;
        }
        if (UIUtils.isViewVisible(viewGroup2)) {
            ViewGroup viewGroup3 = this.A;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mGuideLayout");
            } else {
                viewGroup = viewGroup3;
            }
            UIUtils.setViewVisibility(viewGroup, 8);
        }
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.06WU] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.06WT] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.06Wm] */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int iIntValue;
        KVData kvData = (KVData) obj;
        Intrinsics.checkNotNullParameter(kvData, "kvData");
        String key = kvData.getKey();
        if (key != null) {
            int iHashCode = key.hashCode();
            if (iHashCode != 872172481) {
                if (iHashCode == 1133716786 && key.equals("data_screen_orientation")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("video orientation change mIsVideoHorizontal:");
                    DataCenter dataCenter = this.p;
                    Intrinsics.checkNotNull(dataCenter);
                    sb.append(dataCenter.get("data_screen_orientation", (String) 0));
                    ALogger.e("wujl", StringBuilderCache.release(sb));
                    LJJJLL();
                    return;
                }
                return;
            }
            if (!key.equals("data_link_state")) {
                return;
            }
            Integer num = (Integer) kvData.getData();
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            if (new SSettingKey<Boolean>() { // from class: X.06We
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue() && C270180Abd.LIZ(iIntValue, 0)) {
                this.L = new Runnable() { // from class: X.06Wm
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJJJLL();
                    }
                };
                Handler handlerLIZ = ThreadUtils.LIZ();
                RunnableC1663306Wm runnableC1663306Wm = this.L;
                Intrinsics.checkNotNull(runnableC1663306Wm, "null cannot be cast to non-null type java.lang.Runnable");
                handlerLIZ.postDelayed(runnableC1663306Wm, 500L);
            }
            if (C270180Abd.LIZ(iIntValue, 4)) {
                this.f6331J = new Runnable() { // from class: X.06WT
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewParent parent;
                        Activity activity;
                        View viewFindViewById;
                        this.a.LJJJLL();
                        ClearScreenWaterTetris clearScreenWaterTetris = this.a;
                        C06ZS c06zs = clearScreenWaterTetris.D;
                        if (c06zs != null) {
                            Context context = clearScreenWaterTetris.LJJIJIIJI().LIZ;
                            ViewParent viewParent = null;
                            if ((context instanceof Activity) && (activity = (Activity) context) != null && (viewFindViewById = activity.findViewById(R.id.tfa)) != null) {
                                parent = viewFindViewById.getParent();
                            } else {
                                parent = null;
                            }
                            if (parent instanceof View) {
                                viewParent = parent;
                            }
                            c06zs.LJIIJJI = new WeakReference<>(viewParent);
                        }
                    }
                };
                Handler handlerLIZ2 = ThreadUtils.LIZ();
                C06WT c06wt = this.f6331J;
                Intrinsics.checkNotNull(c06wt, "null cannot be cast to non-null type java.lang.Runnable");
                handlerLIZ2.postDelayed(c06wt, 500L);
                return;
            }
            if (!C270180Abd.LIZ(iIntValue, 64) && !C270180Abd.LIZ(iIntValue, 32)) {
                return;
            }
            this.K = new Runnable() { // from class: X.06WU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Activity activity;
                    this.a.LJJJLL();
                    ClearScreenWaterTetris clearScreenWaterTetris = this.a;
                    C06ZS c06zs = clearScreenWaterTetris.D;
                    if (c06zs != null) {
                        Context context = clearScreenWaterTetris.LJJIJIIJI().LIZ;
                        View viewFindViewById = null;
                        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                            viewFindViewById = activity.findViewById(R.id.owp);
                        }
                        c06zs.LJIIJJI = new WeakReference<>(viewFindViewById);
                    }
                }
            };
            Handler handlerLIZ3 = ThreadUtils.LIZ();
            C06WU c06wu = this.K;
            Intrinsics.checkNotNull(c06wu, "null cannot be cast to non-null type java.lang.Runnable");
            handlerLIZ3.postDelayed(c06wu, 500L);
        }
    }

    @Override // X.InterfaceC1560205wz
    public final void LJIIIIZZ(final int i) {
        boolean z;
        boolean z2;
        boolean zBooleanValue;
        float f;
        Boolean bool;
        float f2;
        if (i != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!((Boolean) ClearScreenUtils.LIZIZ(z).getFirst()).booleanValue()) {
            return;
        }
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        LJJJJLL(z2);
        View view = this.o;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._49h_res_0x7f0aca44);
        if (i == 0) {
            UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, i);
            View view3 = this.r;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("exitClearView");
                view3 = null;
            }
            UIUtils.setViewVisibility(view3, i);
            ImageView imageView = this.q;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeLiveView");
                imageView = null;
            }
            UIUtils.setViewVisibility(imageView, i);
            LJJL();
        }
        float f3 = 1.0f;
        if (C277990AoE.LIZLLL(this.p)) {
            ImageView imageView2 = this.q;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("closeLiveView");
                imageView2 = null;
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate = imageView2.animate();
            if (i == 0) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            viewPropertyAnimatorAnimate.alpha(f2).setDuration(200L).setInterpolator(new C1576205zZ()).setListener(new AnimatorListenerAdapter() { // from class: X.06WW
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (i == 8) {
                        ImageView imageView3 = this.q;
                        if (imageView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("closeLiveView");
                            imageView3 = null;
                        }
                        UIUtils.setViewVisibility(imageView3, i);
                    }
                }
            }).start();
        }
        DataCenter dataCenter = this.p;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("DATA_IS_HIDE_INTERACTION", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (i != 0 ? !zBooleanValue : zBooleanValue) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.animate();
            if (i == 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            viewPropertyAnimatorAnimate2.alpha(f).setDuration(300L).setInterpolator(new C1576205zZ()).setListener(new AnimatorListenerAdapter() { // from class: X.06WX
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (i == 8) {
                        ImageView imageView3 = this.q;
                        if (imageView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("closeLiveView");
                            imageView3 = null;
                        }
                        UIUtils.setViewVisibility(imageView3, i);
                    }
                }
            }).start();
        }
        View view4 = this.r;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exitClearView");
        } else {
            view2 = view4;
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate3 = view2.animate();
        if (i != 0) {
            f3 = 0.0f;
        }
        viewPropertyAnimatorAnimate3.alpha(f3).setDuration(200L).setInterpolator(new C1576205zZ()).setListener(new AnimatorListenerAdapter() { // from class: X.06WY
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (i == 8) {
                    View view5 = this.r;
                    if (view5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("exitClearView");
                        view5 = null;
                    }
                    UIUtils.setViewVisibility(view5, i);
                }
            }
        }).start();
        if (z) {
            C06WE.LJ(ClearScreenConst$InteractType.ORIGIN_CLEAR);
        } else {
            C06WE.LJ(ClearScreenConst$InteractType.INTERACT_SHOW);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        int i;
        InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl1;
        C078C value;
        C1119704Jk c1119704JkKc;
        int i2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d3e23);
        this.o = viewLIZJ;
        if (viewLIZJ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            viewLIZJ = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id._097_res_0x7f0ab127);
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (new SSettingKey<Boolean>() { // from class: X.06Wf
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            i = R.drawable.__res_0x7f08667a;
        } else {
            i = R.drawable.__res_0x7f086679;
        }
        imageView.setImageResource(i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
        this.q = imageView;
        View view = this.o;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            view = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1gd_res_0x7f0ab2c1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view2 = this.o;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            view2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._49h_res_0x7f0aca44);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.s = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view3 = this.o;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            view3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.h1n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f6332t = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View view4 = this.o;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            view4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._1_e_res_0x7f0ab779);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.u = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View view5 = this.o;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            view5 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.h1m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.v = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View view6 = this.o;
        if (view6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            view6 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.kzv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.z = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View view7 = this.o;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            view7 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.lhh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.w = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View view8 = this.o;
        if (view8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            view8 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.kxw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.x = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View view9 = this.o;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            view9 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id._2gq_res_0x7f0ab917);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.y = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View view10 = this.o;
        if (view10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            view10 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id._5gl_res_0x7f0acc03);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.A = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View view11 = this.o;
        if (view11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            view11 = null;
        }
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id.kbk), "findViewById(...)");
        View view12 = this.o;
        if (view12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            view12 = null;
        }
        this.B = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view12, R.id._42r_res_0x7f0ac92e);
        View view13 = this.o;
        if (view13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            view13 = null;
        }
        this.C = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view13, R.id._42q_res_0x7f0ac92d);
        ImageView imageView2 = this.q;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeLiveView");
            imageView2 = null;
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.p, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyIl1 = roomContextLIZLLL.Il1()) != null && (value = interfaceC1162704ZyIl1.getValue()) != null && (c1119704JkKc = value.kc(null, true)) != null && (i2 = c1119704JkKc.LIZ) > 0) {
            UIUtils.updateLayoutMargin(imageView2, -3, i2 + C1621630sBy.LIZJ(8.0f), -3, -3);
        }
        ImageView imageView3 = this.q;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeLiveView");
            imageView3 = null;
        }
        UIUtils.setClickListener(true, imageView3, new ACListenerS41S0100000_3(this, 139));
        if (CleanScreenABUtils.enableOptimize()) {
            View view14 = this.s;
            if (view14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("anchorInfoView");
                view14 = null;
            }
            UIUtils.setClickListener(true, view14, new ACListenerS41S0100000_3(this, 140));
        }
        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 592);
        View view15 = this.r;
        if (view15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exitClearView");
            view15 = null;
        }
        UIUtils.setClickListener(true, view15, aCListenerS40S0100000_2);
        View view16 = this.f6332t;
        if (view16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exitClearViewV2");
            view16 = null;
        }
        UIUtils.setClickListener(true, view16, aCListenerS40S0100000_2);
        if (SettingKeyUtils.LJFF()) {
            LJJJJI();
            VrUtils.LIZ(this.H, this.G, ((C1567205y7) LJJIJIIJI()).LIZIZ());
        }
        View view17 = this.o;
        if (view17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            return null;
        }
        return view17;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJIZL(boolean r14) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.tetris.portrait.ClearScreenWaterTetris.LJJJJIZL(boolean):void");
    }

    public final <T> void LJJJJZI(Class<T> cls, Function1<? super T, Unit> function1) {
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) function1, 219)), this.F);
    }

    public final void LJJJLIIL(int i, String str) {
        TextView textView = this.u;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exitClearViewText");
            textView = null;
        }
        textView.setAlpha(1.0f);
        TextView textView3 = this.u;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exitClearViewText");
            textView3 = null;
        }
        textView3.getLayoutParams().width = i;
        TextView textView4 = this.u;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exitClearViewText");
        } else {
            textView2 = textView4;
        }
        textView2.setText(str);
    }
}
