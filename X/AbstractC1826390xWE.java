package X;

import Y.AObjectS173S0100000_36;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Required;
import com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericEffectCategoryViewProvider;
import com.ss.android.ugc.aweme.sticker.generic.view.internal.AbstractGenericEffectTabListView$createNewTabs$1$tabView$1;
import com.ss.android.ugc.aweme.sticker.generic.view.internal.viewmodel.IGenericEffectCategoryListViewModel;
import com.ss.android.ugc.aweme.sticker.generic.view.page.GenericEffectCategoryPagerView;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xWE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1826390xWE<TabView> implements InterfaceC1826670xWg {
    public final TabLayout a;
    public final FragmentActivity b;
    public final LifecycleOwner c;
    public final C1826370xWC d;
    public final InterfaceC1826540xWT e;
    public final GenericEffectDependency$Required f;
    public final IGenericEffectCategoryListViewModel g;
    public final IGenericEffectCategoryViewProvider<TabView, ?> h;
    public final PublishSubject<Pair<GenericEffectCategoryModel, Integer>> i;
    public final BehaviorSubject<Pair<GenericEffectCategoryModel, Integer>> j;
    public final List<GenericEffectCategoryModel> k;

    public abstract View LIZIZ(FragmentActivity fragmentActivity, GenericEffectCategoryModel genericEffectCategoryModel, int i, Function2<? super GenericEffectCategoryModel, ? super Integer, Unit> function2);

    @Override // X.InterfaceC1826250xW0
    public final Observable<Integer> LLLLZI() {
        return this.e.LLLLZI();
    }

    @Override // X.InterfaceC1826540xWT
    public final RecyclerView xO() {
        return this.e.xO();
    }

    public final Observable<Pair<GenericEffectCategoryModel, Integer>> LIZJ() {
        Observable<Pair<GenericEffectCategoryModel, Integer>> observableHide = this.j.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    public final Observable<Pair<GenericEffectCategoryModel, Integer>> LIZLLL() {
        Observable<Pair<GenericEffectCategoryModel, Integer>> observableHide = this.i.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC1826550xWU
    public final void LIZ(List<? extends GenericEffectCategoryModel> list) {
        C1374850llw tabAt;
        Intrinsics.checkNotNullParameter(list, "list");
        this.e.LIZ(list);
        ((ArrayList) this.k).clear();
        ((ArrayList) this.k).addAll(list);
        if (this.d.LJIIJ) {
            C1363740lU1.LIZIZ(this.a, list.size());
        }
        boolean z = !Intrinsics.areEqual(this.g.Ef().getValue(), Boolean.TRUE);
        this.a.removeAllTabs();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View viewLIZIZ = LIZIZ(this.b, (GenericEffectCategoryModel) obj, i, new AbstractGenericEffectTabListView$createNewTabs$1$tabView$1(this));
            TabLayout tabLayout = this.a;
            C1374850llw c1374850llwNewTab = tabLayout.newTab();
            c1374850llwNewTab.LJFF = false;
            c1374850llwNewTab.LJ = viewLIZIZ;
            c1374850llwNewTab.LIZJ();
            tabLayout.addTab(c1374850llwNewTab, false);
            i = i2;
        }
        if (!z && (tabAt = this.a.getTabAt(this.g.Oa())) != null) {
            tabAt.LIZIZ();
        }
    }

    @Override // X.InterfaceC1826540xWT
    public final void Q0(int i, boolean z) {
        this.e.Q0(i, true);
    }

    @Override // X.InterfaceC1826250xW0
    public final void l(int i, boolean z) {
        this.e.l(i, false);
    }

    @Override // X.InterfaceC1826250xW0
    public final void ca(GenericEffectPanelModel target, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.e.ca(target, i);
    }

    @Override // X.InterfaceC1826540xWT
    public final void pA(GenericEffectCategoryModel genericEffectCategoryModel, boolean z) {
        if (genericEffectCategoryModel == null) {
            this.a.unSelectTab();
        }
        this.e.pA(genericEffectCategoryModel, z);
    }

    @Override // X.InterfaceC1826250xW0
    public final void KM(GenericEffectPanelModel targetEffect, GenericEffectCategoryModel targetCategory) {
        Intrinsics.checkNotNullParameter(targetEffect, "targetEffect");
        Intrinsics.checkNotNullParameter(targetCategory, "targetCategory");
        this.e.pA(targetCategory, true);
        ca(targetEffect, 0);
    }

    public AbstractC1826390xWE(StyleTabLayout tabLayout, FragmentActivity activity, LifecycleOwner lifecycleOwner, C1826370xWC stickerViewConfigure, GenericEffectCategoryPagerView categoryListView, GenericEffectDependency$Required requiredDependency, IGenericEffectCategoryListViewModel listViewModel, IGenericEffectCategoryViewProvider customCategoryProvider) {
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(stickerViewConfigure, "stickerViewConfigure");
        Intrinsics.checkNotNullParameter(categoryListView, "categoryListView");
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(listViewModel, "listViewModel");
        Intrinsics.checkNotNullParameter(customCategoryProvider, "customCategoryProvider");
        this.a = tabLayout;
        this.b = activity;
        this.c = lifecycleOwner;
        this.d = stickerViewConfigure;
        this.e = categoryListView;
        this.f = requiredDependency;
        this.g = listViewModel;
        this.h = customCategoryProvider;
        PublishSubject<Pair<GenericEffectCategoryModel, Integer>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.i = publishSubjectCreate;
        BehaviorSubject<Pair<GenericEffectCategoryModel, Integer>> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.j = behaviorSubjectCreate;
        this.k = new ArrayList();
        InterfaceC744600T2p interfaceC744600T2p = new InterfaceC744600T2p(this) { // from class: X.0xWF
            public final /* synthetic */ AbstractC1826390xWE<Object> LIZ;

            @Override // X.InterfaceC744600T2p
            public final void LIZIZ(C1374850llw c1374850llw) {
            }

            @Override // X.InterfaceC744600T2p
            public final void LIZJ(C1374850llw c1374850llw) {
            }

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC744600T2p
            public final void LIZ(C1374850llw tab, boolean z) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                C1361210lPw.LIZ(tab, false);
                int i = tab.LIZLLL;
                GenericEffectCategoryModel genericEffectCategoryModel = (GenericEffectCategoryModel) ((ArrayList) this.LIZ.k).get(i);
                Long id = genericEffectCategoryModel.getId();
                if (id != null) {
                    id.longValue();
                    if (Intrinsics.areEqual(this.LIZ.g.Ef().getValue(), Boolean.TRUE)) {
                        String name = genericEffectCategoryModel.getName();
                        this.LIZ.j.onNext(TuplesKt.to(genericEffectCategoryModel, Integer.valueOf(i)));
                        Long id2 = genericEffectCategoryModel.getId();
                        if (id2 != null) {
                            this.LIZ.f.LIZJ.mobTabClick(String.valueOf(id2.longValue()), name);
                        }
                    }
                }
            }
        };
        tabLayout.getClass();
        tabLayout.a = interfaceC744600T2p;
        categoryListView.LLLLL(new C2235351CUg(this.a));
        listViewModel.getCategoryList().observe(lifecycleOwner, new AObjectS173S0100000_36(this, 126));
        tabLayout.setOnTabClickListener(new InterfaceC1367340lZp() { // from class: X.0xWb
            @Override // X.InterfaceC1367340lZp
            public final void LIZ(C1374850llw c1374850llw) {
            }
        });
        listViewModel.g3();
    }
}
