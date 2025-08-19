package X;

import Y.ACListenerS33S0200000_20;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS157S0100000_19;
import Y.AObjectS179S0100000_42;
import Y.AObjectS184S0100000_49;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.widget.NoneSymmetryDecoration;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.model.VisualSearchParam;
import com.bytedance.android.shopping.visualsearch.VisualSearchResultFragmentViewModel;
import com.bytedance.android.shopping.visualsearch.view.module.VisualSearchProductItemModule;
import com.bytedance.common.utility.UIUtils;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.ArrayList;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.1E3I, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E3I extends QFragmentPresenter {
    public VisualSearchResultFragmentViewModel a;
    public C2271981DpZ b;
    public C1E3D c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1E3I(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public final void LLJJL(int i) {
        getQuery().find(R.id.hn__res_0x7f0a3580).visibility(i);
        getQuery().find(R.id.hnu).visibility(i);
    }

    public final void LLJL(int i) {
        getQuery().find(R.id.mex).visibility(i);
        getQuery().find(R.id.px1).visibility(i);
        getQuery().find(R.id.mez).visibility(i);
        getQuery().find(R.id.px1).visibility(i);
        getQuery().find(R.id.mey).visibility(i);
    }

    /* JADX WARN: Type inference failed for: r1v22, types: [X.1E3D] */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        String str;
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.Behavior behavior;
        BottomSheetBehavior bottomSheetBehavior;
        View view;
        CoordinatorLayout.LayoutParams layoutParams2;
        View view2;
        List<String> urlList;
        if (qModel instanceof C20628715h4) {
            C20628715h4 c20628715h4 = (C20628715h4) qModel;
            if (c20628715h4.a != null) {
                this.a = (VisualSearchResultFragmentViewModel) getQContext().vmOfFragment(VisualSearchResultFragmentViewModel.class);
                this.b = (C2271981DpZ) getQContext().vmOfFragment(C2271981DpZ.class);
                VisualSearchResultFragmentViewModel visualSearchResultFragmentViewModel = this.a;
                VisualSearchResultFragmentViewModel visualSearchResultFragmentViewModel2 = null;
                if (visualSearchResultFragmentViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    visualSearchResultFragmentViewModel = null;
                }
                VisualSearchParam param = c20628715h4.a;
                visualSearchResultFragmentViewModel.getClass();
                Intrinsics.checkNotNullParameter(param, "param");
                ECUrlModel imageUrl = param.getImageUrl();
                if (imageUrl != null && (urlList = imageUrl.getUrlList()) != null) {
                    str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
                } else {
                    str = null;
                }
                visualSearchResultFragmentViewModel.e = str;
                visualSearchResultFragmentViewModel.f = param.getClickTimestamp();
                QLiveData<List<C1E39>> qLiveData = visualSearchResultFragmentViewModel.j;
                ArrayList arrayList = new ArrayList();
                IntRange intRange = new IntRange(0, 3);
                int first = intRange.getFirst();
                int last = intRange.getLast();
                if (first <= last) {
                    while (true) {
                        arrayList.add(C1E3A.a);
                        if (first == last) {
                            break;
                        } else {
                            first++;
                        }
                    }
                }
                qLiveData.setValue(arrayList);
                visualSearchResultFragmentViewModel.f7290m.setValue(param.getItemId());
                visualSearchResultFragmentViewModel.g = param.getLogData();
                visualSearchResultFragmentViewModel.d = param.getSearchType();
                C2271981DpZ c2271981DpZ = this.b;
                if (c2271981DpZ == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("eventViewModel");
                    c2271981DpZ = null;
                }
                VisualSearchParam param2 = c20628715h4.a;
                c2271981DpZ.getClass();
                Intrinsics.checkNotNullParameter(param2, "param");
                c2271981DpZ.d = param2.getLogData();
                c2271981DpZ.initEventContext(TuplesKt.to("ecom_entrance_form", "visual_search_result"), TuplesKt.to("vs_group_id", param2.getLogData().getGroupId()), TuplesKt.to("source_page", param2.getLogData().getEnterFrom()), TuplesKt.to("vs_session_id", param2.getLogData().getSessionId()));
                VisualSearchResultFragmentViewModel visualSearchResultFragmentViewModel3 = this.a;
                if (visualSearchResultFragmentViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    visualSearchResultFragmentViewModel3 = null;
                }
                visualSearchResultFragmentViewModel3.Yk1();
                final VisualSearchResultFragmentViewModel visualSearchResultFragmentViewModel4 = this.a;
                if (visualSearchResultFragmentViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    visualSearchResultFragmentViewModel4 = null;
                }
                final C2271981DpZ c2271981DpZ2 = (C2271981DpZ) getQContext().vmOfFragment(C2271981DpZ.class);
                Context context = getQContext().context();
                int screenHeight = (int) ((UIUtils.getScreenHeight(context) - UIUtils.getStatusBarHeight(context)) * 0.75f);
                View view3 = getQuery().find(R.id.root_layout).view();
                ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                layoutParams3.height = screenHeight;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams3);
                Object parent = getView().getParent();
                if ((parent instanceof View) && (view2 = (View) parent) != null) {
                    layoutParams = view2.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
                    behavior = layoutParams2.getBehavior();
                } else {
                    behavior = null;
                }
                if (behavior instanceof BottomSheetBehavior) {
                    bottomSheetBehavior = (BottomSheetBehavior) behavior;
                } else {
                    bottomSheetBehavior = null;
                }
                Object parent2 = getView().getParent();
                if ((parent2 instanceof View) && (view = (View) parent2) != null) {
                    view.setBackgroundColor(0);
                }
                if (bottomSheetBehavior != null) {
                    bottomSheetBehavior.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0WE6
                        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                        public final void onSlide(View p0, float f) {
                            Intrinsics.checkNotNullParameter(p0, "p0");
                        }

                        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                        public final void onStateChanged(View bottomSheet, int i) {
                            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                            if (i == 5) {
                                visualSearchResultFragmentViewModel4.n.setValue(new C0WE7<>(Unit.INSTANCE));
                                c2271981DpZ2.Yk1("slide_down");
                            }
                        }
                    });
                }
                SimpleDraweeView simpleDraweeView = (SimpleDraweeView) getQuery().find(R.id.kj2).view();
                GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(simpleDraweeView.getResources());
                genericDraweeHierarchyBuilder.setRoundingParams(RoundingParams.fromCornersRadius(UIUtils.dip2Px(getQContext().context(), 16.0f)));
                genericDraweeHierarchyBuilder.setPlaceholderImage(R.drawable.__res_0x7f085ab9);
                genericDraweeHierarchyBuilder.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                simpleDraweeView.setHierarchy(genericDraweeHierarchyBuilder.build());
                simpleDraweeView.setActualImageResource(R.drawable.__res_0x7f085ab9);
                this.c = new ListAdapter<C1E39, RecyclerView.ViewHolder>(getFragment()) { // from class: X.1E3D
                    public final Fragment b;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(new DiffUtil.ItemCallback<C1E39>() { // from class: X.1E3C
                            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                            public final boolean areItemsTheSame(C1E39 p0, C1E39 p1) {
                                Intrinsics.checkNotNullParameter(p0, "p0");
                                Intrinsics.checkNotNullParameter(p1, "p1");
                                return Intrinsics.areEqual(p0, p1);
                            }

                            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                            public final boolean areContentsTheSame(C1E39 c1e39, C1E39 c1e392) {
                                C1E39 p0 = c1e39;
                                C1E39 p1 = c1e392;
                                Intrinsics.checkNotNullParameter(p0, "p0");
                                Intrinsics.checkNotNullParameter(p1, "p1");
                                if ((p0 instanceof C1E38) && (p1 instanceof C1E38)) {
                                    return Intrinsics.areEqual(((C1E38) p0).a.LJ(), ((C1E38) p1).a.LJ());
                                }
                                if ((p0 instanceof C1E3A) && (p1 instanceof C1E3A)) {
                                    return true;
                                }
                                return false;
                            }
                        });
                        Intrinsics.checkNotNullParameter(fragment, "fragment");
                        this.b = fragment;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final int getItemViewType(int i) {
                        return getItem(i).modelType();
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        C1E39 item = getItem(i);
                        if ((holder instanceof C1E3F) && (item instanceof C1E38)) {
                            C1E3F c1e3f = (C1E3F) holder;
                            c1e3f.getClass();
                            Intrinsics.checkNotNullParameter(item, "item");
                            c1e3f.a.bind(VisualSearchProductItemModule.class, item);
                        }
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent3, int i) {
                        Intrinsics.checkNotNullParameter(parent3, "parent");
                        if (i != 100) {
                            if (i != 101) {
                                int i2 = C1E3G.a;
                                return C1E3E.LIZ(parent3);
                            }
                            int i3 = C1E3F.b;
                            Fragment fragment = this.b;
                            Intrinsics.checkNotNullParameter(fragment, "fragment");
                            QUIManager qUIManager = new QUIManager();
                            VisualSearchProductItemModule visualSearchProductItemModule = new VisualSearchProductItemModule();
                            Context context2 = parent3.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            qUIManager.init(visualSearchProductItemModule, context2, fragment);
                            return new C1E3F(qUIManager, qUIManager.rootView());
                        }
                        int i4 = C1E3G.a;
                        return C1E3E.LIZ(parent3);
                    }
                };
                RecyclerView recyclerView = (RecyclerView) getQuery().find(R.id.qmu).view();
                recyclerView.addItemDecoration(new NoneSymmetryDecoration(getQContext().context(), 2.0f, 2.0f, 2.0f, 2.0f, AFLambdaS356S0000000_4.get$arr$(123)));
                recyclerView.setHasFixedSize(true);
                recyclerView.setLayoutManager(new StaggeredGridLayoutManager(2, 1));
                C1E3D c1e3d = this.c;
                if (c1e3d == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("productsAdapter");
                    c1e3d = null;
                }
                recyclerView.setAdapter(c1e3d);
                getQuery().find(R.id.mey).clickListener(new ACListenerS40S0100000_2(visualSearchResultFragmentViewModel4, 4668));
                getQuery().find(R.id.dwa).clickListener(new ACListenerS33S0200000_20(c2271981DpZ2, visualSearchResultFragmentViewModel4, 93));
                getQuery().find(R.id.cya).clickListener(new ACListenerS33S0200000_20(c2271981DpZ2, visualSearchResultFragmentViewModel4, 94));
                VisualSearchResultFragmentViewModel visualSearchResultFragmentViewModel5 = this.a;
                if (visualSearchResultFragmentViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    visualSearchResultFragmentViewModel2 = visualSearchResultFragmentViewModel5;
                }
                visualSearchResultFragmentViewModel2.h.observe(getQContext().lifecycleOwner(), new AObjectS179S0100000_42(this, 163));
                visualSearchResultFragmentViewModel2.i.observe(getQContext().lifecycleOwner(), new AObjectS157S0100000_19(this, 115));
                visualSearchResultFragmentViewModel2.l.observe(getQContext().lifecycleOwner(), new AObjectS157S0100000_19(this, 116));
                visualSearchResultFragmentViewModel2.j.observe(getQContext().lifecycleOwner(), new AObjectS184S0100000_49(this, 34));
                visualSearchResultFragmentViewModel2.k.observe(getQContext().lifecycleOwner(), new AObjectS157S0100000_19(this, 117));
            }
        }
    }
}
