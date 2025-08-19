package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS4S0300000_2;
import Y.AConsumerS116S0100000_29;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.FilterState;
import com.ss.android.ugc.aweme.filter.view.internal.main.IFilterListViewSelectionViewModel;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.tools.utils.UIUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.subjects.PublishSubject;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lZj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1367280lZj implements InterfaceC1367450la0 {
    public final InterfaceC1367300lZl LIZ;
    public final TabLayout LIZIZ;
    public final InterfaceC1366800lYx LIZJ;
    public final Map<EffectCategoryResponse, List<FilterBean>> LIZLLL;
    public final Map<Object, View> LJ;
    public boolean LJFF;
    public final PublishSubject LJI;
    public final PublishSubject LJII;

    @Override // X.InterfaceC1367450la0
    public final TabLayout LJI() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1367300lZl
    public final Observable<FilterBean> LJII() {
        return this.LIZ.LJII();
    }

    @Override // X.InterfaceC1367300lZl
    public final Observable<C0D8K<C1359830lNi>> LJJI() {
        return this.LIZ.LJJI();
    }

    @Override // X.InterfaceC1367300lZl
    public final Observable<FilterBean> LJJIIJ() {
        return this.LIZ.LJJIIJ();
    }

    @Override // X.InterfaceC1367300lZl
    public final FilterBean getSelected() {
        return this.LIZ.getSelected();
    }

    @Override // X.InterfaceC1367300lZl
    public final void LIZ() {
        this.LIZ.LIZ();
        this.LIZIZ.scrollTo(0, 0);
    }

    @Override // X.InterfaceC1367450la0
    public final Observable<EffectCategoryResponse> LJ() {
        Observable observableHide = this.LJI.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC1367450la0
    public final Observable<Object> LJJII() {
        Observable<T> observableHide = this.LJII.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC1367450la0
    public final void LJIL(boolean z) {
        this.LJFF = z;
    }

    @Override // X.InterfaceC1367300lZl
    public final void LJIIIIZZ(FilterBean filterBean) {
        this.LIZ.LJIIIIZZ(filterBean);
    }

    @Override // X.InterfaceC1367300lZl
    public final void LJIIL(FilterBean filterBean) {
        this.LIZ.LJIIL(filterBean);
    }

    @Override // X.InterfaceC1367300lZl
    public final void LJIILL(Function2<? super FilterBean, ? super FilterState, Unit> function2) {
        this.LIZ.LJIILL(function2);
    }

    @Override // X.InterfaceC1367320lZn
    public final void LJIILIIL(Map<EffectCategoryResponse, ? extends List<? extends FilterBean>> filterList) {
        Intrinsics.checkNotNullParameter(filterList, "filterList");
        ((LinkedHashMap) this.LIZLLL).clear();
        this.LIZLLL.putAll(filterList);
        LJJIIZI(CollectionsKt___CollectionsKt.toList(((LinkedHashMap) this.LIZLLL).keySet()));
        this.LIZ.LJIILIIL(this.LIZLLL);
        FilterBean selected = getSelected();
        if (selected != null) {
            LJIIL(selected);
            LJJIII(selected);
        } else {
            LJJ(null, false, true);
        }
    }

    @Override // X.InterfaceC1367450la0
    public final void LJJIII(FilterBean filterBean) {
        EffectCategoryResponse effectCategoryResponse;
        Object next;
        Intrinsics.checkNotNullParameter(filterBean, "filterBean");
        Iterator it = ((LinkedHashMap) this.LIZLLL).entrySet().iterator();
        while (true) {
            effectCategoryResponse = null;
            if (it.hasNext()) {
                next = it.next();
                Iterator it2 = ((Iterable) ((Map.Entry) next).getValue()).iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Object next2 = it2.next();
                        if (Intrinsics.areEqual(filterBean, next2)) {
                            if (next2 != null) {
                                break;
                            }
                        }
                    }
                }
            } else {
                next = null;
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null) {
            effectCategoryResponse = (EffectCategoryResponse) entry.getKey();
        }
        LJJ(effectCategoryResponse, false, true);
    }

    public void LJJIIZI(List<? extends EffectCategoryResponse> tabDataList) {
        Intrinsics.checkNotNullParameter(tabDataList, "tabDataList");
        this.LIZIZ.removeAllTabs();
        for (EffectCategoryResponse effectCategoryResponse : tabDataList) {
            Context context = this.LIZIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1369710lde c1369710ldeLJJIIZ = LJJIIZ(context, effectCategoryResponse);
            C1374850llw c1374850llwNewTab = this.LIZIZ.newTab();
            c1374850llwNewTab.LJ = c1369710ldeLJJIIZ;
            c1374850llwNewTab.LIZJ();
            this.LIZIZ.addTab(c1374850llwNewTab, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1369710ldeLJJIIZ, new ACListenerS16S0200000_2(this, effectCategoryResponse, 562));
        }
        for (Map.Entry entry : ((LinkedHashMap) this.LJ).entrySet()) {
            LJJIIJZLJL((View) entry.getValue(), entry.getKey());
        }
    }

    @Override // X.InterfaceC1367300lZl
    public final void LIZIZ(FilterBean filterBean, IFilterListViewSelectionViewModel.FilterSelectReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZ.LIZIZ(filterBean, reason);
    }

    @Override // X.InterfaceC1367300lZl
    public final void LJIIIZ(FilterBean data, FilterState state) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ.LJIIIZ(data, state);
    }

    @Override // X.InterfaceC1367450la0
    public final void LJIJI(View view, Object token) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(token, "token");
        this.LJ.put(token, view);
        LJJIIJZLJL(view, token);
    }

    public final void LJJIIJZLJL(View view, Object obj) {
        C1374850llw c1374850llwNewTab = this.LIZIZ.newTab();
        c1374850llwNewTab.LJ = view;
        c1374850llwNewTab.LIZJ();
        Object parent = view.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) parent, new ACListenerS4S0300000_2(this, view, obj, 93));
        this.LIZIZ.addTab(c1374850llwNewTab);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0lZc] */
    public C1369710lde LJJIIZ(Context context, EffectCategoryResponse tabData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabData, "tabData");
        final C1369710lde c1369710ldeLIZ = C1369720ldf.LIZ(context);
        int iDip2Px = (int) UIUtils.dip2Px(context, 4.0f);
        c1369710ldeLIZ.setPadding(iDip2Px, 0, iDip2Px, 0);
        if (TextUtils.isEmpty(tabData.getIcon_normal_url())) {
            c1369710ldeLIZ.setText(tabData.getName());
        } else {
            String icon_normal_url = tabData.getIcon_normal_url();
            if (icon_normal_url == null) {
                icon_normal_url = "";
            }
            c1369710ldeLIZ.setImage(icon_normal_url);
        }
        InterfaceC1366800lYx interfaceC1366800lYx = this.LIZJ;
        if (interfaceC1366800lYx != 0) {
            interfaceC1366800lYx.LIZIZ(tabData, new IIsTagNeedUpdatedListener() { // from class: X.0lZc
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener
                public final void onTagNeedNotUpdate() {
                    c1369710ldeLIZ.LIZ(false);
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener
                public final void onTagNeedUpdate() {
                    c1369710ldeLIZ.LIZ(true);
                }
            });
        }
        return c1369710ldeLIZ;
    }

    @Override // X.InterfaceC1367450la0
    public final void LJJ(EffectCategoryResponse effectCategoryResponse, boolean z, boolean z2) {
        int i;
        C1374850llw tabAt;
        C1374850llw tabAt2;
        List list;
        FilterBean filterBean;
        if (effectCategoryResponse != null) {
            i = 0;
            for (Object obj : ((LinkedHashMap) this.LIZLLL).keySet()) {
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(((EffectCategoryResponse) obj).getId(), effectCategoryResponse.getId())) {
                    break;
                } else {
                    i++;
                }
            }
            i = -1;
        } else {
            i = -1;
        }
        if (z && effectCategoryResponse != null && (list = (List) ((LinkedHashMap) this.LIZLLL).get(effectCategoryResponse)) != null && (filterBean = (FilterBean) CollectionsKt___CollectionsKt.firstOrNull(list)) != null) {
            this.LIZ.LJIIIIZZ(filterBean);
        }
        if (i >= 0) {
            if (this.LIZIZ.getSelectedTabPosition() != i && (tabAt2 = this.LIZIZ.getTabAt(i)) != null) {
                tabAt2.LIZIZ();
                return;
            }
            return;
        }
        if ((this.LIZIZ.getCurSelectedTab() != null && !z2) || (tabAt = this.LIZIZ.getTabAt(0)) == null) {
            return;
        }
        tabAt.LIZIZ();
    }

    public C1367280lZj(C1359820lNh filterListView, TabLayout tabLayout, InterfaceC1366800lYx interfaceC1366800lYx) {
        Intrinsics.checkNotNullParameter(filterListView, "filterListView");
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
        this.LIZ = filterListView;
        this.LIZIZ = tabLayout;
        this.LIZJ = interfaceC1366800lYx;
        this.LIZLLL = new LinkedHashMap();
        this.LJ = new LinkedHashMap();
        this.LJFF = true;
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJI = publishSubjectCreate;
        PublishSubject publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.LJII = publishSubjectCreate2;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        Observable<FilterBean> observableLJII = filterListView.LJII();
        AConsumerS116S0100000_29 aConsumerS116S0100000_29 = new AConsumerS116S0100000_29(this, 74);
        C1632070sSo c1632070sSo = Functions.LJ;
        compositeDisposable.add(observableLJII.subscribe(aConsumerS116S0100000_29, c1632070sSo));
        compositeDisposable.add(filterListView.LJJI().subscribe(new AConsumerS116S0100000_29(this, 75), c1632070sSo));
        compositeDisposable.add(filterListView.LJJIIJZLJL().subscribe(new AConsumerS116S0100000_29(this, 76), c1632070sSo));
        tabLayout.addOnTabSelectedListener(new InterfaceC744600T2p() { // from class: X.0lZm
            @Override // X.InterfaceC744600T2p
            public final void LIZIZ(C1374850llw c1374850llw) {
            }

            @Override // X.InterfaceC744600T2p
            public final void LIZJ(C1374850llw c1374850llw) {
            }

            @Override // X.InterfaceC744600T2p
            public final void LIZ(C1374850llw tab, boolean z) {
                EffectCategoryResponse effectCategoryResponse;
                C1369710lde c1369710lde;
                Intrinsics.checkNotNullParameter(tab, "tab");
                View view = tab.LJ;
                if (view == null) {
                    return;
                }
                if ((view instanceof C1369710lde) && (c1369710lde = (C1369710lde) view) != null) {
                    c1369710lde.LIZ(false);
                }
                C1367280lZj c1367280lZj = this.LIZ;
                InterfaceC1366800lYx interfaceC1366800lYx2 = c1367280lZj.LIZJ;
                if (interfaceC1366800lYx2 != null && (effectCategoryResponse = (EffectCategoryResponse) CollectionsKt___CollectionsKt.elementAtOrNull(((LinkedHashMap) c1367280lZj.LIZLLL).keySet(), tab.LIZLLL)) != null) {
                    interfaceC1366800lYx2.LIZ(effectCategoryResponse, null);
                }
            }
        });
        tabLayout.setOnTabClickListener(new InterfaceC1367340lZp() { // from class: X.0lZo
            @Override // X.InterfaceC1367340lZp
            public final void LIZ(C1374850llw c1374850llw) {
            }
        });
    }
}
