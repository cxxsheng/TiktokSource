package com.bytedance.alligator.tools.now.camera;

import X.C0BCK;
import X.C0GU1;
import X.C0T32;
import X.C0T33;
import X.C0T34;
import X.C0T36;
import X.C1352030lB8;
import X.C1372520liB;
import X.C1403420mW1;
import X.C1771850w6G;
import X.C1771950w6Q;
import X.C1772220w6r;
import X.C1772360w75;
import X.C1772430w7C;
import X.C1772480w7H;
import X.C1772630w7W;
import X.C1772690w7c;
import X.C1772870w7u;
import X.C1773020w89;
import X.C1795780wir;
import X.C505930Jm0;
import X.C505950Jm2;
import X.C730390SeA;
import X.C968003jf;
import X.InterfaceC1372570liG;
import X.InterfaceC1385270m2k;
import X.InterfaceC1771840w6F;
import X.InterfaceC1772820w7p;
import X.InterfaceC1772840w7r;
import X.InterfaceC1775460wC5;
import Y.ATListenerS641S0100000_35;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import bytedance.util.BdFileUtils;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator;
import com.bytedance.alligator.tools.now.camera.publish.NowCameraPublishView;
import com.bytedance.alligator.tools.now.camera.publish.NowPublishViewModel;
import com.bytedance.alligator.tools.now.camera.recorder.NowAudioPageEvent;
import com.bytedance.alligator.tools.now.camera.shoot.NowCameraShootView;
import com.bytedance.alligator.tools.now.camera.shoot.NowShootViewModel;
import com.bytedance.alligator.tools.now.camera.shoot.NowSourceType;
import com.bytedance.alligator.tools.now.camera.shoot.permission.SystemPermissionComponent;
import com.bytedance.alligator.tools.now.camera.shoot.permission.ViewShape;
import com.bytedance.alligator.tools.now.camera.ui.ScrollableLinearLayout;
import com.bytedance.alligator.tools.now.camera.ui.TabHost;
import com.bytedance.alligator.tools.now.camera.utils.CloseSaveLocalUtils;
import com.bytedance.alligator.tools.now.camera.utils.NowCameraAndroidSettings;
import com.bytedance.alligator.tools.now.camera.utils.SystemPermissionUtils;
import com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel;
import com.bytedance.alligator.tools.now.camera.viewmodel.Priority;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.api.model.MomentDownloadPicConfigModel;
import com.ss.android.ugc.aweme.closefriends.api.model.MomentDownloadPicTextConfigModel;
import com.ss.android.ugc.aweme.closefriends.api.model.MomentLandingParams;
import com.ss.android.ugc.aweme.closefriends.api.model.MomentTabState;
import com.ss.android.ugc.aweme.closefriends.api.model.NotesMomentTab;
import com.ss.android.ugc.aweme.closefriends.api.model.NotesMomentTabChangedEvent;
import com.ss.android.ugc.aweme.closefriends.api.model.TabIndexChangeEvent;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.RoundedFrameLayout;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.TouchDelegateFrameLayout;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.familiar.aggregation.story.service.IStoryFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentStageChangeEvent;
import com.ss.android.ugc.aweme.services.social.closefriends.NowCameraRatio;
import com.ss.android.ugc.aweme.services.social.closefriends.NowRecordConfig;
import com.ss.android.ugc.aweme.story.StoryFeedPageParam;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.editor.preview.PreviewPanelViewModel;
import io.reactivex.disposables.CompositeDisposable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS309S0300000_35;
import kotlin.jvm.internal.ALambdaS508S0200000_35;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public final class NowCameraFragment extends Fragment implements IMomentCameraFragment, SceneInterface {
    public static final /* synthetic */ int z = 0;
    public TouchDelegateFrameLayout q;
    public NowCameraPublishView r;
    public NowCameraShootView s;

    /* renamed from: t, reason: collision with root package name */
    public SystemPermissionComponent f5233t;
    public ViewGroup u;
    public C1772220w6r v;
    public Function0<Unit> y;
    public final NowRecordConfig c = new NowRecordConfig();
    public final NowCameraFragment d = this;
    public Function1<? super MomentStageChangeEvent, Unit> e = AFLambdaS393S0000000_35.get$arr$(0);
    public InterfaceC1771840w6F f = new InterfaceC1771840w6F() { // from class: X.0w7j
        @Override // X.InterfaceC1771840w6F
        public final void LIZ() {
        }

        @Override // X.InterfaceC1771840w6F
        public final void LIZIZ() {
        }
    };
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 8));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 23));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 7));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 25));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 3));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f5232m = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 12));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 2));
    public final CompositeDisposable o = new CompositeDisposable();
    public final CoroutineScope p = CoroutineScopeKt.MainScope();
    public int w = 1;
    public final Lazy x = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(16));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/alligator/tools/now/camera/NowCameraFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "NowCameraFragment";
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment
    public final Fragment getFragment() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment
    public final void nav2DefaultTab() {
        C1772220w6r c1772220w6r = this.v;
        if (c1772220w6r != null) {
            c1772220w6r.LIZJ();
        }
    }

    public final C1352030lB8 vV() {
        return (C1352030lB8) this.h.getValue();
    }

    public final NowPublishViewModel wV() {
        return (NowPublishViewModel) this.j.getValue();
    }

    public final NowShootViewModel xV() {
        return (NowShootViewModel) this.k.getValue();
    }

    public final NowCameraStageViewModel zV() {
        return (NowCameraStageViewModel) this.g.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment
    public final void updatePermissionStatusIfNeed() {
        NowCameraPublishView nowCameraPublishView;
        NowPublishViewModel nowPublishViewModelWV = wV();
        if (nowPublishViewModelWV != null && nowPublishViewModelWV.f != null && (nowCameraPublishView = this.r) != null) {
            nowCameraPublishView.LJJIII(null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        Function0<Unit> function0;
        super.onDestroyView();
        if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL() && (function0 = this.y) != null) {
            ((IStoryFeedService) this.x.getValue()).LJ(function0);
        }
        this.o.clear();
        CoroutineScopeKt.cancel$default(this.p, null, 1, null);
    }

    public final void BV() {
        NowCameraShootView nowCameraShootView;
        if (this.s != null) {
            return;
        }
        String str = C1771950w6Q.LIZ;
        System.currentTimeMillis();
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.s = new NowCameraShootView(contextRequireContext, this.c.getEnterFrom());
        uV();
        NowCameraShootView nowCameraShootView2 = this.s;
        if (nowCameraShootView2 != null) {
            nowCameraShootView2.setNowCameraInterceptor(this.f);
        }
        NowCameraShootView nowCameraShootView3 = this.s;
        if (nowCameraShootView3 != null) {
            nowCameraShootView3.LJ(this, this.v);
        }
        TouchDelegateFrameLayout touchDelegateFrameLayout = this.q;
        if (touchDelegateFrameLayout != null && (nowCameraShootView = this.s) != null) {
            nowCameraShootView.getRootContainerView();
            touchDelegateFrameLayout.addView(nowCameraShootView, layoutParams);
        }
        AV(4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment
    public final boolean dealBackPressed() {
        MomentPageStage momentPageStage;
        MutableLiveData mutableLiveData;
        NotesMomentTabChangedEvent notesMomentTabChangedEvent;
        NowCameraStageViewModel nowCameraStageViewModelZV = zV();
        NotesMomentTab curTab = null;
        if (nowCameraStageViewModelZV != null && (momentPageStage = nowCameraStageViewModelZV.d) != null) {
            int i = C1403420mW1.LIZ[momentPageStage.ordinal()];
            if (i != 1) {
                if (i != 2 && i == 3) {
                    NowCameraStageViewModel nowCameraStageViewModelZV2 = zV();
                    if (nowCameraStageViewModelZV2 != null && (mutableLiveData = nowCameraStageViewModelZV2.k) != null && (notesMomentTabChangedEvent = (NotesMomentTabChangedEvent) mutableLiveData.getValue()) != null) {
                        curTab = notesMomentTabChangedEvent.getCurTab();
                    }
                    if (curTab == NotesMomentTab.AUDIO && xV().f5248J.getValue() == NowAudioPageEvent.PUBLISH) {
                        NowCameraPublishView nowCameraPublishView = this.r;
                        if (nowCameraPublishView != null) {
                            nowCameraPublishView.LJIIL();
                        }
                    } else {
                        return false;
                    }
                } else {
                    return false;
                }
            } else if (wV() != null) {
                C1352030lB8 c1352030lB8VV = vV();
                if (c1352030lB8VV != null && c1352030lB8VV.a) {
                    C1771850w6G.LJII("click back on publish page, translating");
                    return true;
                }
                C1795780wir.LIZ().LJIIIIZZ().LJIJI();
                NowCameraPublishView nowCameraPublishView2 = this.r;
                if (nowCameraPublishView2 != null) {
                    nowCameraPublishView2.LJIIL();
                    return true;
                }
            } else {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        MomentPageStage momentPageStage;
        NowCameraStageViewModel nowCameraStageViewModelZV;
        super.onResume();
        String str = C1771950w6Q.LIZ;
        if (C1771950w6Q.LIZJ) {
            System.currentTimeMillis();
        }
        NowCameraStageViewModel nowCameraStageViewModelZV2 = zV();
        if (nowCameraStageViewModelZV2 != null) {
            momentPageStage = nowCameraStageViewModelZV2.d;
        } else {
            momentPageStage = null;
        }
        if (momentPageStage == MomentPageStage.ALBUM && !xV().y && (nowCameraStageViewModelZV = zV()) != null) {
            nowCameraStageViewModelZV.bl1();
        }
        try {
            SystemPermissionComponent systemPermissionComponent = this.f5233t;
            if (systemPermissionComponent != null) {
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                systemPermissionComponent.LIZIZ(fragmentActivityRequireActivity);
            }
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.now3", "ores3", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            C1771850w6G.LIZLLL("NowCameraFragment", "NowCameraFragment onResume IllegalAccessException", e);
        }
        if (this.w == 3) {
            updatePermissionStatusIfNeed();
        }
    }

    public final void uV() {
        final View view;
        if (this.f5233t == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        NowCameraShootView nowCameraShootView = this.s;
        if (nowCameraShootView != null) {
            arrayList.add(TuplesKt.to(new NowCameraFragment$addPermissionViews$viewToShapeList$1$1$1(nowCameraShootView), ViewShape.Rectangle));
        }
        final SystemPermissionComponent systemPermissionComponent = this.f5233t;
        if (systemPermissionComponent != null) {
            ((ArrayList) systemPermissionComponent.LJFF).clear();
            ((ArrayList) systemPermissionComponent.LJFF).addAll(arrayList);
            if (!((ArrayList) systemPermissionComponent.LJFF).isEmpty() && (view = systemPermissionComponent.LJII) != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0DZ2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
                            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.eraseColor(0);
                            canvas.drawColor(ResourcesCompat.getColor(view.getContext().getResources(), R.color.__res_0x7f0616c5, null));
                            SystemPermissionComponent systemPermissionComponent2 = systemPermissionComponent;
                            for (Pair<Function0<View>, ViewShape> pair : systemPermissionComponent2.LJFF) {
                                Function0<View> first = pair.getFirst();
                                ViewShape second = pair.getSecond();
                                View viewInvoke = first.invoke();
                                if (viewInvoke != null && viewInvoke.getVisibility() != 8) {
                                    int i = C0DZ3.LIZ[second.ordinal()];
                                    if (i != 1) {
                                        if (i == 2) {
                                            float f = 12;
                                            canvas.drawRoundRect(new RectF(systemPermissionComponent2.LIZJ(viewInvoke)), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), systemPermissionComponent2.LJI);
                                        } else {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    } else {
                                        RectF rectF = new RectF(systemPermissionComponent2.LIZJ(viewInvoke));
                                        canvas.drawCircle(rectF.centerX(), rectF.centerY(), RangesKt___RangesKt.coerceAtMost(viewInvoke.getWidth(), viewInvoke.getHeight()) / 2.0f, systemPermissionComponent2.LJI);
                                    }
                                }
                            }
                            view.setBackground(new BitmapDrawable(view.getContext().getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.sho34.per.SystemPermissionComponent$refreshExemptView$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        } catch (OutOfMemoryError e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.all1.t.now.cam1.sho34.per.SystemPermissionComponent$refreshExemptView$1$1", "ru", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment
    public final void attachTabHost(ViewGroup viewGroup) {
        this.u = viewGroup;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment
    public final void setViewBackgroundColor(int i) {
        NowCameraShootView nowCameraShootView;
        if (this.w == 1 && (nowCameraShootView = this.s) != null) {
            nowCameraShootView.setViewBackgroundColor(i);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C1771850w6G.LJII("camera page create");
        Keva keva = C1772360w75.LIZ;
        C1772360w75.LIZ.storeBoolean("save_local_with_frame", !MomentService.INSTANCE.LJFF());
    }

    public final void AV(int i) {
        NowCameraPublishView nowCameraPublishView;
        if (this.r != null) {
            return;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.r = new NowCameraPublishView(contextRequireContext);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        NowCameraPublishView nowCameraPublishView2 = this.r;
        if (nowCameraPublishView2 != null) {
            nowCameraPublishView2.setNowCameraInterceptor(this.f);
        }
        NowCameraPublishView nowCameraPublishView3 = this.r;
        if (nowCameraPublishView3 != null) {
            nowCameraPublishView3.LJII(this, this.u);
        }
        TouchDelegateFrameLayout touchDelegateFrameLayout = this.q;
        if (touchDelegateFrameLayout != null && (nowCameraPublishView = this.r) != null) {
            nowCameraPublishView.getRootContainerView();
            nowCameraPublishView.setVisibility(i);
            touchDelegateFrameLayout.addView(nowCameraPublishView, layoutParams);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        CameraLayoutCalculator cameraLayoutCalculator = C1773020w89.LIZ;
        AFLambdaS327S0000000_29 calculatorProvider = AFLambdaS327S0000000_29.get$arr$(15);
        Intrinsics.checkNotNullParameter(calculatorProvider, "calculatorProvider");
        if (C1773020w89.LIZ == null) {
            C1773020w89.LIZ = (CameraLayoutCalculator) calculatorProvider.invoke();
            C1771850w6G.LJIIJ("NowCameraLayoutHelper", "delegate is not initialized");
        }
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment
    public final void setCameraViewAlpha(float f) {
        InterfaceC1772840w7r interfaceC1772840w7r;
        View view;
        int i = 0;
        if (this.w == 1) {
            interfaceC1772840w7r = this.s;
        } else {
            interfaceC1772840w7r = this.r;
        }
        if (interfaceC1772840w7r != null) {
            interfaceC1772840w7r.getRootContainerView().setAlpha(f);
            View rootContainerView = interfaceC1772840w7r.getRootContainerView();
            if (f <= 0.0f) {
                i = 4;
            }
            rootContainerView.setVisibility(i);
        }
        SystemPermissionComponent systemPermissionComponent = this.f5233t;
        if (systemPermissionComponent != null && (view = systemPermissionComponent.LJII) != null) {
            view.setAlpha(f);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        int iWidth;
        int iHeight;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        if (Build.VERSION.SDK_INT >= 30) {
            Rect bounds = fragmentActivityRequireActivity.getWindowManager().getCurrentWindowMetrics().getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
            iWidth = bounds.width();
            iHeight = bounds.height();
        } else {
            iWidth = fragmentActivityRequireActivity.getResources().getDisplayMetrics().widthPixels;
            iHeight = fragmentActivityRequireActivity.getResources().getDisplayMetrics().heightPixels;
        }
        C1773020w89.LJII(fragmentActivityRequireActivity, iWidth, iHeight, false);
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment
    public final void setCameraSwitch(boolean z2) {
        MomentPageStage momentPageStage;
        MomentPageStage momentPageStage2;
        NowCameraStageViewModel nowCameraStageViewModelZV;
        MomentPageStage momentPageStage3;
        MomentPageStage momentPageStage4 = null;
        if (z2) {
            int i = this.w;
            if (i == 1) {
                C1771850w6G.LJII("setCameraSwitch, isInShootMode");
                momentPageStage = MomentPageStage.SHOOT;
            } else if (i == 4) {
                momentPageStage = MomentPageStage.NOTES_PUBLISH;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setCameraSwitch, else, ");
                NowCameraStageViewModel nowCameraStageViewModelZV2 = zV();
                if (nowCameraStageViewModelZV2 != null) {
                    momentPageStage3 = nowCameraStageViewModelZV2.d;
                } else {
                    momentPageStage3 = null;
                }
                sb.append(momentPageStage3);
                C1771850w6G.LJII(StringBuilderCache.release(sb));
                momentPageStage = MomentPageStage.PUBLISH;
            }
        } else {
            momentPageStage = MomentPageStage.CONSUME;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("set camera fragment visible:");
        sb2.append(z2);
        sb2.append(", stage:");
        NowCameraStageViewModel nowCameraStageViewModelZV3 = zV();
        if (nowCameraStageViewModelZV3 != null) {
            momentPageStage2 = nowCameraStageViewModelZV3.d;
        } else {
            momentPageStage2 = null;
        }
        sb2.append(momentPageStage2);
        sb2.append(" -> ");
        sb2.append(momentPageStage);
        C1771850w6G.LJII(StringBuilderCache.release(sb2));
        NowCameraStageViewModel nowCameraStageViewModelZV4 = zV();
        if (nowCameraStageViewModelZV4 != null) {
            momentPageStage4 = nowCameraStageViewModelZV4.d;
        }
        if (momentPageStage4 != momentPageStage && (nowCameraStageViewModelZV = zV()) != null) {
            nowCameraStageViewModelZV.onStageChange(momentPageStage);
        }
    }

    public final void CV(FragmentActivity fragmentActivity) throws Throwable {
        FrameLayout frameLayout;
        int i;
        boolean z2;
        boolean z3;
        if (this.u == null) {
            return;
        }
        ALambdaS508S0200000_35 aLambdaS508S0200000_35 = new ALambdaS508S0200000_35(C1795780wir.LIZ().LJIIIIZZ(), this, 0);
        C1772630w7W c1772630w7W = new C1772630w7W();
        aLambdaS508S0200000_35.invoke(c1772630w7W);
        NowCameraStageViewModel nowCameraStageViewModelZV = zV();
        ViewGroup viewGroup = this.u;
        if (nowCameraStageViewModelZV != null) {
            if (((ArrayList) c1772630w7W.LIZ).size() > 1) {
                final C1772220w6r c1772220w6r = new C1772220w6r(fragmentActivity, c1772630w7W, nowCameraStageViewModelZV);
                this.v = c1772220w6r;
                if (!c1772220w6r.LJIIIIZZ) {
                    c1772220w6r.LJIIIIZZ = true;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("rootView is null? : ");
                    if (viewGroup == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    sb.append(z2);
                    C1771850w6G.LIZ("husiri", StringBuilderCache.release(sb));
                    if (viewGroup != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c1772220w6r.LIZ), R.layout.__res_0x7f0d203c, viewGroup, true);
                        FrameLayout frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.b_g_res_0x7f0a12ff);
                        c1772220w6r.LJFF = frameLayout2;
                        if (frameLayout2 != null) {
                            frameLayout2.setZ(1000.0f);
                        }
                        TabHost tabHost = (TabHost) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.b_f_res_0x7f0a12fe);
                        c1772220w6r.LJ = tabHost;
                        if (tabHost != null) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tabHost, R.id.container);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                            c1772220w6r.LJI = (ScrollableLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tabHost, R.id.b_j_res_0x7f0a1302);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                            c1772220w6r.LJII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("tabContainer is null? : ");
                            if (c1772220w6r.LJI == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            sb2.append(z3);
                            C1771850w6G.LIZ("husiri", StringBuilderCache.release(sb2));
                            FrameLayout frameLayout3 = c1772220w6r.LJFF;
                            if (frameLayout3 != null) {
                                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout3, new ATListenerS641S0100000_35(c1772220w6r, 2));
                            }
                            CameraLayoutCalculator cameraLayoutCalculator = C1773020w89.LIZ;
                            FrameLayout frameLayout4 = c1772220w6r.LJFF;
                            if (frameLayout4 != null) {
                                ViewGroup.LayoutParams layoutParams = frameLayout4.getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                CameraLayoutCalculator cameraLayoutCalculator2 = C1773020w89.LIZ;
                                if (cameraLayoutCalculator2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("delegate");
                                    cameraLayoutCalculator2 = null;
                                }
                                marginLayoutParams.bottomMargin = cameraLayoutCalculator2.getTabHostBottomMargin();
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout4, marginLayoutParams);
                            }
                            View view = c1772220w6r.LJII;
                            if (view == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("selectedBg");
                                view = null;
                            }
                            view.setBackground(ContextCompat.getDrawable(c1772220w6r.LIZ, R.drawable.__res_0x7f080725));
                            View view2 = c1772220w6r.LJII;
                            if (view2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("selectedBg");
                                view2 = null;
                            }
                            view2.setVisibility(0);
                            ScrollableLinearLayout scrollableLinearLayout = c1772220w6r.LJI;
                            if (scrollableLinearLayout == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
                                scrollableLinearLayout = null;
                            }
                            Boolean bool = Boolean.TRUE;
                            scrollableLinearLayout.b = bool;
                            TabHost tabHost2 = c1772220w6r.LJ;
                            if (tabHost2 != null) {
                                tabHost2.z = true;
                                tabHost2.setAdjustLayout(bool);
                                tabHost2.setTabTextSize(13);
                                tabHost2.setSelectedTextColor(R.color.TextReverse);
                                tabHost2.setNormalTextColor(R.color.ConstTextInverse);
                                tabHost2.i.add(new TabHost.OnTabIndexChangedListener() { // from class: X.0w6u
                                    @Override // com.bytedance.alligator.tools.now.camera.ui.TabHost.OnTabIndexChangedListener
                                    public final /* synthetic */ boolean blockSelected(int i2, int i3) {
                                        return TabHost.OnTabIndexChangedListener.CC.$default$blockSelected(this, i2, i3);
                                    }

                                    @Override // com.bytedance.alligator.tools.now.camera.ui.TabHost.OnTabIndexChangedListener
                                    public final void LIZ(int i2, int i3, int i4, boolean z4) {
                                        C0BCK c0bck;
                                        TextView textView;
                                        TabHost tabHost3;
                                        MomentTabState momentTabStateLIZIZ = c1772220w6r.LIZIZ(i3);
                                        MomentTabState momentTabStateLIZIZ2 = c1772220w6r.LIZIZ(i2);
                                        NowCameraStageViewModel nowCameraStageViewModel = c1772220w6r.LIZLLL;
                                        TabIndexChangeEvent tabIndexChangeEvent = new TabIndexChangeEvent(momentTabStateLIZIZ2, momentTabStateLIZIZ, z4, i4);
                                        nowCameraStageViewModel.getClass();
                                        nowCameraStageViewModel.i.setValue(tabIndexChangeEvent);
                                        C1772220w6r c1772220w6r2 = c1772220w6r;
                                        ScrollableLinearLayout scrollableLinearLayout2 = c1772220w6r2.LJI;
                                        if (scrollableLinearLayout2 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
                                            scrollableLinearLayout2 = null;
                                        }
                                        int childCount = scrollableLinearLayout2.getChildCount();
                                        for (int i5 = 0; i5 < childCount; i5++) {
                                            ScrollableLinearLayout scrollableLinearLayout3 = c1772220w6r2.LJI;
                                            if (scrollableLinearLayout3 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
                                                scrollableLinearLayout3 = null;
                                            }
                                            View childAt = scrollableLinearLayout3.getChildAt(i5);
                                            if ((childAt instanceof C0BCK) && (c0bck = (C0BCK) childAt) != null && (textView = c0bck.getTextView()) != null && (tabHost3 = c1772220w6r2.LJ) != null && i5 == tabHost3.getCurrentIndex()) {
                                                ThreadExtensionKt.postOnUIThread(0L, new ALambdaS560S0200000_35(c1772220w6r2, textView, 11));
                                            }
                                        }
                                    }
                                });
                                tabHost2.j.add(new InterfaceC1772820w7p() { // from class: X.0w7a
                                    @Override // X.InterfaceC1772820w7p
                                    public final boolean intercept() {
                                        MomentPageStage momentPageStage = c1772220w6r.LIZLLL.d;
                                        if (momentPageStage != MomentPageStage.ALBUM && momentPageStage != MomentPageStage.PUBLISH) {
                                            return false;
                                        }
                                        return true;
                                    }
                                });
                                tabHost2.setTabHostGestureListener(new InterfaceC1775460wC5() { // from class: X.0w6w
                                    @Override // X.InterfaceC1775460wC5
                                    public final void LJIILJJIL() {
                                    }

                                    @Override // X.InterfaceC1775460wC5
                                    public final void LJIILIIL(MotionEvent motionEvent) {
                                        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
                                        ScrollableLinearLayout scrollableLinearLayout2 = c1772220w6r.LJI;
                                        if (scrollableLinearLayout2 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
                                            scrollableLinearLayout2 = null;
                                        }
                                        int childCount = scrollableLinearLayout2.getChildCount();
                                        for (int i2 = 0; i2 < childCount; i2++) {
                                            ScrollableLinearLayout scrollableLinearLayout3 = c1772220w6r.LJI;
                                            if (scrollableLinearLayout3 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
                                                scrollableLinearLayout3 = null;
                                            }
                                            View childAt = scrollableLinearLayout3.getChildAt(i2);
                                            if ((childAt instanceof C0BCK) && childAt != null) {
                                                childAt.setAlpha(1.0f);
                                            }
                                        }
                                    }

                                    @Override // X.InterfaceC1775460wC5
                                    public final void onMove(MotionEvent motionEvent) {
                                        C0BCK c0bck;
                                        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
                                        ScrollableLinearLayout scrollableLinearLayout2 = c1772220w6r.LJI;
                                        if (scrollableLinearLayout2 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
                                            scrollableLinearLayout2 = null;
                                        }
                                        int childCount = scrollableLinearLayout2.getChildCount();
                                        for (int i2 = 0; i2 < childCount; i2++) {
                                            ScrollableLinearLayout scrollableLinearLayout3 = c1772220w6r.LJI;
                                            if (scrollableLinearLayout3 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
                                                scrollableLinearLayout3 = null;
                                            }
                                            View childAt = scrollableLinearLayout3.getChildAt(i2);
                                            if ((childAt instanceof C0BCK) && (c0bck = (C0BCK) childAt) != null && c0bck.getTextView() != null) {
                                                View view3 = c1772220w6r.LJII;
                                                if (view3 == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("selectedBg");
                                                    view3 = null;
                                                }
                                                view3.getWidth();
                                            }
                                        }
                                    }
                                });
                            }
                            Iterator it = ((ArrayList) c1772220w6r.LIZJ.LIZIZ).iterator();
                            int i2 = 0;
                            while (it.hasNext()) {
                                Object next = it.next();
                                int i3 = i2 + 1;
                                if (i2 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                C1772480w7H c1772480w7H = (C1772480w7H) next;
                                C0BCK c0bck = new C0BCK(c1772220w6r.LIZ, 0);
                                c0bck.setText(c1772480w7H.LIZ);
                                c0bck.setTag(c1772480w7H.LIZIZ.getTag());
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0bck, new ViewGroup.LayoutParams(-2, -1));
                                ScrollableLinearLayout scrollableLinearLayout2 = c1772220w6r.LJI;
                                if (scrollableLinearLayout2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tabContainer");
                                    scrollableLinearLayout2 = null;
                                }
                                scrollableLinearLayout2.addView(c0bck, i2);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("addTab index: ");
                                sb3.append(i2);
                                sb3.append(", text: ");
                                sb3.append(c1772480w7H.LIZ);
                                C1771850w6G.LIZ("husiri", StringBuilderCache.release(sb3));
                                i2 = i3;
                            }
                            c1772220w6r.LIZJ();
                        }
                    }
                }
                C1772220w6r c1772220w6r2 = this.v;
                if (c1772220w6r2 != null && (frameLayout = c1772220w6r2.LJFF) != null) {
                    frameLayout.setAccessibilityTraversalBefore(R.id.y_x_res_0x7f0aa4ea);
                    if (this.f5233t == null) {
                        i = R.id._1x1_res_0x7f0ab588;
                    } else {
                        i = R.id.cm7;
                    }
                    frameLayout.setAccessibilityTraversalAfter(i);
                    return;
                }
                return;
            }
            MomentTabState momentTabState = MomentTabState.NEW_MOMENT;
            nowCameraStageViewModelZV.i.setValue(new TabIndexChangeEvent(momentTabState, momentTabState, false, 0));
        }
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [X.0T33] */
    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(final View view, Bundle bundle) throws Throwable {
        NowCameraShootView nowCameraShootView;
        MomentLandingParams momentLandingParams;
        StoryFeedPageParam storyFeedPageParam;
        MutableLiveData mutableLiveData;
        MutableLiveData<TabIndexChangeEvent> mutableLiveData2;
        MutableLiveData<MomentStageChangeEvent> mutableLiveData3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        NowCameraAndroidSettings.LIZ.getClass();
        boolean z2 = false;
        boolean z3 = true;
        if (!NowCameraAndroidSettings.LIZ().LIZ() && C1772690w7c.LIZ()) {
            NowShootViewModel nowShootViewModelXV = xV();
            NowRecordConfig nowRecordConfig = this.c;
            nowShootViewModelXV.getClass();
            Intrinsics.checkNotNullParameter(nowRecordConfig, "<set-?>");
            nowShootViewModelXV.c = nowRecordConfig;
            NowCameraStageViewModel nowCameraStageViewModelZV = zV();
            if (nowCameraStageViewModelZV != null) {
                nowCameraStageViewModelZV.Zk1(this, Priority.HIGHEST, new ALambdaS919S0100000_35(this, 0));
            }
            NowCameraStageViewModel nowCameraStageViewModelZV2 = zV();
            if (nowCameraStageViewModelZV2 != null) {
                nowCameraStageViewModelZV2.al1(this, Priority.HIGHEST, new ALambdaS919S0100000_35(this, 1));
            }
            NowCameraStageViewModel nowCameraStageViewModelZV3 = zV();
            if (nowCameraStageViewModelZV3 != null && (mutableLiveData3 = nowCameraStageViewModelZV3.g) != null) {
                mutableLiveData3.observe(this, new C505930Jm0(new ALambdaS919S0100000_35(this, 2)));
            }
            NowCameraStageViewModel nowCameraStageViewModelZV4 = zV();
            if (nowCameraStageViewModelZV4 != null && (mutableLiveData2 = nowCameraStageViewModelZV4.i) != null) {
                mutableLiveData2.observe(this, new C505930Jm0(new ALambdaS919S0100000_35(this, 3)));
            }
            NowCameraStageViewModel nowCameraStageViewModelZV5 = zV();
            if (nowCameraStageViewModelZV5 != null && (mutableLiveData = nowCameraStageViewModelZV5.k) != null) {
                mutableLiveData.observe(this, new C505930Jm0(new ALambdaS919S0100000_35(this, 4)));
            }
            xV().f5250t.observe(this, new C505930Jm0(new ALambdaS919S0100000_35(this, 5)));
            xV().H.observe(this, new C505930Jm0(new ALambdaS919S0100000_35(this, 6)));
            String textFontName = null;
            BuildersKt__Builders_commonKt.launch$default(this.p, null, null, new NowCameraFragment$initObservers$8(this, null), 3, null);
            if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL()) {
                ((IStoryFeedService) this.x.getValue()).LIZIZ();
                MomentService momentService = MomentService.INSTANCE;
                momentService.LJJIIJZLJL();
                Activity activityLIZLLL = momentService.LIZLLL();
                MomentFeedPageParam momentFeedPageParamLJII = momentService.LJII();
                if (momentFeedPageParamLJII != null && (storyFeedPageParam = momentFeedPageParamLJII.getStoryFeedPageParam()) != null) {
                    storyFeedPageParam.setAnimType(1);
                }
                ALambdaS303S0300000_29 aLambdaS303S0300000_29 = new ALambdaS303S0300000_29(this, activityLIZLLL, momentFeedPageParamLJII, 1);
                this.y = aLambdaS303S0300000_29;
                ((IStoryFeedService) this.x.getValue()).LIZ(aLambdaS303S0300000_29);
            }
            TouchDelegateFrameLayout touchDelegateFrameLayout = (TouchDelegateFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rmz);
            this.q = touchDelegateFrameLayout;
            if (touchDelegateFrameLayout != null) {
                touchDelegateFrameLayout.setOnInterceptTouchDelegate(new ALambdaS913S0100000_29(this, 11));
            }
            FragmentActivity activity = getActivity();
            if (activity != null) {
                C1795780wir.LIZ().getCommonService().LIZLLL(activity);
                C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
                ?? r1 = new C0T34() { // from class: X.0T33
                    @Override // X.C0T34
                    public final void LIZ(C1371380lgL c1371380lgL, boolean z4, Exception exc) {
                    }
                };
                C1795780wir.LIZ().LJIIIIZZ().LJIL();
                C0T32 c0t32 = new C0T32((C0T33) r1, z3, 1 == true ? 1 : 0);
                InterfaceC1385270m2k commonService = C1795780wir.LIZ().getCommonService();
                Context applicationContext = activity.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                C0GU1 c0gu1CreateFontEffectPlatform = commonService.createFontEffectPlatform(applicationContext);
                c0t36LJIIIIZZ.LJIIIZ = c0t32;
                c0t36LJIIIIZZ.LJIIIIZZ = c0gu1CreateFontEffectPlatform;
                c0t36LJIIIIZZ.LJIIJ = true;
            }
            NowCameraStageViewModel nowCameraStageViewModelZV6 = zV();
            if (nowCameraStageViewModelZV6 != null && (momentLandingParams = nowCameraStageViewModelZV6.n) != null && momentLandingParams.LIZ == MomentTabState.NOTES_MOMENT) {
                z2 = true;
            }
            if (z2) {
                SystemPermissionComponent systemPermissionComponent = this.f5233t;
                if (systemPermissionComponent != null) {
                    FragmentActivity fragmentActivityRequireActivity = requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                    systemPermissionComponent.LIZ(fragmentActivityRequireActivity);
                }
                FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                CV(fragmentActivityRequireActivity2);
                NowCameraStageViewModel nowCameraStageViewModelZV7 = zV();
                if (nowCameraStageViewModelZV7 != null) {
                    nowCameraStageViewModelZV7.q = true;
                }
                BV();
                NowCameraShootView nowCameraShootView2 = this.s;
                if (nowCameraShootView2 != null) {
                    nowCameraShootView2.LIZLLL();
                    return;
                }
                return;
            }
            SystemPermissionComponent systemPermissionComponent2 = this.f5233t;
            if (systemPermissionComponent2 != null) {
                FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
                systemPermissionComponent2.LIZ(fragmentActivityRequireActivity3);
            }
            FragmentActivity fragmentActivityRequireActivity4 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity4, "requireActivity(...)");
            CV(fragmentActivityRequireActivity4);
            EV(this, 1, null, 6);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(view.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0w6s
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    C1772700w7d.LIZLLL = System.currentTimeMillis();
                    if (C1772700w7d.LIZ && !C1772700w7d.LIZIZ) {
                        C1772700w7d.LIZIZ = true;
                        C1771900w6L.LIZIZ("alligator_performance_record_page_first_frame", C029P.LIZ(TuplesKt.to("duration", Long.valueOf(C1772700w7d.LIZLLL - C1772700w7d.LIZJ)), TuplesKt.to("enter_from", C1772700w7d.LJ)));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(view.getViewTreeObserver(), this);
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            });
            if (!SystemPermissionUtils.LIZLLL() && (nowCameraShootView = this.s) != null) {
                nowCameraShootView.LIZLLL();
            }
            SimpleDateFormat simpleDateFormat = CloseSaveLocalUtils.LIZ;
            Context context = getContext();
            if (context == null) {
                context = requireContext();
                Intrinsics.checkNotNullExpressionValue(context, "requireContext(...)");
            }
            MomentDownloadPicConfigModel momentDownloadPicConfigModel = (MomentDownloadPicConfigModel) CloseSaveLocalUtils.LIZLLL.getValue();
            if (momentDownloadPicConfigModel != null) {
                CloseSaveLocalUtils.LIZIZ(momentDownloadPicConfigModel.getBgUrl11(), null, true, null);
                CloseSaveLocalUtils.LIZIZ(momentDownloadPicConfigModel.getBgUrl43(), null, true, null);
                MomentDownloadPicTextConfigModel textConfigModel = momentDownloadPicConfigModel.getTextConfigModel();
                if (textConfigModel != null) {
                    textFontName = textConfigModel.getTextFontName();
                }
                CloseSaveLocalUtils.LIZ(context, textFontName, true);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d129e, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        ArrayList parcelableArrayListExtra;
        MediaModel mediaModel;
        NowCameraRatio nowCameraRatio;
        LiveData liveData;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        if (i == 1026) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NowCameraFragment, onActivityResult resultCode = ");
            sb.append(i2);
            C1771850w6G.LJII(StringBuilderCache.release(sb));
            if (i2 == -1) {
                if (intent != null && (parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_choose_media_data")) != null && (mediaModel = (MediaModel) CollectionsKt___CollectionsKt.firstOrNull((List) parcelableArrayListExtra)) != null) {
                    if (mediaModel.getHeight() > mediaModel.getWidth()) {
                        nowCameraRatio = NowCameraRatio.Four2Three;
                    } else {
                        nowCameraRatio = NowCameraRatio.One2One;
                    }
                    NowPublishViewModel nowPublishViewModelWV = wV();
                    if (nowPublishViewModelWV != null && (liveData = (LiveData) nowPublishViewModelWV.f5244m.getValue()) != null) {
                        liveData.setValue(new Pair(nowCameraRatio, nowCameraRatio));
                    }
                    String str = C1771950w6Q.LIZ;
                    C1771950w6Q.LJIIL = System.currentTimeMillis();
                    NowSourceType nowSourceType = NowSourceType.UploadPicture;
                    EV(this, 3, nowSourceType, 2);
                    String strConvertUriToPath = BdFileUtils.convertUriToPath(requireContext(), Uri.parse(mediaModel.getFileLocalUriPath()));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("NowCameraFragment, fileLocalUriPath = ");
                    sb2.append(mediaModel.getFileLocalUriPath());
                    sb2.append(", fileName = ");
                    sb2.append(mediaModel.getFileName());
                    sb2.append(", relativePath = ");
                    sb2.append(mediaModel.getRelativePath());
                    sb2.append(", actualPath = ");
                    sb2.append(strConvertUriToPath);
                    C1771850w6G.LJII(StringBuilderCache.release(sb2));
                    if (strConvertUriToPath != null) {
                        NowCameraPublishView nowCameraPublishView = this.r;
                        if (nowCameraPublishView != null) {
                            nowCameraPublishView.LJIILLIIL(strConvertUriToPath, null, nowSourceType);
                        }
                        ((C505950Jm2) this.n.getValue()).b.setValue(Boolean.TRUE);
                    }
                }
            } else {
                ((C505950Jm2) this.n.getValue()).b.setValue(Boolean.TRUE);
            }
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment
    public final void initPermissionLayout(ViewGroup viewGroup, ImageView imageView, Function0<Unit> onShow, Function1<? super Function0<Unit>, Unit> onReady) {
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        Intrinsics.checkNotNullParameter(onReady, "onReady");
        SystemPermissionComponent systemPermissionComponent = new SystemPermissionComponent(viewGroup);
        ((ArrayList) systemPermissionComponent.LJ).add("android.permission.CAMERA");
        systemPermissionComponent.LIZLLL = new ALambdaS309S0300000_35(this, (NowCameraFragment) systemPermissionComponent, (SystemPermissionComponent) onShow, (Function0<Unit>) 0);
        systemPermissionComponent.LIZIZ = new ALambdaS866S0100000_35(this, 4);
        this.f5233t = systemPermissionComponent;
        systemPermissionComponent.LIZJ = new ALambdaS560S0200000_35((Function1) onReady, (Function1<? super Function0<Unit>, Unit>) this, (NowCameraFragment) 0);
    }

    public static void EV(NowCameraFragment nowCameraFragment, int i, NowSourceType nowSourceType, int i2) {
        boolean z2;
        NowCameraStageViewModel nowCameraStageViewModelZV;
        NLEEditor nLEEditorAl1;
        NLEEditor nLEEditorAl12;
        NLEModel nLEModelLJIIIZ;
        NLEEditor nLEEditorAl13;
        NLEModel nLEModelLJIIIZ2;
        View view;
        FrameLayout frameLayout;
        NowCameraStageViewModel nowCameraStageViewModelZV2;
        View view2;
        FrameLayout frameLayout2;
        View view3;
        if ((i2 & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i2 & 4) != 0) {
            nowSourceType = null;
        }
        nowCameraFragment.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchUIMode from=");
        sb.append(nowCameraFragment.w);
        sb.append(" to=");
        sb.append(i);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        if (i != 1) {
            if (i != 3) {
                if (i == 4) {
                    if (nowCameraFragment.w == 1) {
                        SystemPermissionComponent systemPermissionComponent = nowCameraFragment.f5233t;
                        if (systemPermissionComponent != null && (view3 = systemPermissionComponent.LJII) != null) {
                            view3.setVisibility(8);
                        }
                        C1352030lB8 c1352030lB8VV = nowCameraFragment.vV();
                        if (c1352030lB8VV != null) {
                            c1352030lB8VV.a = true;
                        }
                        nowCameraFragment.AV(0);
                        NowCameraPublishView nowCameraPublishView = nowCameraFragment.r;
                        if (nowCameraPublishView != null) {
                            nowCameraPublishView.LJIIZILJ(nowSourceType);
                        }
                        NowCameraPublishView nowCameraPublishView2 = nowCameraFragment.r;
                        if (nowCameraPublishView2 != null) {
                            nowCameraPublishView2.getRootContainerView();
                            C1772870w7u.LJIIL(nowCameraPublishView2);
                        }
                        NowCameraPublishView nowCameraPublishView3 = nowCameraFragment.r;
                        if (nowCameraPublishView3 != null) {
                            nowCameraPublishView3.getRootContainerView();
                            nowCameraPublishView3.setAlpha(1.0f);
                        }
                        NowCameraShootView nowCameraShootView = nowCameraFragment.s;
                        if (nowCameraShootView != null) {
                            nowCameraShootView.LJII(true);
                        }
                        NowCameraPublishView nowCameraPublishView4 = nowCameraFragment.r;
                        if (nowCameraPublishView4 != null) {
                            nowCameraPublishView4.LJJ(true);
                        }
                        TransmitHandler transmitHandler = C968003jf.LIZ;
                        C968003jf.LIZ(new ALambdaS866S0100000_35(nowCameraFragment, 11));
                        NowCameraStageViewModel nowCameraStageViewModelZV3 = nowCameraFragment.zV();
                        if (nowCameraStageViewModelZV3 != null) {
                            nowCameraStageViewModelZV3.onStageChange(MomentPageStage.NOTES_PUBLISH);
                        }
                    } else {
                        return;
                    }
                }
            } else {
                if (nowCameraFragment.w != 1) {
                    return;
                }
                C1772220w6r c1772220w6r = nowCameraFragment.v;
                if (c1772220w6r != null && (frameLayout2 = c1772220w6r.LJFF) != null) {
                    ViewExtensionsKt.LJIIJJI(frameLayout2, false);
                }
                SystemPermissionComponent systemPermissionComponent2 = nowCameraFragment.f5233t;
                if (systemPermissionComponent2 != null && (view2 = systemPermissionComponent2.LJII) != null) {
                    view2.setVisibility(8);
                }
                String str = C1771950w6Q.LIZ;
                C1771950w6Q.LJII = System.currentTimeMillis();
                C1352030lB8 c1352030lB8VV2 = nowCameraFragment.vV();
                if (c1352030lB8VV2 != null) {
                    c1352030lB8VV2.a = true;
                }
                nowCameraFragment.AV(0);
                final NowCameraPublishView nowCameraPublishView5 = nowCameraFragment.r;
                if (nowCameraPublishView5 != null) {
                    FragmentActivity fragmentActivityRequireActivity = nowCameraFragment.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                    if (nowCameraPublishView5.K == null) {
                        C1372520liB c1372520liB = (C1372520liB) fragmentActivityRequireActivity.findViewById(R.id._6n_res_0x7f0a056e);
                        if (c1372520liB != null) {
                            nowCameraPublishView5.K = c1372520liB;
                        } else {
                            C1372520liB c1372520liB2 = new C1372520liB(fragmentActivityRequireActivity);
                            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                            c1372520liB2.setId(R.id._6n_res_0x7f0a056e);
                            SceneContextHookUtil.setViewInvokePoint(c1372520liB2, "com.bytedance.alligator.tools.now.camera.publish.NowCameraPublishView.initEditTextStickerView()");
                            View view4 = c1372520liB2.getView();
                            if (view4 != null) {
                                view4.setPadding(0, UIUtils.getStatusBarHeight(nowCameraPublishView5.getContext()), 0, 0);
                            }
                            ((ViewGroup) fragmentActivityRequireActivity.findViewById(android.R.id.content)).addView(c1372520liB2, layoutParams);
                            nowCameraPublishView5.K = c1372520liB2;
                            c1372520liB2.setListener(new InterfaceC1372570liG() { // from class: X.0w6p
                                public final float LIZ = com.ss.android.ugc.tools.utils.UIUtils.dip2Px(47.0f);

                                @Override // X.InterfaceC1372570liG
                                public final void LIZ(Function1<? super String, Unit> doneFunc) {
                                    Intrinsics.checkNotNullParameter(doneFunc, "doneFunc");
                                }

                                @Override // X.InterfaceC1372570liG
                                public final void LJII() {
                                    C1372520liB c1372520liB3 = nowCameraPublishView5.K;
                                    if (c1372520liB3 != null) {
                                        c1372520liB3.a.LIZ();
                                    }
                                }

                                @Override // X.InterfaceC1372570liG
                                public final void LIZIZ(boolean z3) {
                                    C1772090w6e c1772090w6e;
                                    C1772090w6e c1772090w6e2;
                                    if (!z3) {
                                        NowPublishViewModel nowPublishViewModel = nowCameraPublishView5.f5243t;
                                        if (nowPublishViewModel != null && (c1772090w6e2 = nowPublishViewModel.f) != null) {
                                            C1772060w6b.LIZ.getClass();
                                            C1772060w6b.LIZJ("font", c1772090w6e2);
                                            return;
                                        }
                                        return;
                                    }
                                    NowPublishViewModel nowPublishViewModel2 = nowCameraPublishView5.f5243t;
                                    if (nowPublishViewModel2 != null && (c1772090w6e = nowPublishViewModel2.f) != null) {
                                        C1772060w6b.LIZ.getClass();
                                        C1772060w6b.LIZJ("color", c1772090w6e);
                                    }
                                }

                                @Override // X.InterfaceC1372570liG
                                public final void LIZLLL(int i3) {
                                    C1772090w6e c1772090w6e;
                                    NowPublishViewModel nowPublishViewModel = nowCameraPublishView5.f5243t;
                                    if (nowPublishViewModel != null && (c1772090w6e = nowPublishViewModel.f) != null) {
                                        C1772060w6b.LIZ.getClass();
                                        C942780aX3 c942780aX3 = new C942780aX3();
                                        C1772060w6b.LIZ(c942780aX3, c1772090w6e);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("");
                                        sb2.append(i3);
                                        c942780aX3.LJ("text_style", StringBuilderCache.release(sb2), InterfaceC940690aTg.LIZ);
                                        c942780aX3.LIZ(0, "is_subtitle");
                                        C1771900w6L.LIZ("select_text_style", c942780aX3.LIZ);
                                    }
                                }

                                @Override // X.InterfaceC1372570liG
                                public final void LJFF(C1371380lgL type) {
                                    C1772090w6e c1772090w6e;
                                    Intrinsics.checkNotNullParameter(type, "type");
                                    NowPublishViewModel nowPublishViewModel = nowCameraPublishView5.f5243t;
                                    if (nowPublishViewModel != null && (c1772090w6e = nowPublishViewModel.f) != null) {
                                        C1772060w6b.LIZ.getClass();
                                        C942780aX3 c942780aX3 = new C942780aX3();
                                        C1772060w6b.LIZ(c942780aX3, c1772090w6e);
                                        c942780aX3.LJ("font", type.LIZIZ, InterfaceC940690aTg.LIZ);
                                        c942780aX3.LIZ(0, "is_subtitle");
                                        C1771900w6L.LIZ("select_text_font", c942780aX3.LIZ);
                                    }
                                }

                                @Override // X.InterfaceC1372570liG
                                public final void LJI(int i3) {
                                    C1772090w6e c1772090w6e;
                                    String str2;
                                    NowPublishViewModel nowPublishViewModel = nowCameraPublishView5.f5243t;
                                    if (nowPublishViewModel != null && (c1772090w6e = nowPublishViewModel.f) != null) {
                                        C1772060w6b.LIZ.getClass();
                                        if (i3 != 1) {
                                            if (i3 != 2) {
                                                str2 = "right";
                                            } else {
                                                str2 = "center";
                                            }
                                        } else {
                                            str2 = "left";
                                        }
                                        C942780aX3 c942780aX3 = new C942780aX3();
                                        C1772060w6b.LIZ(c942780aX3, c1772090w6e);
                                        c942780aX3.LJ("paragraph_style", str2, InterfaceC940690aTg.LIZ);
                                        C1771900w6L.LIZ("select_text_paragraph", c942780aX3.LIZ);
                                    }
                                }

                                @Override // X.InterfaceC1372570liG
                                public final void LIZJ(int i3) {
                                    C1772090w6e c1772090w6e;
                                    String strRelease;
                                    NowPublishViewModel nowPublishViewModel = nowCameraPublishView5.f5243t;
                                    if (nowPublishViewModel != null && (c1772090w6e = nowPublishViewModel.f) != null) {
                                        C1772060w6b.LIZ.getClass();
                                        int i4 = i3 & ViewCompat.MEASURED_SIZE_MASK;
                                        if (i4 != 0) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append('#');
                                            sb2.append(Integer.toHexString(i4));
                                            strRelease = StringBuilderCache.release(sb2);
                                        } else {
                                            strRelease = "#000000";
                                        }
                                        C942780aX3 c942780aX3 = new C942780aX3();
                                        C1772060w6b.LIZ(c942780aX3, c1772090w6e);
                                        c942780aX3.LJ("color", strRelease, InterfaceC940690aTg.LIZ);
                                        c942780aX3.LIZ(0, "is_subtitle");
                                        C1771900w6L.LIZ("select_text_color", c942780aX3.LIZ);
                                    }
                                }

                                @Override // X.InterfaceC1372570liG
                                public final void onShow(int i3) {
                                    RoundedFrameLayout previewContainer = nowCameraPublishView5.getPreviewContainer();
                                    if (previewContainer != null) {
                                        int measuredHeight = nowCameraPublishView5.getMeasuredHeight();
                                        int top = previewContainer.getTop();
                                        int measuredHeight2 = previewContainer.getMeasuredHeight();
                                        float f = measuredHeight;
                                        if (f - this.LIZ < previewContainer.getBottom() + i3) {
                                            float f2 = this.LIZ;
                                            LJIIIIZZ((top - RangesKt___RangesKt.coerceAtLeast(((((f - f2) - measuredHeight2) - i3) / 2.0f) + f2, f2)) * (-1), previewContainer);
                                            return;
                                        }
                                        LJIIIIZZ(0.0f, previewContainer);
                                    }
                                }

                                public static void LJIIIIZZ(float f, RoundedFrameLayout view5) {
                                    Intrinsics.checkNotNullParameter(view5, "view");
                                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view5, "translationY", f);
                                    objectAnimatorOfFloat.setDuration(250L);
                                    objectAnimatorOfFloat.start();
                                }

                                @Override // X.InterfaceC1372570liG
                                public final void LJ(C730400SeB c730400SeB, boolean z3, int i3, boolean z4, boolean z5, boolean z6) {
                                    Triple<NLETrack, NLETrackSlot, Integer> tripleLIZ;
                                    C1772090w6e c1772090w6e;
                                    NLEEditor nLEEditorAl14;
                                    NLEEditor nLEEditorAl15;
                                    NLEModel nLEModelLJIIIZ3;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("onEditTextStickerViewHide, isCancel: ");
                                    sb2.append(z3);
                                    C1771850w6G.LJI("NowCameraFragment", StringBuilderCache.release(sb2));
                                    NowCameraStageViewModel nowCameraStageViewModel = nowCameraPublishView5.s;
                                    if (nowCameraStageViewModel != null) {
                                        nowCameraStageViewModel.onStageChange(MomentPageStage.PUBLISH);
                                    }
                                    NowPublishViewModel nowPublishViewModel = nowCameraPublishView5.f5243t;
                                    if (nowPublishViewModel != null && (nLEEditorAl15 = nowPublishViewModel.al1()) != null && (nLEModelLJIIIZ3 = nLEEditorAl15.LJIIIZ()) != null) {
                                        tripleLIZ = C730390SeA.LIZ(nLEModelLJIIIZ3, c730400SeB, i3);
                                    } else {
                                        tripleLIZ = null;
                                    }
                                    NowPublishViewModel nowPublishViewModel2 = nowCameraPublishView5.f5243t;
                                    if (nowPublishViewModel2 != null && (nLEEditorAl14 = nowPublishViewModel2.al1()) != null) {
                                        nLEEditorAl14.LIZJ();
                                    }
                                    PreviewPanelViewModel previewPanelViewModel = nowCameraPublishView5.getPreviewPanelViewModel();
                                    if (previewPanelViewModel != null) {
                                        previewPanelViewModel.el1(tripleLIZ);
                                    }
                                    C1772430w7C editTextStickerViewModel = nowCameraPublishView5.getEditTextStickerViewModel();
                                    if (editTextStickerViewModel != null) {
                                        editTextStickerViewModel.Yk1();
                                    }
                                    RoundedFrameLayout previewContainer = nowCameraPublishView5.getPreviewContainer();
                                    if (previewContainer != null) {
                                        LJIIIIZZ(0.0f, previewContainer);
                                    }
                                    NowPublishViewModel nowPublishViewModel3 = nowCameraPublishView5.f5243t;
                                    if (nowPublishViewModel3 != null && (c1772090w6e = nowPublishViewModel3.f) != null) {
                                        C1772060w6b.LIZ.getClass();
                                        C942780aX3 c942780aX3 = new C942780aX3();
                                        C1772060w6b.LIZ(c942780aX3, c1772090w6e);
                                        c942780aX3.LJFF("is_text_scale_changed", z4);
                                        c942780aX3.LJFF("is_text_style_changed", z5);
                                        c942780aX3.LJFF("is_text_font_changed", z6);
                                        C1771900w6L.LIZ("text_complete", c942780aX3.LIZ);
                                    }
                                }
                            });
                        }
                    }
                }
                NowCameraShootView nowCameraShootView2 = nowCameraFragment.s;
                if (nowCameraShootView2 != null) {
                    TransmitHandler transmitHandler2 = C968003jf.LIZ;
                    C968003jf.LIZIZ(false, nowCameraShootView2.r);
                }
                NowCameraPublishView nowCameraPublishView6 = nowCameraFragment.r;
                if (nowCameraPublishView6 != null) {
                    nowCameraPublishView6.LJIIZILJ(nowSourceType);
                }
                NowCameraPublishView nowCameraPublishView7 = nowCameraFragment.r;
                if (nowCameraPublishView7 != null) {
                    nowCameraPublishView7.getRootContainerView();
                    C1772870w7u.LJIIL(nowCameraPublishView7);
                }
                NowCameraPublishView nowCameraPublishView8 = nowCameraFragment.r;
                if (nowCameraPublishView8 != null) {
                    nowCameraPublishView8.getRootContainerView();
                    nowCameraPublishView8.setAlpha(1.0f);
                }
                NowCameraPublishView nowCameraPublishView9 = nowCameraFragment.r;
                if (nowCameraPublishView9 != null) {
                    nowCameraPublishView9.LJJ(true);
                }
                TransmitHandler transmitHandler3 = C968003jf.LIZ;
                C968003jf.LIZ(new ALambdaS866S0100000_35(nowCameraFragment, 10));
                if (z2 && (nowCameraStageViewModelZV2 = nowCameraFragment.zV()) != null) {
                    nowCameraStageViewModelZV2.onStageChange(MomentPageStage.PUBLISH);
                }
            }
        } else {
            C1772220w6r c1772220w6r2 = nowCameraFragment.v;
            if (c1772220w6r2 != null && (frameLayout = c1772220w6r2.LJFF) != null) {
                ViewExtensionsKt.LJIIJJI(frameLayout, true);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (nowCameraFragment.s == null) {
                nowCameraFragment.BV();
            } else if (z2 && (nowCameraStageViewModelZV = nowCameraFragment.zV()) != null) {
                nowCameraStageViewModelZV.onStageChange(MomentPageStage.SHOOT);
            }
            SystemPermissionComponent systemPermissionComponent3 = nowCameraFragment.f5233t;
            if (systemPermissionComponent3 != null && (view = systemPermissionComponent3.LJII) != null) {
                view.setVisibility(0);
            }
            NowCameraShootView nowCameraShootView3 = nowCameraFragment.s;
            if (nowCameraShootView3 != null) {
                nowCameraShootView3.getRootContainerView();
                C1772870w7u.LJIIL(nowCameraShootView3);
            }
            NowCameraShootView nowCameraShootView4 = nowCameraFragment.s;
            if (nowCameraShootView4 != null) {
                nowCameraShootView4.getRootContainerView();
                nowCameraShootView4.setAlpha(1.0f);
            }
            NowCameraShootView nowCameraShootView5 = nowCameraFragment.s;
            if (nowCameraShootView5 != null) {
                nowCameraShootView5.LIZ(AFLambdaS333S0000000_35.get$arr$(13));
            }
            NowPublishViewModel nowPublishViewModelWV = nowCameraFragment.wV();
            if (nowPublishViewModelWV != null) {
                nowPublishViewModelWV.z.setValue(Boolean.TRUE);
            }
            int i3 = nowCameraFragment.w;
            if (i3 != 3) {
                if (i3 != 4) {
                    NowCameraPublishView nowCameraPublishView10 = nowCameraFragment.r;
                    if (nowCameraPublishView10 != null) {
                        nowCameraPublishView10.getRootContainerView();
                        C1772870w7u.LIZLLL(nowCameraPublishView10);
                    }
                    C1352030lB8 c1352030lB8VV3 = nowCameraFragment.vV();
                    if (c1352030lB8VV3 != null) {
                        c1352030lB8VV3.a = false;
                    }
                } else {
                    C1352030lB8 c1352030lB8VV4 = nowCameraFragment.vV();
                    if (c1352030lB8VV4 != null) {
                        c1352030lB8VV4.a = true;
                    }
                    NowCameraShootView nowCameraShootView6 = nowCameraFragment.s;
                    if (nowCameraShootView6 != null) {
                        nowCameraShootView6.LJII(false);
                    }
                    NowCameraPublishView nowCameraPublishView11 = nowCameraFragment.r;
                    if (nowCameraPublishView11 != null) {
                        nowCameraPublishView11.getRootContainerView();
                        C1772870w7u.LIZLLL(nowCameraPublishView11);
                    }
                    TransmitHandler transmitHandler4 = C968003jf.LIZ;
                    C968003jf.LIZ(new ALambdaS860S0100000_29(nowCameraFragment, 26));
                }
            } else {
                String str2 = C1771950w6Q.LIZ;
                C1771950w6Q.LIZJ = true;
                C1771950w6Q.LIZLLL.LIZ = 0;
                C1771950w6Q.LJ = jCurrentTimeMillis;
                C1771950w6Q.LJFF = true;
                C1771950w6Q.LIZIZ = "edit_page";
                C1771950w6Q.LIZ = "edit_page";
                C1352030lB8 c1352030lB8VV5 = nowCameraFragment.vV();
                if (c1352030lB8VV5 != null) {
                    c1352030lB8VV5.a = true;
                }
                NowCameraShootView nowCameraShootView7 = nowCameraFragment.s;
                if (nowCameraShootView7 != null) {
                    TransmitHandler transmitHandler5 = C968003jf.LIZ;
                    C968003jf.LIZIZ(true, nowCameraShootView7.r);
                }
                NowCameraPublishView nowCameraPublishView12 = nowCameraFragment.r;
                if (nowCameraPublishView12 != null) {
                    nowCameraPublishView12.LJJ(false);
                }
                TransmitHandler transmitHandler6 = C968003jf.LIZ;
                C968003jf.LIZ(new ALambdaS866S0100000_35(nowCameraFragment, 9));
            }
            C1771850w6G.LJI("NowCameraFragment", "resetStickerData");
            C1772430w7C c1772430w7C = (C1772430w7C) nowCameraFragment.l.getValue();
            if (c1772430w7C != null) {
                c1772430w7C.a = false;
            }
            C1772430w7C c1772430w7C2 = (C1772430w7C) nowCameraFragment.l.getValue();
            if (c1772430w7C2 != null) {
                c1772430w7C2.Yk1();
            }
            NowPublishViewModel nowPublishViewModelWV2 = nowCameraFragment.wV();
            if (nowPublishViewModelWV2 != null && (nLEEditorAl12 = nowPublishViewModelWV2.al1()) != null && (nLEModelLJIIIZ = nLEEditorAl12.LJIIIZ()) != null) {
                Iterator it = ((ArrayList) C730390SeA.LJI(nLEModelLJIIIZ)).iterator();
                while (it.hasNext()) {
                    NLETrack nLETrack = (NLETrack) it.next();
                    NowPublishViewModel nowPublishViewModelWV3 = nowCameraFragment.wV();
                    if (nowPublishViewModelWV3 != null && (nLEEditorAl13 = nowPublishViewModelWV3.al1()) != null && (nLEModelLJIIIZ2 = nLEEditorAl13.LJIIIZ()) != null) {
                        nLEModelLJIIIZ2.LJJLIIIJLLLLLLLZ(nLETrack);
                    }
                }
            }
            NowPublishViewModel nowPublishViewModelWV4 = nowCameraFragment.wV();
            if (nowPublishViewModelWV4 != null && (nLEEditorAl1 = nowPublishViewModelWV4.al1()) != null) {
                nLEEditorAl1.LIZJ();
            }
        }
        nowCameraFragment.w = i;
    }
}
