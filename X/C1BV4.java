package X;

import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.experiment.HpTabLoadingRefreshStyleExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.newcleanmode.RegularAlphaOverlappingRenderOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HpSupportTopTabSelectIndicatorStyle;
import com.ss.android.ugc.aweme.homepage.experiment.HpTabPerfOptConfig;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.tab.top.ISpecialContentViewModify;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1BV4, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BV4 implements C1BV2 {
    public final View LIZ;
    public final C1BV7 LIZIZ;
    public final List<Integer> LIZJ;
    public final int LIZLLL;
    public final View LJ;
    public final View LJFF;
    public boolean LJI;
    public Boolean LJII;
    public boolean LJIIIIZZ;
    public Boolean LJIIIZ;

    public final boolean LJ() {
        return !this.LIZJ.contains(Integer.valueOf(LIZJ()));
    }

    public final int LIZJ() {
        Drawable background;
        if (((Number) HpSupportTopTabSelectIndicatorStyle.LIZ.getValue()).intValue() != 0) {
            background = this.LJ.getBackground();
        } else {
            background = this.LIZ.getBackground();
        }
        if (!(background instanceof ColorDrawable)) {
            return 0;
        }
        return ((ColorDrawable) background).getColor();
    }

    public final void LJII(int i) {
        this.LJ.setBackgroundColor(i);
        this.LJFF.setBackgroundTintList(ColorStateList.valueOf(i));
    }

    public final void LJFF(String tabId) {
        float fFloatValue;
        C2209671BTm viewModel;
        MutableLiveData<Float> mutableLiveData;
        Float value;
        View view;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (HpTabLoadingRefreshStyleExperiment.LIZLLL() || ((view = this.LIZ) != null && view.getVisibility() == 0)) {
            LJIIIIZZ(this.LIZIZ.getTabView(tabId), tabId);
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null && (viewModel = topTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.j) != null && (value = mutableLiveData.getValue()) != null) {
                fFloatValue = value.floatValue();
            } else {
                fFloatValue = 1.0f;
            }
            if (!HpTabPerfOptConfig.LIZIZ()) {
                C1BTG c1btg = C1BTG.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Top Tab onPageSelected change indicator alpha:");
                sb.append(fFloatValue);
                String strRelease = StringBuilderCache.release(sb);
                if (!HpHomeLogPerformanceOptExp.LIZ()) {
                    c1btg.getClass();
                    PLog.LJFF("ScreenInBurnStrategyV5", strRelease);
                }
            }
            if (this.LIZ.getAlpha() != fFloatValue) {
                this.LIZ.animate().alpha(fFloatValue).start();
            }
        }
    }

    public final void LIZLLL(boolean z) {
        View view;
        final ViewTreeObserver viewTreeObserver;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        this.LJIIIIZZ = z;
        if (z) {
            C1FJ4 c1fj4 = C1FJ4.LIZ;
            String strCurrentShowTab = null;
            if (C1FJ4.LIZ()) {
                this.LIZ.getLayoutParams().width = this.LIZLLL;
                ViewGroup.LayoutParams layoutParams = this.LJ.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.G3(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    marginLayoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.n4(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    marginLayoutParams2.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.v4(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                ViewGroup.LayoutParams layoutParams2 = this.LJFF.getLayoutParams();
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                    marginLayoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.U3(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    marginLayoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.D3(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.V3(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            }
            Boolean bool = this.LJIIIZ;
            if ((bool == null || Intrinsics.areEqual(bool, Boolean.TRUE)) && (view = this.LIZ) != null) {
                view.setVisibility(0);
            }
            if (((Boolean) RegularAlphaOverlappingRenderOpt.LIZ.getValue()).booleanValue() && Build.VERSION.SDK_INT >= 24) {
                this.LJFF.forceHasOverlappingRendering(false);
            }
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                strCurrentShowTab = topTabAbility.currentShowTab();
            }
            LJIIIIZZ(this.LIZIZ.getTabView(strCurrentShowTab), strCurrentShowTab);
            if (!this.LJI && (viewTreeObserver = this.LIZ.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1BV3
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        String strCurrentShowTab2;
                        if (viewTreeObserver.isAlive()) {
                            ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                            if (topTabAbility2 != null) {
                                strCurrentShowTab2 = topTabAbility2.currentShowTab();
                            } else {
                                strCurrentShowTab2 = null;
                            }
                            View tabView = this.LIZIZ.getTabView(strCurrentShowTab2);
                            if (tabView != null) {
                                this.LJIIIIZZ(tabView, strCurrentShowTab2);
                                if (tabView.getWidth() <= 0 || this.LIZ.getWidth() <= 0) {
                                    return;
                                }
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this);
                            this.LJI = false;
                        }
                    }
                });
                this.LJI = true;
                return;
            }
            return;
        }
        View view2 = this.LIZ;
        if (view2 != null) {
            view2.setVisibility(8);
        }
    }

    public final void LJIIIIZZ(View view, String str) {
        int width;
        if (view != null && view.getWidth() != 0) {
            if (this.LIZ.getWidth() > 0) {
                width = this.LIZ.getWidth();
            } else {
                width = this.LIZLLL;
            }
            this.LIZ.setX(LIZIZ(width, str, view));
            LJI(this.LIZIZ, this.LIZ, this.LJFF, this.LJ);
        }
    }

    public C1BV4(View indicator, C1BVV viewManager) {
        int dimension;
        Intrinsics.checkNotNullParameter(indicator, "indicator");
        Intrinsics.checkNotNullParameter(viewManager, "viewManager");
        this.LIZ = indicator;
        this.LIZIZ = viewManager;
        this.LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(indicator.getResources(), R.color.__res_0x7f060005)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(indicator.getResources(), R.color.TextReverse))});
        C1FJ4 c1fj4 = C1FJ4.LIZ;
        if (C1FJ4.LIZ()) {
            dimension = Math.max(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.G3(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.U3(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        } else {
            dimension = (int) indicator.getResources().getDimension(R.dimen.__res_0x7f070623);
        }
        this.LIZLLL = dimension;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(indicator, R.id._4st_res_0x7f0ac79f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(indicator, R.id._4su_res_0x7f0ac7a0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJIIIIZZ = true;
    }

    @Override // X.C1BV2
    public final void LIZ(boolean z, boolean z2) {
        if (!Intrinsics.areEqual(Boolean.valueOf(z), this.LJII)) {
            C1BTG c1btg = C1BTG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateColor, isDarkMode: ");
            sb.append(z);
            sb.append(", forceUpdate: ");
            sb.append(z2);
            c1btg.LIZLLL("TabIndicator", StringBuilderCache.release(sb));
        }
        int iLIZJ = LIZJ();
        if (!z2 && !this.LIZJ.contains(Integer.valueOf(iLIZJ))) {
            if (!Intrinsics.areEqual(Boolean.valueOf(z), this.LJII)) {
                C1BTG c1btg2 = C1BTG.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updateColor, current color: ");
                sb2.append(iLIZJ);
                sb2.append(", abort update.");
                c1btg2.LIZIZ("TabIndicator", StringBuilderCache.release(sb2), new RuntimeException());
            }
            this.LJII = Boolean.valueOf(z);
            return;
        }
        int iLIZ = C2308821FIv.LIZ.LIZ(z);
        if (iLIZ != iLIZJ) {
            LJII(iLIZ);
        }
        this.LJII = Boolean.valueOf(z);
    }

    public static float LIZIZ(int i, String str, View curView) {
        float width;
        ITopTabAbility topTabAbility;
        ITopTabAbility topTabAbility2;
        View tabContentView;
        Intrinsics.checkNotNullParameter(curView, "curView");
        if (str != null && C1FJ4.LIZ.W3() && (topTabAbility = EzHomePage.getTopTabAbility()) != null && topTabAbility.getStyle(str) == 0 && (topTabAbility2 = EzHomePage.getTopTabAbility()) != null && (tabContentView = topTabAbility2.getTabContentView(str)) != null) {
            width = tabContentView.getX() + (tabContentView.getWidth() / 2);
        } else {
            width = curView.getWidth() / 2.0f;
        }
        return (curView.getX() + width) - (i / 2);
    }

    public static void LJI(C1BV7 c1bv7, View view, View view2, View view3) {
        ISpecialContentViewModify.LIZ.getClass();
        Iterator<T> it = ISpecialContentViewModify.Companion.LIZIZ.getValue().iterator();
        while (it.hasNext()) {
            ((ISpecialContentViewModify) it.next()).LIZ(c1bv7, view, view2, view3);
        }
    }
}
