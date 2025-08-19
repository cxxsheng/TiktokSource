package X;

import Y.ACListenerS50S0100000_13;
import Y.AObjectS166S0100000_29;
import Y.AObjectS182S0100000_46;
import Y.ATListenerS635S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.Bundle;
import android.os.Trace;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.util.Pair;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.jedi.arch.Async;
import com.bytedance.jedi.arch.BaseJediView;
import com.bytedance.jedi.arch.IReceiver;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.LifecycleOwnerHolder;
import com.bytedance.jedi.arch.Middleware;
import com.bytedance.jedi.arch.ReceiverHolder;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.SubscriptionConfig;
import com.bytedance.jedi.arch.Tuple1;
import com.bytedance.jedi.arch.Tuple2;
import com.bytedance.jedi.arch.Tuple3;
import com.bytedance.jedi.arch.Tuple4;
import com.bytedance.jedi.arch.Tuple5;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.cut.CutMultiVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.VECutVideoPresenter;
import com.ss.android.ugc.aweme.shortvideo.cut.model.CutVideoContext;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoBottomBarViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoEditViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoListViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoMultiModeViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoPreviewViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoSpeedViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoStickerPointMusicViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoTitleBarViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMobEventHelper;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.view.StickPointSingleVideoEditView;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.view.StickPointVideoSegView;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.viewmodel.VEVideoCutterViewModel;
import com.ss.android.ugc.aweme.tools.RecordingSpeed;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.ALambdaS49S0010000_46;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.ALambdaS982S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;
import t.TimonTransmit;

