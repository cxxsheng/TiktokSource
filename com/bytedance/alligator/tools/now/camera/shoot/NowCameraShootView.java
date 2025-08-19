package com.bytedance.alligator.tools.now.camera.shoot;

import X.C0XNL;
import X.C1301350jrO;
import X.C1352000lB5;
import X.C1404370mXY;
import X.C1769960w3D;
import X.C1771650w5w;
import X.C1771700w61;
import X.C1771710w62;
import X.C1771790w6A;
import X.C1771850w6G;
import X.C1772090w6e;
import X.C1772220w6r;
import X.C1772870w7u;
import X.C1773020w89;
import X.C1773150w8M;
import X.C383200EtX;
import X.C968003jf;
import X.InterfaceC1771780w69;
import X.InterfaceC1771840w6F;
import X.InterfaceC1772750w7i;
import X.TextureViewSurfaceTextureListenerC643890P7g;
import Y.AConsumerS122S0100000_35;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator;
import com.bytedance.alligator.tools.now.camera.api.INowMomentScrollViewModel;
import com.bytedance.alligator.tools.now.camera.enums.NowCameraFacing;
import com.bytedance.alligator.tools.now.camera.publish.NowPublishViewModel;
import com.bytedance.alligator.tools.now.camera.recorder.NowCameraFlashMode;
import com.bytedance.alligator.tools.now.camera.recorder.NowCameraRecorder;
import com.bytedance.alligator.tools.now.camera.shoot.NowCameraShootView;
import com.bytedance.alligator.tools.now.camera.shoot.album.NewMomentAlbumType;
import com.bytedance.alligator.tools.now.camera.shoot.album.NowCameraAlbumComponent;
import com.bytedance.alligator.tools.now.camera.shoot.beauty.NowCameraBeautyComponent;
import com.bytedance.alligator.tools.now.camera.shoot.filter.NowCameraFilterComponent;
import com.bytedance.alligator.tools.now.camera.shoot.flash.NowCameraFlashComponent;
import com.bytedance.alligator.tools.now.camera.shoot.gesture.NowCameraGestureLayout;
import com.bytedance.alligator.tools.now.camera.shoot.p000switch.NowCameraSwitchComponent;
import com.bytedance.alligator.tools.now.camera.shoot.topright.NewMomentTopRightComponent;
import com.bytedance.alligator.tools.now.camera.shoot.zoom.NowCameraZoomComponent;
import com.bytedance.alligator.tools.now.camera.ui.NowCameraOpenFrameWidget;
import com.bytedance.alligator.tools.now.camera.ui.ShootBottomActionLayout;
import com.bytedance.alligator.tools.now.camera.utils.SystemPermissionUtils;
import com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel;
import com.bytedance.alligator.tools.now.camera.viewmodel.Priority;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.api.model.MomentLandingParams;
import com.ss.android.ugc.aweme.closefriends.api.model.MomentTabState;
import com.ss.android.ugc.aweme.closefriends.api.model.TabIndexChangeEvent;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.RoundedCornerMaskView;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.TouchDelegateFrameLayout;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage;
import com.ss.android.ugc.aweme.services.social.closefriends.NowCameraRatio;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS508S0200000_35;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.ALambdaS972S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes30.dex */
public final class NowCameraShootView extends FrameLayout implements LifecycleOwner, InterfaceC1772750w7i {
    public final Lazy A;
    public final Lazy B;
    public NowCameraBeautyComponent C;
    public NowCameraFilterComponent D;
    public C1771710w62 E;
    public NowCameraAlbumComponent F;
    public InterfaceC1771840w6F G;
    public C1772220w6r H;
    public final Map<Integer, Integer> I;
    public final String a;
    public Fragment b;
    public boolean c;
    public NowShootViewModel d;
    public final NowCameraStageViewModel e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final CoroutineScope j;
    public final CompositeDisposable k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f5246m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final TextView q;
    public final ShootBottomActionLayout r;
    public Animator s;

    /* renamed from: t, reason: collision with root package name */
    public Animator f5247t;
    public AnimatorSet u;
    public Animator v;
    public Animator w;
    public AnimatorSet x;
    public final Lazy y;
    public final Lazy z;

    @Override // X.InterfaceC1772840w7r
    public View getRootContainerView() {
        return this;
    }

    public View getBottomActionView() {
        return this.r.LIZ;
    }

    private final ImageView getBtnSwitch() {
        return (ImageView) this.r.LIZJ.getValue();
    }

    private final NowCameraFlashComponent getFlashComponent() {
        return (NowCameraFlashComponent) this.y.getValue();
    }

    private final ImageView getIvFrameHolder() {
        return (ImageView) this.o.getValue();
    }

    private final C1301350jrO getMomentFloorViewModel() {
        return (C1301350jrO) this.i.getValue();
    }

    private final NowCameraSwitchComponent getSwitchComponent() {
        return (NowCameraSwitchComponent) this.A.getValue();
    }

    private final NowCameraZoomComponent getZoomComponent() {
        return (NowCameraZoomComponent) this.z.getValue();
    }

    @Override // X.InterfaceC1772750w7i
    public View getActiveAlbumIcon() {
        InterfaceC1771780w69 interfaceC1771780w69;
        C1771710w62 c1771710w62 = this.E;
        if (c1771710w62 != null && (interfaceC1771780w69 = c1771710w62.b) != null) {
            return interfaceC1771780w69.getActiveAlbumIcon();
        }
        return null;
    }

    public final C1404370mXY getCameraActivityViewModel() {
        return (C1404370mXY) this.f.getValue();
    }

