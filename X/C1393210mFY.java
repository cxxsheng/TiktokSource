package X;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyExtraBeautify;
import com.ss.android.ugc.aweme.tools.beauty.api.config.BeautySeekBarConfig;
import com.ss.android.ugc.aweme.tools.beauty.views.BeautySeekBar;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mFY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393210mFY implements InterfaceC1393990mGo {
    public final Context LIZ;
    public final View LIZIZ;
    public final C1393100mFN LIZJ;
    public final C1393230mFa LIZLLL;
    public final LinearLayout LJ;
    public final BeautySeekBar LJFF;
    public final BeautySeekBar LJI;
    public final TextView LJII;
    public final TextView LJIIIIZZ;
    public final HashMap<BeautySeekBar, ComposerBeautyExtraBeautify.ItemsBean> LJIIIZ;

    @Override // X.InterfaceC1393990mGo
    public final void LIZLLL() {
        BeautySeekBar pbProgressBar = this.LJFF;
        Intrinsics.checkNotNullExpressionValue(pbProgressBar, "pbProgressBar");
        LJ(pbProgressBar);
        BeautySeekBar secondPbProgressBar = this.LJI;
        Intrinsics.checkNotNullExpressionValue(secondPbProgressBar, "secondPbProgressBar");
        LJ(secondPbProgressBar);
    }

    public final void LJFF() {
        ComposerBeauty composerBeautyLJ;
        ComposerBeautyExtraBeautify beautifyExtra;
        List<ComposerBeautyExtraBeautify.ItemsBean> items;
        InterfaceC1393460mFx interfaceC1393460mFx = (InterfaceC1393460mFx) this.LIZLLL.LIZLLL.LIZ(InterfaceC1393460mFx.class);
        if (interfaceC1393460mFx != null) {
            if (interfaceC1393460mFx.isShowAlbum()) {
                composerBeautyLJ = interfaceC1393460mFx.LJIILJJIL();
            } else {
                composerBeautyLJ = interfaceC1393460mFx.LJ();
            }
            if (composerBeautyLJ != null && (beautifyExtra = composerBeautyLJ.getBeautifyExtra()) != null && (items = beautifyExtra.getItems()) != null && items.size() == 2) {
                this.LIZJ.getClass();
            }
        }
    }

    @Override // X.InterfaceC1393990mGo
    public final void LIZJ(int i) {
        this.LJFF.setPercent(i);
    }

    @Override // X.InterfaceC1393990mGo
    public final void LIZIZ(boolean z) {
        if (z) {
            this.LJ.setVisibility(0);
            LJFF();
            this.LJI.setVisibility(8);
            return;
        }
        this.LJ.setVisibility(8);
    }

    public final void LJ(final BeautySeekBar beautySeekBar) {
        BeautySeekBarConfig beautySeekBarConfig = this.LIZJ.LJFF;
        Resources resources = this.LIZIZ.getResources();
        beautySeekBarConfig.getClass();
        int color = ResourcesCompat.getColor(resources, R.color.__res_0x7f061c03, this.LIZ.getTheme());
        int color2 = ResourcesCompat.getColor(this.LIZIZ.getResources(), R.color.__res_0x7f061bb4, this.LIZ.getTheme());
        int color3 = ResourcesCompat.getColor(this.LIZIZ.getResources(), R.color.white, this.LIZ.getTheme());
        beautySeekBar.q = color;
        beautySeekBar.r = color2;
        beautySeekBar.f13069t = color3;
        beautySeekBar.LIZJ(false);
        beautySeekBar.setDefaultCircleConfig(R.color.white);
        beautySeekBar.setSuggestCircleColor(R.color.white);
        Context context = beautySeekBar.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        beautySeekBar.setBarHeight(UIUtils.dip2Px(context, 3.0f));
        Context context2 = beautySeekBar.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        beautySeekBar.setTextSize(TypedValue.applyDimension(2, 12.0f, context2.getResources().getDisplayMetrics()));
        Context context3 = beautySeekBar.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        beautySeekBar.setBarPadding(UIUtils.dip2Px(context3, 11.0f));
        beautySeekBar.setOnLevelChangeListener(new InterfaceC1390700mBV() { // from class: X.0mFZ
            @Override // X.InterfaceC1390700mBV
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1390700mBV
            public final void LIZJ() {
                String tag;
                InterfaceC1393520mG3 interfaceC1393520mG3;
                C1393210mFY c1393210mFY = this.LIZ;
                BeautySeekBar beautySeekBar2 = beautySeekBar;
                C1393230mFa c1393230mFa = c1393210mFY.LIZLLL;
                c1393210mFY.LJFF();
                ComposerBeautyExtraBeautify.ItemsBean itemsBean = c1393210mFY.LJIIIZ.get(beautySeekBar2);
                if (itemsBean == null || (tag = itemsBean.getTag()) == null) {
                    tag = "";
                }
                List tags4Multiple = CollectionsKt__CollectionsJVMKt.listOf(tag);
                c1393230mFa.getClass();
                Intrinsics.checkNotNullParameter(tags4Multiple, "tags4Multiple");
                ComposerBeauty composerBeautyLIZIZ = c1393230mFa.LIZIZ();
                if (composerBeautyLIZIZ != null && (interfaceC1393520mG3 = c1393230mFa.LIZJ) != null) {
                    interfaceC1393520mG3.LJIIJJI(composerBeautyLIZIZ, C1393230mFa.LIZJ(composerBeautyLIZIZ));
                }
                C1393210mFY c1393210mFY2 = this.LIZ;
                ComposerBeauty composerBeautyLIZIZ2 = c1393210mFY2.LIZLLL.LIZIZ();
                if (composerBeautyLIZIZ2 != null) {
                    c1393210mFY2.LIZ(composerBeautyLIZIZ2, true, false, false);
                }
            }

            @Override // X.InterfaceC1390700mBV
            public final void LIZLLL(int i) {
                String tag;
                Boolean boolValueOf;
                InterfaceC1393520mG3 interfaceC1393520mG3;
                C1393210mFY c1393210mFY = this.LIZ;
                BeautySeekBar beautySeekBar2 = beautySeekBar;
                BeautySeekBarConfig beautySeekBarConfig2 = c1393210mFY.LIZJ.LJFF;
                int percent = beautySeekBar2.getPercent();
                beautySeekBarConfig2.getClass();
                C1393210mFY c1393210mFY2 = this.LIZ;
                BeautySeekBar beautySeekBar3 = beautySeekBar;
                C1393230mFa c1393230mFa = c1393210mFY2.LIZLLL;
                ComposerBeautyExtraBeautify.ItemsBean itemsBean = c1393210mFY2.LJIIIZ.get(beautySeekBar3);
                if (itemsBean == null || (tag = itemsBean.getTag()) == null) {
                    tag = "";
                }
                List<String> tags4Multiple = CollectionsKt__CollectionsJVMKt.listOf(tag);
                c1393230mFa.getClass();
                Intrinsics.checkNotNullParameter(tags4Multiple, "tags4Multiple");
                ComposerBeauty composerBeautyLIZIZ = c1393230mFa.LIZIZ();
                if (composerBeautyLIZIZ != null && (interfaceC1393520mG3 = c1393230mFa.LIZJ) != null) {
                    interfaceC1393520mG3.LJIILL(composerBeautyLIZIZ, percent, tags4Multiple);
                }
                C1393230mFa c1393230mFa2 = this.LIZ.LIZLLL;
                int maxPercent = beautySeekBar.getMaxPercent();
                InterfaceC1393460mFx interfaceC1393460mFx = (InterfaceC1393460mFx) c1393230mFa2.LIZLLL.LIZ(InterfaceC1393460mFx.class);
                ComposerBeauty composerBeauty = null;
                if (interfaceC1393460mFx != null) {
                    boolValueOf = Boolean.valueOf(interfaceC1393460mFx.isShowAlbum());
                } else {
                    boolValueOf = null;
                }
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    Iterator<ComposerBeauty> it = interfaceC1393460mFx.LJI().d.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        ComposerBeauty next = it.next();
                        if (Intrinsics.areEqual(next, interfaceC1393460mFx.LJIILJJIL())) {
                            composerBeauty = next;
                            break;
                        }
                    }
                    ComposerBeauty composerBeauty2 = composerBeauty;
                    if (composerBeauty2 != null) {
                        C1393230mFa.LJFF(percent, c1393230mFa2, maxPercent, composerBeauty2);
                        return;
                    }
                    return;
                }
                if (!Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                    return;
                }
                Iterator<ComposerBeauty> it2 = interfaceC1393460mFx.LJIIJ().d.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    ComposerBeauty next2 = it2.next();
                    if (Intrinsics.areEqual(next2, interfaceC1393460mFx.LJ())) {
                        composerBeauty = next2;
                        break;
                    }
                }
                ComposerBeauty composerBeauty3 = composerBeauty;
                if (composerBeauty3 == null) {
                    return;
                }
                C1393230mFa.LJFF(percent, c1393230mFa2, maxPercent, composerBeauty3);
            }

            @Override // X.InterfaceC1390700mBV
            public final void LIZ(int i) {
                String tag;
                Boolean boolValueOf;
                C1369810ldo c1369810ldoLJIIJ;
                InterfaceC1393520mG3 interfaceC1393520mG3;
                C1393210mFY c1393210mFY = this.LIZ;
                BeautySeekBar beautySeekBar2 = beautySeekBar;
                C1393230mFa c1393230mFa = c1393210mFY.LIZLLL;
                c1393210mFY.LJFF();
                ComposerBeautyExtraBeautify.ItemsBean itemsBean = c1393210mFY.LJIIIZ.get(beautySeekBar2);
                if (itemsBean == null || (tag = itemsBean.getTag()) == null) {
                    tag = "";
                }
                List tags4Multiple = CollectionsKt__CollectionsJVMKt.listOf(tag);
                c1393230mFa.getClass();
                Intrinsics.checkNotNullParameter(tags4Multiple, "tags4Multiple");
                ComposerBeauty composerBeautyLIZIZ = c1393230mFa.LIZIZ();
                if (composerBeautyLIZIZ != null && (interfaceC1393520mG3 = c1393230mFa.LIZJ) != null) {
                    interfaceC1393520mG3.LJIIL(composerBeautyLIZIZ, i, C1393230mFa.LIZJ(composerBeautyLIZIZ));
                }
                C1393210mFY c1393210mFY2 = this.LIZ;
                C1393230mFa c1393230mFa2 = c1393210mFY2.LIZLLL;
                BeautySeekBar progressBar = beautySeekBar;
                c1393210mFY2.LJFF();
                HashMap<BeautySeekBar, ComposerBeautyExtraBeautify.ItemsBean> seekBar2Tag = this.LIZ.LJIIIZ;
                c1393230mFa2.getClass();
                Intrinsics.checkNotNullParameter(progressBar, "progressBar");
                Intrinsics.checkNotNullParameter(seekBar2Tag, "seekBar2Tag");
                InterfaceC1393460mFx interfaceC1393460mFx = (InterfaceC1393460mFx) c1393230mFa2.LIZLLL.LIZ(InterfaceC1393460mFx.class);
                ComposerBeauty composerBeauty = null;
                if (interfaceC1393460mFx != null) {
                    boolValueOf = Boolean.valueOf(interfaceC1393460mFx.isShowAlbum());
                } else {
                    boolValueOf = null;
                }
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    Iterator<ComposerBeauty> it = interfaceC1393460mFx.LJI().d.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        ComposerBeauty next = it.next();
                        if (Intrinsics.areEqual(next, interfaceC1393460mFx.LJIILJJIL())) {
                            composerBeauty = next;
                            break;
                        }
                    }
                    ComposerBeauty composerBeauty2 = composerBeauty;
                    if (composerBeauty2 != null) {
                        c1393230mFa2.LJI(i, progressBar, seekBar2Tag, composerBeauty2);
                        c1393230mFa2.LIZ.LJJJJL(composerBeauty2);
                        C1394050mGu c1394050mGu = c1393230mFa2.LJ;
                        String selectedCategoryName = c1393230mFa2.LIZ.LJJIJL();
                        c1394050mGu.getClass();
                        Intrinsics.checkNotNullParameter(selectedCategoryName, "selectedCategoryName");
                        InterfaceC1393130mFQ interfaceC1393130mFQ = c1394050mGu.LIZ;
                        if (interfaceC1393130mFQ != null) {
                            interfaceC1393130mFQ.LJIIJJI(i, composerBeauty2, selectedCategoryName);
                        }
                    }
                } else if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                    Iterator<ComposerBeauty> it2 = interfaceC1393460mFx.LJIIJ().d.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        ComposerBeauty next2 = it2.next();
                        if (Intrinsics.areEqual(next2, interfaceC1393460mFx.LJ())) {
                            composerBeauty = next2;
                            break;
                        }
                    }
                    ComposerBeauty composerBeauty3 = composerBeauty;
                    if (composerBeauty3 != null) {
                        c1393230mFa2.LJI(i, progressBar, seekBar2Tag, composerBeauty3);
                        c1393230mFa2.LIZ.LJJJJL(composerBeauty3);
                        int iIndexOf = interfaceC1393460mFx.LJIIJ().d.indexOf(composerBeauty3);
                        if (iIndexOf >= 0 && iIndexOf < interfaceC1393460mFx.LJIIJ().d.size()) {
                            interfaceC1393460mFx.LJIIJ().LLLLIL(composerBeauty3);
                        }
                        C1394050mGu c1394050mGu2 = c1393230mFa2.LJ;
                        String selectedCategoryName2 = c1393230mFa2.LIZ.LJJIJL();
                        c1394050mGu2.getClass();
                        Intrinsics.checkNotNullParameter(selectedCategoryName2, "selectedCategoryName");
                        InterfaceC1393130mFQ interfaceC1393130mFQ2 = c1394050mGu2.LIZ;
                        if (interfaceC1393130mFQ2 != null) {
                            interfaceC1393130mFQ2.LJIIJJI(i, composerBeauty3, selectedCategoryName2);
                        }
                    }
                }
                InterfaceC1394040mGt interfaceC1394040mGt = (InterfaceC1394040mGt) c1393230mFa2.LIZLLL.LIZ(InterfaceC1394040mGt.class);
                if (interfaceC1394040mGt != null) {
                    interfaceC1394040mGt.LIZJ();
                }
                InterfaceC1393150mFS interfaceC1393150mFS = (InterfaceC1393150mFS) c1393230mFa2.LIZLLL.LIZ(InterfaceC1393150mFS.class);
                if (interfaceC1393150mFS != null) {
                    interfaceC1393150mFS.LIZLLL();
                }
                if (interfaceC1393460mFx != null && (c1369810ldoLJIIJ = interfaceC1393460mFx.LJIIJ()) != null) {
                    boolean zLIZ = interfaceC1393460mFx.LIZ();
                    Iterator it3 = ((ArrayList) c1369810ldoLJIIJ.c).iterator();
                    while (it3.hasNext()) {
                        C1369880ldv c1369880ldv = (C1369880ldv) it3.next();
                        if (c1369880ldv instanceof C1369870ldu) {
                            ((C1369870ldu) c1369880ldv).LIZIZ = zLIZ;
                        }
                    }
                    c1369810ldoLJIIJ.notifyDataSetChanged();
                }
            }
        });
    }

    public C1393210mFY(Context context, View parent, C1393100mFN viewConfig, C1393230mFa business) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
        Intrinsics.checkNotNullParameter(business, "business");
        this.LIZ = context;
        this.LIZIZ = parent;
        this.LIZJ = viewConfig;
        this.LIZLLL = business;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.wa__res_0x7f0a9252);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJ = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJFF = (BeautySeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.s9c);
        this.LJI = (BeautySeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.s9d);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._29l_res_0x7f0abda9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJII = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._29m_res_0x7f0abdaa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJIIIIZZ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJIIIZ = new HashMap<>();
    }

    @Override // X.InterfaceC1393990mGo
    public final void LIZ(ComposerBeauty beautyBean, boolean z, boolean z2, boolean z3) {
        ComposerBeautyExtraBeautify.ItemsBean itemsBean;
        Intrinsics.checkNotNullParameter(beautyBean, "beautyBean");
        if (z) {
            if (beautyBean.isBeautyMode()) {
                C1393230mFa c1393230mFa = this.LIZLLL;
                c1393230mFa.getClass();
                c1393230mFa.LIZ.LJIILL(beautyBean, new C1393690mGK(c1393230mFa), z3);
            } else {
                final C1393230mFa c1393230mFa2 = this.LIZLLL;
                c1393230mFa2.getClass();
                c1393230mFa2.LIZ.LJIIIIZZ(beautyBean, new InterfaceC1394070mGw() { // from class: X.0mGP
                    @Override // X.InterfaceC1394070mGw
                    public final void LJFF(List paths) {
                        InterfaceC1393770mGS interfaceC1393770mGS;
                        Intrinsics.checkNotNullParameter(paths, "paths");
                        if ((!c1393230mFa2.LIZ() || c1393230mFa2.LJ()) && (interfaceC1393770mGS = c1393230mFa2.LIZIZ) != null) {
                            interfaceC1393770mGS.LJFF(paths);
                        }
                    }

                    @Override // X.InterfaceC1394070mGw
                    public final void LJ(List oldPaths, List newPaths) {
                        InterfaceC1393770mGS interfaceC1393770mGS;
                        Intrinsics.checkNotNullParameter(oldPaths, "oldPaths");
                        Intrinsics.checkNotNullParameter(newPaths, "newPaths");
                        if ((!c1393230mFa2.LIZ() || c1393230mFa2.LJ()) && (interfaceC1393770mGS = c1393230mFa2.LIZIZ) != null) {
                            interfaceC1393770mGS.LJ(oldPaths, newPaths);
                        }
                    }
                });
            }
        }
        if (z2) {
            List<ComposerBeautyExtraBeautify.ItemsBean> items = beautyBean.getBeautifyExtra().getItems();
            if (items != null && (!items.isEmpty())) {
                boolean doubleDirection = items.get(0).getDoubleDirection();
                C1393230mFa c1393230mFa3 = this.LIZLLL;
                String tag = items.get(0).getTag();
                float value = items.get(0).getValue();
                c1393230mFa3.getClass();
                C1393790mGU c1393790mGULIZIZ = C1393780mGT.LIZIZ(new C1393790mGU(doubleDirection, items.get(0).getMax(), items.get(0).getMin(), c1393230mFa3.LIZ.LJJJJJ(beautyBean, tag, value), 0, 0.0f, 1932));
                if (items.get(0).getDoubleDirection()) {
                    this.LJFF.LIZ(50, -50);
                } else {
                    this.LJFF.LIZ(100, 0);
                }
                this.LJFF.setPercent(c1393790mGULIZIZ.LJFF);
                this.LIZJ.getClass();
                this.LJII.setVisibility(8);
                this.LJIIIIZZ.setVisibility(8);
                List<ComposerBeautyExtraBeautify.ItemsBean> items2 = beautyBean.getBeautifyExtra().getItems();
                if (items2 != null && (itemsBean = (ComposerBeautyExtraBeautify.ItemsBean) CollectionsKt___CollectionsKt.first((List) items2)) != null) {
                    BeautySeekBar pbProgressBar = this.LJFF;
                    Intrinsics.checkNotNullExpressionValue(pbProgressBar, "pbProgressBar");
                    C1393790mGU c1393790mGULIZIZ2 = C1393780mGT.LIZIZ(new C1393790mGU(itemsBean.getDoubleDirection(), itemsBean.getMax(), itemsBean.getMin(), itemsBean.getValue(), 0, 0.0f, 1932));
                    boolean doubleDirection2 = itemsBean.getDoubleDirection();
                    int i = c1393790mGULIZIZ2.LJFF;
                    if (!doubleDirection2 && i == 0) {
                        pbProgressBar.setNeedShowSuggestCircle(false);
                    } else {
                        pbProgressBar.setNeedShowSuggestCircle(true);
                    }
                    pbProgressBar.setSuggestPercent(c1393790mGULIZIZ2.LJFF);
                }
            }
            LJFF();
        }
    }
}
