package X;

import Y.AObjectS182S0100000_46;
import Y.AUListenerS228S0100000_46;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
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
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.shortvideo.cut.CutMultiVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.VECutVideoPresenter;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoBottomBarViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoEditViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoListViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoSpeedViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMobEventHelper;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.videoeditv2.VEVideoEditViewV2;
import com.ss.android.ugc.aweme.shortvideo.cut.viewmodel.VEVideoCutterViewModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.vesdk.VEEditor;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS982S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty1;

/* renamed from: X.1AM0, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AM0 extends AbstractC693030R0g implements BaseJediView {
    public final boolean a;
    public final boolean b;
    public C1AM3 c;
    public VECutVideoPresenter d;
    public AbstractC2181831AKk e;
    public TextView f;
    public FrameLayout g;
    public final C2181751AKc h;
    public VideoEditViewModel i;
    public VEVideoCutterViewModel j;
    public CutVideoBottomBarViewModel k;
    public CutMultiVideoViewModel l;

    /* renamed from: m, reason: collision with root package name */
    public CutVideoViewModel f4568m;
    public CutVideoEditViewModel n;
    public CutVideoListViewModel o;
    public CutVideoSpeedViewModel p;
    public EditReportModel q;
    public EditContextModel r;

    public C1AM0() {
        this(false, 3);
    }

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

    @Override // com.bytedance.jedi.arch.ReceiverHolder
    public final IReceiver getReceiver() {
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

    public final VECutVideoPresenter LLJJIJIIJIL() {
        VECutVideoPresenter vECutVideoPresenter = this.d;
        if (vECutVideoPresenter != null) {
            return vECutVideoPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        return null;
    }

    public final AbstractC2181831AKk LLJJIJIL() {
        AbstractC2181831AKk abstractC2181831AKk = this.e;
        if (abstractC2181831AKk != null) {
            return abstractC2181831AKk;
        }
        Intrinsics.throwUninitializedPropertyAccessException("videoEditView");
        return null;
    }

    @Override // com.bytedance.jedi.arch.IdentitySubscriber, com.bytedance.jedi.arch.ReceiverHolder
    public final IdentitySubscriber getReceiver() {
        JediView.DefaultImpls.getReceiver(this);
        return this;
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        VideoEditViewModel videoEditViewModel = this.i;
        VideoEditViewModel videoEditViewModel2 = null;
        if (videoEditViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel = null;
        }
        videoEditViewModel.a.observe(this, new AObjectS182S0100000_46(this, 216));
        VideoEditViewModel videoEditViewModel3 = this.i;
        if (videoEditViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel3 = null;
        }
        videoEditViewModel3.b.observe(this, new AObjectS182S0100000_46(this, 221));
        VideoEditViewModel videoEditViewModel4 = this.i;
        if (videoEditViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel4 = null;
        }
        videoEditViewModel4.d.observe(this, new AObjectS182S0100000_46(this, 222));
        VideoEditViewModel videoEditViewModel5 = this.i;
        if (videoEditViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel5 = null;
        }
        videoEditViewModel5.c.observe(this, new AObjectS182S0100000_46(this, 223));
        VideoEditViewModel videoEditViewModel6 = this.i;
        if (videoEditViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel6 = null;
        }
        videoEditViewModel6.f.observe(this, new AObjectS182S0100000_46(this, 196));
        VideoEditViewModel videoEditViewModel7 = this.i;
        if (videoEditViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel7 = null;
        }
        videoEditViewModel7.e.observe(this, new AObjectS182S0100000_46(this, 197));
        VideoEditViewModel videoEditViewModel8 = this.i;
        if (videoEditViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel8 = null;
        }
        videoEditViewModel8.g.observe(this, new AObjectS182S0100000_46(this, 198));
        VideoEditViewModel videoEditViewModel9 = this.i;
        if (videoEditViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel9 = null;
        }
        videoEditViewModel9.j.observe(this, new AObjectS182S0100000_46(this, 199));
        VideoEditViewModel videoEditViewModel10 = this.i;
        if (videoEditViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel10 = null;
        }
        videoEditViewModel10.s.observe(this, new AObjectS182S0100000_46(this, CameraPositionSearchWaitTime.DEFAULT));
        VideoEditViewModel videoEditViewModel11 = this.i;
        if (videoEditViewModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel11 = null;
        }
        videoEditViewModel11.k.observe(this, new AObjectS182S0100000_46(this, 204));
        VideoEditViewModel videoEditViewModel12 = this.i;
        if (videoEditViewModel12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel12 = null;
        }
        videoEditViewModel12.l.observe(this, new AObjectS182S0100000_46(this, 206));
        VideoEditViewModel videoEditViewModel13 = this.i;
        if (videoEditViewModel13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel13 = null;
        }
        videoEditViewModel13.f12392m.observe(this, new AObjectS182S0100000_46(this, 209));
        VideoEditViewModel videoEditViewModel14 = this.i;
        if (videoEditViewModel14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel14 = null;
        }
        videoEditViewModel14.h.observe(this, new AObjectS182S0100000_46(this, 212));
        VideoEditViewModel videoEditViewModel15 = this.i;
        if (videoEditViewModel15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel15 = null;
        }
        videoEditViewModel15.i.observe(this, new AObjectS182S0100000_46(this, 214));
        CutVideoEditViewModel cutVideoEditViewModel = this.n;
        if (cutVideoEditViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoEditViewModel");
            cutVideoEditViewModel = null;
        }
        subscribeEvent(cutVideoEditViewModel, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoEditScene$initObserver$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoEditState) obj).getUpdatePlayBoundaryEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 109));
        CutVideoEditViewModel cutVideoEditViewModel2 = this.n;
        if (cutVideoEditViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoEditViewModel");
            cutVideoEditViewModel2 = null;
        }
        selectNonNullSubscribe(cutVideoEditViewModel2, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoEditScene$initObserver$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoEditState) obj).getEditEnable();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 110));
        CutVideoEditViewModel cutVideoEditViewModel3 = this.n;
        if (cutVideoEditViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoEditViewModel");
            cutVideoEditViewModel3 = null;
        }
        subscribeEvent(cutVideoEditViewModel3, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoEditScene$initObserver$19
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoEditState) obj).getChangeStickPointSlideModeEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 111));
        CutVideoEditViewModel cutVideoEditViewModel4 = this.n;
        if (cutVideoEditViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoEditViewModel");
            cutVideoEditViewModel4 = null;
        }
        subscribeEvent(cutVideoEditViewModel4, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoEditScene$initObserver$21
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((CutVideoEditState) obj).getRefreshFrameMapEvent();
            }
        }, new SubscriptionConfig(), new ALambdaS982S0100000_46(this, 112));
        VideoEditViewModel videoEditViewModel16 = this.i;
        if (videoEditViewModel16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel16 = null;
        }
        videoEditViewModel16.f12393t.observe(this, new AObjectS182S0100000_46(this, 219));
        VideoEditViewModel videoEditViewModel17 = this.i;
        if (videoEditViewModel17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
        } else {
            videoEditViewModel2 = videoEditViewModel17;
        }
        videoEditViewModel2.u.observe(this, new AObjectS182S0100000_46(this, 220));
    }

    public C1AM0(boolean z, int i) {
        boolean z2;
        if ((i & 1) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        z = (i & 2) != 0 ? false : z;
        this.a = z2;
        this.b = z;
        this.h = new C2181751AKc(0L, VEEditor.SEEK_MODE.EDITOR_SEEK_FLAG_OnGoing, null);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <VM1 extends JediViewModel<S1>, S1 extends State, R> R withState(VM1 vm1, Function1<? super S1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJIJ(this, vm1, function1);
    }

    @Override // com.bytedance.jedi.arch.ISubscriber
    public final <M1 extends Middleware<S1, PROP1>, PROP1 extends State, S1 extends State, R> R withSubstate(Middleware<S1, PROP1> middleware, Function1<? super PROP1, ? extends R> function1) {
        return (R) BaseJediView.DefaultImpls.LJJ(this, middleware, function1);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.i = (VideoEditViewModel) ViewModelProviders.of((FragmentActivity) activity).get(VideoEditViewModel.class);
        Activity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.j = (VEVideoCutterViewModel) ViewModelProviders.of((FragmentActivity) activity2).get(VEVideoCutterViewModel.class);
        Activity activity3 = getActivity();
        Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ = C1AO0.LIZ((FragmentActivity) activity3).LIZ(CutVideoBottomBarViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ, "get(...)");
        this.k = (CutVideoBottomBarViewModel) jediViewModelLIZ;
        Activity activity4 = getActivity();
        Intrinsics.checkNotNull(activity4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ2 = C1AO0.LIZ((FragmentActivity) activity4).LIZ(CutVideoViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ2, "get(...)");
        this.f4568m = (CutVideoViewModel) jediViewModelLIZ2;
        Activity activity5 = getActivity();
        Intrinsics.checkNotNull(activity5, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.l = (CutMultiVideoViewModel) ViewModelProviders.of((FragmentActivity) activity5).get(CutMultiVideoViewModel.class);
        Activity activity6 = getActivity();
        Intrinsics.checkNotNull(activity6, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ3 = C1AO0.LIZ((FragmentActivity) activity6).LIZ(CutVideoEditViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ3, "get(...)");
        this.n = (CutVideoEditViewModel) jediViewModelLIZ3;
        Activity activity7 = getActivity();
        Intrinsics.checkNotNull(activity7, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ4 = C1AO0.LIZ((FragmentActivity) activity7).LIZ(CutVideoListViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ4, "get(...)");
        this.o = (CutVideoListViewModel) jediViewModelLIZ4;
        Activity activity8 = getActivity();
        Intrinsics.checkNotNull(activity8, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        JediViewModel jediViewModelLIZ5 = C1AO0.LIZ((FragmentActivity) activity8).LIZ(CutVideoSpeedViewModel.class);
        Intrinsics.checkNotNullExpressionValue(jediViewModelLIZ5, "get(...)");
        this.p = (CutVideoSpeedViewModel) jediViewModelLIZ5;
        View viewRequireViewById = requireViewById(R.id._4a1_res_0x7f0ac4d1);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        AbstractC2181831AKk abstractC2181831AKk = (AbstractC2181831AKk) viewRequireViewById;
        Intrinsics.checkNotNullParameter(abstractC2181831AKk, "<set-?>");
        this.e = abstractC2181831AKk;
        if ((LLJJIJIL() instanceof VEVideoEditViewV2) && this.b) {
            LLJJIJIL().setLayoutDirection(0);
        }
        CutVideoViewModel cutVideoViewModel = this.f4568m;
        TextView textView = null;
        if (cutVideoViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel = null;
        }
        C1AM8 c1am8Dl1 = cutVideoViewModel.dl1();
        this.r = c1am8Dl1.LJJIII;
        this.q = c1am8Dl1.LJJIIJ;
        String str = c1am8Dl1.LIZIZ;
        ArrayList<MediaModel> arrayList = c1am8Dl1.LIZ;
        if (TextUtils.isEmpty(str) && arrayList.isEmpty()) {
            CutVideoViewModel cutVideoViewModel2 = this.f4568m;
            if (cutVideoViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
                cutVideoViewModel2 = null;
            }
            cutVideoViewModel2.gl1();
        } else {
            LLJJIJIL().a = true;
            if (c1am8Dl1.LIZJ) {
                LLJJIJIL().a = false;
                LLJJIJIL().setMinVideoLength(1000L);
                LLJJIJIL().setMaxVideoLength(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            }
            if (c1am8Dl1.LJIIJ || c1am8Dl1.LJIIJJI != null) {
                LLJJIJIL().a = false;
                LLJJIJIL().setMaxVideoLength(c1am8Dl1.LJIIL);
            }
            LLJJIJIL().setExtractFramesInRoughMode(true);
            if (!TextUtils.isEmpty(str)) {
                AbstractC2181831AKk abstractC2181831AKkLLJJIJIL = LLJJIJIL();
                Activity activity9 = getActivity();
                Intrinsics.checkNotNull(activity9, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                FragmentActivity fragmentActivity = (FragmentActivity) activity9;
                CutMultiVideoViewModel cutMultiVideoViewModel = this.l;
                if (cutMultiVideoViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cutMultiVideoViewModel");
                    cutMultiVideoViewModel = null;
                }
                if (!abstractC2181831AKkLLJJIJIL.LJJIZ(fragmentActivity, cutMultiVideoViewModel, str)) {
                    CutVideoViewModel cutVideoViewModel3 = this.f4568m;
                    if (cutVideoViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
                        cutVideoViewModel3 = null;
                    }
                    cutVideoViewModel3.gl1();
                }
            } else {
                AbstractC2181831AKk abstractC2181831AKkLLJJIJIL2 = LLJJIJIL();
                Activity activity10 = getActivity();
                Intrinsics.checkNotNull(activity10, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                FragmentActivity fragmentActivity2 = (FragmentActivity) activity10;
                CutMultiVideoViewModel cutMultiVideoViewModel2 = this.l;
                if (cutMultiVideoViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cutMultiVideoViewModel");
                    cutMultiVideoViewModel2 = null;
                }
                abstractC2181831AKkLLJJIJIL2.LJJIJLIJ(fragmentActivity2, cutMultiVideoViewModel2, arrayList);
            }
            CutVideoEditViewModel cutVideoEditViewModel = this.n;
            if (cutVideoEditViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutVideoEditViewModel");
                cutVideoEditViewModel = null;
            }
            cutVideoEditViewModel.a = LLJJIJIL().getEditState();
            CutVideoViewModel cutVideoViewModel4 = this.f4568m;
            if (cutVideoViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
                cutVideoViewModel4 = null;
            }
            if (!cutVideoViewModel4.fl1()) {
                VideoEditViewModel videoEditViewModel = this.i;
                if (videoEditViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                    videoEditViewModel = null;
                }
                if (videoEditViewModel.Zk1()) {
                    CutVideoViewModel cutVideoViewModel5 = this.f4568m;
                    if (cutVideoViewModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
                        cutVideoViewModel5 = null;
                    }
                    if (cutVideoViewModel5.dl1().LJIIJ) {
                        StickPointMobEventHelper.LIZJ = "prop_customized_video";
                    }
                    CutVideoViewModel cutVideoViewModel6 = this.f4568m;
                    if (cutVideoViewModel6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
                        cutVideoViewModel6 = null;
                    }
                    cutVideoViewModel6.dl1().getClass();
                    CutVideoViewModel cutVideoViewModel7 = this.f4568m;
                    if (cutVideoViewModel7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
                        cutVideoViewModel7 = null;
                    }
                    if (cutVideoViewModel7.dl1().LJIIJJI == null) {
                        VideoEditViewModel videoEditViewModel2 = this.i;
                        if (videoEditViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
                            videoEditViewModel2 = null;
                        }
                        StickPointMobEventHelper.LJI(videoEditViewModel2.bl1());
                    }
                } else {
                    CutVideoViewModel cutVideoViewModel8 = this.f4568m;
                    if (cutVideoViewModel8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
                        cutVideoViewModel8 = null;
                    }
                    cutVideoViewModel8.gl1();
                }
            }
        }
        if (this.a) {
            View viewRequireViewById2 = requireViewById(R.id.xqt);
            Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
            this.f = (TextView) viewRequireViewById2;
            View viewRequireViewById3 = requireViewById(R.id._3s_res_0x7f0a04fb);
            Intrinsics.checkNotNullExpressionValue(viewRequireViewById3, "requireViewById(...)");
            this.g = (FrameLayout) viewRequireViewById3;
            CutVideoViewModel cutVideoViewModel9 = this.f4568m;
            if (cutVideoViewModel9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
                cutVideoViewModel9 = null;
            }
            if (!cutVideoViewModel9.fl1()) {
                Drawable drawableLIZIZ = C674970QSu.LIZIZ(0, 1459617792, 0, C423810Gcq.LIZ(2.0d));
                TextView textView2 = this.f;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("selfAdaptionToast");
                } else {
                    textView = textView2;
                }
                textView.setBackground(drawableLIZIZ);
            }
            AbstractC2181831AKk abstractC2181831AKkLLJJIJIL3 = LLJJIJIL();
            Intrinsics.checkNotNull(abstractC2181831AKkLLJJIJIL3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.cut.videoeditv2.VEVideoEditViewV2");
            ((C1AN2) abstractC2181831AKkLLJJIJIL3).setSelfAdaptiontoastAnimListener(new C1AN5() { // from class: X.1ALO
                @Override // X.C1AN5
                public final void LIZ() {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                    C1AM0 c1am0 = this.LIZ;
                    valueAnimatorOfFloat.setDuration(250L);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS228S0100000_46(c1am0, 27));
                    CutVideoBottomBarViewModel cutVideoBottomBarViewModel = this.LIZ.k;
                    FrameLayout frameLayout = null;
                    if (cutVideoBottomBarViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
                        cutVideoBottomBarViewModel = null;
                    }
                    ((LiveData) cutVideoBottomBarViewModel.b.getValue()).setValue(Boolean.TRUE);
                    FrameLayout frameLayout2 = this.LIZ.g;
                    if (frameLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("selfAdaptionToastLayout");
                    } else {
                        frameLayout = frameLayout2;
                    }
                    frameLayout.setVisibility(8);
                    valueAnimatorOfFloat.start();
                }

                @Override // X.C1AN5
                public final void LIZJ(float f) {
                    TextView textView3 = this.LIZ.f;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("selfAdaptionToast");
                        textView3 = null;
                    }
                    int i = C0RFP.LIZ;
                    Activity activityRequireActivity = this.LIZ.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
                    textView3.setText(C0RFP.LIZIZ(activityRequireActivity, f, this.LIZ.LLJJIJIL().LJJIJIIJI()));
                }

                @Override // X.C1AN5
                public final void LIZIZ(float f) {
                    LIZJ(f);
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    C1AM0 c1am0 = this.LIZ;
                    valueAnimatorOfFloat.setDuration(250L);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS228S0100000_46(c1am0, 28));
                    CutVideoBottomBarViewModel cutVideoBottomBarViewModel = this.LIZ.k;
                    FrameLayout frameLayout = null;
                    if (cutVideoBottomBarViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bottomBarViewModel");
                        cutVideoBottomBarViewModel = null;
                    }
                    ((LiveData) cutVideoBottomBarViewModel.b.getValue()).setValue(Boolean.FALSE);
                    FrameLayout frameLayout2 = this.LIZ.g;
                    if (frameLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("selfAdaptionToastLayout");
                    } else {
                        frameLayout = frameLayout2;
                    }
                    frameLayout.setVisibility(0);
                    valueAnimatorOfFloat.start();
                }
            });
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
        if (this.a) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2d9b, container, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2d9a, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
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
