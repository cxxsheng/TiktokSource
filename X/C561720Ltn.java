package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.presenter.InsertParam;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.listener.InsertResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.search.feed.ISearchInnerReRankModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ltn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C561720Ltn extends C1351240l9r {
    public ViewGroup T;
    public VerticalViewPager U;
    public AbstractC1023460cdB<?, ?> V;
    public final C561700Ltl W = new InterfaceC21624819dL() { // from class: X.0Ltl
        @Override // X.InterfaceC21624819dL
        public final void LIZ(Float f, Float f2, Integer num) {
            ISearchInnerReRankModel iSearchInnerReRankModel;
            if (this.LIZ.IV() == 0 && num != null && num.intValue() == 2) {
                VerticalViewPager verticalViewPager = this.LIZ.U;
                Integer numValueOf = null;
                if (verticalViewPager != null) {
                    numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(verticalViewPager));
                }
                if (C0G0D.LJI(numValueOf) > 5) {
                    Object obj = this.LIZ.V;
                    if ((obj instanceof ISearchInnerReRankModel) && (iSearchInnerReRankModel = (ISearchInnerReRankModel) obj) != null) {
                        iSearchInnerReRankModel.LIZIZ();
                    }
                    VerticalViewPager verticalViewPager2 = this.LIZ.U;
                    if (verticalViewPager2 != null) {
                        verticalViewPager2.LJJIJIIJIL(this);
                    }
                }
            }
        }
    };

    /* renamed from: X, reason: collision with root package name */
    public final C561710Ltm f1660X = new C1979607iR() { // from class: X.0Ltm
        @Override // X.C1979607iR, X.InterfaceC2287261EXx
        public final void onCurrentPageDataChanged() {
            int currentItem;
            ISearchInnerReRankModel iSearchInnerReRankModel;
            VerticalViewPager verticalViewPager = this.a.U;
            if (verticalViewPager != null) {
                currentItem = verticalViewPager.getCurrentItem();
            } else {
                currentItem = -1;
            }
            Object obj = this.a.V;
            Integer numValueOf = null;
            if (obj instanceof ISearchInnerReRankModel) {
                iSearchInnerReRankModel = (ISearchInnerReRankModel) obj;
            } else {
                iSearchInnerReRankModel = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[onCurrentPageDataChanged] currentItem:");
            sb.append(currentItem);
            sb.append(" reRankModel:");
            if (iSearchInnerReRankModel != null) {
                numValueOf = Integer.valueOf(iSearchInnerReRankModel.hashCode());
            }
            sb.append(numValueOf);
            StringBuilderCache.release(sb);
            if (iSearchInnerReRankModel != null) {
                iSearchInnerReRankModel.onCurrentPageDataChanged(currentItem);
            }
        }
    };

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/rerank/SearchInnerReRankDetailFragment";
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchInnerReRankDetailFragment";
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        VerticalViewPager verticalViewPager = this.U;
        if (verticalViewPager != null) {
            verticalViewPager.LJJIJIIJIL(this.W);
        }
        VerticalViewPager verticalViewPager2 = this.U;
        if (verticalViewPager2 != null) {
            verticalViewPager2.LJJIJIL(this.f1660X);
        }
        super.onDestroyView();
    }

    @Override // X.C1351240l9r, X.InterfaceC21013084y
    public final void LLZZLLIL(InsertParam<Aweme> insertParam) {
        hW(insertParam);
    }

    @Override // X.C1351240l9r, X.InterfaceC21013084y
    public final InsertResult Ja(InsertParam<Aweme> insertParam) {
        return hW(insertParam);
    }

    @Override // X.C1351240l9r
    public final InterfaceC1351250l9s zV(AbstractC1023460cdB<?, ?> abstractC1023460cdB) {
        this.V = abstractC1023460cdB;
        return C1IUN.LIZJ.LLLIIIIL(abstractC1023460cdB);
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() == null) {
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("isInnerReRank", true);
            setArguments(bundle2);
        } else {
            Bundle arguments = getArguments();
            if (arguments == null) {
                return;
            }
            arguments.putBoolean("isInnerReRank", true);
        }
    }

    public final InsertResult hW(InsertParam<Aweme> insertParam) {
        List<Aweme> arrayList;
        List<Aweme> arrayList2;
        C0LMX c0lmx;
        ISearchInnerReRankModel iSearchInnerReRankModel;
        C0LMX c0lmx2;
        InsertResult insertResult = new InsertResult();
        insertResult.LIZ = 1;
        int i = insertParam.position;
        List<Aweme> list = insertParam.toInsertList;
        if (list == null || list.isEmpty()) {
            return insertResult;
        }
        Object obj = this.V;
        if (!(obj instanceof C0LMX) || (c0lmx2 = (C0LMX) obj) == null || (arrayList = c0lmx2.getAwemeList()) == null) {
            arrayList = new ArrayList<>();
        }
        if (i >= 0 && i <= arrayList.size()) {
            Object obj2 = this.V;
            if ((obj2 instanceof ISearchInnerReRankModel) && (iSearchInnerReRankModel = (ISearchInnerReRankModel) obj2) != null) {
                iSearchInnerReRankModel.insertECSearchAlienCard(insertParam);
            }
            Object obj3 = this.V;
            if (!(obj3 instanceof C0LMX) || (c0lmx = (C0LMX) obj3) == null || (arrayList2 = c0lmx.getAwemeList()) == null) {
                arrayList2 = new ArrayList<>();
            }
            if (this.u.onItemInsertedNew(new C21012084x<>(insertParam, arrayList2))) {
                insertResult.LIZ = 0;
            }
        }
        return insertResult;
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (NewHubbleHomePageSearchPlan.LIZ()) {
            this.V = C562600LvD.LIZ;
        }
        super.onViewCreated(view, bundle);
        this.u.setInsertItemListener(this);
    }

    @Override // X.C1351240l9r, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        Intrinsics.checkNotNull(viewOnCreateView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewOnCreateView;
        this.T = viewGroup2;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            viewGroup2 = null;
        }
        VerticalViewPager verticalViewPager = (VerticalViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.viewpager);
        this.U = verticalViewPager;
        if (verticalViewPager != null) {
            verticalViewPager.LJIIIIZZ(this.W);
        }
        VerticalViewPager verticalViewPager2 = this.U;
        if (verticalViewPager2 != null) {
            verticalViewPager2.LJIIIZ(this.f1660X);
        }
        ViewGroup viewGroup3 = this.T;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            return null;
        }
        return viewGroup3;
    }
}
