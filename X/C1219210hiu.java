package X;

import X.C1167800gNz;
import X.C1176080gbL;
import X.C1219210hiu;
import Y.AObjectS82S0200000_26;
import android.animation.ArgbEvaluator;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0hiu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1219210hiu implements InterfaceC1172710gVu {
    public final RecyclerView LIZ;
    public final int LIZIZ;
    public final View LIZJ;
    public final FragmentActivity LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public Aweme LJII;
    public Drawable LJIIIIZZ;
    public GradientDrawable LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final int[] LJIIL;
    public int LJIILIIL;
    public final Lazy LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public boolean LJIJ;
    public final Lazy LJIJI;
    public C1219220hiv LJIJJ;
    public final Map<View, C1219240hix> LJIJJLI;

    public final SearchIntermediateViewModel LIZJ() {
        return (SearchIntermediateViewModel) this.LJIIJ.getValue();
    }

    public final int LIZLLL() {
        return ((Number) this.LJFF.getValue()).intValue();
    }

    public final boolean LJ() {
        if (LIZJ().tl1().getValue() != null) {
            Integer value = LIZJ().tl1().getValue();
            int i = C1165780gKj.LIZIZ;
            if (value != null && value.intValue() == i) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean LJII(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        String backgroundColor;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (backgroundColor = awemeRawAdLIZIZ.getBackgroundColor()) != null && backgroundColor.length() != 0) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(backgroundColor);
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.ads10", "shosgrabg", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public final void LIZIZ(Function1<? super GradientDrawable, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        action.invoke(this.LJIIIZ);
        Iterator it = ((LinkedHashMap) this.LJIJJLI).values().iterator();
        while (it.hasNext()) {
            action.invoke(((C1219240hix) it.next()).LIZIZ);
        }
    }

    @Override // X.InterfaceC1172710gVu
    public final Drawable LIZ(C1179550ggw view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1219240hix c1219240hix = (C1219240hix) ((LinkedHashMap) this.LJIJJLI).get(view);
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int height = iArr[1] + view.getHeight();
        if (c1219240hix == null) {
            c1219240hix = new C1219240hix();
            ShapeDrawable shapeDrawable = new ShapeDrawable();
            shapeDrawable.setShape(new RectShape());
            shapeDrawable.getPaint().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZLLL, R.color.BGPrimary));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZLLL, R.color.BGPrimary);
            gradientDrawable.setColors(new int[]{iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2});
            gradientDrawable.setGradientCenter(0.6f, 0.6f);
            Pair pair = new Pair(new C1219230hiw(new Drawable[]{shapeDrawable, gradientDrawable}), gradientDrawable);
            c1219240hix.LIZ = (Drawable) pair.getFirst();
            c1219240hix.LIZIZ = (GradientDrawable) pair.getSecond();
            this.LJIJJLI.put(view, c1219240hix);
        }
        GradientDrawable gradientDrawable2 = c1219240hix.LIZIZ;
        Drawable drawable = c1219240hix.LIZ;
        if (drawable instanceof C1219230hiw) {
            ((C1219230hiw) drawable).a = -height;
        }
        LJI(gradientDrawable2);
        return c1219240hix.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [X.0hiv, androidx.recyclerview.widget.RecyclerView$OnScrollListener] */
    public final void LJI(GradientDrawable gradientDrawable) {
        AwemeRawAd awemeRawAdLIZIZ;
        C1176080gbL c1176080gbL = (C1176080gbL) this.LJIJI.getValue();
        String backgroundColor = null;
        if (c1176080gbL != null) {
            c1176080gbL.Yk1(-1, null, true);
        }
        LIZLLL();
        Aweme aweme = this.LJII;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            backgroundColor = awemeRawAdLIZIZ.getBackgroundColor();
        }
        if (backgroundColor != null && backgroundColor.length() != 0) {
            try {
                final int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(backgroundColor);
                int i = this.LIZIZ;
                if (i == 0 || i == 1) {
                    final Ref.IntRef intRef = new Ref.IntRef();
                    Object objEvaluate = ((ArgbEvaluator) this.LJIIJJI.getValue()).evaluate(0.1f, Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor), Integer.valueOf(LIZLLL()));
                    Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
                    intRef.element = ((Integer) objEvaluate).intValue();
                    final Ref.IntRef intRef2 = new Ref.IntRef();
                    Object objEvaluate2 = ((ArgbEvaluator) this.LJIIJJI.getValue()).evaluate(0.2f, Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor), Integer.valueOf(LIZLLL()));
                    Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
                    intRef2.element = ((Integer) objEvaluate2).intValue();
                    if (gradientDrawable != null) {
                        Integer value = LIZJ().tl1().getValue();
                        if (value != null) {
                            if (value.intValue() != C1165780gKj.LIZIZ) {
                                return;
                            }
                        }
                        LJFF(intRef.element, intRef2.element, this.LIZJ.getHeight(), gradientDrawable);
                        return;
                    }
                    this.LJIILL = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                    if (!this.LIZ.canScrollVertically(-1)) {
                        this.LJIILIIL = 0;
                        LJFF(intRef.element, intRef2.element, this.LIZJ.getHeight(), this.LJIIIZ);
                    }
                    if (this.LJIILLIIL != iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor) {
                        LJFF(intRef.element, intRef2.element, this.LIZJ.getHeight(), this.LJIIIZ);
                    }
                    this.LJIILLIIL = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                    final C1167800gNz c1167800gNzLIZ = C1219190his.LIZ(this.LIZLLL);
                    this.LIZJ.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.ss.android.ugc.aweme.commercialize.search.AdSearchNewBackgroundAdapter$bindBgColor$1
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                            Resources resources;
                            Drawable drawable;
                            Drawable drawableMutate = null;
                            if (view != null) {
                                final Integer numValueOf = Integer.valueOf(view.getHeight());
                                boolean z = false;
                                if (numValueOf != null && numValueOf.intValue() > 0) {
                                    C1219210hiu c1219210hiu = this.a;
                                    if (c1219210hiu.LJIIIIZZ == null) {
                                        FragmentActivity fragmentActivity = c1219210hiu.LIZLLL;
                                        if (fragmentActivity != null && (resources = fragmentActivity.getResources()) != null && (drawable = resources.getDrawable(R.drawable.__res_0x7f0853e5)) != null) {
                                            drawableMutate = drawable.mutate();
                                        }
                                        c1219210hiu.LJIIIIZZ = drawableMutate;
                                        final C1219210hiu c1219210hiu2 = this.a;
                                        Drawable drawable2 = c1219210hiu2.LJIIIIZZ;
                                        if (drawable2 != null) {
                                            final int i10 = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                                            final Ref.IntRef intRef3 = intRef;
                                            final Ref.IntRef intRef4 = intRef2;
                                            if (drawable2 instanceof LayerDrawable) {
                                                Intrinsics.checkNotNull(drawable2, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
                                                Drawable drawable3 = ((LayerDrawable) drawable2).getDrawable(1);
                                                if (drawable3 != null && (drawable3 instanceof GradientDrawable)) {
                                                    c1219210hiu2.LJIIIZ = (GradientDrawable) drawable3;
                                                    if (c1219210hiu2.LJ()) {
                                                        c1219210hiu2.LIZIZ(new Function1<GradientDrawable, Unit>() { // from class: com.ss.android.ugc.aweme.commercialize.search.AdSearchNewBackgroundAdapter$bindBgColor$1$onLayoutChange$1$1
                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            {
                                                                super(1);
                                                            }

                                                            @Override // kotlin.jvm.functions.Function1
                                                            public /* bridge */ /* synthetic */ Unit invoke(GradientDrawable gradientDrawable2) {
                                                                int iIntValue;
                                                                GradientDrawable gradientDrawable3 = gradientDrawable2;
                                                                C1219210hiu c1219210hiu3 = c1219210hiu2;
                                                                int i11 = intRef3.element;
                                                                int i12 = intRef4.element;
                                                                Integer num = numValueOf;
                                                                if (num != null) {
                                                                    iIntValue = num.intValue();
                                                                } else {
                                                                    iIntValue = 0;
                                                                }
                                                                c1219210hiu3.LJFF(i11, i12, iIntValue, gradientDrawable3);
                                                                return Unit.INSTANCE;
                                                            }
                                                        });
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    Integer value2 = this.a.LIZJ().yl1().getValue();
                                    if (value2 != null && value2.intValue() == 0 && this.a.LJ()) {
                                        C1176080gbL c1176080gbL2 = (C1176080gbL) this.a.LJIJI.getValue();
                                        if (c1176080gbL2 != null) {
                                            c1176080gbL2.b.setValue(Boolean.FALSE);
                                        }
                                        c1167800gNzLIZ.Yk1(this.a.LJIIIIZZ, this.a);
                                    } else {
                                        c1167800gNzLIZ.Zk1(false);
                                        C1167800gNz c1167800gNz = c1167800gNzLIZ;
                                        Drawable drawable4 = this.a.LJIIIIZZ;
                                        c1167800gNz.getClass();
                                        if (drawable4 != null) {
                                            c1167800gNz.a = new WeakReference<>(drawable4);
                                            z = true;
                                        }
                                        c1167800gNz.c = z;
                                    }
                                    this.a.LIZJ.removeOnLayoutChangeListener(this);
                                }
                            }
                        }
                    });
                    C1219220hiv c1219220hiv = this.LJIJJ;
                    if (c1219220hiv != null) {
                        this.LIZ.removeOnScrollListener(c1219220hiv);
                    }
                    ?? r1 = new RecyclerView.OnScrollListener() { // from class: X.0hiv
                        /* JADX WARN: Removed duplicated region for block: B:33:0x0105 A[PHI: r7
                          0x0105: PHI (r7v1 float) = (r7v0 float), (r7v3 float) binds: [B:29:0x00ac, B:31:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
                        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onScrolled(androidx.recyclerview.widget.RecyclerView r13, int r14, int r15) {
                            /*
                                Method dump skipped, instructions count: 272
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1219220hiv.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
                        }
                    };
                    this.LIZ.addOnScrollListener(r1);
                    this.LJIJJ = r1;
                    LIZJ().yl1().observe(this.LIZLLL, new AObjectS82S0200000_26(c1167800gNzLIZ, this, 0));
                    LIZJ().tl1().observe(this.LIZLLL, new AObjectS82S0200000_26(c1167800gNzLIZ, this, 1));
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.ads10", "set3grabg", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        RecyclerView.Adapter adapter = this.LIZ.getAdapter();
        if (adapter != null && (adapter instanceof BaseAdapter)) {
            BaseAdapter baseAdapter = (BaseAdapter) adapter;
            if (baseAdapter.getData().size() > 0) {
                Object obj = baseAdapter.getData().get(0);
                if ((obj instanceof SearchMixFeed) && LJII(((BaseFlowFeed) obj).getAweme())) {
                    return;
                }
            }
        }
        C1219190his.LIZ(this.LIZLLL).Zk1(false);
    }

    public C1219210hiu(View itemView, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = recyclerView;
        this.LIZIZ = i;
        this.LIZJ = itemView;
        Activity activity = ViewUtils.getActivity(itemView);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.LIZLLL = (FragmentActivity) activity;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 41));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 45));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 43));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 44));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(50));
        this.LJIIL = new int[2];
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 42));
        this.LJIILL = -1;
        this.LJIILLIIL = -1;
        this.LJIIZILJ = -1;
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 40));
        C1184410gom.LIZ(itemView);
        this.LJIJJLI = new LinkedHashMap();
    }

    public final void LJFF(int i, int i2, int i3, GradientDrawable gradientDrawable) {
        if (i3 <= 0) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.LIZJ, this.LJIIL);
        float fullScreenHeight = ((i3 + this.LJIIL[1]) * 1.0f) / ScreenUtils.getFullScreenHeight(this.LIZLLL);
        if (gradientDrawable != null) {
            gradientDrawable.setSize(ScreenUtils.getScreenWidth(this.LIZLLL), ScreenUtils.getScreenHeight(this.LIZLLL));
            gradientDrawable.setColors(new int[]{i, i2, LIZLLL()});
            gradientDrawable.setGradientCenter(fullScreenHeight, fullScreenHeight);
        }
    }
}