/* renamed from: X.1ALz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2182241ALz extends AbstractC693030R0g implements BaseJediView {
    public ValueAnimator A;
    public int B;
    public int C;
    public long D;
    public boolean F;
    public boolean G;
    public View H;
    public Pair<Integer, Integer> I;

    /* renamed from: J, reason: collision with root package name */
    public AnimatorSet f4564J;
    public boolean K;
    public int L;
    public boolean N;
    public C1AL3 P;
    public C2181861AKn a;
    public C1AM3 b;
    public VECutVideoPresenter c;
    public RecyclerView d;
    public C1AL9 e;
    public TextView f;
    public View g;
    public StickPointVideoSegView h;
    public FrameLayout i;
    public ImageView j;
    public ImageView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout f4566m;
    public StickPointSingleVideoEditView n;
    public CutMultiVideoViewModel o;
    public VideoEditViewModel p;
    public CutVideoViewModel q;
    public VEVideoCutterViewModel r;
    public CutVideoSpeedViewModel s;

    /* renamed from: t, reason: collision with root package name */
    public CutVideoBottomBarViewModel f4567t;
    public CutVideoTitleBarViewModel u;
    public CutVideoEditViewModel v;
    public CutVideoPreviewViewModel w;
    public CutVideoListViewModel x;
    public CutVideoStickerPointMusicViewModel y;
    public CutVideoMultiModeViewModel z;
    public final C2181881AKp E = new C2181881AKp();
    public boolean M = true;

    /* renamed from: O, reason: collision with root package name */
    public boolean f4565O = true;

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.LifecycleOwnerHolder
    public final LifecycleOwner getLifecycleOwner() {
        JediView.DefaultImpls.getLifecycleOwner(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final LifecycleOwnerHolder getLifecycleOwnerHolder() {
        JediView.DefaultImpls.getLifecycleOwnerHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ISubscriber
    public final ReceiverHolder<IdentitySubscriber> getReceiverHolder() {
        JediView.DefaultImpls.getReceiverHolder(this);
        return this;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final boolean getUniqueOnlyGlobal() {
        return JediView.DefaultImpls.getUniqueOnlyGlobal(this);
    }

    public final VECutVideoPresenter LLJJIJIL() {
        VECutVideoPresenter vECutVideoPresenter = this.c;
        if (vECutVideoPresenter != null) {
            return vECutVideoPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        return null;
    }

    public final RecyclerView LLJJJ() {
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("videoRecyclerView");
        return null;
    }

    public final boolean LLJJJIL() {
        C1AM3 c1am3 = this.b;
        if (c1am3 == null) {
            return false;
        }
        Intrinsics.checkNotNull(c1am3);
        return c1am3.LJIIJ();
    }

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        ValueAnimator valueAnimator = this.A;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        AnimatorSet animatorSet = this.f4564J;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public final void LLJJIJIIJIL(boolean z) {
        if (this.N) {
            return;
        }
        CutVideoEditViewModel cutVideoEditViewModel = this.v;
        CutVideoPreviewViewModel cutVideoPreviewViewModel = null;
        if (cutVideoEditViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoEditViewModel");
            cutVideoEditViewModel = null;
        }
        boolean z2 = !z;
        cutVideoEditViewModel.getClass();
        cutVideoEditViewModel.setState(new ALambdaS49S0010000_46(z2, 15));
        CutVideoTitleBarViewModel cutVideoTitleBarViewModel = this.u;
        if (cutVideoTitleBarViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBarViewModel");
            cutVideoTitleBarViewModel = null;
        }
        cutVideoTitleBarViewModel.cl1(z2);
        CutVideoTitleBarViewModel cutVideoTitleBarViewModel2 = this.u;
        if (cutVideoTitleBarViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBarViewModel");
            cutVideoTitleBarViewModel2 = null;
        }
        cutVideoTitleBarViewModel2.getClass();
        cutVideoTitleBarViewModel2.setState(new ALambdaS26S0010000_16(z2, 25));
        CutVideoPreviewViewModel cutVideoPreviewViewModel2 = this.w;
        if (cutVideoPreviewViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("previewViewModel");
        } else {
            cutVideoPreviewViewModel = cutVideoPreviewViewModel2;
        }
        cutVideoPreviewViewModel.getClass();
        cutVideoPreviewViewModel.setState(new ALambdaS49S0010000_46(z2, 25));
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        CutVideoViewModel cutVideoViewModel = this.q;
        ImageView imageView = null;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        if (cutVideoViewModel.cl1()) {
            InterfaceC2181891AKq interfaceC2181891AKq = new InterfaceC2181891AKq() { // from class: X.1AM4
                @Override // X.InterfaceC2181891AKq
                public final void LIZIZ(View view) {
                    CutVideoListViewModel cutVideoListViewModel = this.LIZ.x;
                    CutVideoListViewModel cutVideoListViewModel2 = null;
                    if (cutVideoListViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cutVideoListViewModel");
                        cutVideoListViewModel = null;
                    }
                    cutVideoListViewModel.getClass();
                    cutVideoListViewModel.setState(new ALambdaS49S0010000_46(false, 16));
                    CutVideoTitleBarViewModel cutVideoTitleBarViewModel = this.LIZ.u;
                    if (cutVideoTitleBarViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("titleBarViewModel");
                        cutVideoTitleBarViewModel = null;
                    }
                    cutVideoTitleBarViewModel.getClass();
                    cutVideoTitleBarViewModel.setState(new ALambdaS26S0010000_16(true, 24));
                    CutVideoMultiModeViewModel cutVideoMultiModeViewModel = this.LIZ.z;
                    if (cutVideoMultiModeViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoMultiModeViewModel");
                        cutVideoMultiModeViewModel = null;
                    }
                    cutVideoMultiModeViewModel.getClass();
                    cutVideoMultiModeViewModel.setState(new ALambdaS26S0010000_16(true, 21));
                    CutVideoStickerPointMusicViewModel cutVideoStickerPointMusicViewModel = this.LIZ.y;
                    if (cutVideoStickerPointMusicViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stickPointMusicViewModel");
                        cutVideoStickerPointMusicViewModel = null;
                    }
                    cutVideoStickerPointMusicViewModel.getClass();
                    cutVideoStickerPointMusicViewModel.setState(new ALambdaS49S0010000_46(true, 29));
                    CutVideoListViewModel cutVideoListViewModel3 = this.LIZ.x;
                    if (cutVideoListViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cutVideoListViewModel");
                    } else {
                        cutVideoListViewModel2 = cutVideoListViewModel3;
                    }
                    cutVideoListViewModel2.getClass();
                    cutVideoListViewModel2.setState(new ALambdaS49S0010000_46(true, 17));
                }

                @Override // X.InterfaceC2181891AKq
                public final void LIZLLL(View view) {
                    ArrayList<String> arrayListLLLLLJIL;
                    long jLLLLLILLIL;
                    C1AM3 c1am3;
                    Activity activity = this.LIZ.getActivity();
                    C2181851AKm c2181851AKm = this.LIZ.E.LIZIZ;
                    if (c2181851AKm != null) {
                        Intrinsics.checkNotNull(c2181851AKm);
                        arrayListLLLLLJIL = c2181851AKm.LLLLLJIL();
                    } else {
                        arrayListLLLLLJIL = null;
                    }
                    C2181851AKm c2181851AKm2 = this.LIZ.E.LIZIZ;
                    if (c2181851AKm2 != null) {
                        Intrinsics.checkNotNull(c2181851AKm2);
                        jLLLLLILLIL = c2181851AKm2.LLLLLILLIL();
                    } else {
                        jLLLLLILLIL = 0;
                    }
                    if (C682980Qjt.LIZ(activity, arrayListLLLLLJIL, jLLLLLILLIL)) {
                        C1AM3 c1am32 = this.LIZ.b;
                        if (c1am32 != null) {
                            c1am32.LJJIFFI = true;
                            StickPointVideoPresenter stickPointVideoPresenter = c1am32.LIZJ;
                            if (stickPointVideoPresenter != null && stickPointVideoPresenter.LIZJ() && (c1am3 = this.LIZ.b) != null) {
                                c1am3.LJJI = true;
                            }
                        }
                        C1AM3 c1am33 = this.LIZ.b;
                        Intrinsics.checkNotNull(c1am33);
                        C0S1H c0s1h = c1am33.LIZJ.LIZ;
                        if (c0s1h != null) {
                            c0s1h.pause();
                        }
                    }
                    StickPointMobEventHelper.LIZLLL();
                }

                @Override // X.InterfaceC2181891AKq
                public final void LIZ(View view) {
                    C1AM7 c1am7;
                    C0S1H c0s1h;
                    InterfaceC679930Qey interfaceC679930Qey;
                    C1AM3 c1am3 = this.LIZ.b;
                    if (c1am3 != null && (c1am7 = c1am3.LJFF) != null) {
                        List<VideoSegment> listLJIIIIZZ = c1am3.LJIIIIZZ();
                        c1am7.LJIIJ = false;
                        C1AMN c1amn = c1am7.LJFF;
                        if (c1amn != null) {
                            c1amn.onStart();
                        }
                        if (C676810QZw.LIZ(listLJIIIIZZ)) {
                            c1am7.LIZ(true, false, false);
                        } else {
                            C0S1H c0s1h2 = c1am7.LIZ;
                            if (c0s1h2 == null) {
                                c1am7.LIZ(false, false, false);
                            } else {
                                c1am7.LJIIJ = true;
                                Intrinsics.checkNotNull(c0s1h2);
                                c0s1h2.LJLIIIL(c1am7.LIZLLL);
                                QmiHandler.removeCallbacksAndMessages2(c1am7.LJIIL, null);
                                c1am7.LJIIJ = false;
                                c1am7.LJIIIZ = 0.0f;
                                if (listLJIIIIZZ != null) {
                                    c1am7.LJIIIIZZ = 1.0f / listLJIIIIZZ.size();
                                    c1am7.LIZJ = listLJIIIIZZ.get(0);
                                }
                                c1am7.LIZIZ = 0;
                                c1am7.LJ = listLJIIIIZZ;
                                VideoSegment videoSegment = c1am7.LIZJ;
                                Intrinsics.checkNotNull(videoSegment);
                                c1am7.LIZLLL = videoSegment.a;
                                Activity activity = c1am7.LJII;
                                if (activity != null) {
                                    Intrinsics.checkNotNull(activity);
                                    if (!activity.isFinishing() && (interfaceC679930Qey = c1am7.LJI) != null) {
                                        Intrinsics.checkNotNull(interfaceC679930Qey);
                                        if (!interfaceC679930Qey.isShowing()) {
                                            try {
                                                InterfaceC679930Qey interfaceC679930Qey2 = c1am7.LJI;
                                                Intrinsics.checkNotNull(interfaceC679930Qey2);
                                                interfaceC679930Qey2.show();
                                                InterfaceC679930Qey interfaceC679930Qey3 = c1am7.LJI;
                                                if (interfaceC679930Qey3 != null) {
                                                    Intrinsics.checkNotNull(interfaceC679930Qey3);
                                                    if (interfaceC679930Qey3.isShowing()) {
                                                        InterfaceC679930Qey interfaceC679930Qey4 = c1am7.LJI;
                                                        Intrinsics.checkNotNull(interfaceC679930Qey4);
                                                        interfaceC679930Qey4.T1(0);
                                                    }
                                                }
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.sti2.sti35", "sdi", "java/lang/Exception", ProfileManager.VERSION);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                            }
                                        }
                                    }
                                }
                                if (!c1am7.LJIIJ && (c0s1h = c1am7.LIZ) != null) {
                                    c0s1h.LJJLIL(c1am7.LIZLLL, new C1AMC(c1am7));
                                }
                            }
                        }
                    }
                    StickPointMobEventHelper.LJIILJJIL();
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v11, types: [X.0S6n] */
                @Override // X.InterfaceC2181891AKq
                public final void LIZJ(List<? extends MediaModel> list) {
                    int size;
                    C1AMJ c1amj;
                    List<VideoSegment> listLJIJJLI;
                    if (C676810QZw.LIZ(list)) {
                        C1AM3 c1am3 = this.LIZ.b;
                        if (c1am3 != null && c1am3.LJJI) {
                            StickPointVideoPresenter stickPointVideoPresenter = c1am3.LIZJ;
                            if (stickPointVideoPresenter != null) {
                                stickPointVideoPresenter.LIZLLL();
                            }
                            C1AM3 c1am32 = this.LIZ.b;
                            if (c1am32 != null) {
                                c1am32.LJJI = false;
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    C2182241ALz c2182241ALz = this.LIZ;
                    c2182241ALz.getClass();
                    ArrayList arrayList = new ArrayList();
                    C1AM3 c1am33 = c2182241ALz.b;
                    if (c1am33 != null && (c1amj = c1am33.LJ) != null && (listLJIJJLI = c1amj.LJIJJLI()) != null) {
                        size = listLJIJJLI.size();
                    } else {
                        size = 0;
                    }
                    Intrinsics.checkNotNull(list);
                    int size2 = list.size();
                    for (int i = 0; i < size2; i++) {
                        VideoSegment videoSegment = new VideoSegment(list.get(i));
                        videoSegment.a = size;
                        arrayList.add(videoSegment);
                        size++;
                    }
                    C2181851AKm c2181851AKm = c2182241ALz.E.LIZIZ;
                    if (c2181851AKm != null) {
                        c2181851AKm.LLLLIL(arrayList);
                    }
                    c2182241ALz.E.LIZJ();
                    C1AM3 c1am34 = c2182241ALz.b;
                    Intrinsics.checkNotNull(c1am34);
                    InterfaceC2181971AKy interfaceC2181971AKy = c1am34.LJIILJJIL;
                    if (interfaceC2181971AKy != null) {
                        interfaceC2181971AKy.LJJIJIL(arrayList);
                    }
                    C1AM3 c1am35 = c2182241ALz.b;
                    Intrinsics.checkNotNull(c1am35);
                    if (c1am35.LJ != null) {
                        C1AM3 c1am36 = c2182241ALz.b;
                        Intrinsics.checkNotNull(c1am36);
                        C1AMJ c1amj2 = c1am36.LJ;
                        Intrinsics.checkNotNull(c1amj2);
                        c1amj2.LJIL(arrayList);
                    }
                    if (c2182241ALz.LLJJJIL()) {
                        C1AM3 c1am37 = c2182241ALz.b;
                        Intrinsics.checkNotNull(c1am37);
                        c1am37.LIZJ.LIZ(arrayList, size, new InterfaceC546680LPj() { // from class: X.0S6n
                            @Override // X.InterfaceC546680LPj
                            public final void LIZ(int i2) {
                            }

                            @Override // X.InterfaceC546680LPj
                            public final void onFailed() {
                            }
                        });
                    }
                }
            };
            StickPointVideoSegView stickPointVideoSegView = this.h;
            if (stickPointVideoSegView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickPointVideoTitleView");
                stickPointVideoSegView = null;
            }
            stickPointVideoSegView.setStickPointVideoSegListener(interfaceC2181891AKq);
            final C2181881AKp c2181881AKp = this.E;
            c2181881AKp.LIZ = interfaceC2181891AKq;
            C2181851AKm c2181851AKm = (C2181851AKm) LLJJJ().getAdapter();
            c2181881AKp.LIZIZ = c2181851AKm;
            if (c2181851AKm != null) {
                c2181851AKm.g = new InterfaceC2181891AKq() { // from class: X.1AKr
                    @Override // X.InterfaceC2181891AKq
                    public final void LIZ(View view) {
                        InterfaceC2181891AKq interfaceC2181891AKq2 = c2181881AKp.LIZ;
                        if (interfaceC2181891AKq2 != null) {
                            interfaceC2181891AKq2.LIZ(view);
                        }
                    }

                    @Override // X.InterfaceC2181891AKq
                    public final void LIZIZ(View view) {
                        InterfaceC2181891AKq interfaceC2181891AKq2 = c2181881AKp.LIZ;
                        if (interfaceC2181891AKq2 != null) {
                            interfaceC2181891AKq2.LIZIZ(view);
                        }
                    }

                    @Override // X.InterfaceC2181891AKq
                    public final void LIZJ(List<? extends MediaModel> list) {
                        InterfaceC2181891AKq interfaceC2181891AKq2 = c2181881AKp.LIZ;
                        if (interfaceC2181891AKq2 != null) {
                            interfaceC2181891AKq2.LIZJ(list);
                        }
                    }

                    @Override // X.InterfaceC2181891AKq
                    public final void LIZLLL(View view) {
                        InterfaceC2181891AKq interfaceC2181891AKq2 = c2181881AKp.LIZ;
                        if (interfaceC2181891AKq2 != null) {
                            interfaceC2181891AKq2.LIZLLL(view);
                        }
                    }
                };
            }
        }
        CutMultiVideoViewModel cutMultiVideoViewModel = this.o;
        if (cutMultiVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutMultiVideoViewModel");
            cutMultiVideoViewModel = null;
        }
        cutMultiVideoViewModel.a.observe(this, new AObjectS182S0100000_46(this, 202));
        VideoEditViewModel videoEditViewModel = this.p;
        if (videoEditViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel = null;
        }
        videoEditViewModel.y = new InterfaceC2181821AKj() { // from class: X.1AKM
            @Override // X.InterfaceC2181821AKj
            public final void LIZ(VideoSegment videoSegment) {
                C2181861AKn c2181861AKn = this.LIZ.a;
                if (c2181861AKn != null) {
                    for (int i = 0; i < ((ArrayList) c2181861AKn.a).size(); i++) {
                        if (((C1AKN) ((ArrayList) c2181861AKn.a).get(i)).LIZIZ.LJI(true).equals(videoSegment.LJI(true))) {
                            ((C1AKN) ((ArrayList) c2181861AKn.a).get(i)).LIZIZ = videoSegment;
                            c2181861AKn.notifyItemChanged(i);
                            return;
                        }
                    }
                }
            }

            @Override // X.InterfaceC2181821AKj
            public final void LIZIZ(VideoSegment videoSegment) {
                this.LIZ.D = System.currentTimeMillis();
                C2181861AKn c2181861AKn = this.LIZ.a;
                if (c2181861AKn != null) {
                    int i = 0;
                    while (true) {
                        if (i >= ((ArrayList) c2181861AKn.a).size()) {
                            break;
                        }
                        if (((C1AKN) ((ArrayList) c2181861AKn.a).get(i)).LIZIZ.LJI(true).equals(videoSegment.LJI(true))) {
                            ((ArrayList) c2181861AKn.a).remove(i);
                            break;
                        }
                        i++;
                    }
                    c2181861AKn.notifyDataSetChanged();
                }
            }
        };
        VideoEditViewModel videoEditViewModel2 = this.p;
        if (videoEditViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel2 = null;
        }
        videoEditViewModel2.n.observe(this, new AObjectS182S0100000_46(this, 207));
        VideoEditViewModel videoEditViewModel3 = this.p;
        if (videoEditViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel3 = null;
        }
        videoEditViewModel3.o.observe(this, new AObjectS182S0100000_46(this, 210));
        VideoEditViewModel videoEditViewModel4 = this.p;
        if (videoEditViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel4 = null;
        }
        videoEditViewModel4.p.observe(this, new AObjectS182S0100000_46(this, 213));
        VideoEditViewModel videoEditViewModel5 = this.p;
        if (videoEditViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel5 = null;
        }
        videoEditViewModel5.q.observe(this, new AObjectS182S0100000_46(this, 215));
        CutMultiVideoViewModel cutMultiVideoViewModel2 = this.o;
        if (cutMultiVideoViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutMultiVideoViewModel");
            cutMultiVideoViewModel2 = null;
        }
        cutMultiVideoViewModel2.k.observe(this, new AObjectS182S0100000_46(this, 217));
        CutVideoListViewModel cutVideoListViewModel = this.x;
        if (cutVideoListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoListViewModel");
            cutVideoListViewModel = null;
        }
        subscribeEvent(cutVideoListViewModel, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoListScene$initObserver$8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoListState) obj).getDeleteSegEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, BuildConfig.VERSION_CODE));
        CutVideoListViewModel cutVideoListViewModel2 = this.x;
        if (cutVideoListViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoListViewModel");
            cutVideoListViewModel2 = null;
        }
        subscribeEvent(cutVideoListViewModel2, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoListScene$initObserver$10
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoListState) obj).getUpdateSpeedCheckEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 113));
        CutVideoListViewModel cutVideoListViewModel3 = this.x;
        if (cutVideoListViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoListViewModel");
            cutVideoListViewModel3 = null;
        }
        selectNonNullSubscribe(cutVideoListViewModel3, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoListScene$initObserver$12
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoListState) obj).getSaveEnable();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 114));
        CutVideoListViewModel cutVideoListViewModel4 = this.x;
        if (cutVideoListViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoListViewModel");
            cutVideoListViewModel4 = null;
        }
        selectNonNullSubscribe(cutVideoListViewModel4, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoListScene$initObserver$14
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoListState) obj).getCancelEnable();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 115));
        CutVideoListViewModel cutVideoListViewModel5 = this.x;
        if (cutVideoListViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoListViewModel");
            cutVideoListViewModel5 = null;
        }
        subscribeEvent(cutVideoListViewModel5, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoListScene$initObserver$16
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoListState) obj).getShowSegAnimateEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 116));
        CutVideoListViewModel cutVideoListViewModel6 = this.x;
        if (cutVideoListViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoListViewModel");
            cutVideoListViewModel6 = null;
        }
        subscribeEvent(cutVideoListViewModel6, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoListScene$initObserver$18
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoListState) obj).getDismissSegAnimateEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 117));
        CutVideoListViewModel cutVideoListViewModel7 = this.x;
        if (cutVideoListViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoListViewModel");
            cutVideoListViewModel7 = null;
        }
        subscribeEvent(cutVideoListViewModel7, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoListScene$initObserver$20
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoListState) obj).getShowSingleAnimateEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 118));
        CutVideoListViewModel cutVideoListViewModel8 = this.x;
        if (cutVideoListViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoListViewModel");
            cutVideoListViewModel8 = null;
        }
        subscribeEvent(cutVideoListViewModel8, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoListScene$initObserver$22
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoListState) obj).getDismissSingleAnimateEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 119));
        CutVideoListViewModel cutVideoListViewModel9 = this.x;
        if (cutVideoListViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoListViewModel");
            cutVideoListViewModel9 = null;
        }
        selectNonNullSubscribe(cutVideoListViewModel9, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoListScene$initObserver$24
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoListState) obj).getSingleVideoEditVisible();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 120));
        CutVideoListViewModel cutVideoListViewModel10 = this.x;
        if (cutVideoListViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoListViewModel");
            cutVideoListViewModel10 = null;
        }
        ((LiveData) cutVideoListViewModel10.c.getValue()).observe(this, new AObjectS166S0100000_29(this, 205));
        CutVideoListViewModel cutVideoListViewModel11 = this.x;
        if (cutVideoListViewModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoListViewModel");
            cutVideoListViewModel11 = null;
        }
        subscribeEvent(cutVideoListViewModel11, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoListScene$initObserver$27
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoListState) obj).getAnimateRecyclerViewEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS966S0100000_29(this, 22));
        ImageView imageView2 = this.j;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSave");
            imageView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS50S0100000_13(this, 243));
        ImageView imageView3 = this.k;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCancel");
        } else {
            imageView = imageView3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS50S0100000_13(this, 244));
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v29, types: [com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoPreviewViewModel] */
    public final void LLJJL(boolean z, final boolean z2) {
        C2181861AKn c2181861AKn;
        CutVideoViewModel cutVideoViewModel = null;
        if (z2 && (c2181861AKn = this.a) != null && c2181861AKn.LLLLLJIL().size() == 0) {
            CutVideoViewModel cutVideoViewModel2 = this.q;
            if (cutVideoViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            } else {
                cutVideoViewModel = cutVideoViewModel2;
            }
            cutVideoViewModel.gl1();
            return;
        }
        CutVideoTitleBarViewModel cutVideoTitleBarViewModel = this.u;
        if (cutVideoTitleBarViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBarViewModel");
            cutVideoTitleBarViewModel = null;
        }
        cutVideoTitleBarViewModel.getClass();
        cutVideoTitleBarViewModel.setState(new ALambdaS26S0010000_16(true, 26));
        CutVideoTitleBarViewModel cutVideoTitleBarViewModel2 = this.u;
        if (cutVideoTitleBarViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBarViewModel");
            cutVideoTitleBarViewModel2 = null;
        }
        cutVideoTitleBarViewModel2.getClass();
        cutVideoTitleBarViewModel2.setState(new ALambdaS26S0010000_16(true, 28));
        CutVideoBottomBarViewModel cutVideoBottomBarViewModel = this.f4567t;
        if (cutVideoBottomBarViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
            cutVideoBottomBarViewModel = null;
        }
        cutVideoBottomBarViewModel.getClass();
        cutVideoBottomBarViewModel.setState(new ALambdaS49S0010000_46(false, 9));
        CutVideoBottomBarViewModel cutVideoBottomBarViewModel2 = this.f4567t;
        if (cutVideoBottomBarViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
            cutVideoBottomBarViewModel2 = null;
        }
        cutVideoBottomBarViewModel2.getClass();
        cutVideoBottomBarViewModel2.setState(new ALambdaS49S0010000_46(false, 7));
        CutVideoBottomBarViewModel cutVideoBottomBarViewModel3 = this.f4567t;
        if (cutVideoBottomBarViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
            cutVideoBottomBarViewModel3 = null;
        }
        cutVideoBottomBarViewModel3.getClass();
        cutVideoBottomBarViewModel3.setState(new ALambdaS49S0010000_46(false, 12));
        CutVideoBottomBarViewModel cutVideoBottomBarViewModel4 = this.f4567t;
        if (cutVideoBottomBarViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
            cutVideoBottomBarViewModel4 = null;
        }
        boolean z3 = this.F;
        cutVideoBottomBarViewModel4.getClass();
        cutVideoBottomBarViewModel4.setState(new ALambdaS49S0010000_46(z3, 10));
        CutVideoSpeedViewModel cutVideoSpeedViewModel = this.s;
        if (cutVideoSpeedViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("speedViewModel");
            cutVideoSpeedViewModel = null;
        }
        cutVideoSpeedViewModel.getClass();
        cutVideoSpeedViewModel.setState(new ALambdaS26S0010000_16(false, 22));
        CutVideoSpeedViewModel cutVideoSpeedViewModel2 = this.s;
        if (cutVideoSpeedViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("speedViewModel");
            cutVideoSpeedViewModel2 = null;
        }
        cutVideoSpeedViewModel2.dl1(this.F);
        if (this.F) {
            CutVideoSpeedViewModel cutVideoSpeedViewModel3 = this.s;
            if (cutVideoSpeedViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("speedViewModel");
                cutVideoSpeedViewModel3 = null;
            }
            VideoEditViewModel videoEditViewModel = this.p;
            if (videoEditViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                videoEditViewModel = null;
            }
            RecordingSpeed recordingSpeedLIZIZ = C2182331AMi.LIZIZ(videoEditViewModel.el1());
            Intrinsics.checkNotNullExpressionValue(recordingSpeedLIZIZ, "fromValue(...)");
            cutVideoSpeedViewModel3.cl1(recordingSpeedLIZIZ);
        }
        if (this.b != null) {
            CutVideoPreviewViewModel cutVideoPreviewViewModel = this.w;
            if (cutVideoPreviewViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewViewModel");
                cutVideoPreviewViewModel = null;
            }
            cutVideoPreviewViewModel.getClass();
            AFLambdaS405S0000000_46 aFLambdaS405S0000000_46 = AFLambdaS405S0000000_46.get$arr$(270);
            cutVideoPreviewViewModel.setState(aFLambdaS405S0000000_46);
            C1AL3 c1al3 = this.P;
            if (c1al3 != null) {
                c1al3.LIZIZ();
            }
            CutVideoListViewModel cutVideoListViewModel = this.x;
            if (cutVideoListViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutVideoListViewModel");
                cutVideoListViewModel = null;
            }
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentActivity activity2 = (FragmentActivity) activity;
            cutVideoListViewModel.getClass();
            Intrinsics.checkNotNullParameter(activity2, "activity");
            JediViewModel jediViewModelLIZ = C1AO0.LIZ(activity2).LIZ(CutVideoPreviewViewModel.class);
            Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ, "get(...)");
            jediViewModelLIZ.getClass();
            jediViewModelLIZ.setState(aFLambdaS405S0000000_46);
            C1AL4 c1al4 = cutVideoListViewModel.d;
            if (c1al4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerPointController");
                c1al4 = null;
            }
            c1al4.LJ(z, z2);
        }
        VECutVideoPresenter vECutVideoPresenterLLJJIJIL = LLJJIJIL();
        C2181961AKx c2181961AKx = vECutVideoPresenterLLJJIJIL.s;
        VideoEditViewModel videoEditViewModel2 = vECutVideoPresenterLLJJIJIL.r;
        if (videoEditViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel2 = null;
        }
        List<VideoSegment> listBl1 = videoEditViewModel2.bl1();
        if (c2181961AKx.LIZJ) {
            C1ALD c1ald = c2181961AKx.LIZIZ;
            if (c1ald != null) {
                c1ald.LJIIIZ(z, z2, listBl1);
            }
        } else {
            C1ALD c1ald2 = c2181961AKx.LIZ;
            if (c1ald2 != null) {
                c1ald2.LJIIIZ(z, z2, listBl1);
            }
        }
        if (!LLJJJIL()) {
            CutVideoEditViewModel cutVideoEditViewModel = this.v;
            if (cutVideoEditViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutVideoEditViewModel");
                cutVideoEditViewModel = null;
            }
            cutVideoEditViewModel.getClass();
            cutVideoEditViewModel.setState(AFLambdaS405S0000000_46.get$arr$(267));
        }
        if (z2) {
            CutMultiVideoViewModel cutMultiVideoViewModel = this.o;
            if (cutMultiVideoViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutMultiVideoViewModel");
                cutMultiVideoViewModel = null;
            }
            cutMultiVideoViewModel.a.setValue(Pair.create(0, 0));
        }
        if (LLJJJIL()) {
            VideoEditViewModel videoEditViewModel3 = this.p;
            if (videoEditViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                videoEditViewModel3 = null;
            }
            videoEditViewModel3.u.setValue(null);
        }
        ImageView imageView = this.j;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSave");
            imageView = null;
        }
        imageView.setVisibility(8);
        ImageView imageView2 = this.k;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCancel");
            imageView2 = null;
        }
        imageView2.setVisibility(8);
        FrameLayout frameLayout = this.i;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("singleEditLayout");
            frameLayout = null;
        }
        frameLayout.setVisibility(8);
        TextView textView = this.f;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVideoSegmentDes");
            textView = null;
        }
        textView.setVisibility(0);
        if (LLJJJIL()) {
            CutVideoListViewModel cutVideoListViewModel2 = this.x;
            if (cutVideoListViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutVideoListViewModel");
                cutVideoListViewModel2 = null;
            }
            ((LiveData) cutVideoListViewModel2.c.getValue()).setValue(Boolean.TRUE);
        } else {
            LLJJJ().setVisibility(0);
        }
        TextView textView2 = this.l;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("singleEditTitle");
            textView2 = null;
        }
        textView2.setVisibility(4);
        if (this.H != null && this.I != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(LLJJJ().getRootView().getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.1AMX
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    int i;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.LLJJJ().getRootView().getViewTreeObserver(), this);
                    C2182241ALz c2182241ALz = this.a;
                    if (c2182241ALz.H != null && c2182241ALz.I != null) {
                        RecyclerView recyclerViewLLJJJ = c2182241ALz.LLJJJ();
                        ArrayList arrayList = new ArrayList();
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.setDuration(300L);
                        animatorSet.play(ObjectAnimator.ofFloat(recyclerViewLLJJJ, "alpha", 0.0f, 1.0f));
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        C2182241ALz c2182241ALz2 = this.a;
                        animatorSet2.setDuration(300L);
                        TextView textView3 = c2182241ALz2.l;
                        CutVideoListViewModel cutVideoListViewModel3 = null;
                        if (textView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("singleEditTitle");
                            textView3 = null;
                        }
                        animatorSet2.play(ObjectAnimator.ofFloat(textView3, "alpha", 0.0f, 1.0f));
                        arrayList.add(animatorSet2);
                        arrayList.add(animatorSet);
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        C2182241ALz c2182241ALz3 = this.a;
                        animatorSet3.setDuration(300L);
                        TextView textView4 = c2182241ALz3.f;
                        if (textView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvVideoSegmentDes");
                            textView4 = null;
                        }
                        animatorSet3.play(ObjectAnimator.ofFloat(textView4, "alpha", 0.0f, 1.0f));
                        arrayList.add(animatorSet3);
                        C2182241ALz c2182241ALz4 = this.a;
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        final C2182241ALz c2182241ALz5 = this.a;
                        final boolean z4 = z2;
                        animatorSet4.playTogether(arrayList);
                        TimonTransmit.android_animation_Animator_addListener(animatorSet4, new AnimatorListenerAdapter() { // from class: X.1AL0
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                super.onAnimationEnd(animation);
                                Activity activity3 = c2182241ALz5.getActivity();
                                if (activity3 != null && activity3.isFinishing()) {
                                    return;
                                }
                                CutVideoSpeedViewModel cutVideoSpeedViewModel4 = c2182241ALz5.s;
                                C1AL9 c1al9 = null;
                                if (cutVideoSpeedViewModel4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("speedViewModel");
                                    cutVideoSpeedViewModel4 = null;
                                }
                                cutVideoSpeedViewModel4.getClass();
                                cutVideoSpeedViewModel4.setState(new ALambdaS26S0010000_16(true, 22));
                                TextView textView5 = c2182241ALz5.l;
                                if (textView5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("singleEditTitle");
                                    textView5 = null;
                                }
                                textView5.setVisibility(8);
                                View view = c2182241ALz5.g;
                                if (view == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("animTabDot");
                                    view = null;
                                }
                                view.setVisibility(0);
                                if (z4) {
                                    VideoEditViewModel videoEditViewModel4 = c2182241ALz5.p;
                                    if (videoEditViewModel4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                                        videoEditViewModel4 = null;
                                    }
                                    VideoEditViewModel videoEditViewModel5 = c2182241ALz5.p;
                                    if (videoEditViewModel5 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                                        videoEditViewModel5 = null;
                                    }
                                    List<VideoSegment> listBl12 = videoEditViewModel5.bl1();
                                    CutVideoListViewModel cutVideoListViewModel4 = c2182241ALz5.x;
                                    if (cutVideoListViewModel4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("cutVideoListViewModel");
                                        cutVideoListViewModel4 = null;
                                    }
                                    String strLJI = listBl12.get(cutVideoListViewModel4.b).LJI(true);
                                    CutVideoContext value = videoEditViewModel4.v.getValue();
                                    if (value != null) {
                                        Iterator<VideoSegment> it = value.getVideoSegmentList().iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                break;
                                            }
                                            VideoSegment next = it.next();
                                            if (next.LJI(true).equals(strLJI)) {
                                                InterfaceC2181821AKj interfaceC2181821AKj = videoEditViewModel4.y;
                                                if (interfaceC2181821AKj != null) {
                                                    interfaceC2181821AKj.LIZIZ(next);
                                                }
                                                next.j = true;
                                            }
                                        }
                                    }
                                }
                                C2182241ALz c2182241ALz6 = c2182241ALz5;
                                C2181861AKn c2181861AKn2 = c2182241ALz6.a;
                                if (c2181861AKn2 != null) {
                                    c2181861AKn2.d = true;
                                }
                                CutVideoBottomBarViewModel cutVideoBottomBarViewModel5 = c2182241ALz6.f4567t;
                                if (cutVideoBottomBarViewModel5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
                                    cutVideoBottomBarViewModel5 = null;
                                }
                                C1AL9 c1al92 = c2182241ALz5.e;
                                if (c1al92 != null) {
                                    c1al9 = c1al92;
                                } else {
                                    Intrinsics.throwUninitializedPropertyAccessException("previewEditCallback");
                                }
                                cutVideoBottomBarViewModel5.cl1(c1al9.LLIFFJFJJ().getSelectedTime());
                                c2182241ALz5.K = false;
                            }
                        });
                        c2182241ALz4.f4564J = animatorSet4;
                        AnimatorSet animatorSet5 = this.a.f4564J;
                        if (animatorSet5 != null) {
                            animatorSet5.start();
                        }
                        C2181861AKn c2181861AKn2 = this.a.a;
                        Intrinsics.checkNotNull(c2181861AKn2);
                        if (this.a.LLJJJIL()) {
                            CutVideoListViewModel cutVideoListViewModel4 = this.a.x;
                            if (cutVideoListViewModel4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("cutVideoListViewModel");
                            } else {
                                cutVideoListViewModel3 = cutVideoListViewModel4;
                            }
                            i = cutVideoListViewModel3.a;
                        } else {
                            i = 0;
                        }
                        c2181861AKn2.b = i;
                    }
                    String strCheckClassName = OnPreDrawLancet.checkClassName(C1AMX.class.getName());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("predraw false ");
                    sb.append(strCheckClassName);
                    Trace.beginSection(StringBuilderCache.release(sb));
                    OnPreDrawLancet.cancelCount++;
                    C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("predraw false ");
                    sb2.append(strCheckClassName);
                    ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
                    if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                        OnPreDrawLancet.cancelCount = 0;
                        int i2 = OnPreDrawLancet.reportCount;
                        OnPreDrawLancet.reportCount = i2 + 1;
                        if (i2 % ReportExperiment.MASK_REPORT == 0) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("OnPreDrawLancet ");
                            sb3.append(strCheckClassName);
                            Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                            FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                        }
                    }
                    Trace.endSection();
                    return false;
                }
            });
        }
        ?? r0 = this.w;
        if (r0 == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("previewViewModel");
        } else {
            cutVideoViewModel = r0;
        }
        cutVideoViewModel.getClass();
        cutVideoViewModel.setState(AFLambdaS405S0000000_46.get$arr$(269));
        StickPointMobEventHelper.LJIIL(LLJJJIL(), false, z, !z, z2, false);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        C2181861AKn c2181861AKn;
        C677560Qb9 c677560Qb9;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id._1la_res_0x7f0ab387);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.f = (TextView) viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id._4a9_res_0x7f0ac4d9);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewRequireViewById2;
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.d = recyclerView;
        View viewRequireViewById3 = requireViewById(R.id.awe);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
        this.g = viewRequireViewById3;
        View viewRequireViewById4 = requireViewById(R.id._4ja_res_0x7f0ac621);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById4, "requireViewById(...)");
        this.h = (StickPointVideoSegView) viewRequireViewById4;
        View viewRequireViewById5 = requireViewById(R.id.ydg);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById5, "requireViewById(...)");
        this.i = (FrameLayout) viewRequireViewById5;
        View viewRequireViewById6 = requireViewById(R.id.mh7);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById6, "requireViewById(...)");
        this.j = (ImageView) viewRequireViewById6;
        View viewRequireViewById7 = requireViewById(R.id.mgq);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById7, "requireViewById(...)");
        this.k = (ImageView) viewRequireViewById7;
        View viewRequireViewById8 = requireViewById(R.id.yeq);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById8, "requireViewById(...)");
        this.l = (TextView) viewRequireViewById8;
        View viewRequireViewById9 = requireViewById(R.id.b___res_0x7f0a12cc);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById9, "requireViewById(...)");
        this.f4566m = (FrameLayout) viewRequireViewById9;
        TextView textView = this.f;
        CutVideoViewModel cutVideoViewModel = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVideoSegmentDes");
            textView = null;
        }
        textView.setShadowLayer(2.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06176c));
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.gravity = 80;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.o = (CutMultiVideoViewModel) ViewModelProviders.of((FragmentActivity) activity).get(CutMultiVideoViewModel.class);
        Activity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.p = (VideoEditViewModel) ViewModelProviders.of((FragmentActivity) activity2).get(VideoEditViewModel.class);
        Activity activity3 = getActivity();
        Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ = C1AO0.LIZ((FragmentActivity) activity3).LIZ(CutVideoViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ, "get(...)");
        this.q = (CutVideoViewModel) jediViewModelLIZ;
        Activity activity4 = getActivity();
        Intrinsics.checkNotNull(activity4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.r = (VEVideoCutterViewModel) ViewModelProviders.of((FragmentActivity) activity4).get(VEVideoCutterViewModel.class);
        Activity activity5 = getActivity();
        Intrinsics.checkNotNull(activity5, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ2 = C1AO0.LIZ((FragmentActivity) activity5).LIZ(CutVideoSpeedViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ2, "get(...)");
        this.s = (CutVideoSpeedViewModel) jediViewModelLIZ2;
        Activity activity6 = getActivity();
        Intrinsics.checkNotNull(activity6, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ3 = C1AO0.LIZ((FragmentActivity) activity6).LIZ(CutVideoBottomBarViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ3, "get(...)");
        this.f4567t = (CutVideoBottomBarViewModel) jediViewModelLIZ3;
        Activity activity7 = getActivity();
        Intrinsics.checkNotNull(activity7, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ4 = C1AO0.LIZ((FragmentActivity) activity7).LIZ(CutVideoTitleBarViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ4, "get(...)");
        this.u = (CutVideoTitleBarViewModel) jediViewModelLIZ4;
        Activity activity8 = getActivity();
        Intrinsics.checkNotNull(activity8, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ5 = C1AO0.LIZ((FragmentActivity) activity8).LIZ(CutVideoEditViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ5, "get(...)");
        this.v = (CutVideoEditViewModel) jediViewModelLIZ5;
        Activity activity9 = getActivity();
        Intrinsics.checkNotNull(activity9, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ6 = C1AO0.LIZ((FragmentActivity) activity9).LIZ(CutVideoPreviewViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ6, "get(...)");
        this.w = (CutVideoPreviewViewModel) jediViewModelLIZ6;
        Activity activity10 = getActivity();
        Intrinsics.checkNotNull(activity10, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ7 = C1AO0.LIZ((FragmentActivity) activity10).LIZ(CutVideoListViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ7, "get(...)");
        this.x = (CutVideoListViewModel) jediViewModelLIZ7;
        Activity activity11 = getActivity();
        Intrinsics.checkNotNull(activity11, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ8 = C1AO0.LIZ((FragmentActivity) activity11).LIZ(CutVideoStickerPointMusicViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ8, "get(...)");
        this.y = (CutVideoStickerPointMusicViewModel) jediViewModelLIZ8;
        Activity activity12 = getActivity();
        Intrinsics.checkNotNull(activity12, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ9 = C1AO0.LIZ((FragmentActivity) activity12).LIZ(CutVideoMultiModeViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ9, "get(...)");
        this.z = (CutVideoMultiModeViewModel) jediViewModelLIZ9;
        CutVideoViewModel cutVideoViewModel2 = this.q;
        if (cutVideoViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel2 = null;
        }
        if (cutVideoViewModel2.cl1()) {
            Scene parentScene = getParentScene();
            Intrinsics.checkNotNull(parentScene);
            View viewRequireViewById10 = parentScene.requireViewById(R.id.yeo);
            Intrinsics.checkNotNullExpressionValue(viewRequireViewById10, "requireViewById(...)");
            this.n = (StickPointSingleVideoEditView) viewRequireViewById10;
            C1AM3 c1am3 = this.b;
            if (c1am3 != null) {
                c1am3.LIZIZ = this.E;
            }
        } else {
            FrameLayout frameLayout = this.f4566m;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerViewLayout");
                frameLayout = null;
            }
            frameLayout.setVisibility(0);
        }
        CutVideoViewModel cutVideoViewModel3 = this.q;
        if (cutVideoViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel3 = null;
        }
        if (cutVideoViewModel3.cl1()) {
            VideoEditViewModel videoEditViewModel = this.p;
            if (videoEditViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                videoEditViewModel = null;
            }
            CutMultiVideoViewModel cutMultiVideoViewModel = this.o;
            if (cutMultiVideoViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutMultiVideoViewModel");
                cutMultiVideoViewModel = null;
            }
            VideoEditViewModel videoEditViewModel2 = this.p;
            if (videoEditViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                videoEditViewModel2 = null;
            }
            List<VideoSegment> listFl1 = videoEditViewModel2.fl1();
            Intrinsics.checkNotNullExpressionValue(listFl1, "getVideoEditedList(...)");
            c2181861AKn = new C2181851AKm(videoEditViewModel, cutMultiVideoViewModel, listFl1);
        } else {
            VideoEditViewModel videoEditViewModel3 = this.p;
            if (videoEditViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                videoEditViewModel3 = null;
            }
            CutMultiVideoViewModel cutMultiVideoViewModel2 = this.o;
            if (cutMultiVideoViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutMultiVideoViewModel");
                cutMultiVideoViewModel2 = null;
            }
            VideoEditViewModel videoEditViewModel4 = this.p;
            if (videoEditViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                videoEditViewModel4 = null;
            }
            c2181861AKn = new C2181861AKn(videoEditViewModel3, cutMultiVideoViewModel2, videoEditViewModel4.fl1());
        }
        this.a = c2181861AKn;
        Intrinsics.checkNotNull(c2181861AKn);
        c2181861AKn.c = new C1AKL() { // from class: X.1AKl
            @Override // X.C1AKL
            public final void LIZ(int i, String str) {
                ArrayList<String> arrayListLLLLLJIL;
                CutVideoEditViewModel cutVideoEditViewModel = this.LIZ.v;
                CutVideoListViewModel cutVideoListViewModel = null;
                Long lValueOf = null;
                CutVideoListViewModel cutVideoListViewModel2 = null;
                if (cutVideoEditViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cutVideoEditViewModel");
                    cutVideoEditViewModel = null;
                }
                if (cutVideoEditViewModel.a != 2) {
                    C2182241ALz c2182241ALz = this.LIZ;
                    if (!c2182241ALz.N) {
                        if (i == 10003) {
                            Activity activity13 = c2182241ALz.getActivity();
                            C2181861AKn c2181861AKn2 = this.LIZ.a;
                            if (c2181861AKn2 != null) {
                                arrayListLLLLLJIL = c2181861AKn2.LLLLLJIL();
                            } else {
                                arrayListLLLLLJIL = null;
                            }
                            C2181861AKn c2181861AKn3 = this.LIZ.a;
                            if (c2181861AKn3 != null) {
                                lValueOf = Long.valueOf(c2181861AKn3.LLLLLILLIL());
                            }
                            Intrinsics.checkNotNull(lValueOf);
                            C682980Qjt.LIZ(activity13, arrayListLLLLLJIL, lValueOf.longValue());
                            return;
                        }
                        CutVideoListViewModel cutVideoListViewModel3 = c2182241ALz.x;
                        if (cutVideoListViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cutVideoListViewModel");
                            cutVideoListViewModel3 = null;
                        }
                        cutVideoListViewModel3.a = i;
                        CutVideoListViewModel cutVideoListViewModel4 = this.LIZ.x;
                        if (cutVideoListViewModel4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cutVideoListViewModel");
                            cutVideoListViewModel4 = null;
                        }
                        VideoEditViewModel videoEditViewModel5 = this.LIZ.p;
                        if (videoEditViewModel5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                            videoEditViewModel5 = null;
                        }
                        Iterator<VideoSegment> it = videoEditViewModel5.v.getValue().getVideoSegmentList().iterator();
                        int i2 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                if (it.next().LJI(true).equals(str)) {
                                    break;
                                } else {
                                    i2++;
                                }
                            } else {
                                i2 = -1;
                                break;
                            }
                        }
                        cutVideoListViewModel4.b = i2;
                        CutVideoListViewModel cutVideoListViewModel5 = this.LIZ.x;
                        if (cutVideoListViewModel5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cutVideoListViewModel");
                            cutVideoListViewModel5 = null;
                        }
                        if (cutVideoListViewModel5.b < 0) {
                            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("edit index:");
                            CutVideoListViewModel cutVideoListViewModel6 = this.LIZ.x;
                            if (cutVideoListViewModel6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("cutVideoListViewModel");
                                cutVideoListViewModel6 = null;
                            }
                            sb.append(cutVideoListViewModel6.a);
                            sb.append(", origin_index:");
                            CutVideoListViewModel cutVideoListViewModel7 = this.LIZ.x;
                            if (cutVideoListViewModel7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("cutVideoListViewModel");
                            } else {
                                cutVideoListViewModel2 = cutVideoListViewModel7;
                            }
                            sb.append(cutVideoListViewModel2.b);
                            sb.append(", path:");
                            sb.append(str);
                            C1G59.LJIJ(c1776250wDM, StringBuilderCache.release(sb));
                            return;
                        }
                        CutMultiVideoViewModel cutMultiVideoViewModel3 = this.LIZ.o;
                        if (cutMultiVideoViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cutMultiVideoViewModel");
                            cutMultiVideoViewModel3 = null;
                        }
                        CutVideoListViewModel cutVideoListViewModel8 = this.LIZ.x;
                        if (cutVideoListViewModel8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cutVideoListViewModel");
                            cutVideoListViewModel8 = null;
                        }
                        int i3 = cutVideoListViewModel8.a;
                        CutVideoListViewModel cutVideoListViewModel9 = this.LIZ.x;
                        if (cutVideoListViewModel9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cutVideoListViewModel");
                        } else {
                            cutVideoListViewModel = cutVideoListViewModel9;
                        }
                        cutMultiVideoViewModel3.h.setValue(Pair.create(Integer.valueOf(i3), Integer.valueOf(cutVideoListViewModel.b)));
                    }
                }
            }
        };
        C2181861AKn c2181861AKn2 = this.a;
        if (c2181861AKn2 instanceof C2181851AKm) {
            Intrinsics.checkNotNull(c2181861AKn2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.adapter.StickPointVideoSegmentAdapter");
            C2181851AKm c2181851AKm = (C2181851AKm) c2181861AKn2;
            String str = C1900810zSG.LIZ;
            c2181851AKm.h = true;
            c2181851AKm.notifyDataSetChanged();
        }
        CutVideoViewModel cutVideoViewModel4 = this.q;
        if (cutVideoViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
        } else {
            cutVideoViewModel = cutVideoViewModel4;
        }
        if (cutVideoViewModel.cl1()) {
            final C2181861AKn c2181861AKn3 = this.a;
            Intrinsics.checkNotNull(c2181861AKn3);
            c677560Qb9 = new C677560Qb9(c2181861AKn3) { // from class: X.0QbA
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c2181861AKn3);
                    Intrinsics.checkNotNullParameter(c2181861AKn3, "adapter");
                }

                @Override // X.C677560Qb9, androidx.recyclerview.widget.ItemTouchHelper.Callback
                public final int getMovementFlags(RecyclerView recyclerView2, RecyclerView.ViewHolder viewHolder) {
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                    if ((viewHolder instanceof C10888047n) || (viewHolder instanceof C677590QbC)) {
                        return 0;
                    }
                    return super.getMovementFlags(recyclerView2, viewHolder);
                }

                @Override // X.C677560Qb9, androidx.recyclerview.widget.ItemTouchHelper.Callback
                public final boolean onMove(RecyclerView recyclerView2, RecyclerView.ViewHolder source, RecyclerView.ViewHolder target) {
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(target, "target");
                    if ((target instanceof C10888047n) || (target instanceof C677590QbC)) {
                        return false;
                    }
                    super.onMove(recyclerView2, source, target);
                    return true;
                }
            };
        } else {
            C2181861AKn c2181861AKn4 = this.a;
            Intrinsics.checkNotNull(c2181861AKn4);
            c677560Qb9 = new C677560Qb9(c2181861AKn4);
        }
        new ItemTouchHelper(c677560Qb9).attachToRecyclerView(LLJJJ());
        RecyclerView recyclerViewLLJJJ = LLJJJ();
        final Activity activityRequireActivity = requireActivity();
        recyclerViewLLJJJ.setLayoutManager(new LinearLayoutManager(activityRequireActivity) { // from class: X.0lQd
            public final C1361650lQe a;

            /* JADX WARN: Type inference failed for: r0v1, types: [X.0lQe] */
            {
                super(activityRequireActivity, 0, false);
                this.a = new LinearSmoothScroller(activityRequireActivity) { // from class: X.0lQe
                    @Override // androidx.recyclerview.widget.LinearSmoothScroller
                    public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                        Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                        return 200.0f / displayMetrics.densityDpi;
                    }

                    @Override // androidx.recyclerview.widget.LinearSmoothScroller
                    public final int calculateTimeForScrolling(int i) {
                        if (i > 2000) {
                            i = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
                        }
                        return super.calculateTimeForScrolling(i);
                    }
                };
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void smoothScrollToPosition(RecyclerView recyclerView2, RecyclerView.State state, int i) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                C1361650lQe c1361650lQe = this.a;
                c1361650lQe.setTargetPosition(i);
                startSmoothScroll(c1361650lQe);
            }
        });
        LLJJJ().setAdapter(this.a);
        RecyclerView recyclerViewLLJJJ2 = LLJJJ();
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setRemoveDuration(300L);
        defaultItemAnimator.setChangeDuration(300L);
        defaultItemAnimator.setMoveDuration(300L);
        defaultItemAnimator.setAddDuration(300L);
        recyclerViewLLJJJ2.setItemAnimator(defaultItemAnimator);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(LLJJJ().getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.1ALN
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                int iLLLLL;
                int i;
                ValueAnimator valueAnimator = this.a.A;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    C2182241ALz c2182241ALz = this.a;
                    C2181861AKn c2181861AKn5 = c2182241ALz.a;
                    if (c2181861AKn5 != null) {
                        RecyclerView recyclerViewLLJJJ3 = c2182241ALz.LLJJJ();
                        C2181861AKn c2181861AKn6 = this.a.a;
                        if (c2181861AKn6 != null) {
                            i = c2181861AKn6.b;
                        } else {
                            i = 0;
                        }
                        iLLLLL = c2181861AKn5.LLLLL(recyclerViewLLJJJ3, i);
                    } else {
                        iLLLLL = -1;
                    }
                    View view2 = null;
                    if (iLLLLL == -1) {
                        View view3 = this.a.g;
                        if (view3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("animTabDot");
                        } else {
                            view2 = view3;
                        }
                        view2.setVisibility(4);
                    } else {
                        CutVideoEditViewModel cutVideoEditViewModel = this.a.v;
                        if (cutVideoEditViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("cutVideoEditViewModel");
                            cutVideoEditViewModel = null;
                        }
                        if (cutVideoEditViewModel.a != 2) {
                            View view4 = this.a.g;
                            if (view4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("animTabDot");
                                view4 = null;
                            }
                            view4.setVisibility(0);
                            View view5 = this.a.g;
                            if (view5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("animTabDot");
                                view5 = null;
                            }
                            float f = iLLLLL;
                            View view6 = this.a.g;
                            if (view6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("animTabDot");
                            } else {
                                view2 = view6;
                            }
                            view5.setX(f - (view2.getMeasuredWidth() / 2));
                        }
                    }
                }
                OnPreDrawLancet.cancelCount = 0;
                return true;
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(LLJJJ(), new ATListenerS635S0100000_29(this, 10));
        C2181861AKn c2181861AKn5 = this.a;
        if (c2181861AKn5 != null) {
            c2181861AKn5.notifyDataSetChanged();
        }
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State> Disposable subscribe(JediViewModel<S> jediViewModel, SubscriptionConfig<S> subscriptionConfig, Function2<? super IdentitySubscriber, ? super S, Unit> function2) {
        return BaseJediView.DefaultImpls.LJIIIZ(this, jediViewModel, subscriptionConfig, function2);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2d9c, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, R> R withState(VM1 vm1, VM2 vm2, Function2<? super S1, ? super S2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIIZILJ(this, vm1, vm2, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Function2<? super PROP1, ? super PROP2, ? extends R> function2) {
        return (R) BaseJediView.DefaultImpls.LJIL(this, middleware, middleware2, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void selectNonNullSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LIZJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C693630R2o<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C693630R2o<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.BaseJediView
    public final <S extends State, A> void subscribeMultiEvent(JediViewModel<S> jediViewModel, KProperty1<S, ? extends C0R1K<? extends A>> kProperty1, SubscriptionConfig<Tuple1<C0R1K<A>>> subscriptionConfig, Function2<? super BaseJediView, ? super A, Unit> function2) {
        BaseJediView.DefaultImpls.LJIIL(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, SubscriptionConfig<Tuple1<A>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super A, Unit> function2) {
        return BaseJediView.DefaultImpls.LJ(this, jediViewModel, kProperty1, subscriptionConfig, function2);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, Function3<? super S1, ? super S2, ? super S3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIILLIIL(this, vm1, vm2, vm3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Function3<? super PROP1, ? super PROP2, ? super PROP3, ? extends R> function3) {
        return (R) BaseJediView.DefaultImpls.LJIJJLI(this, middleware, middleware2, middleware3, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, SubscriptionConfig<Tuple2<A, B>> subscriptionConfig, Function3<? super IdentitySubscriber, ? super A, ? super B, Unit> function3) {
        return BaseJediView.DefaultImpls.LJFF(this, jediViewModel, kProperty1, kProperty12, subscriptionConfig, function3);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, Function4<? super S1, ? super S2, ? super S3, ? super S4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIILL(this, vm1, vm2, vm3, vm4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Function4<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? extends R> function4) {
        return (R) BaseJediView.DefaultImpls.LJIJJ(this, middleware, middleware2, middleware3, middleware4, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, T> Disposable asyncSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends Async<? extends T>> kProperty1, SubscriptionConfig<Tuple1<Async<T>>> subscriptionConfig, Function2<? super IdentitySubscriber, ? super Throwable, Unit> function2, Function1<? super IdentitySubscriber, Unit> function1, Function2<? super IdentitySubscriber, ? super T, Unit> function22) {
        return BaseJediView.DefaultImpls.LIZ(this, jediViewModel, kProperty1, subscriptionConfig, function2, function1, function22);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, SubscriptionConfig<Tuple3<A, B, C>> subscriptionConfig, Function4<? super IdentitySubscriber, ? super A, ? super B, ? super C, Unit> function4) {
        return BaseJediView.DefaultImpls.LJI(this, jediViewModel, kProperty1, kProperty12, kProperty13, subscriptionConfig, function4);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, VM2 extends JediViewModel<S2>, S2 extends State, VM3 extends JediViewModel<S3>, S3 extends State, VM4 extends JediViewModel<S4>, S4 extends State, VM5 extends JediViewModel<S5>, S5 extends State, R> R withState(VM1 vm1, VM2 vm2, VM3 vm3, VM4 vm4, VM5 vm5, Function5<? super S1, ? super S2, ? super S3, ? super S4, ? super S5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIILJJIL(this, vm1, vm2, vm3, vm4, vm5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, M2 extends Middleware<S2, PROP2>, PROP2 extends State, S2 extends State, M3 extends Middleware<S3, PROP3>, PROP3 extends State, S3 extends State, M4 extends Middleware<S4, PROP4>, PROP4 extends State, S4 extends State, M5 extends Middleware<S5, PROP5>, PROP5 extends State, S5 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Middleware<S2, PROP2> middleware2, Middleware<S3, PROP3> middleware3, Middleware<S4, PROP4> middleware4, Middleware<S5, PROP5> middleware5, Function5<? super PROP1, ? super PROP2, ? super PROP3, ? super PROP4, ? super PROP5, ? extends R> function5) {
        return (R) BaseJediView.DefaultImpls.LJIJI(this, middleware, middleware2, middleware3, middleware4, middleware5, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, SubscriptionConfig<Tuple4<A, B, C, D>> subscriptionConfig, Function5<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, Unit> function5) {
        return BaseJediView.DefaultImpls.LJII(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, subscriptionConfig, function5);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <S extends State, A, B, C, D, E> Disposable selectSubscribe(JediViewModel<S> jediViewModel, KProperty1<S, ? extends A> kProperty1, KProperty1<S, ? extends B> kProperty12, KProperty1<S, ? extends C> kProperty13, KProperty1<S, ? extends D> kProperty14, KProperty1<S, ? extends E> kProperty15, SubscriptionConfig<Tuple5<A, B, C, D, E>> subscriptionConfig, Function6<? super IdentitySubscriber, ? super A, ? super B, ? super C, ? super D, ? super E, Unit> function6) {
        return BaseJediView.DefaultImpls.LJIIIIZZ(this, jediViewModel, kProperty1, kProperty12, kProperty13, kProperty14, kProperty15, subscriptionConfig, function6);
    }
}
