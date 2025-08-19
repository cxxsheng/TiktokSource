package X;

import Y.AConsumerS128S0100000_41;
import Y.AConsumerS137S0100000_50;
import Y.AFunctionS440S0100000_6;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1FXm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2312631FXm implements InterfaceC2236741CZp {
    public final ViewGroup LIZ;
    public final InterfaceC557400Lmp LIZIZ;
    public final InterfaceC2312011FVc LIZJ;
    public final C2312661FXp LIZLLL;
    public final PublishSubject LJ;
    public final PublishSubject LJFF;
    public final PublishSubject<Long> LJI;
    public final PublishSubject<Long> LJII;
    public C832480WeR LJIIIIZZ;
    public InterfaceC2312681FXr LJIIIZ;
    public boolean LJIIJ;
    public int LJIIJJI;
    public final C2312651FXo LJIIL;

    @Override // X.InterfaceC2236741CZp
    public final Observable<C1CYC> LIZ() {
        Observable observableHide = this.LJFF.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    public final C832480WeR LIZIZ() {
        C832480WeR c832480WeR = this.LJIIIIZZ;
        if (c832480WeR != null) {
            return c832480WeR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scrollerContent");
        return null;
    }

    public final void LIZJ() throws Throwable {
        ViewGroup root = this.LIZ;
        Intrinsics.checkNotNullParameter(root, "root");
        Context context = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final C832480WeR c832480WeR = new C832480WeR(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388613;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c832480WeR, layoutParams);
        c832480WeR.setDragDetectThreshold(this.LIZLLL.LIZ);
        c832480WeR.setTouchCallback(this.LJIIL);
        this.LJIIIIZZ = c832480WeR;
        this.LIZ.addView(LIZIZ());
        this.LIZ.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0WeT
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (i4 != i8) {
                    c832480WeR.a = i4;
                }
            }
        });
        C832480WeR scrollerContent = LIZIZ();
        Intrinsics.checkNotNullParameter(scrollerContent, "scrollerContent");
        C2312701FXt c2312701FXt = new C2312701FXt(scrollerContent, this, this.LIZIZ, this.LIZLLL.LJI);
        ViewGroup root2 = c2312701FXt.LIZ;
        Intrinsics.checkNotNullParameter(root2, "root");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(root2.getContext()), R.layout.__res_0x7f0d375d, root2, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        C0U20.LIZIZ(viewGroup, false);
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        c2312701FXt.LIZLLL = viewGroup;
        ViewGroup content = c2312701FXt.LIZIZ();
        Intrinsics.checkNotNullParameter(content, "content");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.ibn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C0U20.LIZJ(textView, false);
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        c2312701FXt.LJ = textView;
        ViewGroup content2 = c2312701FXt.LIZIZ();
        Intrinsics.checkNotNullParameter(content2, "content");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content2, R.id.ibo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        c2312701FXt.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        C2312711FXu c2312711FXu = c2312701FXt.LJI;
        if (c2312711FXu.LIZ) {
            float f = c2312711FXu.LIZLLL;
            if (c2312701FXt.LJII) {
                f = -f;
            }
            c2312701FXt.LJIILLIIL = f;
        }
        Observable<C1CYC> observableLIZ = c2312701FXt.LIZIZ.LIZ();
        AConsumerS137S0100000_50 aConsumerS137S0100000_50 = new AConsumerS137S0100000_50((Function1) new ALambdaS934S0100000_50(c2312701FXt, 62), 20);
        C0MAT c0mat = C567970M9g.LIZ;
        observableLIZ.subscribe(aConsumerS137S0100000_50, c0mat);
        c2312701FXt.LIZJ.LJLI().subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS934S0100000_50(c2312701FXt, 63), 20), c0mat);
        this.LJIIIZ = c2312701FXt;
        Observable<Long> observableHide = this.LJI.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        Scheduler schedulerComputation = Schedulers.computation();
        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation(...)");
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Observable<Long> observableDebounce = observableHide.debounce(new AFunctionS440S0100000_6(new ALambdaS890S0100000_6(schedulerComputation, 659), 41));
        final AFLambdaS353S0000000_1 aFLambdaS353S0000000_1 = AFLambdaS353S0000000_1.get$arr$(26);
        Observable<Long> observableFilter = observableDebounce.filter(new Predicate(aFLambdaS353S0000000_1) { // from class: X.1FXq
            public final /* synthetic */ Function1 a;

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }

            {
                Intrinsics.checkNotNullParameter(aFLambdaS353S0000000_1, "function");
                this.a = aFLambdaS353S0000000_1;
            }
        });
        if (schedulerMainThread != null) {
            observableFilter = observableFilter.observeOn(schedulerMainThread);
        }
        observableFilter.subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS934S0100000_50(this, 64), 12), c0mat);
        Observable<Long> observableHide2 = this.LJII.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide2, "hide(...)");
        Scheduler schedulerMainThread2 = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread2, "mainThread(...)");
        observableHide2.debounce(new AFunctionS440S0100000_6(new ALambdaS890S0100000_6(schedulerMainThread2, 659), 41)).filter(new Predicate(aFLambdaS353S0000000_1) { // from class: X.1FXq
            public final /* synthetic */ Function1 a;

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }

            {
                Intrinsics.checkNotNullParameter(aFLambdaS353S0000000_1, "function");
                this.a = aFLambdaS353S0000000_1;
            }
        }).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS934S0100000_50(this, 65), 12), c0mat);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.1FXo] */
    public C2312631FXm(ViewGroup root, RecyclerView recyclerView, C557390Lmo sectionIndexer, InterfaceC2312011FVc imageLoadingSwitcher, Function1 function1) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(sectionIndexer, "sectionIndexer");
        Intrinsics.checkNotNullParameter(imageLoadingSwitcher, "imageLoadingSwitcher");
        this.LIZ = root;
        this.LIZIZ = sectionIndexer;
        this.LIZJ = imageLoadingSwitcher;
        C2312661FXp c2312661FXp = new C2312661FXp(0);
        this.LIZLLL = c2312661FXp;
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJ = publishSubjectCreate;
        PublishSubject publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.LJFF = publishSubjectCreate2;
        PublishSubject<Long> publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        this.LJI = publishSubjectCreate3;
        PublishSubject<Long> publishSubjectCreate4 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate4, "create(...)");
        this.LJII = publishSubjectCreate4;
        this.LJIIJ = true;
        RecyclerView.OnScrollListener onScrollListener = new RecyclerView.OnScrollListener() { // from class: X.1FXn
            public int a;
            public int b = -1;

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            this.c.LJIIJ = false;
                        }
                    } else {
                        C2312631FXm c2312631FXm = this.c;
                        c2312631FXm.LJIIJ = false;
                        c2312631FXm.LJI.onNext(0L);
                    }
                } else {
                    C2312631FXm c2312631FXm2 = this.c;
                    c2312631FXm2.LJIIJ = true;
                    if (!c2312631FXm2.LIZIZ().g) {
                        C2312631FXm c2312631FXm3 = this.c;
                        c2312631FXm3.LJI.onNext(Long.valueOf(c2312631FXm3.LIZLLL.LIZJ));
                        this.c.LJFF.onNext(new C1CYB(false));
                    }
                }
                int i2 = this.b;
                if (i2 == 0 || (i2 == -1 && !this.c.LIZIZ().g)) {
                    this.c.LJFF.onNext(new C1CYD(false));
                }
                this.b = i;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView2, int i, int i2) {
                float f;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                InterfaceC2312681FXr interfaceC2312681FXr = this.c.LJIIIZ;
                InterfaceC2312681FXr interfaceC2312681FXr2 = null;
                if (interfaceC2312681FXr == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scrollHandleView");
                    interfaceC2312681FXr = null;
                }
                if (!interfaceC2312681FXr.getVisible()) {
                    if (recyclerView2.computeVerticalScrollRange() <= this.c.LIZIZ().getMaxBottom() * this.c.LIZLLL.LJFF) {
                        return;
                    }
                    int i3 = this.a + i2;
                    this.a = i3;
                    float fAbs = Math.abs(i3);
                    C2312631FXm c2312631FXm = this.c;
                    if (fAbs > c2312631FXm.LIZLLL.LIZIZ) {
                        this.a = 0;
                        InterfaceC2312681FXr interfaceC2312681FXr3 = c2312631FXm.LJIIIZ;
                        if (interfaceC2312681FXr3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("scrollHandleView");
                            interfaceC2312681FXr3 = null;
                        }
                        interfaceC2312681FXr3.setVisible(true);
                    }
                }
                InterfaceC2312681FXr interfaceC2312681FXr4 = this.c.LJIIIZ;
                if (interfaceC2312681FXr4 != null) {
                    interfaceC2312681FXr2 = interfaceC2312681FXr4;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("scrollHandleView");
                }
                if (interfaceC2312681FXr2.getVisible() && !this.c.LIZIZ().g) {
                    C2312631FXm c2312631FXm2 = this.c;
                    if (!c2312631FXm2.LJIIJ) {
                        int height = c2312631FXm2.LIZIZ().getHeight();
                        if (c2312631FXm2.LJIIJJI == 0) {
                            c2312631FXm2.LJIIJJI = c2312631FXm2.LIZ.getHeight();
                        }
                        int i4 = c2312631FXm2.LJIIJJI - height;
                        int iComputeVerticalScrollOffset = recyclerView2.computeVerticalScrollOffset();
                        int iComputeVerticalScrollRange = recyclerView2.computeVerticalScrollRange() - i4;
                        float f2 = iComputeVerticalScrollOffset;
                        if (iComputeVerticalScrollRange > 0) {
                            f = iComputeVerticalScrollRange;
                        } else {
                            f = 1.0f;
                        }
                        float f3 = i4 * (f2 / f);
                        if (c2312631FXm2.LJIIJJI == 0) {
                            c2312631FXm2.LJIIJJI = c2312631FXm2.LIZ.getHeight();
                        }
                        c2312631FXm2.LIZIZ().setY(RangesKt___RangesKt.coerceIn(f3, 0.0f, c2312631FXm2.LJIIJJI - c2312631FXm2.LIZIZ().getHeight()));
                    }
                }
            }
        };
        if (function1 != null) {
            function1.invoke(c2312661FXp);
        }
        recyclerView.addOnScrollListener(onScrollListener);
        this.LJIIL = new InterfaceC832490WeS() { // from class: X.1FXo
            @Override // X.InterfaceC832490WeS
            public final void LIZ() {
                this.LIZ.LJI.onNext(0L);
                this.LIZ.LJFF.onNext(new C1CYD(true));
            }

            @Override // X.InterfaceC832490WeS
            public final void LIZIZ() {
                long j;
                C2312631FXm c2312631FXm = this.LIZ;
                PublishSubject<Long> publishSubject = c2312631FXm.LJI;
                C2312661FXp c2312661FXp2 = c2312631FXm.LIZLLL;
                if (c2312661FXp2.LIZLLL == 0) {
                    j = c2312661FXp2.LIZJ + 400;
                } else {
                    j = c2312661FXp2.LIZJ;
                }
                publishSubject.onNext(Long.valueOf(j));
                this.LIZ.LJFF.onNext(new C1CYB(true));
                this.LIZ.LIZJ.LIZ();
            }

            @Override // X.InterfaceC832490WeS
            public final void LIZJ(int i, int i2) {
                float f;
                this.LIZ.LIZJ.LIZIZ();
                this.LIZ.LJII.onNext(0L);
                C2312631FXm c2312631FXm = this.LIZ;
                c2312631FXm.LJII.onNext(Long.valueOf(c2312631FXm.LIZLLL.LJ));
                C2312631FXm c2312631FXm2 = this.LIZ;
                int height = c2312631FXm2.LIZ.getHeight();
                int bottom = c2312631FXm2.LIZ.getBottom();
                if (i == 0) {
                    f = 0.0f;
                } else if (i2 >= bottom - 5) {
                    f = 1.0f;
                } else {
                    f = i / height;
                }
                c2312631FXm2.LJ.onNext(Float.valueOf(f));
            }
        };
    }
}
