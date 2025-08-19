package X;

import Y.AObjectS173S0100000_36;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import com.ss.android.ugc.aweme.sticker.view.internal.main.AbstractStickerTabListView$createNewTabs$1$tabView$1;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.StickerCategoryPagerView;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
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

/* renamed from: X.0xWD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1826380xWD<TabView> implements InterfaceC1826660xWf {
    public final TabLayout a;
    public final FragmentActivity b;
    public final LifecycleOwner c;
    public final C1826370xWC d;
    public final C0RS8 e;
    public final C0RSW f;
    public final InterfaceC700250RSa g;
    public final InterfaceC1825350xUY<TabView, ?> h;
    public final PublishSubject<Pair<EffectCategoryModel, Integer>> i;
    public final BehaviorSubject<Pair<EffectCategoryModel, Integer>> j;
    public final List<EffectCategoryModel> k;

    public abstract View LIZIZ(FragmentActivity fragmentActivity, EffectCategoryModel effectCategoryModel, int i, Function2<? super EffectCategoryModel, ? super Integer, Unit> function2);

    @Override // X.C0RS6
    public final Observable<Integer> LLLLZI() {
        return this.e.LLLLZI();
    }

    public final Observable<Pair<EffectCategoryModel, Integer>> LIZJ() {
        Observable<Pair<EffectCategoryModel, Integer>> observableHide = this.j.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    public final Observable<Pair<EffectCategoryModel, Integer>> LIZLLL() {
        Observable<Pair<EffectCategoryModel, Integer>> observableHide = this.i.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.C0RS7
    public final void LIZ(List<? extends EffectCategoryModel> list) {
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
            View viewLIZIZ = LIZIZ(this.b, (EffectCategoryModel) obj, i, new AbstractStickerTabListView$createNewTabs$1$tabView$1(this));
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

    @Override // X.C0RS8
    public final void Q0(int i, boolean z) {
        this.e.Q0(i, z);
    }

    @Override // X.C0RS6
    public final void l(int i, boolean z) {
        this.e.l(0, z);
    }

    public AbstractC1826380xWD(StyleTabLayout tabLayout, FragmentActivity activity, LifecycleOwner lifecycleOwner, C1826370xWC stickerViewConfigure, StickerCategoryPagerView categoryListView, C0RSW requiredDependency, InterfaceC700250RSa listViewModel, InterfaceC1825350xUY customCategoryProvider) {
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
        PublishSubject<Pair<EffectCategoryModel, Integer>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.i = publishSubjectCreate;
        BehaviorSubject<Pair<EffectCategoryModel, Integer>> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.j = behaviorSubjectCreate;
        this.k = new ArrayList();
        InterfaceC744600T2p interfaceC744600T2p = new InterfaceC744600T2p(this) { // from class: X.0xWG
            public final /* synthetic */ AbstractC1826380xWD<Object> LIZ;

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
                EffectCategoryModel effectCategoryModel = (EffectCategoryModel) ((ArrayList) this.LIZ.k).get(i);
                if (effectCategoryModel.getKey() != null && Intrinsics.areEqual(this.LIZ.g.Ef().getValue(), Boolean.TRUE)) {
                    this.LIZ.f.LJ.updateTag(effectCategoryModel, C1370210leS.LIZ);
                    String name = effectCategoryModel.getName();
                    this.LIZ.j.onNext(TuplesKt.to(effectCategoryModel, Integer.valueOf(i)));
                    this.LIZ.f.LIZJ.mobTabClick(effectCategoryModel.getKey(), name);
                }
            }
        };
        tabLayout.getClass();
        tabLayout.a = interfaceC744600T2p;
        categoryListView.LLLLL(new C2235351CUg(this.a));
        listViewModel.getCategoryList().observe(lifecycleOwner, new AObjectS173S0100000_36(this, 92));
        tabLayout.setOnTabClickListener(new InterfaceC1367340lZp() { // from class: X.0xWa
            @Override // X.InterfaceC1367340lZp
            public final void LIZ(C1374850llw c1374850llw) {
            }
        });
        C2314321Fbf.LIZIZ.LJ().LIZ();
        listViewModel.g3();
    }
}
