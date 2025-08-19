package com.bytedance.android.livesdk.ktvimpl.base.lyrics.widget;

import X.AbstractC650900PYf;
import X.AbstractC657380Pjh;
import X.C0PV8;
import X.C0PXM;
import X.C0PYO;
import X.C0PYP;
import X.C1621630sBy;
import X.C650050PUy;
import X.C650940PYj;
import X.C650990PYo;
import X.C652890PcS;
import X.C652900PcT;
import X.C652910PcU;
import X.C654420Pev;
import X.C668970Q5s;
import X.InterfaceC649980PUr;
import X.InterfaceC650950PYk;
import X.InterfaceC654430Pew;
import X.RunnableC650970PYm;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.DotCountDownView;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.KtvMvLyricPresenter;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.gl.MvLyricGLView;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.viewModel.MvLyricViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class MvLyricWidget extends AbstractC650900PYf<MvLyricViewModel> implements C0PXM {
    public final C0PYP g;
    public final KtvRoomViewModel h;
    public final boolean i;
    public boolean j;
    public final C0PYO k;
    public C650990PYo l;

    /* renamed from: m, reason: collision with root package name */
    public final KtvMvLyricPresenter f6702m;
    public final TransmitHandler n;
    public final HashSet<String> o;
    public final TextView p;
    public final TextView q;
    public final DotCountDownView r;
    public final TextView s;

    /* renamed from: t, reason: collision with root package name */
    public Function1<? super Long, Unit> f6703t;
    public final LinearLayout u;
    public final int v;
    public final int w;
    public boolean x;
    public final C650940PYj y;
    public final RunnableC650970PYm z;

    @Override // X.AbstractC650900PYf, X.AbstractC650920PYh, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @Override // X.AbstractC650920PYh, X.C0PX8
    public final ViewModelProvider.Factory getViewModelFactory() {
        return new ViewModelProvider.Factory() { // from class: X.0PYU
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                InterfaceC650650PXg interfaceC650650PXg = this.a.c;
                Intrinsics.checkNotNull(interfaceC650650PXg, "null cannot be cast to non-null type com.bytedance.android.livesdk.ktvimpl.base.lyrics.viewModel.IKtvLyricContext");
                return new MvLyricViewModel((C0PYP) interfaceC650650PXg);
            }
        };
    }

    @Override // X.C0PXM
    public final boolean isFinishDrawLastLine() {
        return this.k.isFinishDrawLastLine();
    }

    public final void LJIIIZ() {
        MutableLiveData<String[]> mutableLiveData;
        MvLyricViewModel mvLyricViewModel = (MvLyricViewModel) this.f;
        if (mvLyricViewModel != null && (mutableLiveData = mvLyricViewModel.i) != null) {
            LIZIZ(mutableLiveData, new ALambdaS899S0100000_15(this, 481));
        }
    }

    public final void LJIIJJI() {
        final InterfaceC654430Pew interfaceC654430Pew;
        C654420Pev c654420Pev;
        C0PYO c0pyo = this.k;
        if ((c0pyo instanceof InterfaceC654430Pew) && (interfaceC654430Pew = (InterfaceC654430Pew) c0pyo) != null) {
            KtvContext ktvContextLIZ = this.g.LIZ();
            if (ktvContextLIZ != null && (c654420Pev = ktvContextLIZ.i) != null) {
                c654420Pev.LIZIZ(interfaceC654430Pew);
            }
            TimonTransmit.android_view_View_postDelayed(this.b, new Runnable() { // from class: X.0PTv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Function2<Boolean, Long, Unit> oneDrawCallback = interfaceC654430Pew.getOneDrawCallback();
                    if (oneDrawCallback != null) {
                        oneDrawCallback.invoke(Boolean.TRUE, Long.valueOf(System.currentTimeMillis()));
                    }
                }
            }, C668970Q5s.LJJIFFI());
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        InterfaceC650950PYk interfaceC650950PYk;
        C0PYO c0pyo = this.k;
        if ((c0pyo instanceof InterfaceC650950PYk) && (interfaceC650950PYk = (InterfaceC650950PYk) c0pyo) != null && interfaceC650950PYk.isVHSelected()) {
            if (!((Boolean) KtvSettingHelper.LJLIIL.getValue()).booleanValue() || !interfaceC650950PYk.isVHPaused()) {
                interfaceC650950PYk.attachFromWindow("widget resume");
            }
        }
    }

    @Override // X.AbstractC650900PYf
    public final void LJFF() {
        LinearLayout linearLayout = this.u;
        linearLayout.setOrientation(1);
        ViewGroup viewGroup = this.e;
        if (viewGroup != null) {
            viewGroup.addView(linearLayout, new ViewGroup.LayoutParams(-1, -1));
        }
        TextView textView = this.p;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.gravity = 17;
        layoutParams.weight = 1.0f;
        linearLayout.addView(textView, layoutParams);
        this.p.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
        this.q.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
        this.p.setTypeface(Typeface.DEFAULT_BOLD);
        this.q.setTypeface(Typeface.DEFAULT_BOLD);
        this.p.setTextSize(15.0f);
        this.q.setTextSize(15.0f);
        this.p.setGravity(17);
        this.q.setGravity(17);
        TextView textView2 = this.q;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams2.gravity = 17;
        layoutParams2.weight = 1.0f;
        linearLayout.addView(textView2, layoutParams2);
    }

    @Override // X.AbstractC650900PYf
    public final void LJII() {
        NextLiveData<C0PV8> nextLiveData;
        C0PV8 value;
        MvLyricViewModel mvLyricViewModel;
        super.LJII();
        if (this.j && KtvSettingHelper.LJIJ()) {
            return;
        }
        this.j = true;
        MvLyricViewModel mvLyricViewModel2 = (MvLyricViewModel) this.f;
        if (mvLyricViewModel2 != null) {
            KtvMvLyricPresenter lyricPresenter = this.f6702m;
            Intrinsics.checkNotNullParameter(lyricPresenter, "lyricPresenter");
            if (!(lyricPresenter instanceof KtvMvLyricPresenter)) {
                lyricPresenter = null;
            }
            mvLyricViewModel2.f = lyricPresenter;
            if (lyricPresenter != null) {
                lyricPresenter.LIZIZ();
            }
        }
        LJIIIZ();
        KtvRoomViewModel ktvRoomViewModel = this.h;
        if (ktvRoomViewModel != null && (nextLiveData = ktvRoomViewModel.o) != null && (value = nextLiveData.getValue()) != null && (mvLyricViewModel = (MvLyricViewModel) this.f) != null) {
            mvLyricViewModel.dl1(value);
        }
    }

    public final void LJIIJ() {
        ViewGroup viewGroup;
        C650050PUy c650050PUy;
        MvLyricViewModel mvLyricViewModel = (MvLyricViewModel) this.f;
        if (mvLyricViewModel != null) {
            mvLyricViewModel.gl1();
        }
        if (KtvSettingHelper.LJIILIIL().booleanValue()) {
            KtvContext ktvContextLIZ = this.g.LIZ();
            if (ktvContextLIZ != null && (c650050PUy = ktvContextLIZ.h) != null) {
                c650050PUy.LIZJ(this.y);
            }
            KtvMvLyricPresenter ktvMvLyricPresenter = this.f6702m;
            ktvMvLyricPresenter.o = null;
            ktvMvLyricPresenter.LJ();
            C0PYO c0pyo = this.k;
            if (c0pyo instanceof InterfaceC650950PYk) {
                Intrinsics.checkNotNull(c0pyo, "null cannot be cast to non-null type com.bytedance.android.live.ktv.common.util.SurfaceViewAdapter");
                ((InterfaceC650950PYk) c0pyo).onVHUnBind();
                C0PYO c0pyo2 = this.k;
                Intrinsics.checkNotNull(c0pyo2, "null cannot be cast to non-null type com.bytedance.android.live.ktv.common.util.SurfaceViewAdapter");
                ((InterfaceC650950PYk) c0pyo2).detachFromWindow("onDetached");
            }
            ViewParent parent = this.k.asView().getParent();
            if (parent != null && (parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.k.asView());
            }
        }
        this.k.asView().setVisibility(8);
    }

    @Override // X.AbstractC650920PYh, X.C0PX8
    public final void onUnLoad() {
        String enterRoomType;
        C650050PUy c650050PUy;
        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
        String enterRoomType2 = null;
        if (iKtvService != null) {
            enterRoomType = iKtvService.getEnterRoomType();
        } else {
            enterRoomType = null;
        }
        if (Intrinsics.areEqual(enterRoomType, "type_no_feed")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleLyricSmoothExitRoom ;; enterRoomTypeEvent == ");
            IKtvService iKtvService2 = (IKtvService) ServiceManager.getService(IKtvService.class);
            if (iKtvService2 != null) {
                enterRoomType2 = iKtvService2.getEnterRoomType();
            }
            sb.append(enterRoomType2);
            ALogger.i("alog_ktv_smooth_enter_room", StringBuilderCache.release(sb));
            IKtvService iKtvService3 = (IKtvService) ServiceManager.getService(IKtvService.class);
            if (iKtvService3 != null) {
                iKtvService3.saveEnterRoomType("");
                return;
            }
            return;
        }
        this.k.asView().setVisibility(8);
        QmiHandler.removeCallbacks2(this.n, this.z);
        MvLyricViewModel mvLyricViewModel = (MvLyricViewModel) this.f;
        if (mvLyricViewModel != null) {
            mvLyricViewModel.gl1();
        }
        KtvContext ktvContextLIZ = this.g.LIZ();
        if (ktvContextLIZ != null && (c650050PUy = ktvContextLIZ.h) != null) {
            c650050PUy.LIZJ(this.y);
        }
        super.onUnLoad();
    }

    @Override // X.AbstractC650900PYf
    public final View LJ() {
        InterfaceC650950PYk interfaceC650950PYk;
        C650050PUy c650050PUy;
        AbstractC657380Pjh abstractC657380Pjh;
        LJIIJJI();
        C0PYO c0pyo = this.k;
        if ((c0pyo instanceof InterfaceC650950PYk) && (interfaceC650950PYk = (InterfaceC650950PYk) c0pyo) != null) {
            if (this.x) {
                interfaceC650950PYk.onVHSelected();
            } else {
                interfaceC650950PYk.onVHUnSelected();
            }
            Object obj = this.k;
            if ((obj instanceof AbstractC657380Pjh) && (abstractC657380Pjh = (AbstractC657380Pjh) obj) != null) {
                C650990PYo c650990PYo = new C650990PYo(abstractC657380Pjh, ((Number) C668970Q5s.LLLIL.getValue(null, C668970Q5s.LIZ[170])).intValue());
                this.l = c650990PYo;
                c650990PYo.LIZLLL = false;
                c650990PYo.LIZ();
            }
            KtvContext ktvContextLIZ = this.g.LIZ();
            if (ktvContextLIZ != null && (c650050PUy = ktvContextLIZ.h) != null) {
                c650050PUy.LIZ(this.y);
            }
        }
        FrameLayout frameLayout = new FrameLayout(this.b.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        if (this.g.LJIIJ()) {
            DotCountDownView dotCountDownView = this.r;
            dotCountDownView.setVisibility(8);
            this.f6702m.o = new ALambdaS488S0200000_15(this, dotCountDownView, 88);
            frameLayout.addView(dotCountDownView, new FrameLayout.LayoutParams(this.w, this.v));
            View viewAsView = this.k.asView();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.topMargin = this.v;
            frameLayout.addView(viewAsView, layoutParams);
            frameLayout.addView(this.s, new ViewGroup.LayoutParams(-1, -1));
            return frameLayout;
        }
        this.k.getDisplayConfig();
        frameLayout.addView(this.k.asView(), new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(this.s, new ViewGroup.LayoutParams(-1, -1));
        return frameLayout;
    }

    @Override // X.C0PXM
    public final void LIZ(Function1<? super Long, Unit> function1) {
        this.f6703t = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v34, types: [X.0PYj] */
    /* JADX WARN: Type inference failed for: r0v35, types: [X.0PYm] */
    public MvLyricWidget(LifecycleOwner owner, ViewGroup containerView, C0PYP lyricContext, KtvRoomViewModel ktvRoomViewModel) {
        C0PYO c652900PcT;
        super(owner, containerView, lyricContext);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(lyricContext, "lyricContext");
        this.g = lyricContext;
        this.h = ktvRoomViewModel;
        this.i = true;
        if (KtvSettingHelper.LJIJJLI() && ((Boolean) KtvSettingHelper.LJLLILLLL.getValue()).booleanValue()) {
            if (Build.VERSION.SDK_INT >= 26 && ((Boolean) C668970Q5s.LLLLLLLLL.getValue(null, C668970Q5s.LIZ[197])).booleanValue()) {
                Context context = containerView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                c652900PcT = new C652910PcU(context, null);
            } else {
                c652900PcT = new MvLyricGLView(containerView.getContext());
            }
        } else if (((Boolean) KtvSettingHelper.LJLIL.getValue()).booleanValue()) {
            Context context2 = this.b.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            c652900PcT = new C652890PcS(context2, null);
        } else {
            Context context3 = this.b.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            c652900PcT = new C652900PcT(context3, null);
        }
        this.k = c652900PcT;
        this.f6702m = new KtvMvLyricPresenter(c652900PcT, lyricContext, new ALambdaS899S0100000_15(this, 482));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MvLyricWidget_<init>_mHandler");
        this.n = transmitHandler;
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add(C1621630sBy.LJJIII(R.string.__res_0x7f119ecd));
        hashSet.add(C1621630sBy.LJJIII(R.string.__res_0x7f119edf));
        this.o = hashSet;
        this.p = new TextView(containerView.getContext());
        this.q = new TextView(containerView.getContext());
        this.r = new DotCountDownView(containerView.getContext(), null);
        TextView textView = new TextView(containerView.getContext());
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
        textView.setTextSize(15.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setGravity(16);
        textView.setVisibility(8);
        this.s = textView;
        LinearLayout linearLayout = new LinearLayout(containerView.getContext());
        linearLayout.setOrientation(1);
        ViewGroup viewGroup = this.e;
        if (viewGroup != null) {
            viewGroup.addView(linearLayout, new ViewGroup.LayoutParams(-1, -1));
        }
        this.u = linearLayout;
        this.v = UtilityKotlinExtentionsKt.LJIIJ(15);
        this.w = UtilityKotlinExtentionsKt.LJIIJ(60);
        this.y = new InterfaceC649980PUr() { // from class: X.0PYj
            @Override // X.InterfaceC649980PUr
            public final void sU0() {
                this.a.LJIIJJI();
            }

            @Override // X.InterfaceC649980PUr
            public final void O10() {
                C650990PYo c650990PYo = this.a.l;
                if (c650990PYo != null) {
                    c650990PYo.LIZLLL = true;
                }
            }

            @Override // X.InterfaceC649980PUr
            public final void Oe0() {
                InterfaceC650950PYk interfaceC650950PYk;
                InterfaceC650950PYk interfaceC650950PYk2;
                InterfaceC650950PYk interfaceC650950PYk3;
                this.a.LJIIJJI();
                C0PYO c0pyo = this.a.k;
                if ((c0pyo instanceof InterfaceC650950PYk) && (interfaceC650950PYk3 = (InterfaceC650950PYk) c0pyo) != null) {
                    interfaceC650950PYk3.onVHSelected();
                }
                C0PYO c0pyo2 = this.a.k;
                if ((c0pyo2 instanceof InterfaceC650950PYk) && (interfaceC650950PYk2 = (InterfaceC650950PYk) c0pyo2) != null) {
                    interfaceC650950PYk2.onVHResume();
                }
                C0PYO c0pyo3 = this.a.k;
                if ((c0pyo3 instanceof InterfaceC650950PYk) && (interfaceC650950PYk = (InterfaceC650950PYk) c0pyo3) != null) {
                    interfaceC650950PYk.attachFromWindow("onBizEnterKtvRoom");
                }
            }

            @Override // X.InterfaceC649980PUr
            public final void Q70() {
                InterfaceC650950PYk interfaceC650950PYk;
                InterfaceC650950PYk interfaceC650950PYk2;
                C0PYO c0pyo = this.a.k;
                if ((c0pyo instanceof InterfaceC650950PYk) && (interfaceC650950PYk2 = (InterfaceC650950PYk) c0pyo) != null) {
                    interfaceC650950PYk2.onVHUnSelected();
                }
                C0PYO c0pyo2 = this.a.k;
                if ((c0pyo2 instanceof InterfaceC650950PYk) && (interfaceC650950PYk = (InterfaceC650950PYk) c0pyo2) != null) {
                    interfaceC650950PYk.detachFromWindow("onBizHide");
                }
            }

            @Override // X.InterfaceC649980PUr
            public final void gp0() {
                InterfaceC650950PYk interfaceC650950PYk;
                InterfaceC650950PYk interfaceC650950PYk2;
                C0PYO c0pyo = this.a.k;
                if ((c0pyo instanceof InterfaceC650950PYk) && (interfaceC650950PYk2 = (InterfaceC650950PYk) c0pyo) != null) {
                    interfaceC650950PYk2.onVHSelected();
                }
                C0PYO c0pyo2 = this.a.k;
                if ((c0pyo2 instanceof InterfaceC650950PYk) && (interfaceC650950PYk = (InterfaceC650950PYk) c0pyo2) != null) {
                    interfaceC650950PYk.attachFromWindow("onBizShow");
                }
            }
        };
        this.z = new Runnable() { // from class: X.0PYm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.s.setVisibility(8);
            }
        };
    }
}
