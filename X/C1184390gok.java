package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.SearchItemParamsWeakMapRemoveOpt;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.SelectStatusViewModel;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo;
import com.ss.android.ugc.aweme.search.components.filter.EcomSearchFilterPanel;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gok, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1184390gok extends C0YNM implements C0ZFA, InterfaceC1182950gmQ, InterfaceC1182960gmR {
    public final SelectStatusViewModel k;
    public final LinearLayout l;

    @Override // X.InterfaceC1182960gmR
    public final /* synthetic */ void A9(Integer num) {
    }

    @Override // X.InterfaceC1182960gmR
    public final /* synthetic */ void D() {
    }

    @Override // X.InterfaceC1182960gmR
    public final /* synthetic */ void LJJJJI() {
    }

    @Override // X.InterfaceC1182950gmQ
    public final boolean k() {
        return false;
    }

    @Override // X.InterfaceC1182950gmQ
    public final void l() {
    }

    @Override // X.InterfaceC1182950gmQ
    public final void n(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    @Override // X.C0ZFA
    public final void onScrollStateChanged(int i) {
    }

    @Override // X.InterfaceC1182950gmQ
    public final void p() {
    }

    @Override // X.InterfaceC1182950gmQ
    public final View getItemView() {
        return getView();
    }

    @Override // X.InterfaceC1182950gmQ
    public final View q() {
        return getView();
    }

    public final EcomSearchFilterPanel LJJLJ() {
        C1184380goj c1184380goj = (C1184380goj) this.i;
        if (c1184380goj != null) {
            return c1184380goj.a;
        }
        return null;
    }

    public final Fragment LJJLL() {
        return (Fragment) getContext().LIZLLL(Fragment.class);
    }

    @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onDetachedFromWindow() {
        LinearLayout linearLayout;
        super.onDetachedFromWindow();
        C0ZEZ.LIZIZ(getContext(), this);
        if (SearchItemParamsWeakMapRemoveOpt.LIZ() && (linearLayout = this.l) != null) {
            C1184410gom.LIZJ(linearLayout);
        }
    }

    @Override // X.InterfaceC1182950gmQ
    public final View m() {
        int childCount;
        EcomSearchFilterPanel ecomSearchFilterPanelLJJLJ;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        EcomSearchFilterPanel ecomSearchFilterPanelLJJLJ2 = LJJLJ();
        if (ecomSearchFilterPanelLJJLJ2 != null && (linearLayout2 = ecomSearchFilterPanelLJJLJ2.LJIIZILJ) != null) {
            childCount = linearLayout2.getChildCount();
        } else {
            childCount = 0;
        }
        if (childCount != 3 || (ecomSearchFilterPanelLJJLJ = LJJLJ()) == null || (linearLayout = ecomSearchFilterPanelLJJLJ.LJIIZILJ) == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, 2);
    }

    @Override // X.InterfaceC1182950gmQ
    public final View o() {
        int childCount;
        EcomSearchFilterPanel ecomSearchFilterPanelLJJLJ;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        EcomSearchFilterPanel ecomSearchFilterPanelLJJLJ2 = LJJLJ();
        if (ecomSearchFilterPanelLJJLJ2 != null && (linearLayout2 = ecomSearchFilterPanelLJJLJ2.LJIIZILJ) != null) {
            childCount = linearLayout2.getChildCount();
        } else {
            childCount = 0;
        }
        if (childCount < 1 || (ecomSearchFilterPanelLJJLJ = LJJLJ()) == null || (linearLayout = ecomSearchFilterPanelLJJLJ.LJIIZILJ) == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, 0);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.BaseHolderGoodCard, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onAttachedToWindow() {
        C1184380goj c1184380goj;
        super.onAttachedToWindow();
        C0ZEZ.LIZIZ(getContext(), this);
        C0ZEZ.LIZ(getContext(), this);
        if (SearchItemParamsWeakMapRemoveOpt.LIZ() && this.l != null) {
            RecyclerView.ViewHolder viewHolder = this.i;
            if ((viewHolder instanceof C1184380goj) && (c1184380goj = (C1184380goj) viewHolder) != null) {
                C1184410gom.LIZIZ(this.l, c1184380goj.LJJJIL());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.BaseHolderGoodCard
    public final RecyclerView.ViewHolder LJJLIIIJLLLLLLLZ() {
        FilterViewModel filterViewModelLIZIZ;
        View view;
        Fragment fragment = (Fragment) getContext().LIZLLL(Fragment.class);
        if (fragment != null && fragment.isVisible()) {
            EcomSearchFilterPanel ecomSearchFilterPanel = new EcomSearchFilterPanel(fragment, new HashMap(C1187270gtO.LIZ), new C1182470gle(getContext().LIZJ, fragment), null);
            WeakReference<Context> weakReference = C879860YWv.LIZ;
            LinearLayout view2 = ecomSearchFilterPanel.LJIIZILJ;
            Intrinsics.checkNotNullParameter(view2, "view");
            view2.setBackgroundColor(C879860YWv.LIZ(R.color.BGPrimary));
            if (SettingsManager.getInstance().getIntValue("ec_good_filter_sort_card_setting", 1) == 1 && (filterViewModelLIZIZ = C1187770guC.LIZIZ(fragment)) != null && (view = filterViewModelLIZIZ.j) != null && (view instanceof LinearLayout)) {
                LinearLayout linearLayout = (LinearLayout) view;
                Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
                ecomSearchFilterPanel.LJIIZILJ = linearLayout;
            }
            return new C1184380goj(this, ecomSearchFilterPanel);
        }
        final View view3 = new View(getContext().LIZJ);
        return new RecyclerView.ViewHolder(view3) { // from class: X.0gol
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0020  */
    @Override // X.InterfaceC1182960gmR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void sb(int r3) {
        /*
            r2 = this;
            android.widget.LinearLayout r1 = r2.l
            if (r1 == 0) goto L1d
            boolean r0 = X.C015G.LIZ()
            if (r0 == 0) goto L20
            android.view.View r0 = r2.o()
            if (r0 == 0) goto L1e
            int r0 = r0.getHeight()
        L14:
            int r0 = -r0
            if (r3 < r0) goto L19
            if (r3 <= 0) goto L20
        L19:
            r0 = 0
        L1a:
            r1.setTranslationY(r0)
        L1d:
            return
        L1e:
            r0 = 0
            goto L14
        L20:
            float r0 = (float) r3
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1184390gok.sb(int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1184390gok(ViewGroup parent, CachalotContext context) {
        LinearLayout linearLayout;
        super(parent, context);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(context, "context");
        float f = SelectStatusViewModel.o;
        SelectStatusViewModel selectStatusViewModelLIZ = C0ZJ7.LIZ(context.LIZJ);
        this.k = selectStatusViewModelLIZ;
        if (selectStatusViewModelLIZ != null) {
            selectStatusViewModelLIZ.g = new WeakReference<>(this);
            ((List) selectStatusViewModelLIZ.f.getValue()).add(new WeakReference(this));
        }
        View view = getView();
        if (view != null) {
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.BGPrimary));
            C0YN2.LJIIJ(view, 16, true, true, false, false);
        }
        EcomSearchFilterPanel ecomSearchFilterPanelLJJLJ = LJJLJ();
        if (ecomSearchFilterPanelLJJLJ != null) {
            linearLayout = ecomSearchFilterPanelLJJLJ.LJIIZILJ;
        } else {
            linearLayout = null;
        }
        this.l = linearLayout;
    }

    @Override // X.C0ZFA
    public final void LIZIZ(int i, int i2) {
        Fragment fragmentLJJLL;
        View viewO;
        LinearLayout linearLayout;
        Boolean bool;
        SelectInfo selectInfo;
        List<RenderLine> renderInfo;
        if (i2 != 0 && LJJLL() != null) {
            Fragment fragmentLJJLL2 = LJJLL();
            if ((fragmentLJJLL2 != null && fragmentLJJLL2.isDetached()) || (fragmentLJJLL = LJJLL()) == null || fragmentLJJLL.getActivity() == null) {
                return;
            }
            Fragment fragmentLJJLL3 = LJJLL();
            if ((fragmentLJJLL3 != null && (selectInfo = C1187770guC.LIZIZ(fragmentLJJLL3).a) != null && (renderInfo = selectInfo.getRenderInfo()) != null && renderInfo.size() == 1) || (viewO = o()) == null || (linearLayout = this.l) == null) {
                return;
            }
            float f = 0.0f;
            if (getCardLocationHelper().getCardTop() > getCardLocationHelper().getContainerTop()) {
                SelectStatusViewModel selectStatusViewModel = this.k;
                if (selectStatusViewModel == null || selectStatusViewModel.i) {
                    C0YN2.LJIIJ(this.l, 16, true, true, false, false);
                }
                SelectStatusViewModel selectStatusViewModel2 = this.k;
                if (selectStatusViewModel2 != null) {
                    selectStatusViewModel2.i = false;
                }
                if (linearLayout.getTranslationY() < 0.0f) {
                    linearLayout.setTranslationY(0.0f);
                    return;
                }
                return;
            }
            SelectStatusViewModel selectStatusViewModel3 = this.k;
            if (selectStatusViewModel3 == null || !selectStatusViewModel3.i) {
                C0YN2.LJIIJ(this.l, 0, true, true, true, true);
            }
            SelectStatusViewModel selectStatusViewModel4 = this.k;
            if (selectStatusViewModel4 != null) {
                selectStatusViewModel4.i = true;
            }
            float translationY = linearLayout.getTranslationY() - i2;
            if (translationY > 0.0f) {
                translationY = 0.0f;
            }
            if (translationY < (-viewO.getHeight())) {
                translationY = -viewO.getHeight();
            }
            Object objLJFF = getContext().LJFF("NeedCorner");
            if ((objLJFF instanceof Boolean) && (bool = (Boolean) objLJFF) != null && !bool.booleanValue()) {
                C0YN2.LJIIJ(this.l, 0, true, true, true, true);
            } else {
                f = translationY;
            }
            linearLayout.setTranslationY(f);
        }
    }
}
