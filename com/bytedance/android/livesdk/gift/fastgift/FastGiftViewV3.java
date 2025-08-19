package com.bytedance.android.livesdk.gift.fastgift;

import X.C07NY;
import X.C0XNL;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486680ogJ;
import X.C1486800ogV;
import X.C15979067i;
import X.C1611370rvQ;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C1641000shD;
import X.C1641050shI;
import X.C1641370sho;
import X.C1641980sin;
import X.C1643510slG;
import X.C1643740sld;
import X.C1643920slv;
import X.C1644030sm6;
import X.C1644050sm8;
import X.C1644110smE;
import X.C1644150smI;
import X.C1644200smN;
import X.C1644440sml;
import X.C1646420spx;
import X.C1646440spz;
import X.C1649350sug;
import X.C17PT;
import X.C20924216nd;
import X.C20936016pX;
import X.C658270Pl8;
import X.C945060aaj;
import X.InterfaceC1429805bx;
import X.InterfaceC1486810ogW;
import X.InterfaceC15980067j;
import X.InterfaceC1640520sgR;
import X.InterfaceC1642330sjM;
import X.InterfaceC1643890sls;
import X.InterfaceC1643940slx;
import X.InterfaceC1644080smB;
import X.InterfaceC1644100smD;
import X.InterfaceC1645700son;
import X.InterfaceC20867216eR;
import X.InterfaceC918970Zue;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS69S0100000_32;
import Y.AConsumerS119S0100000_32;
import Y.AObjectS169S0100000_32;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.model.extension.IMainRoom;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.gift.fastgift.FastGiftViewV3;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.toolbar.RevResKeyEnum;
import com.bytedance.android.livesdk.revenue.toolbar.RevSkinConstants;
import com.bytedance.android.livesdk.revenue.toolbar.RevToolbarButton;
import com.bytedance.android.livesdk.revenue.toolbar.RevToolbarConstants;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.DraweeView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class FastGiftViewV3 extends FrameLayout implements InterfaceC1429805bx {
    public final Disposable A;
    public Disposable B;
    public final FrameLayout.LayoutParams C;
    public final FrameLayout.LayoutParams D;
    public final C1643920slv E;
    public int F;
    public Disposable G;
    public Disposable H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public int f6457J;
    public Map<Integer, View> a;
    public final LifecycleRegistry b;
    public ObjectAnimator c;
    public AnimatorSet d;
    public AnimatorSet e;
    public AnimatorSet f;
    public AnimatorSet g;
    public AnimatorSet h;
    public AnimatorSet i;
    public boolean j;
    public boolean k;
    public Dialog l;

    /* renamed from: m, reason: collision with root package name */
    public PopupGiftDialogFragment f6458m;
    public final FastGiftComboView n;
    public final TextView o;
    public AnimatorSet p;
    public AnimatorSet q;
    public AnimatorSet r;
    public AnimatorSet s;

    /* renamed from: t, reason: collision with root package name */
    public Long f6459t;
    public final int u;
    public boolean v;
    public final FastGiftViewModel w;
    public DataCenter x;
    public IImageModel y;
    public final CompositeDisposable z;

    public final int getFastGiftImageSize() {
        return this.f6457J;
    }

    @Override // X.InterfaceC1429805bx
    public Lifecycle getLifecycleCompat() {
        return this.b;
    }

    public final IGift getGift() {
        return this.w.al1();
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    private final InterfaceC1642330sjM getRoomDataService() {
        InterfaceC15980067j.LJJLIL.getClass();
        return (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
    }

    private final InterfaceC1643890sls getToolbarService() {
        InterfaceC15980067j.LJJLIL.getClass();
        return (InterfaceC1643890sls) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1643890sls.class);
    }

    public final InterfaceC1644100smD getPaidLiveService() {
        InterfaceC15980067j.LJJLIL.getClass();
        return (InterfaceC1644100smD) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1644100smD.class);
    }

    public final void LIZIZ() {
        if (!this.j) {
            return;
        }
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.r;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        AnimatorSet animatorSet3 = this.p;
        if (animatorSet3 != null) {
            animatorSet3.cancel();
        }
        AnimatorSet animatorSet4 = this.q;
        if (animatorSet4 != null) {
            animatorSet4.cancel();
        }
        ((ImageView) LIZ(R.id.z1q)).setVisibility(8);
        this.o.setVisibility(8);
    }

    public final void LJIIIZ() {
        Animatable animatable;
        if (!this.j) {
            return;
        }
        if (!this.H.isDisposed()) {
            this.H.dispose();
        }
        ImageView imageView = (ImageView) LIZ(R.id.iaw);
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        DraweeView draweeView = (DraweeView) LIZ(R.id.ua3);
        if (draweeView != null) {
            draweeView.setVisibility(8);
            DraweeController controller = draweeView.getController();
            if (controller != null && (animatable = controller.getAnimatable()) != null) {
                animatable.stop();
            }
            draweeView.setController(null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.j = true;
        this.b.markState(Lifecycle.State.STARTED);
        LJIIJ(true);
        View viewLIZ = LIZ(R.id.gcv);
        if (viewLIZ != null) {
            viewLIZ.setVisibility(8);
        }
        View viewLIZ2 = LIZ(R.id.iaw);
        if (viewLIZ2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ2, new ACListenerS69S0100000_32(this, 3));
        }
        View viewLIZ3 = LIZ(R.id.ua3);
        if (viewLIZ3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ3, new ACListenerS40S0100000_2(this, 700));
        }
        LiveAccessibilityHelper.LIZ(LIZ(R.id.iaw), getContext().getResources().getString(R.string.__res_0x7f118dd8));
        this.w.hl1();
        this.w.c.observe(this, new AObjectS169S0100000_32(this, 15));
        if (C1644030sm6.LIZ()) {
            this.w.j.observe(this, new AObjectS169S0100000_32(this, 16));
        }
        this.w.d.observe(this, new AObjectS169S0100000_32(this, 17));
        this.w.e.observe(this, new AObjectS169S0100000_32(this, 18));
        this.w.f.observe(this, new AObjectS169S0100000_32(this, 19));
        this.w.h.observe(this, new AObjectS169S0100000_32(this, 20));
        LJIIJJI(this.w.al1());
        Observable observableObserveOn = RxBus.LIZJ().LIZ.ofType(C1643740sld.class).observeOn(RxUtil.LIZ);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        ((InterfaceC918970Zue) observableObserveOn.as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 282), 183));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Long lValueOf;
        this.b.markState(Lifecycle.State.DESTROYED);
        this.j = false;
        FastGiftViewModel fastGiftViewModel = this.w;
        fastGiftViewModel.e.setValue(null);
        fastGiftViewModel.f.setValue(null);
        fastGiftViewModel.d.setValue(null);
        fastGiftViewModel.i.setValue(null);
        fastGiftViewModel.h.setValue(0);
        if (fastGiftViewModel.f6455m != null) {
            fastGiftViewModel.c.setValue(null);
            fastGiftViewModel.f6455m = null;
            IRoom iRoom = fastGiftViewModel.a;
            if (iRoom != null) {
                lValueOf = Long.valueOf(iRoom.getRoomId());
            } else {
                lValueOf = null;
            }
            GiftManagerKt.LJJIIJZLJL(lValueOf);
        }
        fastGiftViewModel.r.clear();
        fastGiftViewModel.s = null;
        if (C1644030sm6.LIZ()) {
            fastGiftViewModel.u = 0L;
            fastGiftViewModel.v = "";
        }
        this.v = false;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1644080smB interfaceC1644080smB = (InterfaceC1644080smB) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1644080smB.class);
        if (interfaceC1644080smB != null) {
            interfaceC1644080smB.ld(this);
        }
        Disposable disposable = this.A;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        this.f6459t = null;
        this.z.clear();
        Disposable disposable2 = this.G;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        LJIIIZ();
        LIZIZ();
        this.F = 0;
        super.onDetachedFromWindow();
    }

    public final void setFastGiftImageSize(int i) {
        this.f6457J = i;
    }

    /* renamed from: com.bytedance.android.livesdk.gift.fastgift.FastGiftViewV3$2, reason: invalid class name */
    /* loaded from: classes13.dex */
    public final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1, Throwable.class, "printStackTrace", "printStackTrace()V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            invoke2(th);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(p0);
        }
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.fas2.FastGiftViewV3", "com_bytedance_android_livesdk_gift_fastgift_FastGiftViewV3_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(DataCenter dataCenter) {
        IRoom room;
        String anchorId;
        boolean zIsFollowing;
        IRoom room2;
        IBaseUser owner;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.x = dataCenter;
        dataCenter.lambda$put$1("data_has_fast_gift", Boolean.FALSE);
        FastGiftViewModel fastGiftViewModel = this.w;
        InterfaceC1642330sjM roomDataService = getRoomDataService();
        if (roomDataService != null) {
            room = roomDataService.k6();
        } else {
            room = null;
        }
        fastGiftViewModel.Yk1(room, dataCenter);
        FastGiftViewModel fastGiftViewModel2 = this.w;
        CompositeDisposable compositeDisposable = fastGiftViewModel2.p;
        C17PT c17pt = (C17PT) C658270Pl8.LIZ(C17PT.class);
        IRoom iRoom = fastGiftViewModel2.a;
        if (iRoom == null || (anchorId = iRoom.getAnchorId()) == null) {
            anchorId = "0";
        }
        compositeDisposable.add(c17pt.followStateChanged(anchorId).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(fastGiftViewModel2, 276), 181)));
        Object obj = dataCenter.get("data_is_portrait", (String) Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        this.k = ((Boolean) obj).booleanValue();
        LJIIJJI(this.w.al1());
        LJIIJ(true);
        InterfaceC1642330sjM roomDataService2 = getRoomDataService();
        if (roomDataService2 != null && (room2 = roomDataService2.k6()) != null && (owner = room2.getOwner()) != null) {
            zIsFollowing = owner.isFollowing();
        } else {
            zIsFollowing = false;
        }
        LJII(true, zIsFollowing);
        ((LiveData) this.w.g.getValue()).observe(this, new AObjectS169S0100000_32(this, 13));
        this.w.i.observe(this, new AObjectS169S0100000_32(this, 14));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIIZZ(final int i) {
        String strLJ;
        Animatable animatable;
        if (!this.j) {
            return;
        }
        if (i != 1) {
            if (i != 2) {
                strLJ = "";
            } else {
                strLJ = C1643510slG.LJ().LJ();
                DraweeView draweeView = (DraweeView) LIZ(R.id.ua3);
                if (draweeView != null) {
                    ViewGroup.LayoutParams layoutParams = draweeView.getLayoutParams();
                    layoutParams.width = (int) UIUtils.dip2Px(draweeView.getContext(), 66.0f);
                    layoutParams.height = (int) UIUtils.dip2Px(draweeView.getContext(), 66.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(draweeView, layoutParams);
                    DraweeController controller = draweeView.getController();
                    if (controller != null && (animatable = controller.getAnimatable()) != null) {
                        animatable.stop();
                    }
                }
            }
        } else {
            GiftManagerKt.LIZ.getClass();
            C1644150smI c1644150smILJIL = GiftManagerKt.LJIL();
            if (c1644150smILJIL == null) {
                return;
            }
            this.w.getClass();
            if (c1644150smILJIL.LJFF > 0) {
                String strValueOf = String.valueOf(Calendar.getInstance().get(6));
                String currentUserId = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId();
                Preference preference = C1649350sug.LJFF;
                KProperty<?>[] kPropertyArr = C1649350sug.LIZ;
                HashMap map = (HashMap) preference.getValue(null, kPropertyArr[4]);
                if (map.containsKey(currentUserId) && Intrinsics.areEqual(map.get(currentUserId), strValueOf)) {
                    return;
                }
                map.put(currentUserId, strValueOf);
                preference.setValue(null, kPropertyArr[4], map);
            }
            IImageModel iImageModel = c1644150smILJIL.LIZ;
            if (iImageModel == null || !iImageModel.isValid()) {
                return;
            } else {
                strLJ = c1644150smILJIL.LIZ.getUrls().get(0);
            }
        }
        ImageView imageView = (ImageView) LIZ(R.id.ua3);
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        DraweeView draweeView2 = (DraweeView) LIZ(R.id.ua3);
        if (draweeView2 != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(strLJ);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0smG
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str, Throwable th) {
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj, Animatable animatable2) {
                    AnimatedDrawable2 animatedDrawable2;
                    ImageView imageView2;
                    if (i == 1 && (imageView2 = (ImageView) this.LIZ(R.id.iaw)) != null) {
                        imageView2.setVisibility(8);
                    }
                    if ((animatable2 instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable2) != null) {
                        final int frameCount = animatedDrawable2.getFrameCount();
                        final int i2 = i;
                        final FastGiftViewV3 fastGiftViewV3 = this;
                        animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.0smK
                            public int a;

                            @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                            public final void onAnimationStart(AnimatedDrawable2 animatedDrawable22) {
                                this.a = -1;
                            }

                            @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                            public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable22, int i3) {
                                ImageView imageView3;
                                int i4 = this.a;
                                if ((i4 != 0 || frameCount > 1) && i4 <= i3) {
                                    this.a = i3;
                                    return;
                                }
                                if (animatedDrawable22 != null) {
                                    animatedDrawable22.stop();
                                }
                                if (i2 == 1 && (imageView3 = (ImageView) fastGiftViewV3.LIZ(R.id.iaw)) != null) {
                                    imageView3.setVisibility(0);
                                }
                                ImageView imageView4 = (ImageView) fastGiftViewV3.LIZ(R.id.ua3);
                                if (imageView4 != null) {
                                    imageView4.setVisibility(8);
                                }
                                DraweeView draweeView3 = (DraweeView) fastGiftViewV3.LIZ(R.id.ua3);
                                if (draweeView3 == null) {
                                    return;
                                }
                                draweeView3.setController(null);
                            }
                        });
                    }
                    if (this.j && animatable2 != null) {
                        animatable2.start();
                    }
                }
            });
            draweeView2.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
    }

    public final void LJIIJ(boolean z) {
        int i;
        IImageModel iImageModel;
        InterfaceC1643940slx activityRoomSkinInfo;
        Map<Integer, IImageModel> mapLIZIZ;
        FastGiftViewModel fastGiftViewModel;
        IRoom iRoom;
        if (C1641000shD.LIZ() && (fastGiftViewModel = this.w) != null && (iRoom = fastGiftViewModel.a) != null && iRoom.isD3Room() && this.w.Zk1()) {
            i = R.drawable.__res_0x7f087222;
        } else if (!C1641370sho.LJ() && C07NY.LIZ.getValue().booleanValue()) {
            i = R.drawable.__res_0x7f086eb1;
        } else {
            i = R.drawable.__res_0x7f086eb0;
        }
        IRoom iRoom2 = this.w.a;
        InterfaceC1643890sls toolbarService = getToolbarService();
        if (toolbarService != null) {
            RevToolbarConstants revToolbarConstants = RevToolbarConstants.BackUpBorder;
            if (iRoom2 != null && toolbarService.M80(revToolbarConstants, iRoom2, C1641980sin.LJIIJ(), RevResKeyEnum.STATIC_ICON)) {
                this.I = true;
                InterfaceC1642330sjM roomDataService = getRoomDataService();
                Disposable disposableSubscribe = null;
                if (roomDataService != null && (activityRoomSkinInfo = roomDataService.getActivityRoomSkinInfo()) != null && (mapLIZIZ = activityRoomSkinInfo.LIZIZ()) != null) {
                    iImageModel = mapLIZIZ.get(Integer.valueOf(RevSkinConstants.BackUpBorder.getValue()));
                } else {
                    iImageModel = null;
                }
                Observable<Bitmap> observableObserveOn = LiveImageUtils.LJIIJ(iImageModel).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                if (observableObserveOn != null) {
                    disposableSubscribe = observableObserveOn.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 286), 183));
                }
                this.G = disposableSubscribe;
                return;
            }
        }
        this.I = false;
        View viewLIZ = LIZ(R.id.iay);
        if (viewLIZ == null) {
            return;
        }
        viewLIZ.setBackgroundResource(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x01a3, code lost:
    
        if (r8 != false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01a5, code lost:
    
        r2.f.postValue(java.lang.Boolean.TRUE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01ac, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01d6, code lost:
    
        if (r8 != false) goto L68;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(int r11) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.fastgift.FastGiftViewV3.LJI(int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Type inference failed for: r1v14, types: [T, com.bytedance.android.live.api.IImageModel, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(final com.bytedance.android.livesdk.gift.model.IGift r15) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.fastgift.FastGiftViewV3.LJIIJJI(com.bytedance.android.livesdk.gift.model.IGift):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(boolean r10, boolean r11) {
        /*
            r9 = this;
            boolean r0 = r9.j
            if (r0 == 0) goto L12
            com.bytedance.android.livesdk.gift.fastgift.FastGiftViewModel r0 = r9.w
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r0.a
            r1 = 1
            r3 = 0
            if (r0 == 0) goto L13
            boolean r0 = r0.isMediaRoom()
            if (r0 != r1) goto L13
        L12:
            return
        L13:
            kotlin.properties.ReadOnlyProperty r2 = X.C1646420spx.LJIILJJIL
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C1646420spx.LIZ
            r0 = 13
            r1 = r1[r0]
            r0 = 0
            java.lang.Object r0 = r2.getValue(r0, r1)
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            r0 = 3
            if (r1 == r0) goto L2d
            r0 = 5
            if (r1 == r0) goto L2d
            return
        L2d:
            if (r10 != 0) goto L35
            if (r11 != 0) goto L83
            r9.LJIIIZ()
            return
        L35:
            if (r11 != 0) goto L83
            X.0slv r0 = r9.E
            long r5 = r0.LIZLLL()
        L3d:
            r9.LJIIIZ()
            com.bytedance.android.livesdk.gift.fastgift.FastGiftViewModel r1 = r9.w
            X.0sjM r0 = r9.getRoomDataService()
            if (r0 == 0) goto L4b
            r0.k6()
        L4b:
            r1.getClass()
            X.0sjM r0 = com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt.LJIIIZ()
            if (r0 == 0) goto L58
            boolean r3 = r0.ys()
        L58:
            java.lang.String r4 = "subscribe(...)"
            if (r3 == 0) goto L8a
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            io.reactivex.Observable r1 = io.reactivex.Observable.timer(r5, r0)
            java.lang.String r0 = "timer(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            io.reactivex.Observable r3 = X.C927060a7h.LIZ(r1)
            kotlin.jvm.internal.ALambdaS916S0100000_32 r2 = new kotlin.jvm.internal.ALambdaS916S0100000_32
            r0 = 283(0x11b, float:3.97E-43)
            r2.<init>(r9, r0)
            Y.AConsumerS119S0100000_32 r1 = new Y.AConsumerS119S0100000_32
            r0 = 183(0xb7, float:2.56E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r3.subscribe(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            r9.H = r0
            return
        L83:
            X.0slv r0 = r9.E
            long r5 = r0.LIZ()
            goto L3d
        L8a:
            com.bytedance.android.live.core.utils.rxutils.ObservableCompat r3 = com.bytedance.android.live.core.utils.rxutils.ObservableCompat.LIZ
            X.0slv r0 = r9.E
            long r7 = r0.LIZIZ()
            r0 = 3000(0xbb8, float:4.204E-42)
            long r1 = (long) r0
            long r1 = r1 + r7
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            r3.getClass()
            io.reactivex.Observable r2 = com.bytedance.android.live.core.utils.rxutils.ObservableCompat.LIZ(r5, r1, r0)
            kotlin.jvm.internal.ALambdaS916S0100000_32 r1 = new kotlin.jvm.internal.ALambdaS916S0100000_32
            r0 = 284(0x11c, float:3.98E-43)
            r1.<init>(r9, r0)
            X.0aCj r0 = new X.0aCj
            r0.<init>(r1)
            io.reactivex.Observable r1 = r2.filter(r0)
            java.lang.String r0 = "filter(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            io.reactivex.Observable r3 = X.C927060a7h.LIZ(r1)
            kotlin.jvm.internal.ALambdaS916S0100000_32 r2 = new kotlin.jvm.internal.ALambdaS916S0100000_32
            r0 = 285(0x11d, float:4.0E-43)
            r2.<init>(r9, r0)
            Y.AConsumerS119S0100000_32 r1 = new Y.AConsumerS119S0100000_32
            r0 = 183(0xb7, float:2.56E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r3.subscribe(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            r9.H = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.fastgift.FastGiftViewV3.LJII(boolean, boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FastGiftViewV3(Context context, AttributeSet attributeSet) {
        Scheduler schedulerMainThread;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.j = true;
        this.u = ((Number) C1644110smE.LJI.getValue(null, C1644110smE.LIZ[5])).intValue();
        this.z = new CompositeDisposable();
        EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed(...)");
        this.H = emptyDisposable;
        this.f6457J = -1;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d422d, this);
        InterfaceC1643890sls toolbarService = getToolbarService();
        if (toolbarService != null) {
            toolbarService.Kb(LIZ(R.id.iay), C1641370sho.LJ());
        }
        InterfaceC1643890sls toolbarService2 = getToolbarService();
        if (toolbarService2 != null) {
            toolbarService2.Kb(LIZ(R.id.gcv), C1641370sho.LJ());
        }
        UIUtils.setLayoutParams(LIZ(R.id.iaw), C1641050shI.LIZIZ(28), C1641050shI.LIZIZ(28));
        UIUtils.setLayoutParams(LIZ(R.id.kog), C1641050shI.LIZIZ(30), C1641050shI.LIZIZ(30));
        ViewGroup.LayoutParams layoutParams = LIZ(R.id.iaw).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        this.C = (FrameLayout.LayoutParams) layoutParams;
        this.D = new FrameLayout.LayoutParams(-1, -1);
        this.w = (FastGiftViewModel) ViewModelProviders.of((FragmentActivity) context).get(FastGiftViewModel.class);
        this.b = new LifecycleRegistry(this);
        this.b.markState(Lifecycle.State.CREATED);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iax);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FastGiftComboView fastGiftComboView = (FastGiftComboView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.n = fastGiftComboView;
        fastGiftComboView.setVisibility(8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ibg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.o = textView;
        textView.setVisibility(8);
        if (C1646440spz.LIZLLL()) {
            this.f6457J = C1641050shI.LIZIZ(28);
        }
        this.E = C1643510slG.LJ();
        Single<Long> singleTimer = Single.timer(3L, TimeUnit.SECONDS);
        Intrinsics.checkNotNullExpressionValue(singleTimer, "timer(...)");
        if (WidgetFrameworkOptHelper.LIZJ()) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            schedulerMainThread = C945060aaj.a;
        } else {
            schedulerMainThread = AndroidSchedulers.mainThread();
        }
        Single<Long> singleObserveOn = singleTimer.observeOn(schedulerMainThread);
        Intrinsics.checkNotNullExpressionValue(singleObserveOn, "observeOn(...)");
        this.A = singleObserveOn.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 280), 183), new AConsumerS119S0100000_32((Function1) AnonymousClass2.INSTANCE, 183));
    }

    public final void LJFF(long j, IRoom iRoom, boolean z) {
        String anchorId;
        String str;
        long jLongValue;
        long jLongValue2;
        C1644200smN c1644200smN;
        Map<String, String> map;
        Long l;
        Long l2;
        Map<String, String> anchorAbMap;
        if (C1644030sm6.LIZ() && !Intrinsics.areEqual(this.w.j.getValue(), Boolean.TRUE)) {
            this.f6459t = Long.valueOf(j);
            return;
        }
        if (iRoom != null && (anchorId = iRoom.getAnchorId()) != null) {
            FastGiftViewModel fastGiftViewModel = this.w;
            if (fastGiftViewModel.u != j || !Intrinsics.areEqual(fastGiftViewModel.v, anchorId)) {
                if (iRoom.isMediaRoom() && !this.w.Zk1()) {
                    return;
                }
                IMainRoom iMainRoom = (IMainRoom) iRoom.castToOrNull(IMainRoom.class);
                if (iMainRoom != null && (anchorAbMap = iMainRoom.getAnchorAbMap()) != null) {
                    str = anchorAbMap.get("gift_hide_tip");
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, "2") && z) {
                    return;
                }
                FastGiftViewModel fastGiftViewModel2 = this.w;
                fastGiftViewModel2.u = j;
                fastGiftViewModel2.v = anchorId;
                DataCenter dataCenter = this.x;
                if (dataCenter != null && (l2 = (Long) dataCenter.get("room_enter_finish_time", (String) (-1L))) != null) {
                    jLongValue = l2.longValue();
                } else {
                    jLongValue = 0;
                }
                DataCenter dataCenter2 = this.x;
                if (dataCenter2 != null && (l = (Long) dataCenter2.get("room_first_frame_time", (String) (-1L))) != null) {
                    jLongValue2 = l.longValue();
                } else {
                    jLongValue2 = 0;
                }
                GiftManagerKt.LIZ.getClass();
                C1644150smI c1644150smILJIL = GiftManagerKt.LJIL();
                C1644050sm8 c1644050sm8 = this.w.f6455m;
                if (j != 0) {
                    HashMap map2 = new HashMap();
                    map2.put("gift_id", String.valueOf(j));
                    if (jLongValue > 1000) {
                        map2.put("enter_time", String.valueOf(System.currentTimeMillis() - jLongValue));
                    } else {
                        map2.put("enter_time", GeckoXAdapter.INVALID_BUCKET_ID);
                    }
                    if (jLongValue2 > 1000) {
                        map2.put("first_frame_time", String.valueOf(System.currentTimeMillis() - jLongValue2));
                    } else {
                        map2.put("first_frame_time", GeckoXAdapter.INVALID_BUCKET_ID);
                    }
                    if (c1644150smILJIL != null && (map = c1644150smILJIL.LJ) != null) {
                        for (Map.Entry<String, String> entry : map.entrySet()) {
                            map2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    map2.put(MiPushMessage.KEY_CONTENT, LiveAudienceAvatarConfig.DEFAULT);
                    if (c1644050sm8 != null && (c1644200smN = c1644050sm8.LIZLLL) != null) {
                        map2.put(MiPushMessage.KEY_CONTENT, "gift_coin_task");
                        String str2 = c1644200smN.LJ;
                        if (str2 == null) {
                            str2 = "";
                        }
                        map2.put("coin_reward_amt", str2);
                    }
                    C1148580fsz c1148580fsz = new C1148580fsz();
                    new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map2);
                    C20936016pX c20936016pX = new C20936016pX();
                    c20936016pX.LIZIZ(LogCommon.ROOM);
                    C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
                    C20924216nd c20924216nd = new C20924216nd(c1611370rvQYP0);
                    c20924216nd.LIZIZ("live_detail");
                    c20924216nd.LIZ.LIZIZ("bottom_tab");
                    c20924216nd.LIZ("live");
                    c20924216nd.LIZJ("other");
                    ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
                    ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                    RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                    ScopeManager.LIZ.getClass();
                    Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                    if (objLJFF != null) {
                        ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("shortcut_gift_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                }
            }
        }
    }

    public final void LJ(IImageModel iImageModel, IGift iGift, long j, Bitmap bitmap, C1644150smI c1644150smI) {
        String describe;
        IRoom iRoom;
        boolean z;
        FrameLayout.LayoutParams layoutParams;
        ImageView imageView;
        IMainRoom iMainRoom;
        Map<String, String> anchorAbMap;
        IMainRoom iMainRoom2;
        Map<String, String> anchorAbMap2;
        if (iImageModel == null) {
            return;
        }
        C1644440sml c1644440sml = this.w.n;
        c1644440sml.LIZ = iImageModel;
        String str = null;
        if (iGift != null) {
            describe = iGift.getName();
        } else {
            describe = null;
        }
        if ((!(!TextUtils.isEmpty(describe)) || describe == null) && (iGift == null || (describe = iGift.getDescribe()) == null)) {
            describe = "";
        }
        c1644440sml.LIZIZ = describe;
        DataCenter dataCenter = this.x;
        if (dataCenter != null) {
            iRoom = (IRoom) dataCenter.get("data_room", (String) null);
        } else {
            iRoom = null;
        }
        if (this.w.Zk1() || (iRoom != null && iRoom.isMediaRoom())) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            if (iRoom != null && (iMainRoom2 = (IMainRoom) iRoom.castToOrNull(IMainRoom.class)) != null && (anchorAbMap2 = iMainRoom2.getAnchorAbMap()) != null) {
                str = anchorAbMap2.get("gift_hide_tip");
            }
            if (Intrinsics.areEqual(str, "2") && !C1644030sm6.LIZIZ()) {
                ((InterfaceC1640520sgR) C658270Pl8.LIZ(InterfaceC1640520sgR.class)).zt0().LJFF(RevToolbarButton.FastGift);
            }
        } else {
            if (iRoom != null && (iMainRoom = (IMainRoom) iRoom.castToOrNull(IMainRoom.class)) != null && (anchorAbMap = iMainRoom.getAnchorAbMap()) != null) {
                str = anchorAbMap.get("gift_hide_tip");
            }
            if (Intrinsics.areEqual(str, "2") && this.w.Zk1() && !C1644030sm6.LIZIZ()) {
                ((InterfaceC1640520sgR) C658270Pl8.LIZ(InterfaceC1640520sgR.class)).zt0().LJ(RevToolbarButton.FastGift);
            }
            if (!C1646420spx.LJFF() && bitmap != null && (imageView = (ImageView) LIZ(R.id.iaw)) != null) {
                imageView.setImageBitmap(bitmap);
            }
            if (c1644150smI != null && c1644150smI.LJFF <= 0) {
                layoutParams = this.D;
            } else {
                layoutParams = this.C;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LIZ(R.id.iaw), layoutParams);
        }
        View viewLIZ = LIZ(R.id.iaw);
        if (viewLIZ != null) {
            viewLIZ.setAlpha(1.0f);
        }
        DataCenter dataCenter2 = this.x;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("data_has_fast_gift", Boolean.TRUE);
        }
        LJFF(j, iRoom, z);
    }
}