    public final TouchDelegateFrameLayout getCameraContainer() {
        Object value = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TouchDelegateFrameLayout) value;
    }

    public final NowCameraController getCameraController() {
        NowShootViewModel nowShootViewModel = this.d;
        if (nowShootViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            nowShootViewModel = null;
        }
        return nowShootViewModel.x;
    }

    public final RoundedCornerMaskView getCameraMaskView() {
        return (RoundedCornerMaskView) this.p.getValue();
    }

    public final NowCameraGestureLayout getGestureView() {
        return (NowCameraGestureLayout) this.f5246m.getValue();
    }

    public final FragmentActivity getHostActivity() {
        Fragment fragment = this.b;
        if (fragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hostFragment");
            fragment = null;
        }
        return fragment.getActivity();
    }

    public final FrameLayout getMiddleCameraAreaContainer() {
        return (FrameLayout) this.n.getValue();
    }

    public final NowPublishViewModel getPublishViewModel() {
        return (NowPublishViewModel) this.h.getValue();
    }

    public final C1771650w5w getTopNavigationBarViewModel() {
        return (C1771650w5w) this.g.getValue();
    }

    public final NewMomentTopRightComponent getTopRightComponent() {
        return (NewMomentTopRightComponent) this.B.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CoroutineScopeKt.cancel$default(this.j, null, 1, null);
        this.k.clear();
    }

    private final ImageView getBtnAlbum() {
        return (ImageView) CollectionsKt__CollectionsJVMKt.listOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.r.LIZ, R.id.cob)).get(0);
    }

    public final void LIZLLL() {
        C1404370mXY cameraActivityViewModel = getCameraActivityViewModel();
        if (cameraActivityViewModel != null && cameraActivityViewModel.Yk1()) {
            C1771850w6G.LJII("camera disable");
        } else {
            getTopRightComponent().LIZJ();
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        Fragment fragment = this.b;
        if (fragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hostFragment");
            fragment = null;
        }
        Lifecycle lifecycle = fragment.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        return lifecycle;
    }

    private final ImageView getBtnBeauty() {
        Integer num;
        Activity activity;
        C1771650w5w topNavigationBarViewModel = getTopNavigationBarViewModel();
        if (topNavigationBarViewModel == null || (num = topNavigationBarViewModel.b) == null) {
            return null;
        }
        int iIntValue = num.intValue();
        Context context = getContext();
        if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
            return null;
        }
        return (ImageView) activity.findViewById(iIntValue);
    }

    private final ImageView getBtnFlashLight() {
        Integer num;
        Activity activity;
        C1771650w5w topNavigationBarViewModel = getTopNavigationBarViewModel();
        if (topNavigationBarViewModel == null || (num = topNavigationBarViewModel.a) == null) {
            return null;
        }
        int iIntValue = num.intValue();
        Context context = getContext();
        if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
            return null;
        }
        return (ImageView) activity.findViewById(iIntValue);
    }

    private final ImageView getBtnTopRight() {
        Integer num;
        Activity activity;
        C1771650w5w topNavigationBarViewModel = getTopNavigationBarViewModel();
        if (topNavigationBarViewModel == null || (num = topNavigationBarViewModel.f) == null) {
            return null;
        }
        int iIntValue = num.intValue();
        Context context = getContext();
        if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
            return null;
        }
        return (ImageView) activity.findViewById(iIntValue);
    }

    public final void LJI() {
        MomentTabState curTab;
        C1771710w62 c1771710w62;
        InterfaceC1771780w69 interfaceC1771780w69;
        InterfaceC1771780w69 interfaceC1771780w692;
        NowCameraStageViewModel nowCameraStageViewModel = this.e;
        if (nowCameraStageViewModel != null) {
            TabIndexChangeEvent value = nowCameraStageViewModel.i.getValue();
            if (value != null) {
                curTab = value.getCurTab();
            } else {
                curTab = null;
            }
            if (curTab == MomentTabState.NEW_MOMENT && nowCameraStageViewModel.d == MomentPageStage.SHOOT && (c1771710w62 = this.E) != null && (interfaceC1771780w69 = c1771710w62.b) != null && !interfaceC1771780w69.LIZ()) {
                C1771850w6G.LJII("NowCameraAlbumComponent, has not set image icon");
                C1771710w62 c1771710w622 = this.E;
                if (c1771710w622 != null && (interfaceC1771780w692 = c1771710w622.b) != null) {
                    interfaceC1771780w692.LIZIZ();
                }
            }
        }
    }

    @Override // X.InterfaceC1772750w7i
    public void setNowCameraInterceptor(InterfaceC1771840w6F interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.G = interceptor;
    }

    @Override // X.InterfaceC1772750w7i
    public void setViewBackgroundColor(int i) {
        getCameraMaskView().setColor(i);
    }

    @DebugMetadata(c = "com.bytedance.alligator.tools.now.camera.shoot.NowCameraShootView$1", f = "NowCameraShootView.kt", i = {}, l = {243}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.alligator.tools.now.camera.shoot.NowCameraShootView$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ View $actionView;
        public final /* synthetic */ Context $context;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(View view, Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$actionView = view;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NowCameraShootView.this.new AnonymousClass1(this.$actionView, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow mutableStateFlow = C1773020w89.LJ;
                final NowCameraShootView nowCameraShootView = NowCameraShootView.this;
                final View view = this.$actionView;
                final Context context = this.$context;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0w60
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        Animator animatorLIZIZ;
                        Animator animatorLIZIZ2;
                        NowCameraShootView nowCameraShootView2 = nowCameraShootView;
                        nowCameraShootView2.getClass();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("lizx expand: top start");
                        sb.append(C1773020w89.LIZLLL());
                        sb.append(" end ");
                        sb.append(C1773020w89.LJFF());
                        sb.append(", height start:");
                        sb.append(C1773020w89.LIZJ().height());
                        sb.append(" end ");
                        sb.append(C1773020w89.LJ().height());
                        C1771850w6G.LJII(StringBuilderCache.release(sb));
                        RoundedCornerMaskView cameraMaskView = nowCameraShootView2.getCameraMaskView();
                        Intrinsics.checkNotNullExpressionValue(cameraMaskView, "<get-cameraMaskView>(...)");
                        float fLIZ = C1773020w89.LIZ();
                        int iLIZLLL = C1773020w89.LIZLLL();
                        int iLJFF = C1773020w89.LJFF();
                        FrameLayout middleCameraAreaContainer = nowCameraShootView2.getMiddleCameraAreaContainer();
                        Intrinsics.checkNotNullExpressionValue(middleCameraAreaContainer, "<get-middleCameraAreaContainer>(...)");
                        int iHeight = C1773020w89.LIZJ().height();
                        int iHeight2 = C1773020w89.LJ().height();
                        int iWidth = C1773020w89.LIZJ().width();
                        int iWidth2 = C1773020w89.LJ().width();
                        int i2 = C1773020w89.LIZJ().left;
                        int i3 = C1773020w89.LJ().left;
                        int iLIZIZ = C1773020w89.LIZIZ();
                        CameraLayoutCalculator cameraLayoutCalculator = C1773020w89.LIZ;
                        CameraLayoutCalculator cameraLayoutCalculator2 = null;
                        if (cameraLayoutCalculator == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("delegate");
                            cameraLayoutCalculator = null;
                        }
                        nowCameraShootView2.s = C1101204Ch.LIZ(fLIZ, iLIZLLL, iLJFF, i2, i3, iWidth, iWidth2, iHeight, iHeight2, iLIZIZ, cameraLayoutCalculator.LJFF(), middleCameraAreaContainer, cameraMaskView);
                        TextView textView = nowCameraShootView2.q;
                        if (textView != null) {
                            CameraLayoutCalculator cameraLayoutCalculator3 = C1773020w89.LIZ;
                            if (cameraLayoutCalculator3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                                cameraLayoutCalculator3 = null;
                            }
                            animatorLIZIZ = C1101204Ch.LIZIZ(cameraLayoutCalculator3.LIZ(), C1773020w89.LJI(), textView);
                        } else {
                            animatorLIZIZ = null;
                        }
                        nowCameraShootView2.f5247t = animatorLIZIZ;
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(nowCameraShootView2.s, nowCameraShootView2.f5247t);
                        nowCameraShootView2.u = animatorSet;
                        RoundedCornerMaskView cameraMaskView2 = nowCameraShootView2.getCameraMaskView();
                        Intrinsics.checkNotNullExpressionValue(cameraMaskView2, "<get-cameraMaskView>(...)");
                        float fLIZ2 = C1773020w89.LIZ();
                        int iLJFF2 = C1773020w89.LJFF();
                        int iLIZLLL2 = C1773020w89.LIZLLL();
                        FrameLayout middleCameraAreaContainer2 = nowCameraShootView2.getMiddleCameraAreaContainer();
                        Intrinsics.checkNotNullExpressionValue(middleCameraAreaContainer2, "<get-middleCameraAreaContainer>(...)");
                        int iHeight3 = C1773020w89.LJ().height();
                        int iHeight4 = C1773020w89.LIZJ().height();
                        int iWidth3 = C1773020w89.LJ().width();
                        int iWidth4 = C1773020w89.LIZJ().width();
                        int i4 = C1773020w89.LJ().left;
                        int i5 = C1773020w89.LIZJ().left;
                        CameraLayoutCalculator cameraLayoutCalculator4 = C1773020w89.LIZ;
                        if (cameraLayoutCalculator4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("delegate");
                            cameraLayoutCalculator4 = null;
                        }
                        nowCameraShootView2.v = C1101204Ch.LIZ(fLIZ2, iLJFF2, iLIZLLL2, i4, i5, iWidth3, iWidth4, iHeight3, iHeight4, cameraLayoutCalculator4.LJFF(), C1773020w89.LIZIZ(), middleCameraAreaContainer2, cameraMaskView2);
                        TextView textView2 = nowCameraShootView2.q;
                        if (textView2 != null) {
                            int iLJI = C1773020w89.LJI();
                            CameraLayoutCalculator cameraLayoutCalculator5 = C1773020w89.LIZ;
                            if (cameraLayoutCalculator5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                                cameraLayoutCalculator5 = null;
                            }
                            animatorLIZIZ2 = C1101204Ch.LIZIZ(iLJI, cameraLayoutCalculator5.LIZ(), textView2);
                        } else {
                            animatorLIZIZ2 = null;
                        }
                        nowCameraShootView2.w = animatorLIZIZ2;
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        animatorSet2.playTogether(nowCameraShootView2.v, nowCameraShootView2.w);
                        nowCameraShootView2.x = animatorSet2;
                        View actionView = view;
                        Intrinsics.checkNotNullParameter(actionView, "actionView");
                        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
                        if (layoutParams != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            CameraLayoutCalculator cameraLayoutCalculator6 = C1773020w89.LIZ;
                            if (cameraLayoutCalculator6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                                cameraLayoutCalculator6 = null;
                            }
                            marginLayoutParams.bottomMargin = cameraLayoutCalculator6.getRecordButtonBottomMargin();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(actionView, marginLayoutParams);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("shoot view init block launch camera cur: ");
                            sb2.append(C1770870w4g.LIZIZ);
                            C1771850w6G.LJII(StringBuilderCache.release(sb2));
                            NowCameraRatio nowCameraRatio = C1770870w4g.LIZIZ;
                            C1773020w89.LJIIIZ(nowCameraShootView.getCameraContainer(), nowCameraRatio);
                            int i6 = C1770120w3T.LIZ[nowCameraRatio.ordinal()];
                            if (i6 != 1) {
                                if (i6 == 2) {
                                    nowCameraShootView.getCameraMaskView().setMaskWidth(C1773020w89.LJ().left);
                                    RoundedCornerMaskView cameraMaskView3 = nowCameraShootView.getCameraMaskView();
                                    int iLJFF3 = C1773020w89.LJFF();
                                    CameraLayoutCalculator cameraLayoutCalculator7 = C1773020w89.LIZ;
                                    if (cameraLayoutCalculator7 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("delegate");
                                        cameraLayoutCalculator7 = null;
                                    }
                                    int iLJFF4 = cameraLayoutCalculator7.LJFF();
                                    cameraMaskView3.a = C1773020w89.LIZ();
                                    cameraMaskView3.b = iLJFF3;
                                    cameraMaskView3.c = iLJFF4;
                                    cameraMaskView3.invalidate();
                                } else {
                                    throw new NoWhenBranchMatchedException();
                                }
                            } else {
                                nowCameraShootView.getCameraMaskView().setMaskWidth(C1773020w89.LIZJ().left);
                                RoundedCornerMaskView cameraMaskView4 = nowCameraShootView.getCameraMaskView();
                                int iLIZLLL3 = C1773020w89.LIZLLL();
                                int iLIZIZ2 = C1773020w89.LIZIZ();
                                cameraMaskView4.a = C1773020w89.LIZ();
                                cameraMaskView4.b = iLIZLLL3;
                                cameraMaskView4.c = iLIZIZ2;
                                cameraMaskView4.invalidate();
                            }
                            TextView textView3 = nowCameraShootView.q;
                            if (textView3 != null) {
                                ViewGroup.LayoutParams layoutParams2 = textView3.getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                                if (nowCameraRatio == NowCameraRatio.Four2Three) {
                                    marginLayoutParams2.bottomMargin = C1773020w89.LJI();
                                } else {
                                    CameraLayoutCalculator cameraLayoutCalculator8 = C1773020w89.LIZ;
                                    if (cameraLayoutCalculator8 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("delegate");
                                    } else {
                                        cameraLayoutCalculator2 = cameraLayoutCalculator8;
                                    }
                                    marginLayoutParams2.bottomMargin = cameraLayoutCalculator2.LIZ();
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, marginLayoutParams2);
                            }
                            C1773020w89.LJIIIZ(nowCameraShootView.getGestureView(), nowCameraRatio);
                            C1773020w89.LJIIIZ(nowCameraShootView.getMiddleCameraAreaContainer(), nowCameraRatio);
                            View view2 = (View) nowCameraShootView.r.LIZJ.getValue();
                            if (view2 != null) {
                                view2.setBackground(C08G9.LIZ(R.color.__res_0x7f060158, context));
                            }
                            List<View> listListOf = CollectionsKt__CollectionsJVMKt.listOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(nowCameraShootView.r.LIZ, R.id.cob));
                            Context context2 = context;
                            for (View view3 : listListOf) {
                                if (view3 != null) {
                                    view3.setBackground(C08G9.LIZ(R.color.__res_0x7f060158, context2));
                                }
                            }
                            return Unit.INSTANCE;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }
                };
                this.label = 1;
                if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    public final void LJFF(boolean z) {
        this.c = !z;
        TextView textView = this.q;
        if (textView != null) {
            boolean z2 = false;
            if (z) {
                NowShootViewModel nowShootViewModel = this.d;
                if (nowShootViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    nowShootViewModel = null;
                }
                NowCameraFacing facing = nowShootViewModel.bl1();
                Intrinsics.checkNotNullParameter(facing, "facing");
                if (facing.isBack() && (!((ArrayList) nowShootViewModel.d).isEmpty())) {
                    z2 = true;
                }
            }
            C1772870w7u.LJIILIIL(textView, z2);
        }
    }

    public final void LJII(boolean z) {
        View viewLIZIZ;
        if (!z && (viewLIZIZ = this.r.LIZIZ()) != null) {
            viewLIZIZ.setAlpha(1.0f);
        }
        LJIIIZ(this, z, this, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.cf_), Integer.valueOf(R.id._3_t_res_0x7f0ac428)}));
        TransmitHandler transmitHandler = C968003jf.LIZ;
        C968003jf.LIZIZ(!z, this.r);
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
                CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.sho34.NowCameraShootView", "com_bytedance_alligator_tools_now_camera_shoot_NowCameraShootView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(Function0<Unit> reopenAlbumOrClickedPublishCallback) {
        MomentPageStage momentPageStage;
        MomentPageStage momentPageStage2;
        ImageView btnAlbum;
        NowSourceType nowSourceType;
        C1771710w62 c1771710w62;
        C1772090w6e c1772090w6e;
        InterfaceC1771780w69 interfaceC1771780w69;
        Intrinsics.checkNotNullParameter(reopenAlbumOrClickedPublishCallback, "reopenAlbumOrClickedPublishCallback");
        NowCameraStageViewModel nowCameraStageViewModel = this.e;
        Fragment fragment = null;
        if (nowCameraStageViewModel != null) {
            momentPageStage = nowCameraStageViewModel.e;
        } else {
            momentPageStage = null;
        }
        MomentPageStage momentPageStage3 = MomentPageStage.SHOOT;
        if (momentPageStage != momentPageStage3) {
            if (nowCameraStageViewModel != null) {
                momentPageStage2 = nowCameraStageViewModel.d;
            } else {
                momentPageStage2 = null;
            }
            if (momentPageStage2 == momentPageStage3 && (btnAlbum = getBtnAlbum()) != null && C1772870w7u.LJFF(btnAlbum)) {
                C1771710w62 c1771710w622 = this.E;
                if (c1771710w622 != null && (interfaceC1771780w69 = c1771710w622.b) != null) {
                    interfaceC1771780w69.LIZIZ();
                }
                NowPublishViewModel publishViewModel = getPublishViewModel();
                if (publishViewModel != null && (c1772090w6e = publishViewModel.f) != null) {
                    nowSourceType = c1772090w6e.LIZJ;
                } else {
                    nowSourceType = null;
                }
                if (nowSourceType == NowSourceType.UploadPicture) {
                    reopenAlbumOrClickedPublishCallback.invoke();
                    NowPublishViewModel publishViewModel2 = getPublishViewModel();
                    if (publishViewModel2 != null && !publishViewModel2.i && (c1771710w62 = this.E) != null) {
                        Context context = getContext();
                        Fragment fragment2 = this.b;
                        if (fragment2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("hostFragment");
                        } else {
                            fragment = fragment2;
                        }
                        InterfaceC1771780w69 interfaceC1771780w692 = c1771710w62.b;
                        if (interfaceC1771780w692 != null) {
                            interfaceC1771780w692.LIZJ(context, fragment, false);
                        }
                    }
                }
            }
        }
    }

    public final void LIZIZ(String str) {
        NowCameraFlashMode nowCameraFlashModeLJIIJ;
        Object next;
        NowCameraRecorder nowCameraRecorder;
        NowCameraRecorder nowCameraRecorder2;
        Observable<NowCameraFacing> observableLIZ;
        Disposable disposableSubscribe;
        int i;
        int i2;
        Iterator<T> it = C1772870w7u.LIZIZ(getCameraContainer()).iterator();
        while (true) {
            nowCameraFlashModeLJIIJ = null;
            if (it.hasNext()) {
                next = it.next();
                if (((View) next).getId() == R.id.c0__res_0x7f0a17da) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NowShootViewModel nowShootViewModel = this.d;
        if (nowShootViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            nowShootViewModel = null;
        }
        NowCameraController nowCameraController = nowShootViewModel.x;
        if (nowCameraController != null && nowCameraController.b != null && next != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("camera already init, skip, ");
            sb.append(str);
            C1771850w6G.LJII(StringBuilderCache.release(sb));
            return;
        }
        ImageView btnSwitch = getBtnSwitch();
        if (btnSwitch != null) {
            btnSwitch.setEnabled(true);
        }
        C1404370mXY cameraActivityViewModel = getCameraActivityViewModel();
        if (cameraActivityViewModel != null && cameraActivityViewModel.Yk1()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("camera already disable, skip init, ");
            sb2.append(str);
            C1771850w6G.LJII(StringBuilderCache.release(sb2));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("shoot page init camera, ");
        sb3.append(str);
        C1771850w6G.LJII(StringBuilderCache.release(sb3));
        NowShootViewModel nowShootViewModel2 = this.d;
        if (nowShootViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            nowShootViewModel2 = null;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        nowShootViewModel2.fl1(context, this);
        if (this.D == null) {
            NowShootViewModel nowShootViewModel3 = this.d;
            if (nowShootViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                nowShootViewModel3 = null;
            }
            NowCameraFilterComponent nowCameraFilterComponent = new NowCameraFilterComponent(this, nowShootViewModel3, this.k, this.j);
            this.D = nowCameraFilterComponent;
            NowCameraGestureLayout gestureView = getGestureView();
            Intrinsics.checkNotNullExpressionValue(gestureView, "<get-gestureView>(...)");
            nowCameraFilterComponent.LIZ(gestureView);
        }
        NowCameraBeautyComponent nowCameraBeautyComponent = this.C;
        if (nowCameraBeautyComponent != null) {
            nowCameraBeautyComponent.LIZJ();
        }
        SystemClock.elapsedRealtime();
        NowCameraGestureLayout gestureView2 = getGestureView();
        Intrinsics.checkNotNullExpressionValue(gestureView2, "<get-gestureView>(...)");
        NowShootViewModel nowShootViewModel4 = this.d;
        if (nowShootViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            nowShootViewModel4 = null;
        }
        NowCameraController nowCameraController2 = nowShootViewModel4.x;
        if (nowCameraController2 != null) {
            nowCameraRecorder = nowCameraController2.b;
        } else {
            nowCameraRecorder = null;
        }
        getGestureView().setOnSingleTap(new ALambdaS919S0100000_35(new C1773150w8M(gestureView2, nowCameraRecorder), 53));
        getGestureView().setOnDoubleTap(new ALambdaS866S0100000_35(this, 59));
        getGestureView().setOnScale((NowCameraShootView$initCameraGesture$3) new Function2<Float, Float, Boolean>() { // from class: com.bytedance.alligator.tools.now.camera.shoot.NowCameraShootView$initCameraGesture$3
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Boolean invoke(Float f, Float f2) {
                f.floatValue();
                f2.floatValue();
                return Boolean.FALSE;
            }
        });
        getGestureView().setOnFling((NowCameraShootView$initCameraGesture$4) new Function4<MotionEvent, MotionEvent, Float, Float, Boolean>() { // from class: com.bytedance.alligator.tools.now.camera.shoot.NowCameraShootView$initCameraGesture$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Boolean invoke(MotionEvent motionEvent, MotionEvent motionEvent2, Float f, Float f2) {
                f.floatValue();
                f2.floatValue();
                Intrinsics.checkNotNullParameter(motionEvent, "<unused var>");
                Intrinsics.checkNotNullParameter(motionEvent2, "<unused var>");
                return Boolean.FALSE;
            }
        });
        getGestureView().setOnTouchEvent(AFLambdaS384S0000000_26.get$arr$(2));
        getZoomComponent().LIZIZ();
        getFlashComponent().LIZIZ();
        getSwitchComponent().LIZIZ();
        getTopRightComponent().LIZJ();
        NowCameraController cameraController = getCameraController();
        if (cameraController == null) {
            return;
        }
        NowShootViewModel nowShootViewModel5 = this.d;
        if (nowShootViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            nowShootViewModel5 = null;
        }
        NowPublishViewModel publishViewModel = getPublishViewModel();
        ALambdaS866S0100000_35 aLambdaS866S0100000_35 = new ALambdaS866S0100000_35(this, 58);
        InterfaceC1771840w6F interfaceC1771840w6F = this.G;
        if (interfaceC1771840w6F == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nowCameraInterceptor");
            interfaceC1771840w6F = null;
        }
        C1771700w61 c1771700w61 = new C1771700w61(this, nowShootViewModel5, cameraController, publishViewModel, aLambdaS866S0100000_35, new NowCameraShootView$initCamera$cameraLifeManager$2(interfaceC1771840w6F));
        NowCameraStageViewModel nowCameraStageViewModel = this.e;
        C1771850w6G.LJII("NowCameraLifeManager bind");
        c1771700w61.h = nowCameraStageViewModel;
        c1771700w61.b.y = true;
        c1771700w61.a.getLifecycle().addObserver(c1771700w61);
        if (nowCameraStageViewModel != null) {
            nowCameraStageViewModel.Zk1(c1771700w61.a, Priority.NORMAL, new ALambdaS508S0200000_35(c1771700w61, nowCameraStageViewModel, 8));
        }
        TouchDelegateFrameLayout cameraContainer = getCameraContainer();
        final ALambdaS919S0100000_35 aLambdaS919S0100000_35 = new ALambdaS919S0100000_35(this, 51);
        final ALambdaS972S0100000_35 aLambdaS972S0100000_35 = new ALambdaS972S0100000_35(this, 0);
        final ALambdaS866S0100000_35 aLambdaS866S0100000_352 = new ALambdaS866S0100000_35(this, 57);
        TextureView textureView = new TextureView(cameraContainer.getContext());
        textureView.setId(R.id.c0__res_0x7f0a17da);
        SceneContextHookUtil.setViewInvokePoint(textureView, "com.bytedance.alligator.tools.now.camera.shoot.NowCameraShootView.addCameraPreviewView()");
        textureView.setOpaque(false);
        textureView.setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC643890P7g() { // from class: X.0P7f
            @Override // X.TextureViewSurfaceTextureListenerC643890P7g, android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                aLambdaS866S0100000_352.invoke();
                return false;
            }

            @Override // X.TextureViewSurfaceTextureListenerC643890P7g, android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i3, int i4) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                aLambdaS919S0100000_35.invoke(new Surface(surface));
                aLambdaS972S0100000_35.invoke(Integer.valueOf(i3), Integer.valueOf(i4));
            }

            @Override // X.TextureViewSurfaceTextureListenerC643890P7g, android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i3, int i4) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                aLambdaS972S0100000_35.invoke(Integer.valueOf(i3), Integer.valueOf(i4));
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(cameraContainer);
        cameraContainer.addView(textureView, new FrameLayout.LayoutParams(-1, -1));
        cameraController.a.a = getIvFrameHolder();
        NowShootViewModel nowShootViewModel6 = this.d;
        if (nowShootViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            nowShootViewModel6 = null;
        }
        cameraController.LJII(nowShootViewModel6.q.getValue(), true, true);
        ImageView btnFlashLight = getBtnFlashLight();
        if (btnFlashLight != null) {
            Context context2 = getContext();
            NowCameraRecorder nowCameraRecorder3 = cameraController.b;
            if (nowCameraRecorder3 != null) {
                nowCameraFlashModeLJIIJ = nowCameraRecorder3.LJIIJ();
            }
            if (nowCameraFlashModeLJIIJ == NowCameraFlashMode.Off) {
                i2 = R.string.__res_0x7f112370;
            } else {
                i2 = R.string.__res_0x7f112375;
            }
            btnFlashLight.setContentDescription(context2.getString(i2));
        }
        ImageView btnSwitch2 = getBtnSwitch();
        if (btnSwitch2 != null) {
            Context context3 = getContext();
            if (cameraController.LJFF()) {
                i = R.string.__res_0x7f1123a4;
            } else {
                i = R.string.__res_0x7f1123a3;
            }
            btnSwitch2.setContentDescription(context3.getString(i));
        }
        NowCameraController cameraController2 = getCameraController();
        if (cameraController2 != null && (nowCameraRecorder2 = cameraController2.b) != null && (observableLIZ = nowCameraRecorder2.LIZ()) != null && (disposableSubscribe = observableLIZ.subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this, 52), 1))) != null) {
            this.k.add(disposableSubscribe);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NowCameraShootView(Context context, String str) {
        FragmentActivity fragmentActivity;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = str;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        this.e = C1771790w6A.LIZ(fragmentActivity);
        this.f = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new ALambdaS866S0100000_35(context, 53));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(context, 63));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(context, 62));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(context, 5));
        CoroutineScope coroutineScopeMainScope = CoroutineScopeKt.MainScope();
        this.j = coroutineScopeMainScope;
        this.k = new CompositeDisposable();
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 54));
        this.f5246m = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 56));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 61));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 60));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 55));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS560S0200000_35(context, this, 5));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS560S0200000_35(context, this, 8));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS560S0200000_35(context, this, 6));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS560S0200000_35(context, this, 7));
        View.inflate(context, R.layout.__res_0x7f0d203a, this);
        this.q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1x1_res_0x7f0ab588);
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y_x_res_0x7f0aa4ea);
        View viewInflate = (viewStub == null || (viewInflate = viewStub.inflate()) == null) ? this : viewInflate;
        ShootBottomActionLayout shootBottomActionLayout = new ShootBottomActionLayout(viewInflate);
        this.r = shootBottomActionLayout;
        BuildersKt__Builders_commonKt.launch$default(coroutineScopeMainScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass1(viewInflate, context, null), 2, null);
        View viewLIZIZ = shootBottomActionLayout.LIZIZ();
        if (viewLIZIZ != null) {
            C1772870w7u.LJI(viewLIZIZ, new ALambdaS919S0100000_35(this, 50));
        }
        this.I = new LinkedHashMap();
    }

    public final void LJ(Fragment fragment, C1772220w6r c1772220w6r) {
        MomentPageStage momentPageStage;
        MomentLandingParams momentLandingParams;
        MutableLiveData<Pair<INowMomentScrollViewModel.FloorType, INowMomentScrollViewModel.FloorType>> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        NowCameraRecorder nowCameraRecorder;
        PublishSubject<C1769960w3D> publishSubject;
        Observable<C1769960w3D> observableObserveOn;
        Disposable disposableSubscribe;
        MutableLiveData<TabIndexChangeEvent> mutableLiveData3;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = fragment;
        this.H = c1772220w6r;
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.d = C1352000lB5.LIZ(fragmentActivityRequireActivity);
        boolean zLIZLLL = SystemPermissionUtils.LIZLLL();
        LJFF(zLIZLLL);
        if (SystemPermissionUtils.LIZLLL()) {
            new NowCameraOpenFrameWidget(this, getIvFrameHolder()).LIZ();
        }
        NowCameraStageViewModel nowCameraStageViewModel = this.e;
        if (nowCameraStageViewModel != null) {
            nowCameraStageViewModel.Zk1(this, Priority.NORMAL, new ALambdaS919S0100000_35(this, 55));
        }
        NowCameraStageViewModel nowCameraStageViewModel2 = this.e;
        if (nowCameraStageViewModel2 != null && (mutableLiveData3 = nowCameraStageViewModel2.i) != null) {
            mutableLiveData3.observe(this, new C383200EtX(new ALambdaS919S0100000_35(this, 56)));
        }
        NowShootViewModel nowShootViewModel = this.d;
        NowShootViewModel nowShootViewModel2 = null;
        if (nowShootViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            nowShootViewModel = null;
        }
        Observable<Unit> observableHide = nowShootViewModel.D.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        Disposable disposableSubscribe2 = observableHide.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this, 57), 1));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        this.k.add(disposableSubscribe2);
        NowShootViewModel nowShootViewModel3 = this.d;
        if (nowShootViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            nowShootViewModel3 = null;
        }
        NowCameraController nowCameraController = nowShootViewModel3.x;
        if (nowCameraController != null && (nowCameraRecorder = nowCameraController.b) != null && (publishSubject = nowCameraRecorder.LJIJI) != null) {
            final AFLambdaS393S0000000_35 aFLambdaS393S0000000_35 = AFLambdaS393S0000000_35.get$arr$(7);
            Observable<C1769960w3D> observableFilter = publishSubject.filter(new Predicate(aFLambdaS393S0000000_35) { // from class: X.0w6C
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS393S0000000_35, "function");
                    this.a = aFLambdaS393S0000000_35;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            });
            if (observableFilter != null && (observableObserveOn = observableFilter.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this, 58), 1))) != null) {
                this.k.add(disposableSubscribe);
            }
        }
        C1404370mXY cameraActivityViewModel = getCameraActivityViewModel();
        if (cameraActivityViewModel != null && (mutableLiveData2 = cameraActivityViewModel.a) != null) {
            mutableLiveData2.observe(this, new C383200EtX(new ALambdaS919S0100000_35(this, 59)));
        }
        NowShootViewModel nowShootViewModel4 = this.d;
        if (nowShootViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            nowShootViewModel4 = null;
        }
        ((LiveData) nowShootViewModel4.E.getValue()).observe(this, new C383200EtX(new ALambdaS919S0100000_35(this, 60)));
        BuildersKt__Builders_commonKt.launch$default(this.j, null, null, new NowCameraShootView$initObservers$8(this, null), 3, null);
        NowShootViewModel nowShootViewModel5 = this.d;
        if (nowShootViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            nowShootViewModel5 = null;
        }
        nowShootViewModel5.f5248J.observe(this, new C383200EtX(new ALambdaS919S0100000_35(this, 62)));
        C1301350jrO momentFloorViewModel = getMomentFloorViewModel();
        if (momentFloorViewModel != null && (mutableLiveData = momentFloorViewModel.a) != null) {
            mutableLiveData.observe(this, new C383200EtX(new ALambdaS919S0100000_35(this, 54)));
        }
        ImageView btnBeauty = getBtnBeauty();
        if (this.C == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            NowShootViewModel nowShootViewModel6 = this.d;
            if (nowShootViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                nowShootViewModel6 = null;
            }
            NowCameraBeautyComponent nowCameraBeautyComponent = new NowCameraBeautyComponent(context, nowShootViewModel6, this.j, this.k);
            this.C = nowCameraBeautyComponent;
            nowCameraBeautyComponent.LJI = btnBeauty;
            if (btnBeauty != null) {
                btnBeauty.setImageResource(R.drawable.__res_0x7f085728);
            }
        }
        if (this.E == null) {
            this.E = new C1771710w62(this);
        }
        ImageView btnAlbum = getBtnAlbum();
        if (this.F == null && btnAlbum != null) {
            NowShootViewModel nowShootViewModel7 = this.d;
            if (nowShootViewModel7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                nowShootViewModel7 = null;
            }
            NowCameraAlbumComponent nowCameraAlbumComponent = new NowCameraAlbumComponent(nowShootViewModel7, this.a);
            this.F = nowCameraAlbumComponent;
            Context context2 = getContext();
            Fragment fragment2 = this.b;
            if (fragment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("hostFragment");
                fragment2 = null;
            }
            nowCameraAlbumComponent.LIZLLL(btnAlbum, context2, fragment2);
            C1771710w62 c1771710w62 = this.E;
            if (c1771710w62 != null) {
                NewMomentAlbumType newMomentAlbumType = NewMomentAlbumType.NORMAL_ALBUM;
                NowCameraAlbumComponent nowCameraAlbumComponent2 = this.F;
                Intrinsics.checkNotNull(nowCameraAlbumComponent2);
                c1771710w62.LIZ(newMomentAlbumType, nowCameraAlbumComponent2);
            }
            C1771710w62 c1771710w622 = this.E;
            if (c1771710w622 != null) {
                c1771710w622.LIZIZ(NewMomentAlbumType.NORMAL_ALBUM);
            }
        }
        NowCameraSwitchComponent switchComponent = getSwitchComponent();
        ImageView btnSwitch = getBtnSwitch();
        TextView textView = this.q;
        switchComponent.LJ = btnSwitch;
        switchComponent.LJFF = textView;
        if (btnSwitch != null) {
            btnSwitch.setImageResource(R.drawable.__res_0x7f081d42);
        }
        getTopRightComponent().LJI = getBtnTopRight();
        NowCameraFlashComponent flashComponent = getFlashComponent();
        ImageView btnFlashLight = getBtnFlashLight();
        flashComponent.LJFF = false;
        flashComponent.LJ = btnFlashLight;
        if (btnFlashLight != null) {
            btnFlashLight.setImageResource(R.drawable.__res_0x7f085729);
        }
        getZoomComponent().LJ = this.q;
        NowCameraZoomComponent zoomComponent = getZoomComponent();
        NowCameraStageViewModel nowCameraStageViewModel3 = this.e;
        zoomComponent.LJFF = nowCameraStageViewModel3;
        if (zLIZLLL) {
            if (nowCameraStageViewModel3 != null) {
                momentPageStage = nowCameraStageViewModel3.d;
            } else {
                momentPageStage = null;
            }
            if (momentPageStage == MomentPageStage.SHOOT && nowCameraStageViewModel3 != null && (momentLandingParams = nowCameraStageViewModel3.n) != null && momentLandingParams.LIZ != MomentTabState.NOTES_MOMENT) {
                LIZIZ("default landing camera");
                return;
            }
        }
        ImageView btnFlashLight2 = getBtnFlashLight();
        if (btnFlashLight2 != null) {
            btnFlashLight2.setClickable(true);
            btnFlashLight2.setContentDescription(getContext().getString(R.string.__res_0x7f112374));
        }
        ImageView btnSwitch2 = getBtnSwitch();
        if (btnSwitch2 != null) {
            btnSwitch2.setClickable(true);
            btnSwitch2.setEnabled(false);
            btnSwitch2.setContentDescription(getContext().getString(R.string.__res_0x7f1123a5));
        }
        ImageView btnBeauty2 = getBtnBeauty();
        if (btnBeauty2 != null) {
            btnBeauty2.setClickable(true);
            btnBeauty2.setContentDescription(getContext().getString(R.string.__res_0x7f112351));
        }
        View viewLIZIZ = this.r.LIZIZ();
        if (viewLIZIZ != null) {
            viewLIZIZ.setEnabled(false);
        }
        C1771850w6G.LJIIIZ("shoot page, init but delay open camera");
        NowShootViewModel nowShootViewModel8 = this.d;
        if (nowShootViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            nowShootViewModel2 = nowShootViewModel8;
        }
        nowShootViewModel2.j.setValue(Boolean.FALSE);
    }

    public static final void LJIIIIZZ(View view, boolean z, NowCameraShootView nowCameraShootView) {
        if (z) {
            if (view.getVisibility() == 0) {
                nowCameraShootView.I.put(Integer.valueOf(view.getId()), 0);
                C1772870w7u.LIZLLL(view);
                return;
            }
            return;
        }
        Object obj = ((LinkedHashMap) nowCameraShootView.I).get(Integer.valueOf(view.getId()));
        if (obj == null) {
            obj = 8;
        }
        if (((Number) obj).intValue() != 0) {
            return;
        }
        C1772870w7u.LJIIL(view);
    }

    public static final boolean LJIIIZ(ViewGroup viewGroup, boolean z, NowCameraShootView nowCameraShootView, List<Integer> list) {
        boolean z2 = true;
        for (View view : C1772870w7u.LIZIZ(viewGroup)) {
            if (!list.contains(Integer.valueOf(view.getId()))) {
                if (view instanceof NowCameraGestureLayout) {
                    LJIIIIZZ(view, z, nowCameraShootView);
                } else if (!(view instanceof ViewGroup) || LJIIIZ((ViewGroup) view, z, nowCameraShootView, list)) {
                    LJIIIIZZ(view, z, nowCameraShootView);
                }
            }
            z2 = false;
        }
        if (z2) {
            LJIIIIZZ(viewGroup, z, nowCameraShootView);
        }
        return z2;
    }
}
