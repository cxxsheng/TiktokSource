package X;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import androidx.core.content.res.ResourcesCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyExtraBeautify;
import com.ss.android.ugc.aweme.dependence.beauty.data.BeautyComposerInfo;
import com.ss.android.ugc.aweme.tools.beauty.api.config.BeautySeekBarConfig;
import com.ss.android.ugc.aweme.tools.beauty.manager.LikeSetArrayList;
import com.ss.android.ugc.aweme.tools.beauty.views.BeautySeekBar;
import com.ss.android.ugc.aweme.tools.beauty.views.ComposerBeautyViewImpl;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mFW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393190mFW {
    public final InterfaceC1393240mFb LIZ;
    public final ComposerBeautyViewImpl LIZIZ;

    public final void LIZJ() {
        ComposerBeauty curSelectBeauty;
        ComposerBeautyExtraBeautify beautifyExtra;
        List<ComposerBeautyExtraBeautify.ItemsBean> items;
        ComposerBeautyViewImpl composerBeautyViewImpl = this.LIZIZ;
        if (composerBeautyViewImpl.E) {
            curSelectBeauty = composerBeautyViewImpl.getCurSelectAlbumBeauty();
        } else {
            curSelectBeauty = composerBeautyViewImpl.getCurSelectBeauty();
        }
        if (curSelectBeauty != null && (beautifyExtra = curSelectBeauty.getBeautifyExtra()) != null && (items = beautifyExtra.getItems()) != null && items.size() == 2) {
            this.LIZIZ.getViewConfig();
        }
    }

    public static List LIZ(ComposerBeauty composerBeauty) {
        List<ComposerBeautyExtraBeautify.ItemsBean> items = composerBeauty.getBeautifyExtra().getItems();
        if (items != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                arrayList.add(((ComposerBeautyExtraBeautify.ItemsBean) it.next()).getTag());
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public final void LIZIZ(final BeautySeekBar seekBar) {
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        BeautySeekBarConfig beautySeekBarConfig = this.LIZIZ.getViewConfig().LJFF;
        Resources resources = this.LIZIZ.getResources();
        beautySeekBarConfig.getClass();
        int color = ResourcesCompat.getColor(resources, R.color.__res_0x7f061c03, this.LIZIZ.getContext().getTheme());
        int color2 = ResourcesCompat.getColor(this.LIZIZ.getResources(), R.color.__res_0x7f061bb4, this.LIZIZ.getContext().getTheme());
        int color3 = ResourcesCompat.getColor(this.LIZIZ.getResources(), R.color.white, this.LIZIZ.getContext().getTheme());
        seekBar.q = color;
        seekBar.r = color2;
        seekBar.f13069t = color3;
        seekBar.LIZJ(false);
        seekBar.setDefaultCircleConfig(R.color.white);
        seekBar.setSuggestCircleColor(R.color.white);
        Context context = seekBar.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        seekBar.setBarHeight(UIUtils.dip2Px(context, 3.0f));
        Context context2 = seekBar.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        seekBar.setTextSize(TypedValue.applyDimension(2, 12.0f, context2.getResources().getDisplayMetrics()));
        Context context3 = seekBar.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        seekBar.setBarPadding(UIUtils.dip2Px(context3, 11.0f));
        seekBar.setOnLevelChangeListener(new InterfaceC1390700mBV() { // from class: X.0mFV
            @Override // X.InterfaceC1390700mBV
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1390700mBV
            public final void LIZJ() {
                ComposerBeauty next;
                InterfaceC1393520mG3 beautyOnInteractListener;
                ComposerBeauty next2;
                InterfaceC1393520mG3 beautyOnInteractListener2;
                C1393190mFW c1393190mFW = this.LIZ;
                boolean z = c1393190mFW.LIZIZ.E;
                ComposerBeauty composerBeauty = null;
                if (z) {
                    c1393190mFW.LIZJ();
                    Iterator<ComposerBeauty> it = c1393190mFW.LIZIZ.getAlbumAdapter().d.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next2 = it.next();
                            if (Intrinsics.areEqual(next2, c1393190mFW.LIZIZ.getCurSelectAlbumBeauty())) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    ComposerBeauty composerBeauty2 = next2;
                    if (composerBeauty2 != null && (beautyOnInteractListener2 = c1393190mFW.LIZIZ.getBeautyOnInteractListener()) != null) {
                        beautyOnInteractListener2.LJIIJJI(composerBeauty2, C1393190mFW.LIZ(composerBeauty2));
                    }
                } else if (!z) {
                    c1393190mFW.LIZJ();
                    Iterator<ComposerBeauty> it2 = c1393190mFW.LIZIZ.getCategoryAdapter().d.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (Intrinsics.areEqual(next, c1393190mFW.LIZIZ.getCurSelectBeauty())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    ComposerBeauty composerBeauty3 = next;
                    if (composerBeauty3 != null && (beautyOnInteractListener = c1393190mFW.LIZIZ.getBeautyOnInteractListener()) != null) {
                        beautyOnInteractListener.LJIIJJI(composerBeauty3, C1393190mFW.LIZ(composerBeauty3));
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                C1393190mFW c1393190mFW2 = this.LIZ;
                ComposerBeautyViewImpl composerBeautyViewImpl = c1393190mFW2.LIZIZ;
                boolean z2 = composerBeautyViewImpl.E;
                if (z2) {
                    Iterator<ComposerBeauty> it3 = composerBeautyViewImpl.getAlbumAdapter().d.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        ComposerBeauty next3 = it3.next();
                        if (Intrinsics.areEqual(next3, c1393190mFW2.LIZIZ.getCurSelectAlbumBeauty())) {
                            composerBeauty = next3;
                            break;
                        }
                    }
                    ComposerBeauty composerBeauty4 = composerBeauty;
                    if (composerBeauty4 != null) {
                        c1393190mFW2.LJFF(composerBeauty4, true, false);
                        return;
                    }
                    return;
                }
                if (!z2) {
                    Iterator<ComposerBeauty> it4 = composerBeautyViewImpl.getCategoryAdapter().d.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        }
                        ComposerBeauty next4 = it4.next();
                        if (Intrinsics.areEqual(next4, c1393190mFW2.LIZIZ.getCurSelectBeauty())) {
                            composerBeauty = next4;
                            break;
                        }
                    }
                    ComposerBeauty composerBeauty5 = composerBeauty;
                    if (composerBeauty5 == null) {
                        return;
                    }
                    c1393190mFW2.LJFF(composerBeauty5, true, false);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }

            @Override // X.InterfaceC1390700mBV
            public final void LIZLLL(int i) {
                ComposerBeauty next;
                InterfaceC1393520mG3 beautyOnInteractListener;
                ComposerBeauty next2;
                InterfaceC1393520mG3 beautyOnInteractListener2;
                C1393190mFW c1393190mFW = this.LIZ;
                BeautySeekBar beautySeekBar = seekBar;
                BeautySeekBarConfig beautySeekBarConfig2 = c1393190mFW.LIZIZ.getViewConfig().LJFF;
                int percent = beautySeekBar.getPercent();
                beautySeekBarConfig2.getClass();
                C1393190mFW c1393190mFW2 = this.LIZ;
                boolean z = c1393190mFW2.LIZIZ.E;
                ComposerBeauty composerBeauty = null;
                if (z) {
                    c1393190mFW2.LIZJ();
                    Iterator<ComposerBeauty> it = c1393190mFW2.LIZIZ.getAlbumAdapter().d.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next2 = it.next();
                            if (Intrinsics.areEqual(next2, c1393190mFW2.LIZIZ.getCurSelectAlbumBeauty())) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    ComposerBeauty composerBeauty2 = next2;
                    if (composerBeauty2 != null && (beautyOnInteractListener2 = c1393190mFW2.LIZIZ.getBeautyOnInteractListener()) != null) {
                        beautyOnInteractListener2.LJIILL(composerBeauty2, percent, C1393190mFW.LIZ(composerBeauty2));
                    }
                } else if (!z) {
                    c1393190mFW2.LIZJ();
                    Iterator<ComposerBeauty> it2 = c1393190mFW2.LIZIZ.getCategoryAdapter().d.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (Intrinsics.areEqual(next, c1393190mFW2.LIZIZ.getCurSelectBeauty())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    ComposerBeauty composerBeauty3 = next;
                    if (composerBeauty3 != null && (beautyOnInteractListener = c1393190mFW2.LIZIZ.getBeautyOnInteractListener()) != null) {
                        beautyOnInteractListener.LJIILL(composerBeauty3, percent, C1393190mFW.LIZ(composerBeauty3));
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                C1393190mFW c1393190mFW3 = this.LIZ;
                BeautySeekBar beautySeekBar2 = seekBar;
                ComposerBeautyViewImpl composerBeautyViewImpl = c1393190mFW3.LIZIZ;
                boolean z2 = composerBeautyViewImpl.E;
                if (z2) {
                    Iterator<ComposerBeauty> it3 = composerBeautyViewImpl.getAlbumAdapter().d.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        ComposerBeauty next3 = it3.next();
                        if (Intrinsics.areEqual(next3, c1393190mFW3.LIZIZ.getCurSelectAlbumBeauty())) {
                            composerBeauty = next3;
                            break;
                        }
                    }
                    ComposerBeauty composerBeauty4 = composerBeauty;
                    if (composerBeauty4 != null) {
                        C1393190mFW.LIZLLL(percent, composerBeauty4, c1393190mFW3, beautySeekBar2);
                        return;
                    }
                    return;
                }
                if (!z2) {
                    Iterator<ComposerBeauty> it4 = composerBeautyViewImpl.getCategoryAdapter().d.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        }
                        ComposerBeauty next4 = it4.next();
                        if (Intrinsics.areEqual(next4, c1393190mFW3.LIZIZ.getCurSelectBeauty())) {
                            composerBeauty = next4;
                            break;
                        }
                    }
                    ComposerBeauty composerBeauty5 = composerBeauty;
                    if (composerBeauty5 == null) {
                        return;
                    }
                    C1393190mFW.LIZLLL(percent, composerBeauty5, c1393190mFW3, beautySeekBar2);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }

            @Override // X.InterfaceC1390700mBV
            public final void LIZ(int i) {
                ComposerBeauty next;
                InterfaceC1393520mG3 beautyOnInteractListener;
                ComposerBeauty next2;
                InterfaceC1393520mG3 beautyOnInteractListener2;
                C1393190mFW c1393190mFW = this.LIZ;
                boolean z = c1393190mFW.LIZIZ.E;
                ComposerBeauty composerBeauty = null;
                if (z) {
                    c1393190mFW.LIZJ();
                    Iterator<ComposerBeauty> it = c1393190mFW.LIZIZ.getAlbumAdapter().d.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next2 = it.next();
                            if (Intrinsics.areEqual(next2, c1393190mFW.LIZIZ.getCurSelectAlbumBeauty())) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    ComposerBeauty composerBeauty2 = next2;
                    if (composerBeauty2 != null && (beautyOnInteractListener2 = c1393190mFW.LIZIZ.getBeautyOnInteractListener()) != null) {
                        beautyOnInteractListener2.LJIIL(composerBeauty2, i, C1393190mFW.LIZ(composerBeauty2));
                    }
                } else if (!z) {
                    c1393190mFW.LIZJ();
                    Iterator<ComposerBeauty> it2 = c1393190mFW.LIZIZ.getCategoryAdapter().d.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (Intrinsics.areEqual(next, c1393190mFW.LIZIZ.getCurSelectBeauty())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    ComposerBeauty composerBeauty3 = next;
                    if (composerBeauty3 != null && (beautyOnInteractListener = c1393190mFW.LIZIZ.getBeautyOnInteractListener()) != null) {
                        beautyOnInteractListener.LJIIL(composerBeauty3, i, C1393190mFW.LIZ(composerBeauty3));
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                C1393190mFW c1393190mFW2 = this.LIZ;
                BeautySeekBar beautySeekBar = seekBar;
                ComposerBeautyViewImpl composerBeautyViewImpl = c1393190mFW2.LIZIZ;
                boolean z2 = composerBeautyViewImpl.E;
                if (z2) {
                    Iterator<ComposerBeauty> it3 = composerBeautyViewImpl.getAlbumAdapter().d.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        ComposerBeauty next3 = it3.next();
                        if (Intrinsics.areEqual(next3, c1393190mFW2.LIZIZ.getCurSelectAlbumBeauty())) {
                            composerBeauty = next3;
                            break;
                        }
                    }
                    ComposerBeauty composerBeauty4 = composerBeauty;
                    if (composerBeauty4 != null) {
                        C1393190mFW.LJ(i, composerBeauty4, c1393190mFW2, beautySeekBar);
                        c1393190mFW2.LIZ.LJJJJL(composerBeauty4);
                    }
                } else if (!z2) {
                    Iterator<ComposerBeauty> it4 = composerBeautyViewImpl.getCategoryAdapter().d.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        }
                        ComposerBeauty next4 = it4.next();
                        if (Intrinsics.areEqual(next4, c1393190mFW2.LIZIZ.getCurSelectBeauty())) {
                            composerBeauty = next4;
                            break;
                        }
                    }
                    ComposerBeauty composerBeauty5 = composerBeauty;
                    if (composerBeauty5 != null) {
                        C1393190mFW.LJ(i, composerBeauty5, c1393190mFW2, beautySeekBar);
                        c1393190mFW2.LIZ.LJJJJL(composerBeauty5);
                        int iIndexOf = c1393190mFW2.LIZIZ.getCategoryAdapter().d.indexOf(composerBeauty5);
                        if (iIndexOf >= 0 && iIndexOf < c1393190mFW2.LIZIZ.getCategoryAdapter().d.size()) {
                            c1393190mFW2.LIZIZ.getCategoryAdapter().LLLLIL(composerBeauty5);
                        }
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                if (c1393190mFW2.LIZIZ.getViewConfig().LIZIZ && !c1393190mFW2.LIZIZ.getSwEnableBeauty().h) {
                    c1393190mFW2.LIZIZ.getSwEnableBeauty().setChecked(true);
                    InterfaceC1393770mGS beautyViewListener = c1393190mFW2.LIZIZ.getBeautyViewListener();
                    if (beautyViewListener != null) {
                        beautyViewListener.LIZ(true);
                    }
                }
                c1393190mFW2.LIZIZ.getResetHelper().LIZIZ();
            }
        });
    }

    public C1393190mFW(InterfaceC1393240mFb source, ComposerBeautyViewImpl beautyViewImpl) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(beautyViewImpl, "beautyViewImpl");
        this.LIZ = source;
        this.LIZIZ = beautyViewImpl;
        new HashMap();
    }

    public final void LJFF(ComposerBeauty beautyBean, boolean z, boolean z2) {
        ComposerBeautyExtraBeautify.ItemsBean itemsBean;
        Intrinsics.checkNotNullParameter(beautyBean, "beautyBean");
        if (z) {
            this.LIZ.LJIIIIZZ(beautyBean, new InterfaceC1394070mGw() { // from class: X.0mG4
                @Override // X.InterfaceC1394070mGw
                public final void LJFF(List paths) {
                    InterfaceC1393770mGS beautyViewListener;
                    Intrinsics.checkNotNullParameter(paths, "paths");
                    if ((!this.LIZ.LIZIZ.getViewConfig().LIZIZ || this.LIZ.LIZIZ.getSwEnableBeauty().h) && (beautyViewListener = this.LIZ.LIZIZ.getBeautyViewListener()) != null) {
                        beautyViewListener.LJFF(paths);
                    }
                }

                @Override // X.InterfaceC1394070mGw
                public final void LJ(List oldPaths, List newPaths) {
                    InterfaceC1393770mGS beautyViewListener;
                    Intrinsics.checkNotNullParameter(oldPaths, "oldPaths");
                    Intrinsics.checkNotNullParameter(newPaths, "newPaths");
                    if ((!this.LIZ.LIZIZ.getViewConfig().LIZIZ || this.LIZ.LIZIZ.getSwEnableBeauty().h) && (beautyViewListener = this.LIZ.LIZIZ.getBeautyViewListener()) != null) {
                        beautyViewListener.LJ(oldPaths, newPaths);
                    }
                }
            });
        }
        if (z2) {
            List<ComposerBeautyExtraBeautify.ItemsBean> items = beautyBean.getBeautifyExtra().getItems();
            if (items != null && (!items.isEmpty())) {
                C1393790mGU c1393790mGULIZIZ = C1393780mGT.LIZIZ(new C1393790mGU(items.get(0).getDoubleDirection(), items.get(0).getMax(), items.get(0).getMin(), this.LIZ.LJJJJJ(beautyBean, items.get(0).getTag(), items.get(0).getValue()), 0, 0.0f, 1932));
                if (items.get(0).getDoubleDirection()) {
                    this.LIZIZ.getPbProgressBar().LIZ(50, -50);
                } else {
                    this.LIZIZ.getPbProgressBar().LIZ(100, 0);
                }
                this.LIZIZ.getPbProgressBar().setPercent(c1393790mGULIZIZ.LJFF);
                this.LIZIZ.getViewConfig();
                this.LIZIZ.getTvFirstPbTitle().setVisibility(8);
                this.LIZIZ.getTvSecondPbTitle().setVisibility(8);
                List<ComposerBeautyExtraBeautify.ItemsBean> items2 = beautyBean.getBeautifyExtra().getItems();
                if (items2 != null && (itemsBean = (ComposerBeautyExtraBeautify.ItemsBean) CollectionsKt___CollectionsKt.first((List) items2)) != null) {
                    BeautySeekBar pbProgressBar = this.LIZIZ.getPbProgressBar();
                    C1393790mGU c1393790mGULIZIZ2 = C1393780mGT.LIZIZ(new C1393790mGU(itemsBean.getDoubleDirection(), itemsBean.getMax(), itemsBean.getMin(), itemsBean.getValue(), 0, 0.0f, 1932));
                    if (!itemsBean.getDoubleDirection() && c1393790mGULIZIZ2.LJFF == 0) {
                        pbProgressBar.setNeedShowSuggestCircle(false);
                    } else {
                        pbProgressBar.setNeedShowSuggestCircle(true);
                    }
                    pbProgressBar.setSuggestPercent(c1393790mGULIZIZ2.LJFF);
                }
            }
            LIZJ();
        }
    }

    public static final void LIZLLL(int i, ComposerBeauty composerBeauty, C1393190mFW c1393190mFW, BeautySeekBar beautySeekBar) {
        InterfaceC1393770mGS beautyViewListener;
        List<ComposerBeautyExtraBeautify.ItemsBean> items = composerBeauty.getBeautifyExtra().getItems();
        if (items != null && !items.isEmpty()) {
            for (ComposerBeautyExtraBeautify.ItemsBean itemsBean : items) {
                boolean doubleDirection = itemsBean.getDoubleDirection();
                beautySeekBar.getMaxPercent();
                float fLIZ = C1393780mGT.LIZ(new C1393790mGU(doubleDirection, itemsBean.getMax(), itemsBean.getMin(), 0.0f, i, 0.0f, 1868));
                if (c1393190mFW.LIZ.LJJII().LJ(composerBeauty, false) && C1393170mFU.LJI(composerBeauty) && (beautyViewListener = c1393190mFW.LIZIZ.getBeautyViewListener()) != null) {
                    beautyViewListener.updateComposerNode(composerBeauty.getEffect().getUnzipPath(), itemsBean.getTag(), fLIZ / 100.0f);
                }
            }
            composerBeauty.setProgressValue(i);
        }
    }

    public static final void LJ(int i, ComposerBeauty composerBeauty, C1393190mFW c1393190mFW, BeautySeekBar beautySeekBar) {
        c1393190mFW.LIZJ();
        List<ComposerBeautyExtraBeautify.ItemsBean> items = composerBeauty.getBeautifyExtra().getItems();
        if (items != null && !items.isEmpty()) {
            for (ComposerBeautyExtraBeautify.ItemsBean itemsBean : items) {
                boolean doubleDirection = itemsBean.getDoubleDirection();
                beautySeekBar.getMaxPercent();
                i = i;
                float fLIZ = C1393780mGT.LIZ(new C1393790mGU(doubleDirection, itemsBean.getMax(), itemsBean.getMin(), 0.0f, i, 0.0f, 1868));
                c1393190mFW.LIZ.LJII(composerBeauty, itemsBean.getTag(), fLIZ);
                LikeSetArrayList<BeautyComposerInfo> likeSetArrayListLJIIIZ = c1393190mFW.LIZ.LJIIIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(composerBeauty.getEffect().getUnzipPath());
                sb.append(':');
                sb.append(itemsBean.getTag());
                sb.append(':');
                sb.append(fLIZ / 100.0f);
                String strRelease = StringBuilderCache.release(sb);
                String extra = composerBeauty.getEffect().getExtra();
                if (extra == null) {
                    extra = "";
                }
                likeSetArrayListLJIIIZ.add(new BeautyComposerInfo(strRelease, extra, composerBeauty.getEffect().getEffectId(), composerBeauty.getEffect().getResourceId()));
                if (C1393170mFU.LJFF(composerBeauty)) {
                    c1393190mFW.LIZ.LJJIJIL(composerBeauty);
                } else {
                    c1393190mFW.LIZ.LJJIJ(composerBeauty);
                }
            }
        }
    }
}
