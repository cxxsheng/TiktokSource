package com.bytedance.alligator.tools.now.camera.publish;

import X.C08G9;
import X.C0XNL;
import X.C1114880f0d;
import X.C1233010i5A;
import X.C1352000lB5;
import X.C1372520liB;
import X.C1406860mbZ;
import X.C1770870w4g;
import X.C1771650w5w;
import X.C1771790w6A;
import X.C1771850w6G;
import X.C1771900w6L;
import X.C1771910w6M;
import X.C1771980w6T;
import X.C1772050w6a;
import X.C1772060w6b;
import X.C1772090w6e;
import X.C1772100w6f;
import X.C1772180w6n;
import X.C1772330w72;
import X.C1772340w73;
import X.C1772430w7C;
import X.C1772460w7F;
import X.C1772470w7G;
import X.C1772500w7J;
import X.C1772870w7u;
import X.C1773020w89;
import X.C1773040w8B;
import X.C1773190w8Q;
import X.C1773990w9i;
import X.C1795780wir;
import X.C370590EYc;
import X.C383190EtW;
import X.C728840Sbf;
import X.C730180Sdp;
import X.C730230Sdu;
import X.C730390SeA;
import X.C968003jf;
import X.InterfaceC1771430w5a;
import X.InterfaceC1771840w6F;
import X.InterfaceC1772210w6q;
import X.InterfaceC1772680w7b;
import X.InterfaceC1772730w7g;
import X.InterfaceC1772770w7k;
import X.InterfaceC1804520wwx;
import Y.ACallableS1S1002000_35;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS219S0100000_35;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.FloatEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator;
import com.bytedance.alligator.tools.now.camera.recorder.NowAudioPageEvent;
import com.bytedance.alligator.tools.now.camera.shoot.NowShootViewModel;
import com.bytedance.alligator.tools.now.camera.shoot.NowSourceType;
import com.bytedance.alligator.tools.now.camera.ui.PublishBottomActionLayout;
import com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel;
import com.bytedance.alligator.tools.now.camera.viewmodel.Priority;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorListener;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.api.NewMomentFriendsManageParams;
import com.ss.android.ugc.aweme.closefriends.api.model.NotesMomentTab;
import com.ss.android.ugc.aweme.closefriends.api.model.NotesMomentTabChangedEvent;
import com.ss.android.ugc.aweme.closefriends.experiment.MomentStoryMixExp;
import com.ss.android.ugc.aweme.closefriends.runtime.textsticker.MomentTextStickerMaterialFactory;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.PinchImageView;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.RoundedFrameLayout;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragmentKt;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentExitAction;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage;
import com.ss.android.ugc.aweme.services.social.closefriends.NowCameraRatio;
import com.ss.android.ugc.aweme.services.social.closefriends.NowRecordConfig;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import com.ss.android.ugc.tools.view.widget.DoubleColorBallAnimationView;
import com.ss.ugc.android.editor.preview.PreviewPanelViewModel;
import com.ss.ugc.android.editor.preview.gesture.GestureScene;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS211S1100000_35;
import kotlin.jvm.internal.ALambdaS38S1101000_35;
import kotlin.jvm.internal.ALambdaS508S0200000_35;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.ALambdaS92S0210000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public final class NowCameraPublishView extends FrameLayout implements LifecycleOwner, InterfaceC1772770w7k, SurfaceHolder.Callback {
    public static final /* synthetic */ int M = 0;
    public Fragment A;
    public Fragment B;
    public ValueAnimator C;
    public DialogFragment D;
    public int E;
    public final boolean F;
    public final boolean G;
    public InterfaceC1771840w6F H;
    public final FrameLayout I;

    /* renamed from: J, reason: collision with root package name */
    public C1772500w7J f5241J;
    public C1372520liB K;
    public Integer L;
    public AsyncContext _async_context;
    public final CoroutineScope a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public C730180Sdp j;
    public InterfaceC1771430w5a k;
    public InterfaceC1772730w7g l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f5242m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final PublishBottomActionLayout r;
    public NowCameraStageViewModel s;

    /* renamed from: t, reason: collision with root package name */
    public final NowPublishViewModel f5243t;
    public final NowShootViewModel u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final C1772460w7F z;

    @Override // X.InterfaceC1772840w7r
    public View getRootContainerView() {
        return this;
    }

    public View getBottomActionView() {
        return this.r.LIZ;
    }

    private final ViewStub getBtnSetPublishPermissionStub() {
        return (ViewStub) this.q.getValue();
    }

    private final C1233010i5A getExchangeExitViewModel() {
        return (C1233010i5A) this.w.getValue();
    }

    private final ImageView getIvPermissionView() {
        return (ImageView) this.n.getValue();
    }

    private final SimpleDraweeView getPhotoEditHintAnimationView() {
        return (SimpleDraweeView) this.h.getValue();
    }

    private final ViewStub getPhotoEditHintViewStub() {
        return (ViewStub) this.g.getValue();
    }

    private final TextView getTvPermissionView() {
        return (TextView) this.o.getValue();
    }

    private final TextView getTvPermissionViewPrefix() {
        return (TextView) this.p.getValue();
    }

    public final boolean LJIIIIZZ() {
        if (!LJIIJ() && !LJIIIZ()) {
            return false;
        }
        return true;
    }

    public final View getBtnSetPublishPermission() {
        return (View) this.f5242m.getValue();
    }

    public final C1772430w7C getEditTextStickerViewModel() {
        return (C1772430w7C) this.y.getValue();
    }

    public final PinchImageView getIvPhotoEditPreview() {
        return (PinchImageView) this.e.getValue();
    }

    public final ImageView getIvPrimaryPreview() {
        return (ImageView) this.d.getValue();
    }

    public final View getPhotoEditHintView() {
        return (View) this.f.getValue();
    }

    public final RoundedFrameLayout getPreviewContainer() {
        return (RoundedFrameLayout) this.c.getValue();
    }

    public final PreviewPanelViewModel getPreviewPanelViewModel() {
        return (PreviewPanelViewModel) this.x.getValue();
    }

    public final C1771650w5w getTopNavigationBarViewModel() {
        return (C1771650w5w) this.v.getValue();
    }

    public final ImageView getTopRightBtn() {
        return (ImageView) this.b.getValue();
    }

    public final DoubleColorBallAnimationView getVideoCompileLoadView() {
        return (DoubleColorBallAnimationView) this.i.getValue();
    }

    public final boolean LJIIIZ() {
        NowSourceType nowSourceTypeBl1;
        NowPublishViewModel nowPublishViewModel = this.f5243t;
        if (nowPublishViewModel != null) {
            nowSourceTypeBl1 = nowPublishViewModel.bl1();
        } else {
            nowSourceTypeBl1 = null;
        }
        if (nowSourceTypeBl1 == NowSourceType.NotesAudio) {
            return true;
        }
        return false;
    }

    public final boolean LJIIJ() {
        NowSourceType nowSourceTypeBl1;
        NowPublishViewModel nowPublishViewModel = this.f5243t;
        if (nowPublishViewModel != null) {
            nowSourceTypeBl1 = nowPublishViewModel.bl1();
        } else {
            nowSourceTypeBl1 = null;
        }
        if (nowSourceTypeBl1 == NowSourceType.NotesPicture) {
            return true;
        }
        return false;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        Lifecycle lifecycle;
        Fragment fragment = this.A;
        if (fragment == null || (lifecycle = fragment.getLifecycle()) == null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            Lifecycle lifecycle2 = ((ComponentActivity) context).getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle2, "<get-lifecycle>(...)");
            return lifecycle2;
        }
        return lifecycle;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Iterator it = ((ArrayList) this.z.LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1772680w7b) it.next()).onAttachedToWindow();
        }
    }

    private final ImageView getBtnTextSticker() {
        Integer num;
        Activity activity;
        C1771650w5w topNavigationBarViewModel = getTopNavigationBarViewModel();
        if (topNavigationBarViewModel == null || (num = topNavigationBarViewModel.d) == null) {
            return null;
        }
        int iIntValue = num.intValue();
        Context context = getContext();
        if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
            return null;
        }
        return (ImageView) activity.findViewById(iIntValue);
    }

    public final boolean LJJIFFI() {
        MutableLiveData<Boolean> mutableLiveData;
        C1372520liB c1372520liB;
        NowPublishViewModel nowPublishViewModel = this.f5243t;
        if (nowPublishViewModel == null || (mutableLiveData = nowPublishViewModel.p) == null || !Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE) || (c1372520liB = this.K) == null || !c1372520liB.LIZ()) {
            return false;
        }
        NowPublishViewModel nowPublishViewModel2 = this.f5243t;
        if (nowPublishViewModel2 != null) {
            nowPublishViewModel2.q.setValue(Boolean.TRUE);
        }
        return true;
    }

    public final DuxImageView getBtnPublishRatio() {
        Integer num;
        Activity activity;
        C1771650w5w topNavigationBarViewModel = getTopNavigationBarViewModel();
        if (topNavigationBarViewModel == null || (num = topNavigationBarViewModel.e) == null) {
            return null;
        }
        int iIntValue = num.intValue();
        Context context = getContext();
        if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
            return null;
        }
        return (DuxImageView) activity.findViewById(iIntValue);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Iterator it = ((ArrayList) this.z.LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1772680w7b) it.next()).onDetachedFromWindow();
        }
        CoroutineScopeKt.cancel(this.a, new CancellationException("onDetachedFromWindow"));
    }

    private final RectF getDeleteArea() throws Resources.NotFoundException {
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0705ac);
        int dimensionPixelSize2 = getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0705a9);
        int dimensionPixelSize3 = getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0705ab);
        float screenWidth = UIUtils.getScreenWidth(getContext());
        float f = 2;
        RectF rectF = new RectF((-dimensionPixelSize) / screenWidth, ((dimensionPixelSize3 / screenWidth) * f) - 1, dimensionPixelSize / screenWidth, (-1) - ((dimensionPixelSize2 / screenWidth) * f));
        rectF.left -= 0.1f;
        rectF.right += 0.1f;
        rectF.top += 0.1f;
        rectF.bottom -= 0.1f;
        return rectF;
    }

    public final boolean LJIIJJI() {
        Dialog dialog;
        DialogFragment dialogFragment = this.D;
        if (dialogFragment == null || (dialog = dialogFragment.getDialog()) == null || !dialog.isShowing()) {
            C1772180w6n c1772180w6n = C1772180w6n.LIZ;
            Keva keva = C1772180w6n.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1772180w6n.LJ());
            sb.append("has_pulled_up_permission_panel");
            if (!keva.getBoolean(StringBuilderCache.release(sb), false)) {
                return true;
            }
            boolean zLJIIIIZZ = LJIIIIZZ();
            Intrinsics.checkNotNullParameter(c1772180w6n, "<this>");
            if (C1772180w6n.LIZLLL(zLJIIIIZZ) == C1772470w7G.LIZ) {
                return true;
            }
        }
        return false;
    }

    public final void LJIILIIL() {
        C1772090w6e c1772090w6e;
        NowSourceType nowSourceType;
        int i;
        NowPublishViewModel nowPublishViewModel = this.f5243t;
        NowSourceType nowSourceTypeBl1 = null;
        if (nowPublishViewModel == null || (c1772090w6e = nowPublishViewModel.f) == null || (nowSourceType = c1772090w6e.LIZJ) == null || ((i = C1772330w72.LIZ[nowSourceType.ordinal()]) != 1 && i != 2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onIntercept, source type is ");
            NowPublishViewModel nowPublishViewModel2 = this.f5243t;
            if (nowPublishViewModel2 != null) {
                nowSourceTypeBl1 = nowPublishViewModel2.bl1();
            }
            sb.append(nowSourceTypeBl1);
            C1771850w6G.LJI("NowCameraPublishView", StringBuilderCache.release(sb));
            if (getExchangeExitViewModel() != null) {
                MomentExitAction.BackToShoot action = MomentExitAction.BackToShoot.INSTANCE;
                Intrinsics.checkNotNullParameter(action, "action");
            }
        }
    }

    public final void LJFF() {
        NowPublishViewModel nowPublishViewModel;
        NowSourceType nowSourceTypeBl1;
        if (C1795780wir.LIZ().LJIIIIZZ().LJIJJLI()) {
            C1772180w6n c1772180w6n = C1772180w6n.LIZ;
            Keva keva = C1772180w6n.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1772180w6n.LJ());
            sb.append("has_pulled_up_permission_panel");
            keva.storeBoolean(StringBuilderCache.release(sb), false);
        }
        C1772180w6n c1772180w6n2 = C1772180w6n.LIZ;
        Keva keva2 = C1772180w6n.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C1772180w6n.LJ());
        sb2.append("has_publish_moment_before");
        if (!keva2.getBoolean(StringBuilderCache.release(sb2), false) && (nowPublishViewModel = this.f5243t) != null && (nowSourceTypeBl1 = nowPublishViewModel.bl1()) != null && nowSourceTypeBl1.isNormalMoment()) {
            LJI();
            LJJIII(Integer.valueOf(this.E));
        } else if (!C1772180w6n.LJFF() && LJIIIIZZ()) {
            LJI();
            LJJIII(Integer.valueOf(this.E));
        } else {
            LJIIIIZZ();
            LJI();
            LJJIII(Integer.valueOf(this.E));
        }
    }

    public final void LJI() {
        int iLIZJ;
        NowPublishViewModel nowPublishViewModel;
        NowSourceType nowSourceTypeBl1;
        C1772180w6n c1772180w6n = C1772180w6n.LIZ;
        Keva keva = C1772180w6n.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1772180w6n.LJ());
        sb.append("has_publish_moment_before");
        if (!keva.getBoolean(StringBuilderCache.release(sb), false) && (nowPublishViewModel = this.f5243t) != null && (nowSourceTypeBl1 = nowPublishViewModel.bl1()) != null && nowSourceTypeBl1.isNormalMoment()) {
            iLIZJ = C1772470w7G.LIZ;
        } else if (!C1772180w6n.LJFF() && LJIIIIZZ()) {
            iLIZJ = C1772470w7G.LIZ;
        } else if (LJIIIIZZ()) {
            if (!C1772180w6n.LJFF()) {
                C1771850w6G.LIZ("NotesPublishToFriends", "initPermissionStateV2ForNotes defaultPermission");
                iLIZJ = C1772470w7G.LIZ();
            } else {
                Intrinsics.checkNotNullParameter(c1772180w6n, "<this>");
                iLIZJ = C1772180w6n.LIZJ(true);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initPermissionStateV2ForNotes permission res -> ");
            sb2.append(iLIZJ);
            C1771850w6G.LIZ("NotesPublishToFriends", StringBuilderCache.release(sb2));
        } else {
            Intrinsics.checkNotNullParameter(c1772180w6n, "<this>");
            if (C1772180w6n.LIZJ(false) != C1772470w7G.LIZ) {
                iLIZJ = C1772180w6n.LIZJ(false);
            } else {
                iLIZJ = C1772470w7G.LJ;
            }
        }
        this.E = iLIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIL() {
        String tag;
        Pair<? extends List<Float>, Integer> pair;
        MutableLiveData mutableLiveData;
        NotesMomentTabChangedEvent notesMomentTabChangedEvent;
        NotesMomentTab curTab;
        Iterator it = ((ArrayList) this.z.LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1772680w7b) it.next()).LIZ();
        }
        int iIntValue = 0;
        FragmentActivity fragmentActivity = null;
        if (LJIIIZ()) {
            NowShootViewModel nowShootViewModel = this.u;
            if (nowShootViewModel != null) {
                nowShootViewModel.Zk1(NowAudioPageEvent.RECORD);
            }
            Context context = getContext();
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            }
            NowCameraStageViewModel nowCameraStageViewModel = this.s;
            if (nowCameraStageViewModel == null || (mutableLiveData = nowCameraStageViewModel.k) == null || (notesMomentTabChangedEvent = (NotesMomentTabChangedEvent) mutableLiveData.getValue()) == null || (curTab = notesMomentTabChangedEvent.getCurTab()) == null || (tag = curTab.getTag()) == null) {
                tag = "";
            }
            NowPublishViewModel nowPublishViewModel = this.f5243t;
            if (nowPublishViewModel != null && (pair = nowPublishViewModel.w) != null) {
                iIntValue = pair.getSecond().intValue();
            }
            C1772050w6a.LIZJ(fragmentActivity, tag, "recorded", iIntValue);
            return;
        }
        NowPublishViewModel nowPublishViewModel2 = this.f5243t;
        if (nowPublishViewModel2 != null) {
            nowPublishViewModel2.f5245t.setValue(nowPublishViewModel2, NowPublishViewModel.C[0], null);
        }
        if (getExchangeExitViewModel() != null) {
            MomentExitAction.BackToShoot action = MomentExitAction.BackToShoot.INSTANCE;
            Intrinsics.checkNotNullParameter(action, "action");
        }
        NowPublishViewModel nowPublishViewModel3 = this.f5243t;
        if (nowPublishViewModel3 != null) {
            C1772060w6b.LIZ.getClass();
            C1771900w6L.LIZ.onEventV3("moment_post_video_delete");
            C1773040w8B.LIZIZ();
            nowPublishViewModel3.e++;
            MutableLiveData<Boolean> mutableLiveData2 = nowPublishViewModel3.a;
            Boolean bool = Boolean.FALSE;
            mutableLiveData2.setValue(bool);
            nowPublishViewModel3.b.setValue(bool);
            if (!nowPublishViewModel3.i) {
                if (nowPublishViewModel3.d.length() > 0) {
                    C1406860mbZ.LIZ(C1795780wir.LIZ().LIZ().LIZ(nowPublishViewModel3.d));
                }
                NowPublishFileSaveHandler nowPublishFileSaveHandler = nowPublishViewModel3.g;
                if (nowPublishFileSaveHandler != null) {
                    nowPublishFileSaveHandler.LIZ(true);
                }
                NowPublishFileSaveHandler nowPublishFileSaveHandler2 = nowPublishViewModel3.h;
                if (nowPublishFileSaveHandler2 != null) {
                    nowPublishFileSaveHandler2.LIZ(true);
                }
            }
        }
    }

    @Override // X.InterfaceC1772770w7k
    public void setNowCameraInterceptor(InterfaceC1771840w6F interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.H = interceptor;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "surfaceHolder");
        C1771850w6G.LIZ("NowCameraPublishView", "video surfaceDestroyed");
    }

    public final boolean LJJII(String str) {
        if (C1795780wir.LIZ().getRelationService().needShowPublishObdBlockDialogV2()) {
            LJIJI(true, new ALambdaS211S1100000_35(this, str, 1));
            return true;
        }
        return false;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            Intrinsics.checkNotNullParameter(surfaceHolder, "surfaceHolder");
            C1771850w6G.LIZ("NowCameraPublishView", "video surfaceCreated");
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @DebugMetadata(c = "com.bytedance.alligator.tools.now.camera.publish.NowCameraPublishView$1", f = "NowCameraPublishView.kt", i = {}, l = {287}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.alligator.tools.now.camera.publish.NowCameraPublishView$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ View $actionView;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(View view, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$actionView = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NowCameraPublishView.this.new AnonymousClass1(this.$actionView, continuation);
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
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow mutableStateFlow = C1773020w89.LJ;
                C00611 c00611 = new C00611(NowCameraPublishView.this, this.$actionView, null);
                this.label = 1;
                if (FlowKt.collectLatest(mutableStateFlow, c00611, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        @DebugMetadata(c = "com.bytedance.alligator.tools.now.camera.publish.NowCameraPublishView$1$1", f = "NowCameraPublishView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.bytedance.alligator.tools.now.camera.publish.NowCameraPublishView$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C00611 extends SuspendLambda implements Function2<C370590EYc, Continuation<? super Unit>, Object> {
            public final /* synthetic */ View $actionView;
            public int label;
            public final /* synthetic */ NowCameraPublishView this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00611(NowCameraPublishView nowCameraPublishView, View view, Continuation<? super C00611> continuation) {
                super(2, continuation);
                this.this$0 = nowCameraPublishView;
                this.$actionView = view;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00611(this.this$0, this.$actionView, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(C370590EYc c370590EYc, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(c370590EYc, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    NowCameraRatio nowCameraRatio = C1770870w4g.LIZIZ;
                    NowCameraRatio nowCameraRatio2 = NowCameraRatio.One2One;
                    if (nowCameraRatio == nowCameraRatio2) {
                        CameraLayoutCalculator cameraLayoutCalculator = C1773020w89.LIZ;
                        C1773020w89.LJIIJ(this.this$0.getBtnSetPublishPermission());
                        this.this$0.LJJI(nowCameraRatio2);
                    } else {
                        CameraLayoutCalculator cameraLayoutCalculator2 = C1773020w89.LIZ;
                        C1773020w89.LJIIJ(this.this$0.getBtnSetPublishPermission());
                        this.this$0.LJJI(NowCameraRatio.Four2Three);
                    }
                    View view = this.$actionView;
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        CameraLayoutCalculator cameraLayoutCalculator3 = C1773020w89.LIZ;
                        if (cameraLayoutCalculator3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("delegate");
                            cameraLayoutCalculator3 = null;
                        }
                        marginLayoutParams.bottomMargin = cameraLayoutCalculator3.getRecordButtonBottomMargin();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                        return Unit.INSTANCE;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void LIZIZ(String str) {
        C1772180w6n c1772180w6n = C1772180w6n.LIZ;
        Keva keva = C1772180w6n.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1772180w6n.LJ());
        sb.append("has_publish_notes_before");
        keva.storeBoolean(StringBuilderCache.release(sb), true);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain().getImmediate(), null, new NowCameraPublishView$handlePublishNotes$1(this, str, null), 2, null);
    }

    public final void LIZLLL(String str) {
        C1772180w6n c1772180w6n = C1772180w6n.LIZ;
        Keva keva = C1772180w6n.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1772180w6n.LJ());
        sb.append("has_publish_notes_before");
        keva.storeBoolean(StringBuilderCache.release(sb), true);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain().getImmediate(), null, new NowCameraPublishView$handlePublishNotesAudio$1(this, str, null), 2, null);
    }

    public final void LJJI(NowCameraRatio nowCameraRatio) {
        NLEEditor nLEEditorAl1;
        float f;
        NowPublishViewModel nowPublishViewModel = this.f5243t;
        if (nowPublishViewModel != null && (nLEEditorAl1 = nowPublishViewModel.al1()) != null) {
            NLEModel nLEModelLJIIIZ = nLEEditorAl1.LJIIIZ();
            if (nowCameraRatio == NowCameraRatio.One2One) {
                f = 1.0f;
            } else {
                f = 0.75f;
            }
            nLEModelLJIIIZ.LJJLIIJ(f);
        }
        CameraLayoutCalculator cameraLayoutCalculator = C1773020w89.LIZ;
        C1773020w89.LJIIIZ(getPreviewContainer(), nowCameraRatio);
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
                CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.pu.now4", "com_bytedance_alligator_tools_now_camera_publish_NowCameraPublishView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIJJLI(boolean z) {
        if (z) {
            getBtnSetPublishPermission().setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f080a78));
            View view = (View) this.r.LIZIZ.getValue();
            if (view != null) {
                ViewExtensionsKt.LJIIJJI(view, false);
            }
            View view2 = (View) this.r.LIZLLL.getValue();
            if (view2 != null) {
                ViewExtensionsKt.LJIIJJI(view2, false);
            }
            ImageView btnTextSticker = getBtnTextSticker();
            if (btnTextSticker != null) {
                C1772870w7u.LIZLLL(btnTextSticker);
                return;
            }
            return;
        }
        getBtnSetPublishPermission().setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f080a77));
        View view3 = (View) this.r.LIZIZ.getValue();
        if (view3 != null) {
            ViewExtensionsKt.LJIIJJI(view3, true);
        }
        View view4 = (View) this.r.LIZLLL.getValue();
        if (view4 != null) {
            ViewExtensionsKt.LJIIJJI(view4, true);
        }
        ImageView btnTextSticker2 = getBtnTextSticker();
        if (btnTextSticker2 == null) {
            return;
        }
        C1772870w7u.LJIIL(btnTextSticker2);
    }

    public final void LJIIZILJ(NowSourceType nowSourceType) {
        NowSourceType nowSourceTypeBl1;
        NowSourceType nowSourceTypeInvoke;
        NowSourceType nowSourceTypeInvoke2;
        NowPublishViewModel nowPublishViewModel;
        NowPublishViewModel nowPublishViewModel2 = this.f5243t;
        if (nowPublishViewModel2 != null) {
            nowPublishViewModel2.f5245t.setValue(nowPublishViewModel2, NowPublishViewModel.C[0], nowSourceType);
        }
        if (LJIIIIZZ() && (nowPublishViewModel = this.f5243t) != null) {
            nowPublishViewModel.f = new C1772090w6e(null, null, nowSourceType, null, null, null, 0, 0, 0.0f, null, false, false, null, null, null, 0, null, null, null, null, null, null, 67108859);
        }
        NowPublishViewModel nowPublishViewModel3 = this.f5243t;
        if (nowPublishViewModel3 != null) {
            nowSourceTypeBl1 = nowPublishViewModel3.bl1();
        } else {
            nowSourceTypeBl1 = null;
        }
        if (CollectionsKt___CollectionsKt.contains(C1772100w6f.LIZLLL, nowSourceTypeBl1)) {
            LJFF();
            LJIJJLI(true);
        } else {
            LJIJJLI(false);
        }
        C1772460w7F c1772460w7F = this.z;
        Iterator it = ((ArrayList) c1772460w7F.LIZ).iterator();
        while (it.hasNext()) {
            InterfaceC1772680w7b interfaceC1772680w7b = (InterfaceC1772680w7b) it.next();
            Function0<? extends NowSourceType> function0 = c1772460w7F.LIZIZ;
            if (function0 != null) {
                nowSourceTypeInvoke = function0.invoke();
            } else {
                nowSourceTypeInvoke = null;
            }
            if (interfaceC1772680w7b.LIZJ(nowSourceTypeInvoke)) {
                Function0<? extends NowSourceType> function02 = c1772460w7F.LIZIZ;
                if (function02 != null) {
                    nowSourceTypeInvoke2 = function02.invoke();
                } else {
                    nowSourceTypeInvoke2 = null;
                }
                interfaceC1772680w7b.LIZIZ(nowSourceTypeInvoke2);
            } else {
                interfaceC1772680w7b.hide();
            }
        }
    }

    public final void LJJ(boolean z) {
        ValueAnimator valueAnimatorOfFloat;
        Float fValueOf;
        Float fValueOf2;
        TransmitHandler transmitHandler = C968003jf.LIZ;
        final PublishBottomActionLayout publishActionLayout = this.r;
        final View btnSetPublishPermission = getBtnSetPublishPermission();
        final boolean zLJIIJ = LJIIJ();
        Intrinsics.checkNotNullParameter(publishActionLayout, "publishActionLayout");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showPublishTranslateAnim, enter:");
        sb.append(z);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        final ImageView imageViewLIZIZ = publishActionLayout.LIZIZ();
        if (imageViewLIZIZ != null) {
            if (z) {
                valueAnimatorOfFloat = null;
            } else {
                valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.5f);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(imageViewLIZIZ, 9));
                Intrinsics.checkNotNull(valueAnimatorOfFloat);
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.03m8
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        imageViewLIZIZ.setScaleX(1.0f);
                        imageViewLIZIZ.setScaleY(1.0f);
                    }
                });
                valueAnimatorOfFloat.setInterpolator(new C1773990w9i());
                valueAnimatorOfFloat.setDuration(250L);
            }
            if (z) {
                fValueOf = Float.valueOf(0.0f);
                fValueOf2 = Float.valueOf(1.0f);
            } else {
                fValueOf = Float.valueOf(1.0f);
                fValueOf2 = Float.valueOf(0.0f);
            }
            Pair pair = TuplesKt.to(fValueOf, fValueOf2);
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(((Number) pair.getFirst()).floatValue(), ((Number) pair.getSecond()).floatValue());
            valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0w7E
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    float f;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object animatedValue = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    float fFloatValue = ((Float) animatedValue).floatValue();
                    View viewLIZ = publishActionLayout.LIZ();
                    if (viewLIZ != null) {
                        viewLIZ.setAlpha(fFloatValue);
                    }
                    ImageView imageView = imageViewLIZIZ;
                    if (zLJIIJ) {
                        f = fFloatValue / 2;
                    } else {
                        f = fFloatValue;
                    }
                    imageView.setAlpha(f);
                    View view = btnSetPublishPermission;
                    if (view != null) {
                        view.setAlpha(fFloatValue);
                    }
                }
            });
            valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat2.setDuration(250L);
            if (valueAnimatorOfFloat == null) {
                valueAnimatorOfFloat2.start();
                return;
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
            animatorSet.start();
        }
    }

    public final void LIZ(NowSourceType nowSourceType) {
        boolean z;
        PinchImageView ivPhotoEditPreview;
        C1772090w6e c1772090w6e;
        Bitmap bitmapLJIIZILJ;
        C1772090w6e c1772090w6e2;
        NLEEditor nLEEditorAl1;
        NLEModel nLEModelLJIIIZ;
        C1772090w6e c1772090w6e3;
        NowShootViewModel nowShootViewModel;
        NowCameraRatio nowCameraRatioCl1;
        if (nowSourceType != null && nowSourceType.isNormalMoment()) {
            C1772180w6n c1772180w6n = C1772180w6n.LIZ;
            Keva keva = C1772180w6n.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1772180w6n.LJ());
            sb.append("has_publish_moment_before");
            keva.storeBoolean(StringBuilderCache.release(sb), true);
        }
        NowSourceType nowSourceType2 = NowSourceType.ShootPicture;
        if (nowSourceType == nowSourceType2 && (nowShootViewModel = this.u) != null && (nowCameraRatioCl1 = nowShootViewModel.cl1()) != null) {
            Keva keva2 = C1770870w4g.LIZ;
            C1770870w4g.LIZ.storeInt("now_camera_last_ratio", nowCameraRatioCl1.getCode());
        }
        NowPublishViewModel nowPublishViewModel = this.f5243t;
        if (nowPublishViewModel != null && nowPublishViewModel.Ke()) {
            z = true;
        } else {
            z = false;
        }
        NowPublishViewModel nowPublishViewModel2 = this.f5243t;
        if (nowPublishViewModel2 != null && (c1772090w6e3 = nowPublishViewModel2.f) != null) {
            c1772090w6e3.LJIIL = z;
        }
        FragmentActivity fragmentActivity = null;
        if (z) {
            LJIJ(false, false);
            NowPublishViewModel nowPublishViewModel3 = this.f5243t;
            if (nowPublishViewModel3 != null && (c1772090w6e = nowPublishViewModel3.f) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("handlePublishWithTextSticker, publishContentType: ");
                sb2.append(C1772100w6f.LIZIZ(c1772090w6e));
                C1771850w6G.LJI("NowCameraPublishView", StringBuilderCache.release(sb2));
                InterfaceC1771430w5a interfaceC1771430w5a = this.k;
                if (interfaceC1771430w5a != null && (bitmapLJIIZILJ = interfaceC1771430w5a.LJIIZILJ(null, null, true)) != null) {
                    C730180Sdp c730180Sdp = this.j;
                    if (c730180Sdp != null) {
                        c730180Sdp.LIZ(false);
                    }
                    c1772090w6e.LJIILIIL.clear();
                    NowPublishViewModel nowPublishViewModel4 = this.f5243t;
                    if (nowPublishViewModel4 != null && (nLEEditorAl1 = nowPublishViewModel4.al1()) != null && (nLEModelLJIIIZ = nLEEditorAl1.LJIIIZ()) != null) {
                        c1772090w6e.LJIILIIL.addAll(C730390SeA.LIZLLL(nLEModelLJIIIZ));
                    }
                    NowPublishViewModel nowPublishViewModel5 = this.f5243t;
                    if (nowPublishViewModel5 != null) {
                        nowPublishViewModel5.dl1(bitmapLJIIZILJ);
                    }
                    NowPublishViewModel nowPublishViewModel6 = this.f5243t;
                    if (nowPublishViewModel6 != null && (c1772090w6e2 = nowPublishViewModel6.f) != null) {
                        String str = c1772090w6e2.LJFF;
                        NowSourceType nowSourceType3 = c1772090w6e2.LIZJ;
                        if (nowSourceType3 == null) {
                            nowSourceType3 = NowSourceType.UploadPicture;
                        }
                        if (str != null) {
                            LJIILLIIL(str, bitmapLJIIZILJ, nowSourceType3);
                        } else {
                            LJIILJJIL(c1772090w6e2, false);
                        }
                        InterfaceC1771430w5a interfaceC1771430w5a2 = this.k;
                        if (interfaceC1771430w5a2 != null) {
                            interfaceC1771430w5a2.setVisibility(4);
                        }
                        NowPublishViewModel nowPublishViewModel7 = this.f5243t;
                        if (nowPublishViewModel7 != null) {
                            Context context = getContext();
                            if (context instanceof FragmentActivity) {
                                fragmentActivity = (FragmentActivity) context;
                            }
                            nowPublishViewModel7.el1(fragmentActivity, new NowCameraPublishView$handlePublishWithTextSticker$1$2(this));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (nowSourceType != nowSourceType2 && !CollectionsKt___CollectionsKt.contains(C1772100w6f.LIZLLL, nowSourceType)) {
            if (CollectionsKt___CollectionsKt.contains(C1772100w6f.LIZIZ, nowSourceType) && (ivPhotoEditPreview = getIvPhotoEditPreview()) != null) {
                ivPhotoEditPreview.LJIIIIZZ(new ALambdaS919S0100000_35(this, 22), AFLambdaS393S0000000_35.get$arr$(2));
                return;
            }
            return;
        }
        NowPublishViewModel nowPublishViewModel8 = this.f5243t;
        if (nowPublishViewModel8 == null) {
            return;
        }
        Context context2 = getContext();
        if (context2 instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context2;
        }
        nowPublishViewModel8.el1(fragmentActivity, new NowCameraPublishView$handlePublish$3(this));
    }

    public final void LJIJJ(String str) {
        int iLIZ;
        FragmentManager supportFragmentManager;
        MomentPageStage momentPageStage;
        FragmentActivity fragmentActivity;
        C1772180w6n c1772180w6n = C1772180w6n.LIZ;
        Keva keva = C1772180w6n.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1772180w6n.LJ());
        sb.append("has_pulled_up_permission_panel");
        keva.storeBoolean(StringBuilderCache.release(sb), true);
        boolean zLJIIIIZZ = LJIIIIZZ();
        Intrinsics.checkNotNullParameter(c1772180w6n, "<this>");
        int iLIZLLL = C1772180w6n.LIZLLL(zLJIIIIZZ);
        int i = C1772470w7G.LJ;
        if (iLIZLLL != i && iLIZLLL != C1772470w7G.LIZ()) {
            if (LJIIIIZZ() || C1795780wir.LIZ().getRelationService().LJII()) {
                iLIZ = C1772470w7G.LIZ();
            } else {
                iLIZ = i;
            }
        } else {
            iLIZ = iLIZLLL;
        }
        InterfaceC1772210w6q relationService = C1795780wir.LIZ().getRelationService();
        Context context = getContext();
        String string = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        } else {
            supportFragmentManager = null;
        }
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(i), Integer.valueOf(C1772470w7G.LIZ())});
        ALambdaS38S1101000_35 aLambdaS38S1101000_35 = new ALambdaS38S1101000_35(iLIZLLL, str, this, 0);
        NowCameraStageViewModel nowCameraStageViewModel = this.s;
        if (nowCameraStageViewModel != null) {
            momentPageStage = nowCameraStageViewModel.d;
        } else {
            momentPageStage = null;
        }
        if (momentPageStage == MomentPageStage.NOTES_PUBLISH) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(getContext().getResources().getString(R.string.__res_0x7f112391));
            C1795780wir.LIZ().LJIIIIZZ().LJIJ();
            sb2.append("喊话");
            string = StringBuilderCache.release(sb2);
        } else if (((Boolean) MomentStoryMixExp.LIZ.getValue()).booleanValue()) {
            BrandService brandService = BrandService.INSTANCE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(getContext().getResources().getString(R.string.__res_0x7f112391));
            sb3.append("{social_brand}");
            string = brandService.getString(StringBuilderCache.release(sb3));
        }
        LJIIIIZZ();
        this.D = relationService.LJ(supportFragmentManager, iLIZ, listListOf, aLambdaS38S1101000_35, string, new ALambdaS919S0100000_35(this, 41), new ALambdaS919S0100000_35(this, 42));
    }

    public final void LJJIII(Integer num) {
        int iIntValue;
        String string;
        NowPublishViewModel nowPublishViewModel;
        C1772090w6e c1772090w6eLIZ;
        C1772180w6n c1772180w6n = C1772180w6n.LIZ;
        boolean zLJIIIIZZ = LJIIIIZZ();
        Intrinsics.checkNotNullParameter(c1772180w6n, "<this>");
        int iLIZLLL = C1772180w6n.LIZLLL(zLJIIIIZZ);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = iLIZLLL;
        }
        if (iIntValue != iLIZLLL) {
            C1772180w6n.LJI(iIntValue, "last_choose_permission_in_one_process", LJIIIIZZ());
        }
        if (iIntValue != C1772470w7G.LIZ && (nowPublishViewModel = this.f5243t) != null) {
            C1772090w6e c1772090w6e = nowPublishViewModel.f;
            if (c1772090w6e != null) {
                c1772090w6eLIZ = C1772090w6e.LIZ(c1772090w6e, null, null, 0, 0, iIntValue, null, null, 67043327);
            } else {
                c1772090w6eLIZ = null;
            }
            nowPublishViewModel.f = c1772090w6eLIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changePermissionRelatedStatusV2 permission -> ");
        sb.append(iIntValue);
        C1771850w6G.LIZ("NotesPublishToFriends", StringBuilderCache.release(sb));
        if (iIntValue == C1772470w7G.LJ) {
            getIvPermissionView().setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f081e02));
            getTvPermissionView().setText(getContext().getString(R.string.__res_0x7f112e44, getContext().getString(R.string.__res_0x7f112d8b), Integer.valueOf(C1795780wir.LIZ().getRelationService().LJI())));
        } else if (iIntValue == C1772470w7G.LIZ()) {
            getIvPermissionView().setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f081e03));
            TextView tvPermissionView = getTvPermissionView();
            if (C1795780wir.LIZ().getRelationService().LJII()) {
                string = C1795780wir.LIZ().LJII().LJIJ();
            } else {
                string = getContext().getString(R.string.__res_0x7f11721c);
                Intrinsics.checkNotNull(string);
            }
            tvPermissionView.setText(string);
        } else {
            getIvPermissionView().setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f081e01));
            getTvPermissionView().setText(getContext().getString(R.string.__res_0x7f112e43));
        }
        View btnSetPublishPermission = getBtnSetPublishPermission();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getContext().getString(R.string.__res_0x7f112e36));
        sb2.append((Object) getTvPermissionView().getText());
        btnSetPublishPermission.setContentDescription(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NowCameraPublishView(Context context) {
        NowCameraStageViewModel nowCameraStageViewModelLIZ;
        NowPublishViewModel nowPublishViewModelLIZ;
        NowShootViewModel nowShootViewModelLIZ;
        FragmentActivity fragmentActivity;
        FragmentActivity fragmentActivity2;
        FragmentActivity fragmentActivity3;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        CoroutineScope coroutineScopeMainScope = CoroutineScopeKt.MainScope();
        this.a = coroutineScopeMainScope;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS560S0200000_35(this, context, 4));
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 38));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 34));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 33));
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 36));
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 37));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 35));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 43));
        this.f5242m = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 20));
        this.n = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 32));
        this.o = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 41));
        this.p = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 42));
        this.q = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 21));
        boolean z = context instanceof FragmentActivity;
        if (z && (fragmentActivity3 = (FragmentActivity) context) != null) {
            nowCameraStageViewModelLIZ = C1771790w6A.LIZ(fragmentActivity3);
        } else {
            nowCameraStageViewModelLIZ = null;
        }
        this.s = nowCameraStageViewModelLIZ;
        if (z && (fragmentActivity2 = (FragmentActivity) context) != null) {
            NowPublishViewModel.B.getClass();
            nowPublishViewModelLIZ = C1771980w6T.LIZ(fragmentActivity2);
        } else {
            nowPublishViewModelLIZ = null;
        }
        this.f5243t = nowPublishViewModelLIZ;
        if (z && (fragmentActivity = (FragmentActivity) context) != null) {
            nowShootViewModelLIZ = C1352000lB5.LIZ(fragmentActivity);
        } else {
            nowShootViewModelLIZ = null;
        }
        this.u = nowShootViewModelLIZ;
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(context, 40));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(context, 0));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(context, 39));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(context, 23));
        this.z = new C1772460w7F();
        this.F = C1795780wir.LIZ().LJIIIIZZ().LJIILJJIL();
        this.G = C1795780wir.LIZ().LJIIIIZZ().LJIJJ();
        View.inflate(context, R.layout.__res_0x7f0d2036, this);
        setFocusable(true);
        setClickable(true);
        setImportantForAccessibility(2);
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y_w_res_0x7f0aa4e9);
        View viewInflate = (viewStub == null || (viewInflate = viewStub.inflate()) == null) ? this : viewInflate;
        PublishBottomActionLayout publishBottomActionLayout = new PublishBottomActionLayout(viewInflate);
        this.r = publishBottomActionLayout;
        ViewStub btnSetPublishPermissionStub = getBtnSetPublishPermissionStub();
        if (btnSetPublishPermissionStub != null) {
            btnSetPublishPermissionStub.inflate();
        }
        ViewStub photoEditHintViewStub = getPhotoEditHintViewStub();
        if (photoEditHintViewStub != null) {
            photoEditHintViewStub.inflate();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sfr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.I = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        BuildersKt__Builders_commonKt.launch$default(coroutineScopeMainScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass1(viewInflate, null), 2, null);
        ImageView imageViewLIZIZ = publishBottomActionLayout.LIZIZ();
        if (imageViewLIZIZ != null) {
            imageViewLIZIZ.setImageResource(R.drawable.__res_0x7f081e00);
        }
        C1772340w73 c1772340w73LIZLLL = C1795780wir.LIZ().getUiService().LIZLLL();
        View btnSetPublishPermission = getBtnSetPublishPermission();
        Intrinsics.checkNotNullExpressionValue(btnSetPublishPermission, "<get-btnSetPublishPermission>(...)");
        ViewGroup.LayoutParams layoutParams = btnSetPublishPermission.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1772340w73LIZLLL.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(btnSetPublishPermission, layoutParams);
            Integer num = c1772340w73LIZLLL.LJI;
            if (num != null) {
                getBtnSetPublishPermission().setBackgroundColor(num.intValue());
            }
            if (c1772340w73LIZLLL.LIZJ != null) {
                getTvPermissionView().setTextSize(r0.intValue());
            } else {
                getTvPermissionView().setTextSize(1, c1772340w73LIZLLL.LIZIZ);
            }
            String str = c1772340w73LIZLLL.LJ;
            if (str != null) {
                getTvPermissionViewPrefix().setVisibility(0);
                getTvPermissionViewPrefix().setText(str);
                if (c1772340w73LIZLLL.LIZJ != null) {
                    getTvPermissionViewPrefix().setTextSize(r0.intValue());
                } else {
                    getTvPermissionViewPrefix().setTextSize(1, c1772340w73LIZLLL.LIZIZ);
                }
            }
            Typeface typeface = c1772340w73LIZLLL.LIZLLL;
            if (typeface != null) {
                getTvPermissionViewPrefix().setTypeface(typeface);
                getTvPermissionView().setTypeface(typeface);
            }
            if (c1772340w73LIZLLL.LJFF > 0) {
                ImageView ivPermissionView = getIvPermissionView();
                Intrinsics.checkNotNullExpressionValue(ivPermissionView, "<get-ivPermissionView>(...)");
                ViewGroup.LayoutParams layoutParams2 = ivPermissionView.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1772340w73LIZLLL.LJFF, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1772340w73LIZLLL.LJFF, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(ivPermissionView, layoutParams2);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            } else {
                getIvPermissionView().setVisibility(8);
                TextView tvPermissionViewPrefix = getTvPermissionViewPrefix();
                Intrinsics.checkNotNullExpressionValue(tvPermissionViewPrefix, "<get-tvPermissionViewPrefix>(...)");
                ViewGroup.LayoutParams layoutParams3 = tvPermissionViewPrefix.getLayoutParams();
                if (layoutParams3 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                    marginLayoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tvPermissionViewPrefix, marginLayoutParams);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
            }
            TextView tvPermissionView = getTvPermissionView();
            Intrinsics.checkNotNullExpressionValue(tvPermissionView, "<get-tvPermissionView>(...)");
            ViewGroup.LayoutParams layoutParams4 = tvPermissionView.getLayoutParams();
            if (layoutParams4 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4;
                marginLayoutParams2.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tvPermissionView, marginLayoutParams2);
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                Drawable drawableLIZ = C08G9.LIZ(R.color.__res_0x7f060158, context2);
                View view = (View) publishBottomActionLayout.LIZIZ.getValue();
                if (view != null) {
                    view.setBackground(drawableLIZ);
                }
                View view2 = (View) publishBottomActionLayout.LIZLLL.getValue();
                if (view2 != null) {
                    view2.setBackground(drawableLIZ);
                }
                View view3 = (View) publishBottomActionLayout.LIZIZ.getValue();
                if (view3 != null) {
                    C1772870w7u.LIZ(view3);
                    C1772870w7u.LJII(view3, new ALambdaS919S0100000_35(this, 23));
                }
                View view4 = (View) publishBottomActionLayout.LIZLLL.getValue();
                if (view4 != null) {
                    C1772870w7u.LIZ(view4);
                    C1772870w7u.LJII(view4, new ALambdaS919S0100000_35(this, 24));
                }
                ImageView imageViewLIZIZ2 = publishBottomActionLayout.LIZIZ();
                if (imageViewLIZIZ2 != null) {
                    C1772870w7u.LJII(imageViewLIZIZ2, new ALambdaS919S0100000_35(this, 25));
                }
                C1771650w5w topNavigationBarViewModel = getTopNavigationBarViewModel();
                if (topNavigationBarViewModel != null) {
                    topNavigationBarViewModel.i = new ALambdaS866S0100000_35(this, 24);
                }
                View btnSetPublishPermission2 = getBtnSetPublishPermission();
                Intrinsics.checkNotNullExpressionValue(btnSetPublishPermission2, "<get-btnSetPublishPermission>(...)");
                C1772870w7u.LJI(btnSetPublishPermission2, new ALambdaS919S0100000_35(this, 26));
                SimpleDraweeView photoEditHintAnimationView = getPhotoEditHintAnimationView();
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri("http://p6-social-nearby.byteimg.com/tos-cn-i-i8dyor1tzj/48e87a4e3349d050d267566a73c48167.webp~tplv-i8dyor1tzj-1.image");
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                photoEditHintAnimationView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public final void LJIILJJIL(C1772090w6e shootInfo, boolean z) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(shootInfo, "shootInfo");
        PinchImageView ivPhotoEditPreview = getIvPhotoEditPreview();
        Intrinsics.checkNotNullExpressionValue(ivPhotoEditPreview, "<get-ivPhotoEditPreview>(...)");
        C1772870w7u.LIZLLL(ivPhotoEditPreview);
        ImageView ivPrimaryPreview = getIvPrimaryPreview();
        Intrinsics.checkNotNullExpressionValue(ivPrimaryPreview, "<get-ivPrimaryPreview>(...)");
        C1772870w7u.LJIIL(ivPrimaryPreview);
        Bitmap bitmap = shootInfo.LIZLLL;
        if (bitmap != null) {
            getIvPrimaryPreview().setImageBitmap(bitmap);
        }
        NowPublishViewModel nowPublishViewModel = this.f5243t;
        if (nowPublishViewModel != null) {
            Context context = getContext();
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
            nowPublishViewModel.cl1(fragmentActivity, shootInfo, z);
        }
    }

    public final void LJIJI(boolean z, Function0 function0) {
        FragmentActivity fragmentActivity;
        String stringExtra;
        FragmentManager supportFragmentManager;
        Intent intent;
        Context context = getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
            if (fragmentActivity == null || (intent = fragmentActivity.getIntent()) == null || (stringExtra = intent.getStringExtra("shoot_way")) == null) {
            }
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            if (fragmentActivity == null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                C1795780wir.LIZ().getRelationService().LJIIIZ(supportFragmentManager, new NewMomentFriendsManageParams("", stringExtra, "", "camera_publish", new ALambdaS537S0200000_12(booleanRef, (Ref.BooleanRef) function0, (Function0<Unit>) 1)), new ALambdaS92S0210000_35(booleanRef, this, true, 0), z);
                return;
            }
        }
        fragmentActivity = null;
        stringExtra = "close_friends_moment";
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        if (fragmentActivity == null) {
        }
    }

    public final void LJIJ(final boolean z, boolean z2) {
        ValueAnimator valueAnimator = this.C;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f = 1.0f;
        if (!z2) {
            View photoEditHintView = getPhotoEditHintView();
            if (photoEditHintView != null) {
                if (!z) {
                    f = 0.0f;
                }
                photoEditHintView.setAlpha(f);
            }
            View photoEditHintView2 = getPhotoEditHintView();
            if (photoEditHintView2 != null) {
                if (z) {
                    C1772870w7u.LJIIL(photoEditHintView2);
                    return;
                } else {
                    C1772870w7u.LIZJ(photoEditHintView2);
                    return;
                }
            }
            return;
        }
        Float fValueOf = null;
        if (z) {
            View photoEditHintView3 = getPhotoEditHintView();
            if (photoEditHintView3 != null && C1772870w7u.LJFF(photoEditHintView3)) {
                View photoEditHintView4 = getPhotoEditHintView();
                if (photoEditHintView4 != null) {
                    fValueOf = Float.valueOf(photoEditHintView4.getAlpha());
                }
                if (Intrinsics.areEqual(fValueOf, 1.0f)) {
                    return;
                }
            }
        } else {
            View photoEditHintView5 = getPhotoEditHintView();
            if (photoEditHintView5 != null && C1772870w7u.LJ(photoEditHintView5)) {
                View photoEditHintView6 = getPhotoEditHintView();
                if (photoEditHintView6 != null) {
                    fValueOf = Float.valueOf(photoEditHintView6.getAlpha());
                }
                if (Intrinsics.areEqual(fValueOf, 0.0f)) {
                    return;
                }
            }
        }
        View photoEditHintView7 = getPhotoEditHintView();
        if (photoEditHintView7 != null) {
            float alpha = photoEditHintView7.getAlpha();
            final ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 5000);
            valueAnimatorOfInt.setDuration(5000L);
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new FloatEvaluator(), Float.valueOf(alpha), Integer.valueOf(z ? 1 : 0));
            this.C = valueAnimatorOfObject;
            if (valueAnimatorOfObject != null) {
                valueAnimatorOfObject.setDuration(250L);
            }
            ValueAnimator valueAnimator2 = this.C;
            if (valueAnimator2 != null) {
                TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new Animator.AnimatorListener() { // from class: X.0w7R
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        if (z) {
                            valueAnimatorOfInt.start();
                            View photoEditHintView8 = this.getPhotoEditHintView();
                            if (photoEditHintView8 != null) {
                                C1772870w7u.LJIIL(photoEditHintView8);
                            }
                        }
                    }
                });
            }
            ValueAnimator valueAnimator3 = this.C;
            if (valueAnimator3 != null) {
                valueAnimator3.addUpdateListener(new AUListenerS219S0100000_35(this, 4));
            }
            ValueAnimator valueAnimator4 = this.C;
            if (valueAnimator4 != null) {
                TimonTransmit.android_animation_Animator_addListener(valueAnimator4, new Animator.AnimatorListener() { // from class: X.0w7X
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        View photoEditHintView8;
                        if (!z && (photoEditHintView8 = this.getPhotoEditHintView()) != null) {
                            C1772870w7u.LIZJ(photoEditHintView8);
                        }
                    }
                });
            }
            Intrinsics.checkNotNull(valueAnimatorOfInt);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0w7Y
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    View photoEditHintView8 = this.a.getPhotoEditHintView();
                    if (photoEditHintView8 != null) {
                        C1772870w7u.LIZJ(photoEditHintView8);
                    }
                }
            });
            ValueAnimator valueAnimator5 = this.C;
            if (valueAnimator5 != null) {
                valueAnimator5.start();
            }
        }
    }

    public final boolean LJ(String str, String str2) {
        C1772090w6e c1772090w6e;
        Pair<? extends List<Float>, Integer> pair;
        Pair<Bitmap, String> pairLJ;
        if (this.F && LJIIJ()) {
            C1772500w7J c1772500w7J = this.f5241J;
            if (c1772500w7J == null || (pairLJ = c1772500w7J.LJ()) == null) {
                pairLJ = TuplesKt.to(null, "");
            }
            Bitmap first = pairLJ.getFirst();
            String second = pairLJ.getSecond();
            if (first == null) {
                return false;
            }
            if (StringsKt__StringsKt.isBlank(second)) {
                DialogFragment dialogFragment = this.D;
                if (dialogFragment != null) {
                    try {
                        dialogFragment.dismissAllowingStateLoss();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.all1.t.now.cam1.pu.now4", "ifblo3clofripub", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("dismiss PublishPermissionDialog when notes text is blank, e: ");
                        sb.append(e.getMessage());
                        C1771850w6G.LJIIIIZZ(StringBuilderCache.release(sb));
                    }
                }
                C1773190w8Q c1773190w8Q = CukaieToast.LJ;
                Context context = getContext();
                Context context2 = getContext();
                C1795780wir.LIZ().LJIIIIZZ().LJIJ();
                C1773190w8Q.LIZLLL(c1773190w8Q, context, context2.getString(R.string.__res_0x7f116456, "喊话")).LIZ();
                return false;
            }
        }
        if (this.G && LJIIIZ()) {
            NowPublishViewModel nowPublishViewModel = this.f5243t;
            if (nowPublishViewModel != null && (pair = nowPublishViewModel.w) != null) {
                List<Float> first2 = pair.getFirst();
                int iIntValue = pair.getSecond().intValue();
                if (first2.isEmpty() || iIntValue <= 0) {
                    C1773190w8Q c1773190w8Q2 = CukaieToast.LJ;
                    Context context3 = getContext();
                    Context context4 = getContext();
                    C1795780wir.LIZ().LJIIIIZZ().LJIJ();
                    C1773190w8Q.LIZLLL(c1773190w8Q2, context3, context4.getString(R.string.__res_0x7f116456, "喊话")).LIZ();
                }
            }
            return false;
        }
        NowPublishViewModel nowPublishViewModel2 = this.f5243t;
        if (nowPublishViewModel2 == null || (c1772090w6e = nowPublishViewModel2.f) == null || c1772090w6e.LJIILLIIL != C1772470w7G.LJ || C1795780wir.LIZ().getRelationService().LJI() != 0 || Intrinsics.areEqual(str2, "click_close_friends_cell")) {
            return false;
        }
        LJIJI(true, new ALambdaS211S1100000_35(this, str, 0));
        return true;
    }

    public final void LJII(Fragment fragment, View view) {
        MutableLiveData mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4;
        MutableLiveData<Boolean> mutableLiveData5;
        MutableLiveData<Boolean> mutableLiveData6;
        MutableLiveData<Boolean> mutableLiveData7;
        MutableLiveData<Boolean> mutableLiveData8;
        NowPublishViewModel nowPublishViewModel;
        final NLEEditor nLEEditorAl1;
        NowCameraRatio nowCameraRatioZk1;
        float f;
        NowRecordConfig nowRecordConfig;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.B = fragment;
        this.A = fragment;
        this.s = C1771790w6A.LIZ(fragment.requireActivity());
        NowPublishViewModel nowPublishViewModel2 = this.f5243t;
        CameraLayoutCalculator cameraLayoutCalculator = null;
        if (nowPublishViewModel2 != null) {
            NowShootViewModel nowShootViewModel = this.u;
            if (nowShootViewModel != null) {
                nowRecordConfig = nowShootViewModel.c;
            } else {
                nowRecordConfig = null;
            }
            String strCameraModeMobValue = IMomentCameraFragmentKt.cameraModeMobValue(nowRecordConfig);
            Intrinsics.checkNotNullParameter(strCameraModeMobValue, "<set-?>");
            nowPublishViewModel2.o = strCameraModeMobValue;
        }
        NowPublishViewModel nowPublishViewModel3 = this.f5243t;
        if (nowPublishViewModel3 != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (nowPublishViewModel3.l == null) {
                C1114880f0d c1114880f0d = new C1114880f0d();
                nowPublishViewModel3.l = c1114880f0d;
                c1114880f0d.init(context);
            }
        }
        FragmentActivity activity = fragment.getActivity();
        if (activity != null && (nowPublishViewModel = this.f5243t) != null && (nLEEditorAl1 = nowPublishViewModel.al1()) != null) {
            NowPublishViewModel nowPublishViewModel4 = this.f5243t;
            if (nowPublishViewModel4 != null) {
                nowCameraRatioZk1 = nowPublishViewModel4.Zk1();
            } else {
                nowCameraRatioZk1 = null;
            }
            NLEModel nLEModelLJIIIZ = nLEEditorAl1.LJIIIZ();
            if (nowCameraRatioZk1 == NowCameraRatio.One2One) {
                f = 1.0f;
            } else {
                f = 0.75f;
            }
            nLEModelLJIIIZ.LJJLIIJ(f);
            nLEEditorAl1.LIZJ();
            InterfaceC1771430w5a interfaceC1771430w5aCreateTextStickerMaterial = new MomentTextStickerMaterialFactory().createTextStickerMaterial(new ALambdaS508S0200000_35(this, activity, 3));
            interfaceC1771430w5aCreateTextStickerMaterial.LJIILL(getDeleteArea());
            interfaceC1771430w5aCreateTextStickerMaterial.LJI(new ALambdaS866S0100000_35(this, 22), new ALambdaS919S0100000_35(this, 19), new ALambdaS919S0100000_35(this, 20));
            interfaceC1771430w5aCreateTextStickerMaterial.LJFF(AFLambdaS333S0000000_35.get$arr$(131), new ALambdaS919S0100000_35(this, 21));
            this.k = interfaceC1771430w5aCreateTextStickerMaterial;
            C730230Sdu c730230Sdu = new C730230Sdu();
            c730230Sdu.LJ = nLEEditorAl1;
            c730230Sdu.LIZIZ("text_sticker_material", interfaceC1771430w5aCreateTextStickerMaterial);
            c730230Sdu.LIZIZ = false;
            c730230Sdu.LIZJ = activity;
            c730230Sdu.LIZLLL = fragment;
            GestureScene scene = GestureScene.NOW;
            Intrinsics.checkNotNullParameter(scene, "scene");
            c730230Sdu.LJI = scene;
            c730230Sdu.LJIILIIL = activity;
            C730180Sdp c730180SdpLIZ = c730230Sdu.LIZ();
            this.j = c730180SdpLIZ;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uho);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            c730180SdpLIZ.LJ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            C730180Sdp c730180Sdp = this.j;
            if (c730180Sdp != null) {
                c730180Sdp.LIZIZ("text_sticker_material");
            }
            nLEEditorAl1.addConsumer(new NLEEditorListener() { // from class: com.bytedance.alligator.tools.now.camera.publish.NowCameraPublishView$initPreview$1
                @Override // com.bytedance.ies.nle.editor_jni.NLEEditorListener
                public final void onChanged() {
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS560S0200000_35(this.LIZ, nLEEditorAl1, 3));
                }
            });
        }
        FragmentActivity activity2 = fragment.getActivity();
        if (activity2 != null) {
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y3o);
            if (viewGroup.getChildCount() <= 0) {
                C728840Sbf c728840SbfLIZIZ = C1795780wir.LIZ().getUiService().LIZIZ(activity2);
                this.l = c728840SbfLIZIZ;
                viewGroup.addView(c728840SbfLIZIZ.LIZ, -1, -1);
                CameraLayoutCalculator cameraLayoutCalculator2 = C1773020w89.LIZ;
                ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                CameraLayoutCalculator cameraLayoutCalculator3 = C1773020w89.LIZ;
                if (cameraLayoutCalculator3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("delegate");
                } else {
                    cameraLayoutCalculator = cameraLayoutCalculator3;
                }
                marginLayoutParams.bottomMargin = cameraLayoutCalculator.LJ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams);
            }
        }
        getIvPhotoEditPreview().setOnSingleTap(new ALambdaS919S0100000_35(this, 36));
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Tap2TextOnTouchListener tap2TextOnTouchListener = new Tap2TextOnTouchListener(context2);
        tap2TextOnTouchListener.a = new ALambdaS919S0100000_35(this, 40);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(getIvPrimaryPreview(), tap2TextOnTouchListener);
        NowPublishViewModel nowPublishViewModel5 = this.f5243t;
        if (nowPublishViewModel5 != null && (mutableLiveData8 = nowPublishViewModel5.p) != null) {
            mutableLiveData8.observe(this, new C383190EtW(new ALambdaS919S0100000_35(this, 37)));
        }
        NowPublishViewModel nowPublishViewModel6 = this.f5243t;
        if (nowPublishViewModel6 != null && (mutableLiveData7 = nowPublishViewModel6.s) != null) {
            mutableLiveData7.observe(this, new C383190EtW(new ALambdaS919S0100000_35(this, 38)));
        }
        ImageView btnTextSticker = getBtnTextSticker();
        if (btnTextSticker != null) {
            btnTextSticker.setContentDescription(getContext().getString(R.string.__res_0x7f1123a6));
        }
        ImageView btnTextSticker2 = getBtnTextSticker();
        if (btnTextSticker2 != null) {
            C1772870w7u.LJI(btnTextSticker2, new ALambdaS919S0100000_35(this, 39));
        }
        C1772460w7F c1772460w7F = this.z;
        ALambdaS866S0100000_35 aLambdaS866S0100000_35 = new ALambdaS866S0100000_35(this, 25);
        c1772460w7F.getClass();
        c1772460w7F.LIZIZ = aLambdaS866S0100000_35;
        c1772460w7F.LIZ(new ALambdaS560S0200000_35(this, view, 2), this.F);
        c1772460w7F.LIZ(new ALambdaS866S0100000_35(this, 28), true);
        c1772460w7F.LIZ(new ALambdaS866S0100000_35(this, 29), true);
        c1772460w7F.LIZ(new ALambdaS866S0100000_35(this, 30), true);
        NowPublishViewModel nowPublishViewModel7 = this.f5243t;
        if (nowPublishViewModel7 != null && (mutableLiveData6 = nowPublishViewModel7.b) != null) {
            mutableLiveData6.observe(this, new C383190EtW(new ALambdaS919S0100000_35(this, 28)));
        }
        NowPublishViewModel nowPublishViewModel8 = this.f5243t;
        if (nowPublishViewModel8 != null && (mutableLiveData5 = nowPublishViewModel8.q) != null) {
            mutableLiveData5.observe(this, new C383190EtW(new ALambdaS919S0100000_35(this, 29)));
        }
        NowPublishViewModel nowPublishViewModel9 = this.f5243t;
        if (nowPublishViewModel9 != null && (mutableLiveData4 = nowPublishViewModel9.a) != null) {
            mutableLiveData4.observe(this, new C383190EtW(new ALambdaS919S0100000_35(this, 30)));
        }
        NowShootViewModel nowShootViewModel2 = this.u;
        if (nowShootViewModel2 != null && (mutableLiveData3 = nowShootViewModel2.H) != null) {
            mutableLiveData3.observe(this, new C383190EtW(new ALambdaS919S0100000_35(this, 31)));
        }
        NowCameraStageViewModel nowCameraStageViewModel = this.s;
        if (nowCameraStageViewModel != null) {
            nowCameraStageViewModel.al1(this, Priority.NORMAL, new ALambdaS919S0100000_35(this, 32));
        }
        getIvPhotoEditPreview().setScaleListener(new InterfaceC1804520wwx() { // from class: X.0w7V
            @Override // X.InterfaceC1804520wwx
            public final void LLILIL() {
                ImageView imageViewLIZIZ = this.LIZ.r.LIZIZ();
                if (imageViewLIZIZ != null) {
                    imageViewLIZIZ.setClickable(true);
                }
            }

            @Override // X.InterfaceC1804520wwx
            public final void LIZ() {
                ImageView imageViewLIZIZ = this.LIZ.r.LIZIZ();
                if (imageViewLIZIZ != null) {
                    imageViewLIZIZ.setClickable(false);
                }
                this.LIZ.LJIJ(false, true);
            }
        });
        NowPublishViewModel nowPublishViewModel10 = this.f5243t;
        if (nowPublishViewModel10 != null && (mutableLiveData2 = nowPublishViewModel10.r) != null) {
            mutableLiveData2.observe(this, new C383190EtW(new ALambdaS919S0100000_35(this, 33)));
        }
        LJIIIIZZ();
        Fragment fragment2 = this.A;
        if (fragment2 != null) {
            C1795780wir.LIZ().getRelationService().LIZ().observe(fragment2, new C383190EtW(new ALambdaS919S0100000_35(this, 34)));
        }
        NowPublishViewModel nowPublishViewModel11 = this.f5243t;
        if (nowPublishViewModel11 != null && (mutableLiveData = nowPublishViewModel11.A) != null) {
            mutableLiveData.observe(this, new C383190EtW(new ALambdaS919S0100000_35(this, 35)));
        }
    }

    public final void LJIILL(String str, String str2, boolean z) {
        C1772090w6e c1772090w6e;
        C1772090w6e c1772090w6eLIZ;
        MomentPageStage momentPageStage;
        NowPublishViewModel nowPublishViewModel;
        C1773040w8B.LIZIZ();
        C1771850w6G.LJIIIIZZ("publish action, click");
        NowSourceType nowSourceType = null;
        if (this.F) {
            NowCameraStageViewModel nowCameraStageViewModel = this.s;
            if (nowCameraStageViewModel != null) {
                momentPageStage = nowCameraStageViewModel.d;
            } else {
                momentPageStage = null;
            }
            if (momentPageStage == MomentPageStage.NOTES_PUBLISH) {
                if (LJIIIZ() && (nowPublishViewModel = this.f5243t) != null) {
                    nowPublishViewModel.x.setValue(Boolean.TRUE);
                }
                if (z && LJJII(str)) {
                    return;
                }
                if (LJIIJJI()) {
                    LJIJJ("publish");
                    return;
                } else {
                    if (LJ(str, str2)) {
                        return;
                    }
                    if (LJIIIZ()) {
                        LIZLLL(str);
                        return;
                    } else {
                        LIZIZ(str);
                        return;
                    }
                }
            }
        }
        if (z && LJJII("")) {
            return;
        }
        if (LJIIJJI()) {
            LJIJJ("publish");
            return;
        }
        if (LJ(str, str2)) {
            return;
        }
        NowPublishViewModel nowPublishViewModel2 = this.f5243t;
        if (nowPublishViewModel2 != null) {
            C1772090w6e c1772090w6e2 = nowPublishViewModel2.f;
            if (c1772090w6e2 != null) {
                c1772090w6eLIZ = C1772090w6e.LIZ(c1772090w6e2, null, null, 0, 0, 0, null, str, 65011711);
            } else {
                c1772090w6eLIZ = null;
            }
            nowPublishViewModel2.f = c1772090w6eLIZ;
        }
        NowPublishViewModel nowPublishViewModel3 = this.f5243t;
        if (nowPublishViewModel3 != null && (c1772090w6e = nowPublishViewModel3.f) != null) {
            nowSourceType = c1772090w6e.LIZJ;
        }
        LIZ(nowSourceType);
    }

    public final void LJIILLIIL(final String path, Bitmap bitmap, final NowSourceType sourceType) {
        final Pair pair;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NowCameraPublishView, onSinglePhotoSelected path= ");
        sb.append(path);
        sb.append(", bitmap = ");
        sb.append(bitmap);
        sb.append(", sourceType = ");
        sb.append(sourceType);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        NowCameraRatio nowCameraRatioZk1 = null;
        C1772090w6e c1772090w6e = null;
        if (bitmap != null) {
            getIvPhotoEditPreview().LJIILLIIL(bitmap);
            getIvPhotoEditPreview().LJIILIIL(true);
            ImageView ivPrimaryPreview = getIvPrimaryPreview();
            Intrinsics.checkNotNullExpressionValue(ivPrimaryPreview, "<get-ivPrimaryPreview>(...)");
            C1772870w7u.LIZLLL(ivPrimaryPreview);
            PinchImageView ivPhotoEditPreview = getIvPhotoEditPreview();
            Intrinsics.checkNotNullExpressionValue(ivPhotoEditPreview, "<get-ivPhotoEditPreview>(...)");
            C1772870w7u.LJIIL(ivPhotoEditPreview);
            NowPublishViewModel nowPublishViewModel = this.f5243t;
            if (nowPublishViewModel != null) {
                Context context = getContext();
                if (context instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context;
                } else {
                    fragmentActivity = null;
                }
                NowPublishViewModel nowPublishViewModel2 = this.f5243t;
                if (nowPublishViewModel2 != null) {
                    c1772090w6e = nowPublishViewModel2.f;
                }
                nowPublishViewModel.cl1(fragmentActivity, c1772090w6e, true);
            }
        } else {
            NowPublishViewModel nowPublishViewModel3 = this.f5243t;
            if (nowPublishViewModel3 != null) {
                nowCameraRatioZk1 = nowPublishViewModel3.Zk1();
            }
            if (nowCameraRatioZk1 == NowCameraRatio.One2One) {
                pair = TuplesKt.to(Integer.valueOf(C1773020w89.LIZJ().width()), Integer.valueOf(C1773020w89.LIZJ().height()));
            } else {
                pair = TuplesKt.to(Integer.valueOf(C1773020w89.LJ().width()), Integer.valueOf(C1773020w89.LJ().height()));
            }
            final Function1<Bitmap, Unit> function1 = new Function1<Bitmap, Unit>() { // from class: com.bytedance.alligator.tools.now.camera.publish.NowCameraPublishView$onSinglePhotoSelected$onSuccess$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap2) {
                    FragmentActivity fragmentActivity2;
                    Bitmap res = bitmap2;
                    Intrinsics.checkNotNullParameter(res, "res");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("NowCameraPublishView, onSinglePhotoSelected onSuccess call res = ");
                    sb2.append(res);
                    C1771850w6G.LJII(StringBuilderCache.release(sb2));
                    C1772090w6e c1772090w6e2 = new C1772090w6e(null, 25, sourceType, res, res.copy(res.getConfig(), false), path, res.getWidth(), res.getHeight(), 0.0f, null, false, false, null, null, null, 0, null, null, null, null, null, null, 67108609);
                    ImageView ivPrimaryPreview2 = this.getIvPrimaryPreview();
                    Intrinsics.checkNotNullExpressionValue(ivPrimaryPreview2, "access$getIvPrimaryPreview(...)");
                    C1772870w7u.LIZLLL(ivPrimaryPreview2);
                    PinchImageView ivPhotoEditPreview2 = this.getIvPhotoEditPreview();
                    Intrinsics.checkNotNullExpressionValue(ivPhotoEditPreview2, "access$getIvPhotoEditPreview(...)");
                    C1772870w7u.LJIIL(ivPhotoEditPreview2);
                    NowPublishViewModel nowPublishViewModel4 = this.f5243t;
                    if (nowPublishViewModel4 != null) {
                        nowPublishViewModel4.p.setValue(Boolean.TRUE);
                    }
                    Rect rect = new Rect(0, 0, pair.getFirst().intValue(), pair.getSecond().intValue());
                    Matrix matrix = new Matrix();
                    matrix.postScale(1.0f, 1.0f);
                    matrix.postTranslate(0.0f, 0.0f);
                    this.getIvPhotoEditPreview().LJIILLIIL(res);
                    this.getIvPhotoEditPreview().LJIILIIL(true);
                    this.getIvPhotoEditPreview().LJIJJ(rect, rect);
                    NowCameraPublishView nowCameraPublishView = this;
                    NowPublishViewModel nowPublishViewModel5 = nowCameraPublishView.f5243t;
                    if (nowPublishViewModel5 != null) {
                        Context context2 = nowCameraPublishView.getContext();
                        if (context2 instanceof FragmentActivity) {
                            fragmentActivity2 = (FragmentActivity) context2;
                        } else {
                            fragmentActivity2 = null;
                        }
                        nowPublishViewModel5.cl1(fragmentActivity2, c1772090w6e2, true);
                    }
                    return Unit.INSTANCE;
                }
            };
            if (getIvPhotoEditPreview() != null) {
                Task.callInBackground(new ACallableS1S1002000_35(path, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), 1)).continueWith(new bolts.Continuation() { // from class: X.02hU
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // bolts.Continuation
                    public final Object then(Task task) {
                        String strReplace$default;
                        StackTraceElement[] stackTrace;
                        StackTraceElement stackTraceElement;
                        String message;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("PinchImageView, resizeBitmap, result = ");
                        sb2.append(task.getResult());
                        sb2.append(", error = ");
                        Exception error = task.getError();
                        String string = null;
                        if (error != null && (message = error.getMessage()) != null) {
                            strReplace$default = StringsKt__StringsJVMKt.replace$default(message, "\n", "", false, 4, (Object) null);
                        } else {
                            strReplace$default = null;
                        }
                        sb2.append(strReplace$default);
                        sb2.append(", isCompleted = ");
                        sb2.append(Boolean.valueOf(task.isCompleted()));
                        sb2.append(", stackTrace = ");
                        Exception error2 = task.getError();
                        if (error2 != null && (stackTrace = error2.getStackTrace()) != null && (stackTraceElement = (StackTraceElement) ArraysKt___ArraysKt.getOrNull(stackTrace, 0)) != null) {
                            string = stackTraceElement.toString();
                        }
                        sb2.append(string);
                        C1771850w6G.LJII(StringBuilderCache.release(sb2));
                        Object result = task.getResult();
                        Intrinsics.checkNotNull(result, "null cannot be cast to non-null type android.graphics.Bitmap");
                        function1.invoke(result);
                        return Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR);
            }
        }
        Keva keva = C1771910w6M.LIZ;
        if (!keva.getBoolean("keva_is_hint_view_showed", false)) {
            keva.storeBoolean("keva_is_hint_view_showed", true);
            LJIJ(true, true);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "surfaceHolder");
        C1771850w6G.LIZ("NowCameraPublishView", "video surfaceChanged");
    }
}
