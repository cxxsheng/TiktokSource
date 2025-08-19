package X;

import X.AbstractC2210621BXd;
import X.C2207811BMi;
import X.C2210691BXk;
import X.C2307711FEo;
import Y.AUListenerS235S0200000_50;
import android.animation.Animator;
import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AutoPlayLottieView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.experiment.HomeBottomTabLottiePreloadExp;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.tab.ab.HpBugfixLottieExitDuration;
import com.ss.android.ugc.aweme.homepage.tab.lottie.HomeTabLottieHambOptExp;
import com.ss.android.ugc.aweme.homepage.tab.lottie.HomeTabLottiePreloadExp;
import com.ss.android.ugc.aweme.homepage.tab.slomonitor.HomeTabLottieMobHelper;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1FJ2, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FJ2 implements InterfaceC2211051BYu {
    public final Context LIZ;
    public final ViewGroup LIZIZ;
    public C2307651FEi LIZJ;
    public View LIZLLL;
    public AutoPlayLottieView LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public float LJIILIIL;
    public C2307711FEo LJIILJJIL;
    public String LJIILL;
    public C1FJN LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public Boolean LJIJI;
    public C1FJG LJIJJ;
    public final Map<String, WeakReference<LottieComposition>> LJIJJLI;
    public C1FJF LJIL;
    public boolean LJJ;

    @Override // X.InterfaceC2211051BYu
    public final int LJIJJLI() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC2211051BYu
    public final boolean isLoading() {
        return this.LJIJ;
    }

    public final void LIZ() {
        this.LJIJ = false;
        this.LJIL = null;
    }

    @Override // X.InterfaceC2211051BYu
    public final void LJIJI() {
        ConcurrentHashMap<String, LottieComposition> concurrentHashMap;
        this.LJIL = null;
        this.LJIJI = null;
        AutoPlayLottieView autoPlayLottieView = this.LJ;
        if (autoPlayLottieView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
            autoPlayLottieView = null;
        }
        autoPlayLottieView.setTag("");
        if (this.LJIILJJIL != null) {
            Keva keva = C0L56.LIZ;
            String str = this.LJIILL;
            if (str != null && (concurrentHashMap = C0L56.LIZIZ.get(str)) != null) {
                concurrentHashMap.clear();
            }
        }
        this.LJIILJJIL = null;
        C1FJG c1fjg = this.LJIJJ;
        if (c1fjg != null) {
            ThreadUtils.LIZ(c1fjg);
            this.LJIJJ = null;
        }
    }

    @Override // X.InterfaceC2211051BYu
    public final void initView() {
        View viewLIZIZ = C2234501CQz.LIZIZ(this.LIZ, R.layout.__res_0x7f0d1570, this.LIZIZ, true, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        this.LIZLLL = viewLIZIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZIZ, R.id.lk9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJ = (AutoPlayLottieView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LIZIZ(HomeTabLottieMobHelper.LottieError lottieError) {
        C2307711FEo c2307711FEo;
        if (HomeTabLottieHambOptExp.LIZ() || (c2307711FEo = this.LJIILJJIL) == null) {
            return;
        }
        HomeTabLottieMobHelper.LIZ(c2307711FEo.LIZ, c2307711FEo.LIZIZ, this.LJIILL, "bottom_tab", lottieError);
    }

    @Override // X.InterfaceC2211051BYu
    public final void LJIL(C2307681FEl params) {
        Integer numValueOf;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(params, "params");
        String str = params.LIZJ;
        String str2 = params.LJIIIIZZ;
        if (str2 == null) {
            str2 = "";
        }
        this.LJIILJJIL = new C2307711FEo(str, str2, params.LJIIJ);
        C19911112oc c19911112oc = params.LJ;
        if (c19911112oc != null) {
            int i = c19911112oc.LIZ;
            int i2 = c19911112oc.LIZIZ;
            if (i > 0 && i2 > 0) {
                float f = i / i2;
                this.LJIIJ = f;
                this.LJIILIIL = f * 44.0f;
            }
        }
        C20305914Qs c20305914Qs = params.LJFF;
        if (c20305914Qs != null) {
            int i3 = c20305914Qs.LIZ;
            int i4 = c20305914Qs.LIZIZ;
            int i5 = c20305914Qs.LIZJ;
            MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            this.LJIIJJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            this.LJIIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        C2307691FEm c2307691FEm = params.LIZLLL;
        this.LJFF = c2307691FEm.LIZ;
        this.LJI = c2307691FEm.LIZIZ;
        this.LJII = c2307691FEm.LIZJ;
        this.LJIIIIZZ = c2307691FEm.LIZLLL;
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lottie showAnimation biz: repeatCount=");
        C2307651FEi c2307651FEi = params.LJI;
        Integer numValueOf3 = null;
        if (c2307651FEi != null) {
            numValueOf = Integer.valueOf(c2307651FEi.LJFF());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", exitMode=");
        C2307651FEi c2307651FEi2 = params.LJI;
        if (c2307651FEi2 != null) {
            numValueOf2 = Integer.valueOf(c2307651FEi2.LIZLLL());
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        sb.append(", exitMinDuration=");
        C2307651FEi c2307651FEi3 = params.LJI;
        if (c2307651FEi3 != null) {
            numValueOf3 = Integer.valueOf(c2307651FEi3.LIZJ());
        }
        sb.append(numValueOf3);
        String strRelease = StringBuilderCache.release(sb);
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c2207811BMi.getClass();
            PLog.LJFF("HomeLottieView", strRelease);
        }
        this.LIZJ = params.LJI;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("lottie showAnimation use: repeatCount=");
        sb2.append(this.LIZJ.LJFF());
        sb2.append(", exitMode=");
        sb2.append(this.LIZJ.LIZLLL());
        sb2.append(", exitMinDuration=");
        sb2.append(this.LIZJ.LIZJ());
        String strRelease2 = StringBuilderCache.release(sb2);
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c2207811BMi.getClass();
            PLog.LJFF("HomeLottieView", strRelease2);
        }
        if (HomeTabLottiePreloadExp.LIZ()) {
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ});
            Keva keva = C0L56.LIZ;
            C0L56.LJFF(this.LJIILL, listListOf);
            return;
        }
        Integer numValueOf4 = Integer.valueOf(((Number) HomeBottomTabLottiePreloadExp.LIZ.getValue()).intValue());
        if (numValueOf4.intValue() <= 0) {
            return;
        }
        int iIntValue = numValueOf4.intValue();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("add task, ");
        sb3.append(iIntValue);
        String strRelease3 = StringBuilderCache.release(sb3);
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c2207811BMi.getClass();
            PLog.LJFF("HomeLottieView", strRelease3);
        }
        ThreadUtils.LIZJ(iIntValue, new Runnable() { // from class: X.1FJ9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object obj;
                C2207811BMi c2207811BMi2 = C2207811BMi.LIZIZ;
                if (!HpHomeLogPerformanceOptExp.LIZ()) {
                    c2207811BMi2.getClass();
                    PLog.LJFF("HomeLottieView", "trigger preload");
                }
                final C1FJ2 c1fj2 = this.a;
                c1fj2.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (final String str3 : CollectionsKt__CollectionsKt.mutableListOf(c1fj2.LJFF, c1fj2.LJI, c1fj2.LJII, c1fj2.LJIIIIZZ)) {
                    if (str3 != null && str3.length() > 0) {
                        Reference reference = (Reference) ((LinkedHashMap) c1fj2.LJIJJLI).get(str3);
                        if (reference != null && (obj = reference.get()) != null) {
                            linkedHashMap.put(str3, new WeakReference(obj));
                        } else {
                            LottieCompositionFactory.fromUrl(c1fj2.LIZ, str3).addListener(new LottieListener() { // from class: X.1FJE
                                @Override // com.airbnb.lottie.LottieListener
                                public final void onResult(Object obj2) {
                                    C2207811BMi c2207811BMi3 = C2207811BMi.LIZIZ;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append(str3);
                                    sb4.append(" preload success");
                                    String strRelease4 = StringBuilderCache.release(sb4);
                                    if (!HpHomeLogPerformanceOptExp.LIZ()) {
                                        c2207811BMi3.getClass();
                                        PLog.LJFF("HomeLottieView", strRelease4);
                                    }
                                    if (obj2 != null) {
                                        c1fj2.LJIJJLI.put(str3, new WeakReference<>(obj2));
                                    }
                                }
                            });
                        }
                    }
                }
                c1fj2.LJIJJLI.putAll(linkedHashMap);
            }
        });
    }

    public C1FJ2(Context context, ViewGroup container) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = context;
        this.LIZIZ = container;
        this.LIZJ = new C2307651FEi(0, 45, -1);
        this.LJIIIZ = 60.0f;
        this.LJIIJ = 1.1818181f;
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f = 8;
        this.LJIIJJI = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LJIIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LJIILIIL = 52.0f;
        this.LJIILL = "";
        this.LJIJJLI = new LinkedHashMap();
    }

    @Override // X.InterfaceC2211051BYu
    public final void LJJ(String tabId, C2210251BVs tabViewContext, C1FG1 listener) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(tabViewContext, "tabViewContext");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LJIIZILJ) {
            return;
        }
        this.LJIIZILJ = true;
        this.LJIILLIIL = listener;
        this.LJIILL = tabId;
        this.LJIIIZ = 60.0f;
    }

    public final void LIZJ(LottieComposition lottieComposition, C1FJF c1fjf, Function0<Unit> function0) {
        int i;
        int screenWidth;
        int i2;
        float f = this.LJIILIIL;
        int i3 = 2;
        if (f > this.LJIIIZ) {
            i = 2;
        } else {
            int i4 = this.LJIIJJI;
            if (i4 >= 0 && i4 <= f) {
                int i5 = this.LJIIL;
                if (i5 >= 0 && i5 <= f) {
                    i = 0;
                } else {
                    i = 5;
                }
            } else {
                i = 4;
            }
        }
        AutoPlayLottieView autoPlayLottieView = null;
        if (i > 0) {
            C1FJN c1fjn = this.LJIILLIIL;
            if (c1fjn != null) {
                if (!c1fjf.LIZJ) {
                    i3 = 3;
                }
                c1fjn.LJIIIZ(i3, null, c1fjf.LIZ, false);
            }
            C552801yt.LIZIZ(i, this.LJIILL);
            LIZ();
            return;
        }
        float f2 = this.LJIIJ;
        View view = this.LIZLLL;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
            view = null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * f2;
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("newWidth: ");
        sb.append(fRoundToInt);
        sb.append(", materialWidth: ");
        sb.append(this.LJIILIIL);
        String strRelease = StringBuilderCache.release(sb);
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c2207811BMi.getClass();
            PLog.LJFF("HomeLottieView", strRelease);
        }
        C1FJ4 c1fj4 = C1FJ4.LIZ;
        if (C1FJ4.LIZ()) {
            fRoundToInt *= c1fj4.E3();
            AutoPlayLottieView autoPlayLottieView2 = this.LJ;
            if (autoPlayLottieView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
            } else {
                autoPlayLottieView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
        }
        int i6 = (int) fRoundToInt;
        if (marginLayoutParams.width != i6) {
            int iLJIJ = C1BTA.LIZIZ.LJIJ("homepage_bottom");
            if (iLJIJ > 0 && (screenWidth = UIUtils.getScreenWidth(this.LIZ) / iLJIJ) > 0 && fRoundToInt > screenWidth) {
                C1FJN c1fjn2 = this.LJIILLIIL;
                if (c1fjn2 != null) {
                    if (c1fjf.LIZJ) {
                        i2 = 2;
                    } else {
                        i2 = 3;
                    }
                    c1fjn2.LJIIIZ(i2, null, c1fjf.LIZ, false);
                }
                C552801yt.LIZIZ(2, this.LJIILL);
                LIZ();
                return;
            }
            marginLayoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            marginLayoutParams.width = i6;
            View view2 = this.LIZLLL;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("view");
                view2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
        }
        C552801yt.LIZIZ(0, this.LJIILL);
        AutoPlayLottieView autoPlayLottieView3 = this.LJ;
        if (autoPlayLottieView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
            autoPlayLottieView3 = null;
        }
        autoPlayLottieView3.setTag(c1fjf.LIZ);
        ViewGroup viewGroup = this.LIZIZ;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        AutoPlayLottieView autoPlayLottieView4 = this.LJ;
        if (autoPlayLottieView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
            autoPlayLottieView4 = null;
        }
        autoPlayLottieView4.setComposition(lottieComposition);
        AutoPlayLottieView autoPlayLottieView5 = this.LJ;
        if (autoPlayLottieView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
            autoPlayLottieView5 = null;
        }
        autoPlayLottieView5.setAlpha(0.0f);
        AutoPlayLottieView autoPlayLottieView6 = this.LJ;
        if (autoPlayLottieView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
            autoPlayLottieView6 = null;
        }
        autoPlayLottieView6.setVisibility(0);
        if (this.LIZJ.LJII()) {
            AutoPlayLottieView autoPlayLottieView7 = this.LJ;
            if (autoPlayLottieView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
                autoPlayLottieView7 = null;
            }
            autoPlayLottieView7.loop(false);
            AutoPlayLottieView autoPlayLottieView8 = this.LJ;
            if (autoPlayLottieView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
                autoPlayLottieView8 = null;
            }
            autoPlayLottieView8.setAutoPlay(false);
            C1FJN c1fjn3 = this.LJIILLIIL;
            if (c1fjn3 != null) {
                if (!c1fjf.LIZJ) {
                    i3 = 3;
                }
                c1fjn3.LJIIIZ(i3, null, c1fjf.LIZ, true);
            }
            AutoPlayLottieView autoPlayLottieView9 = this.LJ;
            if (autoPlayLottieView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
                autoPlayLottieView9 = null;
            }
            autoPlayLottieView9.setAlpha(1.0f);
            AutoPlayLottieView autoPlayLottieView10 = this.LJ;
            if (autoPlayLottieView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
                autoPlayLottieView10 = null;
            }
            autoPlayLottieView10.setVisibility(0);
            C1FJN c1fjn4 = this.LJIILLIIL;
            if (c1fjn4 != null) {
                c1fjn4.LJIIJ();
            }
            LIZ();
        } else {
            AutoPlayLottieView autoPlayLottieView11 = this.LJ;
            if (autoPlayLottieView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
                autoPlayLottieView11 = null;
            }
            autoPlayLottieView11.removeAllUpdateListeners();
            AutoPlayLottieView autoPlayLottieView12 = this.LJ;
            if (autoPlayLottieView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
                autoPlayLottieView12 = null;
            }
            autoPlayLottieView12.addAnimatorUpdateListener(new AUListenerS235S0200000_50(this, c1fjf, 1));
            C1FJG c1fjg = this.LJIJJ;
            if (c1fjg != null) {
                ThreadUtils.LIZ(c1fjg);
                this.LJIJJ = null;
            }
            AutoPlayLottieView autoPlayLottieView13 = this.LJ;
            if (autoPlayLottieView13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
                autoPlayLottieView13 = null;
            }
            autoPlayLottieView13.removeAllAnimatorListeners();
            AutoPlayLottieView autoPlayLottieView14 = this.LJ;
            if (autoPlayLottieView14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
                autoPlayLottieView14 = null;
            }
            autoPlayLottieView14.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.1FJA
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C2207811BMi c2207811BMi2 = C2207811BMi.LIZIZ;
                    if (!HpHomeLogPerformanceOptExp.LIZ()) {
                        c2207811BMi2.getClass();
                        PLog.LJFF("HomeLottieView", "lottie onAnimationCancel");
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C2207811BMi c2207811BMi2 = C2207811BMi.LIZIZ;
                    if (!HpHomeLogPerformanceOptExp.LIZ()) {
                        c2207811BMi2.getClass();
                        PLog.LJFF("HomeLottieView", "lottie onAnimationStart");
                    }
                }

                /* JADX WARN: Type inference failed for: r5v1, types: [X.1FJG, java.lang.Runnable] */
                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    final long duration;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    AutoPlayLottieView autoPlayLottieView15 = this.a.LJ;
                    AutoPlayLottieView autoPlayLottieView16 = null;
                    if (autoPlayLottieView15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
                        autoPlayLottieView15 = null;
                    }
                    autoPlayLottieView15.removeAnimatorListener(this);
                    C2207811BMi c2207811BMi2 = C2207811BMi.LIZIZ;
                    if (!HpHomeLogPerformanceOptExp.LIZ()) {
                        c2207811BMi2.getClass();
                        PLog.LJFF("HomeLottieView", "lottie onAnimationEnd");
                    }
                    AutoPlayLottieView autoPlayLottieView17 = this.a.LJ;
                    if (autoPlayLottieView17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
                        autoPlayLottieView17 = null;
                    }
                    autoPlayLottieView17.setAutoPlay(false);
                    AutoPlayLottieView autoPlayLottieView18 = this.a.LJ;
                    if (autoPlayLottieView18 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
                        autoPlayLottieView18 = null;
                    }
                    if (autoPlayLottieView18.getRepeatCount() > 0) {
                        AutoPlayLottieView autoPlayLottieView19 = this.a.LJ;
                        if (autoPlayLottieView19 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
                            autoPlayLottieView19 = null;
                        }
                        long duration2 = autoPlayLottieView19.getDuration();
                        AutoPlayLottieView autoPlayLottieView20 = this.a.LJ;
                        if (autoPlayLottieView20 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
                            autoPlayLottieView20 = null;
                        }
                        duration = duration2 * autoPlayLottieView20.getRepeatCount();
                    } else {
                        AutoPlayLottieView autoPlayLottieView21 = this.a.LJ;
                        if (autoPlayLottieView21 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
                            autoPlayLottieView21 = null;
                        }
                        duration = autoPlayLottieView21.getDuration();
                    }
                    if (((Boolean) HpBugfixLottieExitDuration.LIZ.getValue()).booleanValue()) {
                        if (this.a.LIZJ.LIZ()) {
                            final C1FJ2 c1fj2 = this.a;
                            ?? r5 = new Runnable() { // from class: X.1FJG
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C2207811BMi c2207811BMi3 = C2207811BMi.LIZIZ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("onAnimationEnd show text totalDuration: ");
                                    sb2.append(duration);
                                    sb2.append(", repeatConfig: ");
                                    sb2.append(c1fj2.LIZJ);
                                    c2207811BMi3.LIZLLL("HomeLottieView", StringBuilderCache.release(sb2));
                                    C1FJN c1fjn5 = c1fj2.LJIILLIIL;
                                    if (c1fjn5 != null) {
                                        c1fjn5.onExit();
                                    }
                                }
                            };
                            long jLIZJ = (c1fj2.LIZJ.LIZJ() * 1000) - duration;
                            if (jLIZJ > 0) {
                                ThreadUtils.LIZJ(jLIZJ, r5);
                                this.a.LJIJJ = r5;
                                return;
                            } else {
                                r5.run();
                                return;
                            }
                        }
                        return;
                    }
                    if (!this.a.LIZJ.LIZ()) {
                        return;
                    }
                    AutoPlayLottieView autoPlayLottieView22 = this.a.LJ;
                    if (autoPlayLottieView22 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
                        autoPlayLottieView22 = null;
                    }
                    if (autoPlayLottieView22.getDuration() <= this.a.LIZJ.LIZJ()) {
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onAnimationEnd duration > exitMinDuration ");
                    AutoPlayLottieView autoPlayLottieView23 = this.a.LJ;
                    if (autoPlayLottieView23 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
                    } else {
                        autoPlayLottieView16 = autoPlayLottieView23;
                    }
                    sb2.append(autoPlayLottieView16.getDuration());
                    sb2.append(" to ");
                    sb2.append(this.a.LIZJ.LIZJ());
                    StringBuilderCache.release(sb2);
                    C1FJN c1fjn5 = this.a.LJIILLIIL;
                    if (c1fjn5 == null) {
                        return;
                    }
                    c1fjn5.onExit();
                }
            });
            if (this.LIZJ.LJI()) {
                AutoPlayLottieView autoPlayLottieView15 = this.LJ;
                if (autoPlayLottieView15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
                    autoPlayLottieView15 = null;
                }
                autoPlayLottieView15.setAutoPlay(true);
                AutoPlayLottieView autoPlayLottieView16 = this.LJ;
                if (autoPlayLottieView16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
                    autoPlayLottieView16 = null;
                }
                autoPlayLottieView16.loop(true);
            } else if (this.LIZJ.LIZIZ() > 0) {
                AutoPlayLottieView autoPlayLottieView17 = this.LJ;
                if (autoPlayLottieView17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
                    autoPlayLottieView17 = null;
                }
                autoPlayLottieView17.setAutoPlay(true);
                AutoPlayLottieView autoPlayLottieView18 = this.LJ;
                if (autoPlayLottieView18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
                    autoPlayLottieView18 = null;
                }
                autoPlayLottieView18.setRepeatCount(this.LIZJ.LIZIZ() - 1);
            }
            AutoPlayLottieView autoPlayLottieView19 = this.LJ;
            if (autoPlayLottieView19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
                autoPlayLottieView19 = null;
            }
            autoPlayLottieView19.playAnimation();
            C1FJN c1fjn5 = this.LJIILLIIL;
            if (c1fjn5 != null) {
                if (!c1fjf.LIZJ) {
                    i3 = 3;
                }
                c1fjn5.LJIIIZ(i3, null, c1fjf.LIZ, true);
            }
        }
        if (!this.LJJ) {
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c2207811BMi.getClass();
                PLog.LJFF("HomeLottieView", "disableOptInit");
            }
            AutoPlayLottieView autoPlayLottieView20 = this.LJ;
            if (autoPlayLottieView20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
            } else {
                autoPlayLottieView = autoPlayLottieView20;
            }
            autoPlayLottieView.disableOptInit();
        }
        this.LJJ = true;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // X.InterfaceC2211051BYu
    public final void LJIJJ(final Function0 function0, boolean z, boolean z2) {
        String str;
        boolean z3;
        final boolean z4;
        LottieComposition lottieComposition;
        C2307711FEo c2307711FEo;
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playAnimation selected: ");
        sb.append(z);
        sb.append(", isDarkMode: ");
        sb.append(z2);
        c2207811BMi.LIZLLL("HomeLottieView", StringBuilderCache.release(sb));
        if (z) {
            if (!z2 && !TextUtils.isEmpty(this.LJII)) {
                str = this.LJII;
            } else {
                str = this.LJFF;
            }
        } else if (!z2 && !TextUtils.isEmpty(this.LJIIIIZZ)) {
            str = this.LJIIIIZZ;
        } else {
            str = this.LJI;
        }
        final boolean z5 = true;
        if (str != null && str.length() != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        int i = 2;
        if (z3) {
            C1FJN c1fjn = this.LJIILLIIL;
            if (c1fjn != null) {
                if (!z) {
                    i = 3;
                }
                c1fjn.LJIIIZ(i, new Exception("lottie_url is null"), "", false);
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("playAnimation lottieUrl:");
        sb2.append(str);
        String strRelease = StringBuilderCache.release(sb2);
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            PLog.LJFF("HomeLottieView", strRelease);
        }
        final C1FJF c1fjf = new C1FJF(str, z2, z, System.currentTimeMillis());
        AutoPlayLottieView autoPlayLottieView = null;
        if (Intrinsics.areEqual(this.LJIJI, Boolean.valueOf(c1fjf.LIZJ))) {
            AutoPlayLottieView autoPlayLottieView2 = this.LJ;
            if (autoPlayLottieView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
                autoPlayLottieView2 = null;
            }
            if (Intrinsics.areEqual(autoPlayLottieView2.getTag(), c1fjf.LIZ)) {
                c2207811BMi.LIZLLL("HomeLottieView", "playAnimation selected & url is equals current status");
                return;
            }
        }
        this.LJIJI = Boolean.valueOf(c1fjf.LIZJ);
        if (Intrinsics.areEqual(c1fjf, this.LJIL)) {
            c2207811BMi.LIZLLL("HomeLottieView", "playAnimation homeLottieTask equals lottieTask");
            return;
        }
        this.LJIJ = true;
        this.LJIL = c1fjf;
        C2210691BXk c2210691BXk = C2210691BXk.LIZJ;
        c2210691BXk.LJ(0, 0, 0L, this.LJIILL, c1fjf.LIZ, null, HomeTabLottiePreloadExp.LIZ(), false);
        if (HomeTabLottiePreloadExp.LIZ()) {
            if (function0 == null) {
                z5 = false;
            }
            Keva keva = C0L56.LIZ;
            C0L56.LIZJ(this.LJIILL, c1fjf.LIZ, new ALambdaS522S0200000_50(this, c1fjf, 32), new Function2<LottieComposition, Integer, Unit>() { // from class: com.ss.android.ugc.aweme.homepage.tab.ui.lottie.HomeLottieViewInnerProxy$playAnimationNew$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(LottieComposition lottieComposition2, Integer num) {
                    C2307711FEo c2307711FEo2;
                    LottieComposition composition = lottieComposition2;
                    int iIntValue = num.intValue();
                    Intrinsics.checkNotNullParameter(composition, "composition");
                    long jCurrentTimeMillis = System.currentTimeMillis() - c1fjf.LJ;
                    C2207811BMi c2207811BMi2 = C2207811BMi.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onCompositionLoaded selected: ");
                    sb3.append(this.LJIILL);
                    sb3.append(", ");
                    sb3.append(c1fjf.LIZJ);
                    sb3.append(", isDarkMode: ");
                    sb3.append(c1fjf.LIZIZ);
                    sb3.append(", duration: ");
                    sb3.append(jCurrentTimeMillis);
                    String strRelease2 = StringBuilderCache.release(sb3);
                    if (!HpHomeLogPerformanceOptExp.LIZ()) {
                        c2207811BMi2.getClass();
                        PLog.LJFF("HomeLottieView", strRelease2);
                    }
                    C2210691BXk c2210691BXk2 = C2210691BXk.LIZJ;
                    AbstractC2210621BXd.LJI(c2210691BXk2, this.LJIILL, jCurrentTimeMillis, c1fjf.LIZ, true, iIntValue, false, 32);
                    if (z5 && (c2307711FEo2 = this.LJIILJJIL) != null) {
                        Long lValueOf = Long.valueOf(c2307711FEo2.LIZJ);
                        if (lValueOf.longValue() > 0) {
                            c2210691BXk2.LJ(1, iIntValue, System.currentTimeMillis() - lValueOf.longValue(), this.LJIILL, c1fjf.LIZ, null, true, true);
                        }
                    }
                    if (!Intrinsics.areEqual(c1fjf, this.LJIL)) {
                        c2207811BMi2.LIZLLL("HomeLottieView", "onCompositionLoaded lottieTask is not equals");
                    } else {
                        this.LIZJ(composition, c1fjf, function0);
                    }
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        if (function0 != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        Reference reference = (Reference) ((LinkedHashMap) this.LJIJJLI).get(c1fjf.LIZ);
        if (reference != null && (lottieComposition = (LottieComposition) reference.get()) != null) {
            C552801yt.LIZ(0, this.LJIILL);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getCache: ");
            sb3.append(c1fjf.LIZ);
            c2207811BMi.LIZLLL("HomeLottieView", StringBuilderCache.release(sb3));
            this.LJIJJLI.remove(c1fjf.LIZ);
            AbstractC2210621BXd.LJI(c2210691BXk, this.LJIILL, System.currentTimeMillis() - c1fjf.LJ, c1fjf.LIZ, false, 0, false, 48);
            if (z4 && (c2307711FEo = this.LJIILJJIL) != null) {
                Long lValueOf = Long.valueOf(c2307711FEo.LIZJ);
                if (lValueOf.longValue() > 0) {
                    AbstractC2210621BXd.LJI(c2210691BXk, this.LJIILL, System.currentTimeMillis() - lValueOf.longValue(), c1fjf.LIZ, false, 0, true, 16);
                }
            }
            LIZJ(lottieComposition, c1fjf, function0);
            return;
        }
        C552801yt.LIZ(1, this.LJIILL);
        try {
            LottieTask<LottieComposition> lottieTaskFromUrl = LottieCompositionFactory.fromUrl(this.LIZ, c1fjf.LIZ);
            c1fjf.LIZLLL = lottieTaskFromUrl;
            if (lottieTaskFromUrl == null) {
                return;
            }
            lottieTaskFromUrl.addFailureListener(new LottieListener() { // from class: X.1FJ5
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    String message;
                    String message2;
                    int i2;
                    Throwable th = (Throwable) obj;
                    C2207811BMi c2207811BMi2 = C2207811BMi.LIZIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("fail ");
                    sb4.append(this.LIZ.LJIILL);
                    sb4.append(" selected: ");
                    sb4.append(c1fjf.LIZJ);
                    sb4.append(',');
                    AutoPlayLottieView autoPlayLottieView3 = null;
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    sb4.append(message);
                    String strRelease2 = StringBuilderCache.release(sb4);
                    if (!HpHomeLogPerformanceOptExp.LIZ()) {
                        c2207811BMi2.getClass();
                        PLog.LJFF("HomeLottieView", strRelease2);
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C1FJF c1fjf2 = c1fjf;
                    long j = jCurrentTimeMillis - c1fjf2.LJ;
                    C2210691BXk c2210691BXk2 = C2210691BXk.LIZJ;
                    String str2 = this.LIZ.LJIILL;
                    String str3 = c1fjf2.LIZ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("play lottie failed, tab selected:");
                    sb5.append(c1fjf.LIZJ);
                    sb5.append(". error:");
                    if (th != null) {
                        message2 = th.getMessage();
                    } else {
                        message2 = null;
                    }
                    sb5.append(message2);
                    AbstractC2210621BXd.LJFF(c2210691BXk2, str2, j, str3, StringBuilderCache.release(sb5), false);
                    this.LIZ.LIZIZ(HomeTabLottieMobHelper.LottieError.PLAY_FAILED);
                    C552801yt.LIZIZ(1, this.LIZ.LJIILL);
                    if (Intrinsics.areEqual(this.LIZ.LJIL, c1fjf)) {
                        C1FJN c1fjn2 = this.LIZ.LJIILLIIL;
                        if (c1fjn2 != null) {
                            C1FJF c1fjf3 = c1fjf;
                            if (c1fjf3.LIZJ) {
                                i2 = 2;
                            } else {
                                i2 = 3;
                            }
                            String str4 = c1fjf3.LIZ;
                            Intrinsics.checkNotNull(str4);
                            c1fjn2.LJIIIZ(i2, th, str4, false);
                        }
                        AutoPlayLottieView autoPlayLottieView4 = this.LIZ.LJ;
                        if (autoPlayLottieView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
                        } else {
                            autoPlayLottieView3 = autoPlayLottieView4;
                        }
                        autoPlayLottieView3.setVisibility(4);
                        this.LIZ.LIZ();
                    }
                }
            });
            lottieTaskFromUrl.addListener(new LottieListener<LottieComposition>() { // from class: X.1FJ8
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(LottieComposition lottieComposition2) {
                    C2307711FEo c2307711FEo2;
                    LottieComposition lottieComposition3 = lottieComposition2;
                    long jCurrentTimeMillis = System.currentTimeMillis() - c1fjf.LJ;
                    C2207811BMi c2207811BMi2 = C2207811BMi.LIZIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("onCompositionLoaded selected: ");
                    sb4.append(this.LJIILL);
                    sb4.append(", ");
                    sb4.append(c1fjf.LIZJ);
                    sb4.append(", isDarkMode: ");
                    sb4.append(c1fjf.LIZIZ);
                    sb4.append(", duration: ");
                    sb4.append(jCurrentTimeMillis);
                    String strRelease2 = StringBuilderCache.release(sb4);
                    if (!HpHomeLogPerformanceOptExp.LIZ()) {
                        c2207811BMi2.getClass();
                        PLog.LJFF("HomeLottieView", strRelease2);
                    }
                    C2210691BXk c2210691BXk2 = C2210691BXk.LIZJ;
                    AbstractC2210621BXd.LJI(c2210691BXk2, this.LJIILL, jCurrentTimeMillis, c1fjf.LIZ, false, 0, false, 48);
                    if (z4 && (c2307711FEo2 = this.LJIILJJIL) != null) {
                        Long lValueOf2 = Long.valueOf(c2307711FEo2.LIZJ);
                        if (lValueOf2.longValue() > 0) {
                            AbstractC2210621BXd.LJI(c2210691BXk2, this.LJIILL, System.currentTimeMillis() - lValueOf2.longValue(), c1fjf.LIZ, false, 0, true, 16);
                        }
                    }
                    if (!Intrinsics.areEqual(c1fjf, this.LJIL)) {
                        c2207811BMi2.LIZLLL("HomeLottieView", "onCompositionLoaded lottieTask is not equals");
                    } else if (lottieComposition3 == null) {
                        c2207811BMi2.LIZLLL("HomeLottieView", "onCompositionLoaded result is null");
                    } else {
                        this.LIZJ(lottieComposition3, c1fjf, function0);
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tab.ui.lot.HomeLottieViewInnerProxy", "planiol", "java/lang/Exception", ProfileManager.VERSION);
            C2210691BXk c2210691BXk2 = C2210691BXk.LIZJ;
            String str2 = this.LJIILL;
            String str3 = c1fjf.LIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("set lottie url exception, tab selected:");
            sb4.append(c1fjf.LIZJ);
            sb4.append(". error:");
            sb4.append(e.getMessage());
            AbstractC2210621BXd.LJFF(c2210691BXk2, str2, 0L, str3, StringBuilderCache.release(sb4), false);
            LIZIZ(HomeTabLottieMobHelper.LottieError.SET_URL_FAILED);
            C552801yt.LIZIZ(1, this.LJIILL);
            C1FJN c1fjn2 = this.LJIILLIIL;
            if (c1fjn2 != null) {
                if (!c1fjf.LIZJ) {
                    i = 3;
                }
                String str4 = c1fjf.LIZ;
                Intrinsics.checkNotNull(str4);
                c1fjn2.LJIIIZ(i, e, str4, false);
            }
            AutoPlayLottieView autoPlayLottieView3 = this.LJ;
            if (autoPlayLottieView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieShowingView");
            } else {
                autoPlayLottieView = autoPlayLottieView3;
            }
            autoPlayLottieView.setVisibility(4);
        }
    }
}
