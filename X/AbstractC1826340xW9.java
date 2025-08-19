package X;

import Y.ACListenerS53S0100000_16;
import Y.AConsumerS103S0100000_16;
import Y.AConsumerS123S0100000_36;
import Y.AObjectS154S0100000_16;
import Y.AObjectS89S0200000_36;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.utils.StickerIconLoadListener;
import com.ss.android.ugc.aweme.sticker.view.api.StickerViewState;
import com.ss.android.ugc.aweme.sticker.view.internal.main.StickerTabListView;
import com.ss.android.ugc.aweme.sticker.view.internal.main.StickerTransitionView;
import com.ss.android.ugc.aweme.sticker.view.internal.search.StickerSearchEntranceView;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS135S0101000_36;
import kotlin.jvm.internal.ALambdaS259S0300000_36;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.0xW9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1826340xW9 implements InterfaceC697260RGn, ByteXGenericLifecycleObserver {
    public boolean A;
    public long B;
    public Function1<? super EffectCategoryModel, Boolean> C;
    public final PublishSubject<C0RSS> D;
    public final PublishSubject E;
    public final PublishSubject<Integer> F;
    public final CoroutineScope G;
    public boolean H;
    public final FragmentActivity a;
    public final ViewGroup b;
    public final LifecycleOwner c;
    public final C0RSW d;
    public final C1825260xUP e;
    public final C0RSA f;
    public final C1826370xWC g;
    public final InterfaceC1826480xWN h;
    public final boolean i;
    public final InterfaceC1825450xUi j;
    public final FragmentManager k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f3786m;
    public View n;
    public ViewGroup o;
    public View p;
    public InterfaceC1826660xWf q;
    public ViewGroup r;
    public StyleTabLayout s;

    /* renamed from: t, reason: collision with root package name */
    public StickerTransitionView f3787t;
    public InterfaceC1826530xWS u;
    public ViewGroup v;
    public C1825320xUV w;
    public C1826420xWH x;
    public int y;
    public final CompositeDisposable z;

    public abstract StickerTabListView LJIIZILJ(ViewGroup viewGroup);

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            destroy$creativex_feature_effect_record_release();
        }
    }

    @Override // X.InterfaceC697260RGn
    public final C0RGC getStickerSearchView() {
        return this.w;
    }

    @Override // X.InterfaceC697260RGn
    public final void prepare() {
        LJIIL();
    }

    @Override // X.InterfaceC697260RGn
    public final View zo() {
        return this.n;
    }

    @Override // X.InterfaceC697260RGn
    public final void showSearchStickerPanel() {
        C1825320xUV c1825320xUV = this.w;
        if (c1825320xUV != null) {
            c1825320xUV.LIZJ();
        }
    }

    @Override // X.C0RO6
    public final List<InterfaceC1826580xWX> LIZJ() {
        C1826420xWH c1826420xWH = this.x;
        if (c1826420xWH == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerBarViewController");
            c1826420xWH = null;
        }
        return c1826420xWH.a;
    }

    public final InterfaceC700250RSa LJFF() {
        return (InterfaceC700250RSa) this.l.getValue();
    }

    public final ViewGroup LJII() {
        ViewGroup viewGroup = this.r;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tabBarLayout");
        return null;
    }

    public final InterfaceC1826660xWf LJIIIIZZ() {
        InterfaceC1826660xWf interfaceC1826660xWf = this.q;
        if (interfaceC1826660xWf != null) {
            return interfaceC1826660xWf;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tabListView");
        return null;
    }

    public final Observable<Boolean> LJIIJ() {
        Observable observableHide = this.E.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    public final Observable<C0RSS> LJIIJJI() {
        Observable<C0RSS> observableHide = this.D.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC697260RGn
    public final Observable<StickerViewState> LJLIL() {
        StickerTransitionView stickerTransitionView = this.f3787t;
        if (stickerTransitionView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transitionView");
            stickerTransitionView = null;
        }
        return stickerTransitionView.LJLIL();
    }

    @Override // X.C0RS6
    public final Observable<Integer> LLLLZI() {
        Observable<Integer> observableHide = this.F.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void destroy$creativex_feature_effect_record_release() {
        this.z.clear();
        CoroutineScopeKt.cancel$default(this.G, null, 1, null);
    }

    public final void LJIIL() {
        if (this.A) {
            return;
        }
        this.A = true;
        PublishSubject<C0RSS> publishSubject = this.D;
        ViewGroup viewGroup = this.f3786m;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
            viewGroup = null;
        }
        publishSubject.onNext(new C0RSQ(viewGroup));
    }

    @Override // X.InterfaceC697260RGn
    public final boolean isShowing() {
        StickerTransitionView stickerTransitionView = this.f3787t;
        if (stickerTransitionView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transitionView");
            stickerTransitionView = null;
        }
        StickerTransitionView.State state = stickerTransitionView.LJI;
        if (state != StickerTransitionView.State.SHOWING && state != StickerTransitionView.State.SHOWN) {
            return false;
        }
        return true;
    }

    public final int LJI() {
        int i = 0;
        for (Object obj : C414600G7j.LIZIZ(this.d.LIZ.LJJIJIIJIL().LJIIIZ())) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(((EffectCategoryModel) obj).getKey(), "sticker_category:search")) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    @Override // X.InterfaceC697260RGn
    public final void hide() {
        StickerTransitionView stickerTransitionView = null;
        if (this.i) {
            StickerTransitionView stickerTransitionView2 = this.f3787t;
            if (stickerTransitionView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transitionView");
            } else {
                stickerTransitionView = stickerTransitionView2;
            }
            stickerTransitionView.hide();
            return;
        }
        StickerTransitionView stickerTransitionView3 = this.f3787t;
        if (stickerTransitionView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transitionView");
        } else {
            stickerTransitionView = stickerTransitionView3;
        }
        stickerTransitionView.LJ();
    }

    @Override // X.InterfaceC697260RGn
    public final void show() throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.B = jCurrentTimeMillis;
        this.d.LIZ.setShowStartTime(jCurrentTimeMillis);
        LJ();
        StickerTransitionView stickerTransitionView = null;
        if (this.i) {
            StickerTransitionView stickerTransitionView2 = this.f3787t;
            if (stickerTransitionView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transitionView");
            } else {
                stickerTransitionView = stickerTransitionView2;
            }
            stickerTransitionView.show();
        } else {
            StickerTransitionView stickerTransitionView3 = this.f3787t;
            if (stickerTransitionView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transitionView");
            } else {
                stickerTransitionView = stickerTransitionView3;
            }
            stickerTransitionView.LJFF();
        }
        InterfaceC1826530xWS interfaceC1826530xWS = this.u;
        if (interfaceC1826530xWS != null) {
            interfaceC1826530xWS.show();
        }
    }

    public final void LJ() throws Throwable {
        Observable<Pair<Integer, Integer>> observable;
        boolean z;
        boolean z2;
        if (this.q != null) {
            return;
        }
        ViewGroup viewGroup = this.f3786m;
        ViewGroup content = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
            viewGroup = null;
        }
        LJIIIZ(viewGroup);
        ViewGroup viewGroup2 = this.f3786m;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
            viewGroup2 = null;
        }
        StickerTabListView stickerTabListViewLJIIZILJ = LJIIZILJ(viewGroup2);
        Observable<Pair<EffectCategoryModel, Integer>> observableLIZJ = stickerTabListViewLJIIZILJ.LIZJ();
        AConsumerS103S0100000_16 aConsumerS103S0100000_16 = new AConsumerS103S0100000_16(this, 62);
        C1632070sSo c1632070sSo = Functions.LJ;
        Disposable disposableSubscribe = observableLIZJ.subscribe(aConsumerS103S0100000_16, c1632070sSo);
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LIZLLL(disposableSubscribe);
        Disposable disposableSubscribe2 = stickerTabListViewLJIIZILJ.LIZLLL().subscribe(new AConsumerS103S0100000_16(this, 63), c1632070sSo);
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        LIZLLL(disposableSubscribe2);
        Disposable disposableSubscribe3 = stickerTabListViewLJIIZILJ.LLLLZI().subscribe(new AConsumerS123S0100000_36(this, 86), C567970M9g.LIZ);
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
        LIZLLL(disposableSubscribe3);
        this.q = stickerTabListViewLJIIZILJ;
        ViewGroup viewGroup3 = this.f3786m;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
            viewGroup3 = null;
        }
        LJIILL(viewGroup3).LIZ(new ALambdaS847S0100000_16(this, 895));
        ViewGroup content2 = this.f3786m;
        if (content2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
            content2 = null;
        }
        Intrinsics.checkNotNullParameter(content2, "content");
        InterfaceC1826330xW8 interfaceC1826330xW8LIZIZ = this.h.LIZIZ(LJII());
        if (interfaceC1826330xW8LIZIZ == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content2, R.id.lj0);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            interfaceC1826330xW8LIZIZ = new C1824510xTC(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        interfaceC1826330xW8LIZIZ.setOnClickListener(new ACListenerS53S0100000_16(this, 117));
        C680010Qf6 c680010Qf6 = this.g.LIZJ;
        if (c680010Qf6 != null) {
            if (c680010Qf6.LJIIL) {
                z2 = false;
            } else {
                Effect currentEffect = this.d.LIZ.getCurrentEffect();
                if (currentEffect != null && currentEffect.getTypes() != null && currentEffect.getTypes().contains("AR")) {
                    z = true;
                } else {
                    z = false;
                }
                z2 = !z;
            }
            ViewGroup viewGroup4 = this.f3786m;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
                viewGroup4 = null;
            }
            this.u = LJIILIIL(viewGroup4, c680010Qf6, z2);
        }
        int i = this.g.LJII;
        if (i == 1 || i == 2) {
            ViewGroup content3 = this.f3786m;
            if (content3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
                content3 = null;
            }
            int i2 = this.g.LJII;
            Intrinsics.checkNotNullParameter(content3, "content");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content3, R.id.oh__res_0x7f0a6118);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            View view = this.p;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerView");
                view = null;
            }
            ViewGroup viewGroup5 = this.v;
            if (viewGroup5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerViewContainer");
                viewGroup5 = null;
            }
            StickerSearchEntranceView stickerSearchEntranceView = new StickerSearchEntranceView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, view, viewGroup5, i2, null);
            FragmentActivity fragmentActivity = this.a;
            LifecycleOwner lifecycleOwner = this.c;
            ViewGroup viewGroup6 = this.f3786m;
            if (viewGroup6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
                viewGroup6 = null;
            }
            C1825320xUV c1825320xUVLJFF = stickerSearchEntranceView.LJFF(fragmentActivity, lifecycleOwner, viewGroup6, this.d, this.e, this.j, this.g);
            View view2 = c1825320xUVLJFF.LJI();
            Intrinsics.checkNotNullParameter(view2, "view");
            stickerSearchEntranceView.LJFF = view2;
            Observable<C1825800xVH> observableHide = c1825320xUVLJFF.A.hide();
            Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
            Disposable disposableSubscribe4 = observableHide.subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS509S0200000_36(this, stickerSearchEntranceView, 90), 87));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe4, "subscribe(...)");
            LIZLLL(disposableSubscribe4);
            Disposable disposableSubscribe5 = c1825320xUVLJFF.LJIJJLI().subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS920S0100000_36(this, 490), 87));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe5, "subscribe(...)");
            LIZLLL(disposableSubscribe5);
            Disposable disposableSubscribe6 = LJLIL().subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS259S0300000_36(c1825320xUVLJFF, this, stickerSearchEntranceView, 21), 87));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe6, "subscribe(...)");
            LIZLLL(disposableSubscribe6);
            this.w = c1825320xUVLJFF;
            int iLJI = LJI();
            if (iLJI >= 0 && (observable = this.e.LJFF) != null) {
                Disposable disposableSubscribe7 = observable.subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS135S0101000_36(this, iLJI, 8), 87));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe7, "subscribe(...)");
                LIZLLL(disposableSubscribe7);
            }
            this.j.Up().observe(this.c, new C512510Jwc(new ALambdaS920S0100000_36(this, 489)));
        }
        ViewGroup viewGroup7 = this.f3786m;
        if (viewGroup7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
        } else {
            content = viewGroup7;
        }
        Intrinsics.checkNotNullParameter(content, "content");
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.ojx);
        Intrinsics.checkNotNull(frameLayout);
        C05VJ c05vj = new C05VJ(frameLayout, this.g.LJIIJJI.LIZ);
        LiveData<CommonUiState> liveDataLJIILIIL = LJFF().LJIILIIL();
        C1365130lWG.LIZ(liveDataLJIILIIL, this.G, AFLambdaS387S0000000_29.get$arr$(203), AFLambdaS387S0000000_29.get$arr$(204));
        liveDataLJIILIIL.observe(this.c, new AObjectS89S0200000_36(this, c05vj, 4));
        c05vj.LIZIZ(new ALambdaS847S0100000_16(this, 894));
        LJIIL();
        LJFF().Ef().observe(this.c, new AObjectS154S0100000_16(this, 19));
    }

    @Override // X.InterfaceC697260RGn
    public final void sh(Function1<? super EffectCategoryModel, Boolean> function1) {
        this.C = function1;
    }

    @Override // X.InterfaceC697260RGn
    public final void I3(Function1<? super List<View>, Unit> function1) throws Throwable {
        if (function1 != null) {
            LJ();
            InterfaceC1826530xWS interfaceC1826530xWS = this.u;
            if (interfaceC1826530xWS != null) {
                interfaceC1826530xWS.I3(function1);
            }
        }
    }

    @Override // X.C0RS7
    public final void LIZ(List<? extends EffectCategoryModel> list) throws Throwable {
        Intrinsics.checkNotNullParameter(list, "list");
        LJ();
        LJIIIIZZ().LIZ(list);
    }

    public final Disposable LIZLLL(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.z.add(disposable);
        return disposable;
    }

    @Override // X.InterfaceC697260RGn
    public final void rb(boolean z) {
        C1826420xWH c1826420xWH = this.x;
        if (c1826420xWH == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerBarViewController");
            c1826420xWH = null;
        }
        c1826420xWH.rb(z);
    }

    @Override // X.C0RO6
    public final void LIZIZ(InterfaceC1826580xWX stickerBarView) {
        Intrinsics.checkNotNullParameter(stickerBarView, "stickerBarView");
        C1826420xWH c1826420xWH = this.x;
        if (c1826420xWH == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerBarViewController");
            c1826420xWH = null;
        }
        c1826420xWH.LIZIZ(stickerBarView);
    }

    public ViewGroup LJIILJJIL(ViewGroup root) throws Throwable {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(root.getContext()), R.layout.__res_0x7f0d3709, root, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public C05CU LJIILL(ViewGroup content) {
        Intrinsics.checkNotNullParameter(content, "content");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.y5v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return new C05CU(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, null);
    }

    public View LJIILLIIL(ViewGroup content) {
        Intrinsics.checkNotNullParameter(content, "content");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.oid);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public void LJIIIZ(ViewGroup content) throws Throwable {
        Intrinsics.checkNotNullParameter(content, "content");
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.oiq);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(content.getContext()), this.h.LJ(), viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(viewGroup2, "<set-?>");
        this.r = viewGroup2;
        viewGroup.addView(LJII());
        StyleTabLayout styleTabLayoutLIZJ = this.h.LIZJ(LJII());
        Intrinsics.checkNotNullParameter(styleTabLayoutLIZJ, "<set-?>");
        this.s = styleTabLayoutLIZJ;
    }

    @Override // X.C0RS8
    public final void Q0(int i, boolean z) throws Throwable {
        LJ();
        LJIIIIZZ().Q0(i, z);
    }

    @Override // X.C0RS6
    public final void l(int i, boolean z) throws Throwable {
        LJ();
        LJIIIIZZ().l(0, z);
    }

    public C680020Qf7 LJIILIIL(ViewGroup content, C680010Qf6 reverseCameraConfigure, boolean z) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(reverseCameraConfigure, "reverseCameraConfigure");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.n_q_res_0x7f0a5fb6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return new C680020Qf7((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, reverseCameraConfigure, z, false);
    }

    public AbstractC1826340xW9(AppCompatActivity activity, ViewGroup root, LifecycleOwner lifecycleOwner, C0RSW requiredDependency, C1825260xUP optionalDependency, C0RS9 stickerSelectedListener, C1826370xWC stickerViewConfigure, InterfaceC1826480xWN tabBarProvider, FragmentManager fragmentManager, InterfaceC700250RSa interfaceC700250RSa, boolean z, InterfaceC1825450xUi searchStickerViewModel) throws Throwable {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        String str;
        FragmentManager supportFragmentManager = fragmentManager;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(optionalDependency, "optionalDependency");
        Intrinsics.checkNotNullParameter(stickerSelectedListener, "stickerSelectedListener");
        Intrinsics.checkNotNullParameter(stickerViewConfigure, "stickerViewConfigure");
        Intrinsics.checkNotNullParameter(tabBarProvider, "tabBarProvider");
        Intrinsics.checkNotNullParameter(searchStickerViewModel, "searchStickerViewModel");
        this.a = activity;
        this.b = root;
        this.c = lifecycleOwner;
        this.d = requiredDependency;
        this.e = optionalDependency;
        this.f = stickerSelectedListener;
        this.g = stickerViewConfigure;
        this.h = tabBarProvider;
        this.i = z;
        this.j = searchStickerViewModel;
        if (supportFragmentManager == null) {
            if (lifecycleOwner instanceof Fragment) {
                supportFragmentManager = ((Fragment) lifecycleOwner).getChildFragmentManager();
                str = "getChildFragmentManager(...)";
            } else {
                supportFragmentManager = activity.getSupportFragmentManager();
                str = "getSupportFragmentManager(...)";
            }
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, str);
        }
        this.k = supportFragmentManager;
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS541S0200000_16(interfaceC700250RSa, this, 100));
        this.y = -999;
        this.z = new CompositeDisposable();
        PublishSubject<C0RSS> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.D = publishSubjectCreate;
        PublishSubject publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.E = publishSubjectCreate2;
        PublishSubject<Integer> publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        this.F = publishSubjectCreate3;
        ViewGroup viewGroup = null;
        this.G = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        lifecycleOwner.getLifecycle().addObserver(this);
        final C1826350xWA c1826350xWA = (C1826350xWA) this;
        requiredDependency.LIZIZ.LJ(new C0RSA() { // from class: X.0xWI
            @Override // X.C0RSA
            public final void LIZ(C700320RSh session) {
                InterfaceC1826530xWS interfaceC1826530xWS;
                Intrinsics.checkNotNullParameter(session, "session");
                InterfaceC1826530xWS interfaceC1826530xWS2 = c1826350xWA.u;
                if (interfaceC1826530xWS2 != null) {
                    interfaceC1826530xWS2.LIZ(false);
                }
                AbstractC1826340xW9 abstractC1826340xW9 = c1826350xWA;
                C680010Qf6 c680010Qf6 = abstractC1826340xW9.g.LIZJ;
                if ((c680010Qf6 == null || !c680010Qf6.LJIIL) && (interfaceC1826530xWS = abstractC1826340xW9.u) != null) {
                    interfaceC1826530xWS.LIZIZ(true);
                }
                c1826350xWA.f.LIZ(session);
            }

            @Override // X.C0RSA
            public final void LIZIZ(C700330RSi session) {
                boolean z2;
                Intrinsics.checkNotNullParameter(session, "session");
                InterfaceC1826530xWS interfaceC1826530xWS = c1826350xWA.u;
                boolean z3 = false;
                if (interfaceC1826530xWS != null) {
                    Effect effect = session.LIZ;
                    if (effect != null && effect.getTypes() != null && effect.getTypes().contains("AR")) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    interfaceC1826530xWS.LIZ(!(!z2));
                }
                AbstractC1826340xW9 abstractC1826340xW9 = c1826350xWA;
                C680010Qf6 c680010Qf6 = abstractC1826340xW9.g.LIZJ;
                if (c680010Qf6 != null && c680010Qf6.LJIIL) {
                    InterfaceC1826530xWS interfaceC1826530xWS2 = abstractC1826340xW9.u;
                    if (interfaceC1826530xWS2 != null) {
                        interfaceC1826530xWS2.LIZIZ(false);
                    }
                } else {
                    InterfaceC1826530xWS interfaceC1826530xWS3 = abstractC1826340xW9.u;
                    if (interfaceC1826530xWS3 != null) {
                        Effect effect2 = session.LIZ;
                        if (effect2 != null && effect2.getTypes() != null && effect2.getTypes().contains("AR")) {
                            z3 = true;
                        }
                        interfaceC1826530xWS3.LIZIZ(!z3);
                    }
                }
                c1826350xWA.f.LIZIZ(session);
            }
        });
        this.x = new C1826420xWH();
        ViewGroup content = LJIILJJIL(root);
        this.f3786m = content;
        if (content == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
            content = null;
        }
        Intrinsics.checkNotNullParameter(content, "content");
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.y3p);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
        Intrinsics.checkNotNull(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(root.getContext()), R.layout.__res_0x7f0d2130, viewGroup2, true), "null cannot be cast to non-null type android.view.ViewGroup");
        Intrinsics.checkNotNull(viewGroup2);
        Intrinsics.checkNotNullParameter(viewGroup2, "<set-?>");
        this.o = viewGroup2;
        ViewGroup viewGroup3 = this.f3786m;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
            viewGroup3 = null;
        }
        View viewLJIILLIIL = LJIILLIIL(viewGroup3);
        Intrinsics.checkNotNullParameter(viewLJIILLIIL, "<set-?>");
        this.p = viewLJIILLIIL;
        ViewGroup viewGroup4 = this.f3786m;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
            viewGroup4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.oie);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup5 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(viewGroup5, "<set-?>");
        this.v = viewGroup5;
        ViewGroup content2 = this.f3786m;
        if (content2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
            content2 = null;
        }
        Intrinsics.checkNotNullParameter(content2, "content");
        ViewGroup viewGroup6 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content2, R.id.ojk);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup6);
        Intrinsics.checkNotNull(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(root.getContext()), R.layout.__res_0x7f0d213b, viewGroup6, true), "null cannot be cast to non-null type android.view.ViewGroup");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.c1k);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup content3 = this.f3786m;
        if (content3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
            content3 = null;
        }
        Intrinsics.checkNotNullParameter(content3, "content");
        ViewGroup viewGroup7 = this.o;
        if (viewGroup7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheet");
            viewGroup7 = null;
        }
        this.f3787t = new StickerTransitionView(root, content3, viewGroup7, stickerViewConfigure.LJIIIZ, stickerViewConfigure.LJIIJJI.LJIIIIZZ);
        MutableLiveData mutableLiveData = new MutableLiveData();
        Disposable disposableSubscribe = LJLIL().subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS489S0200000_16(mutableLiveData, (MutableLiveData<StickerViewState>) this, (AbstractC1826340xW9) 304), 87));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LIZLLL(disposableSubscribe);
        optionalDependency.LIZLLL = mutableLiveData;
        ViewGroup viewGroup8 = this.f3786m;
        if (viewGroup8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
            viewGroup8 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup8, R.id.u7x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams;
        int i = stickerViewConfigure.LIZLLL;
        if (i > 0) {
            marginLayoutParams4.topMargin = i;
        }
        int i2 = marginLayoutParams4.topMargin;
        ViewGroup viewGroup9 = this.f3786m;
        if (viewGroup9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
            viewGroup9 = null;
        }
        marginLayoutParams4.topMargin = i2 + C706770RhA.LJIILIIL(viewGroup9.getContext());
        if (stickerViewConfigure.LJIJ) {
            ViewGroup viewGroup10 = this.f3786m;
            if (viewGroup10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
                viewGroup10 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup10, R.id.ohz);
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            } else {
                marginLayoutParams = null;
            }
            if (marginLayoutParams != null) {
                UIUtils uIUtils = UIUtils.INSTANCE;
                ViewGroup viewGroup11 = this.f3786m;
                if (viewGroup11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
                    viewGroup11 = null;
                }
                Context context = viewGroup11.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                marginLayoutParams.topMargin = uIUtils.dp2px(context, 8.0d);
            } else {
                marginLayoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, marginLayoutParams);
            ViewGroup viewGroup12 = this.f3786m;
            if (viewGroup12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
                viewGroup12 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup12, R.id.ehs);
            ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getLayoutParams();
            if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
                UIUtils uIUtils2 = UIUtils.INSTANCE;
                ViewGroup viewGroup13 = this.f3786m;
                if (viewGroup13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
                    viewGroup13 = null;
                }
                Context context2 = viewGroup13.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                marginLayoutParams2.topMargin = uIUtils2.dp2px(context2, 8.0d);
            } else {
                marginLayoutParams2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, marginLayoutParams2);
            ViewGroup viewGroup14 = this.f3786m;
            if (viewGroup14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
                viewGroup14 = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup14, R.id.ehz);
            ViewGroup.LayoutParams layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.getLayoutParams();
            if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                UIUtils uIUtils3 = UIUtils.INSTANCE;
                ViewGroup viewGroup15 = this.f3786m;
                if (viewGroup15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
                    viewGroup15 = null;
                }
                Context context3 = viewGroup15.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                marginLayoutParams3.topMargin = uIUtils3.dp2px(context3, 8.0d);
            } else {
                marginLayoutParams3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, marginLayoutParams3);
        }
        ViewGroup viewGroup16 = this.f3786m;
        if (viewGroup16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
            viewGroup16 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup16, R.id.oic);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null && stickerViewConfigure.LIZ != 0) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setBackground(activity.getResources().getDrawable(stickerViewConfigure.LIZ));
        }
        if (stickerViewConfigure.LIZIZ != 0) {
            ViewGroup viewGroup17 = this.v;
            if (viewGroup17 != null) {
                viewGroup = viewGroup17;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("stickerViewContainer");
            }
            viewGroup.setBackground(activity.getResources().getDrawable(stickerViewConfigure.LIZIZ));
        }
        StickerIconLoadListener.LIZ.getClass();
        StickerIconLoadListener.LIZIZ = 15;
    }
}
