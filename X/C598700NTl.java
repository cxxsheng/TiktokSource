package X;

import Y.AObjectS152S0100000_14;
import Y.AObjectS71S0200000_14;
import Y.ASListenerS7S0100000_14;
import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.paging.PagedList;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.monitor.RecyclerViewPerformanceMonitor;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.widget.LoadMoreStatusView;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.ec.store.search.recyclerview.WrapContentStaggeredGridLayoutManager;
import com.bytedance.android.ec.store.search.recyclerview.vo.SearchResultFooterNoticeVO;
import com.bytedance.android.ec.store.search.recyclerview.vo.SearchResultItemType;
import com.bytedance.android.shopping.store.search.module.ShopSearchProductCardModule;
import com.bytedance.android.shopping.store.search.module.ShopSearchProductFooterModule;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NTl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C598700NTl extends QFragmentPresenter {
    public C598380NSf a;
    public C0NU8 b;
    public boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a2 A[PHI: r0
      0x00a2: PHI (r0v17 java.lang.Integer) = (r0v16 java.lang.Integer), (r0v55 java.lang.Integer) binds: [B:31:0x007c, B:37:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0111 A[PHI: r0
      0x0111: PHI (r0v27 java.lang.Integer) = (r0v26 java.lang.Integer), (r0v46 java.lang.Integer) binds: [B:57:0x00eb, B:63:0x010f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJL() {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C598700NTl.LLJJL():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C598700NTl(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        this.a = (C598380NSf) getQContext().vmOfFragment(C598380NSf.class);
        LLJL(0);
        C598380NSf c598380NSf = this.a;
        if (c598380NSf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c598380NSf = null;
        }
        c598380NSf.s.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 262), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0NU8, X.0NUU, androidx.recyclerview.widget.RecyclerView$Adapter] */
    public final void LLJL(int i) {
        SimpleItemAnimator simpleItemAnimator;
        final Fragment fragment = getQContext().getFragment();
        if (fragment != null) {
            final RecyclerView recyclerView = (RecyclerView) getQuery().find(R.id.wpb).view();
            recyclerView.setLayoutManager(new WrapContentStaggeredGridLayoutManager());
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            if (itemAnimator != null) {
                itemAnimator.setAddDuration(0L);
            }
            RecyclerView.ItemAnimator itemAnimator2 = recyclerView.getItemAnimator();
            if (itemAnimator2 != null) {
                itemAnimator2.setChangeDuration(0L);
            }
            RecyclerView.ItemAnimator itemAnimator3 = recyclerView.getItemAnimator();
            if (itemAnimator3 != null) {
                itemAnimator3.setMoveDuration(0L);
            }
            RecyclerView.ItemAnimator itemAnimator4 = recyclerView.getItemAnimator();
            if (itemAnimator4 != null) {
                itemAnimator4.setRemoveDuration(0L);
            }
            RecyclerView.ItemAnimator itemAnimator5 = recyclerView.getItemAnimator();
            C598380NSf c598380NSf = null;
            if (itemAnimator5 instanceof SimpleItemAnimator) {
                simpleItemAnimator = (SimpleItemAnimator) itemAnimator5;
            } else {
                simpleItemAnimator = null;
            }
            if (simpleItemAnimator != null) {
                simpleItemAnimator.setSupportsChangeAnimations(false);
            }
            C598380NSf c598380NSf2 = this.a;
            if (c598380NSf2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c598380NSf2 = null;
            }
            final LayoutTypes value = c598380NSf2.s.getValue();
            if (value == null) {
                value = LayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE;
            }
            ?? r2 = new C0NUU<AbstractC10715040w, RecyclerView.ViewHolder>(fragment, value) { // from class: X.0NU8
                public static final C0NUF h = new DiffUtil.ItemCallback<AbstractC10715040w>() { // from class: X.0NUF
                    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                    public final boolean areContentsTheSame(AbstractC10715040w oldItemRecommended, AbstractC10715040w newItemRecommended) {
                        Intrinsics.checkNotNullParameter(oldItemRecommended, "oldItemRecommended");
                        Intrinsics.checkNotNullParameter(newItemRecommended, "newItemRecommended");
                        return Intrinsics.areEqual(oldItemRecommended, newItemRecommended);
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                    public final boolean areItemsTheSame(AbstractC10715040w oldItemRecommended, AbstractC10715040w newItemRecommended) {
                        Intrinsics.checkNotNullParameter(oldItemRecommended, "oldItemRecommended");
                        Intrinsics.checkNotNullParameter(newItemRecommended, "newItemRecommended");
                        return Intrinsics.areEqual(oldItemRecommended, newItemRecommended);
                    }
                };
                public final Fragment c;
                public final LayoutTypes d;
                public RecyclerView e;
                public boolean f;
                public int g;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final long getItemId(int i2) {
                    return i2;
                }

                @Override // X.C0NUU
                public final boolean LLLLLILLIL(int i2) {
                    if (getItemViewType(i2) == SearchResultItemType.RECOMMEND_NOTICE.getTypeValue()) {
                        return true;
                    }
                    return false;
                }

                @Override // X.C0NUU, androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onAttachedToRecyclerView(RecyclerView recyclerView2) {
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    super.onAttachedToRecyclerView(recyclerView2);
                    this.e = recyclerView2;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onDetachedFromRecyclerView(RecyclerView recyclerView2) {
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    super.onDetachedFromRecyclerView(recyclerView2);
                    this.e = null;
                }

                @Override // X.C0NUU
                public final int getBasicItemViewType(int i2) {
                    AbstractC10715040w item = getItem(i2);
                    Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.bytedance.android.ec.store.search.recyclerview.vo.BaseViewObject");
                    return item.LIZ.getTypeValue();
                }

                @Override // X.C0NUU
                public final void onBindFooterViewHolder(RecyclerView.ViewHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    if (holder instanceof C0NUE) {
                        ((C0NUE) holder).a.bind(ShopSearchProductFooterModule.class, null);
                    } else {
                        if (!(holder instanceof C0NUD)) {
                            return;
                        }
                        ((AbstractC10716040x) holder).h2(new SearchResultFooterNoticeVO());
                    }
                }

                @Override // X.C0NUU, androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
                    StaggeredGridLayoutManager.LayoutParams layoutParams;
                    StaggeredGridLayoutManager.LayoutParams layoutParams2;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    super.onViewAttachedToWindow(holder);
                    if (!(holder instanceof C10711040s) && !(holder instanceof C0NUE)) {
                        if (((holder instanceof C0NUA) || (holder instanceof C0NU9)) && this.d == LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE) {
                            ViewGroup.LayoutParams layoutParams3 = holder.itemView.getLayoutParams();
                            if ((layoutParams3 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams3) != null) {
                                layoutParams2.setFullSpan(true);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    ViewGroup.LayoutParams layoutParams4 = holder.itemView.getLayoutParams();
                    if (!(layoutParams4 instanceof StaggeredGridLayoutManager.LayoutParams) || (layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams4) == null) {
                        return;
                    }
                    layoutParams.setFullSpan(true);
                }

                @Override // X.C0NUU
                public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup parent) {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    RecyclerView recyclerView2 = this.e;
                    if (recyclerView2 != null) {
                        int i2 = C0NUE.b;
                        Fragment fragment2 = this.c;
                        Intrinsics.checkNotNull(recyclerView2);
                        Intrinsics.checkNotNullParameter(fragment2, "fragment");
                        QUIManager qUIManager = new QUIManager();
                        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
                        Context context = parent.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        View view = companion.get(context).getView(R.layout.__res_0x7f0d34cb, parent, false);
                        LoadMoreStatusView loadMoreStatusView = (LoadMoreStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zk5);
                        loadMoreStatusView.setPadding(0, DimensUtilKt.getDp(12), 0, DimensUtilKt.getDp(12));
                        if (ECAppInfoService.INSTANCE.isSaas()) {
                            Context context2 = parent.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            loadMoreStatusView.setViews(IAsyncInflater.DefaultImpls.getView$default(companion.get(context2), R.layout.__res_0x7f0d34f0, null, false, 6, null), null, null);
                        }
                        ShopSearchProductFooterModule shopSearchProductFooterModule = new ShopSearchProductFooterModule(view, recyclerView2);
                        Context context3 = parent.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        C0NO8.LIZ(qUIManager, shopSearchProductFooterModule, context3, fragment2);
                        return new C0NUE(qUIManager.rootView(), qUIManager);
                    }
                    int i3 = C0NUD.d;
                    Context context4 = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    return new C0NUD(new TextView(context4));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(h);
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    Intrinsics.checkNotNullParameter(value, "layoutType");
                    this.c = fragment;
                    this.d = value;
                    this.f = true;
                    setHasStableIds(true);
                }

                @Override // X.C0NUU
                public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i2) {
                    C0NUH c0nuh;
                    StoreV2ProductItemVO storeV2ProductItemVO;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    AbstractC10715040w item = getItem(i2);
                    if (item != null) {
                        if ((item instanceof C0NUH) && (c0nuh = (C0NUH) item) != null && (storeV2ProductItemVO = c0nuh.LIZIZ) != null) {
                            if (storeV2ProductItemVO instanceof C598300NRx) {
                                if (this.g == 0) {
                                    this.g = i2;
                                }
                                storeV2ProductItemVO.w = i2 - this.g;
                            } else {
                                storeV2ProductItemVO.w = i2;
                            }
                        }
                        ((AbstractC10716040x) holder).h2(item);
                        if (this.f) {
                            this.f = false;
                            C0E4T.LIZ(System.currentTimeMillis(), "ec_perf_duration_shop_search_result", "render_end");
                            C0E4T.LIZJ("ec_perf_duration_shop_search_result");
                        }
                    }
                }

                @Override // X.C0NUU
                public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i2) {
                    View view$default;
                    View view$default2;
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    if (i2 == SearchResultItemType.RECOMMEND_NOTICE.getTypeValue()) {
                        Context context = parent.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        return new AbstractC10716040x(context) { // from class: X.040s
                            static {
                                C357840Dtj.LIZIZ(4);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(null, new C040B(context), SearchResultItemType.RECOMMEND_NOTICE);
                                Intrinsics.checkNotNullParameter(context, "context");
                            }

                            @Override // X.AbstractC10716040x
                            public final void h2(AbstractC10715040w vo) {
                                ViewGroup.MarginLayoutParams marginLayoutParams;
                                ViewGroup.MarginLayoutParams marginLayoutParams2;
                                Intrinsics.checkNotNullParameter(vo, "vo");
                                View view = this.b;
                                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.store.search.recyclerview.holder.ShopRecommendedNoticeHolder.ShopNoticeView");
                                C040B c040b = (C040B) view;
                                C10712040t c10712040t = (C10712040t) vo;
                                boolean z = c10712040t.LIZIZ;
                                boolean z2 = c10712040t.LIZJ;
                                c040b.getClass();
                                int i3 = R.string.__res_0x7f11294a;
                                AnonymousClass0409 anonymousClass0409 = null;
                                if (z && z2) {
                                    AnonymousClass0409 anonymousClass04092 = c040b.a;
                                    if (anonymousClass04092 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("productTopBanner");
                                        anonymousClass04092 = null;
                                    }
                                    ViewGroup.LayoutParams layoutParams = anonymousClass04092.getLayoutParams();
                                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                        marginLayoutParams2.topMargin = C357840Dtj.LIZIZ(10);
                                    }
                                    ViewGroup.LayoutParams layoutParams2 = anonymousClass04092.getLayoutParams();
                                    if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                                        marginLayoutParams.bottomMargin = C357840Dtj.LIZIZ(8);
                                    }
                                    anonymousClass04092.getTextView().setTextColor(-1726605277);
                                    anonymousClass04092.getTextView().setTypeface(Typeface.DEFAULT);
                                    anonymousClass04092.getTextView().setTextSize(2, 13.0f);
                                    anonymousClass04092.getTextView().setText(R.string.__res_0x7f11294a);
                                    anonymousClass04092.getLeftImage().setImageResource(R.drawable.__res_0x7f081ac5);
                                    anonymousClass04092.getRightImage().setImageResource(R.drawable.__res_0x7f081ac5);
                                }
                                AnonymousClass0409 anonymousClass04093 = c040b.a;
                                if (anonymousClass04093 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("productTopBanner");
                                } else {
                                    anonymousClass0409 = anonymousClass04093;
                                }
                                TextView textView = anonymousClass0409.getTextView();
                                if (!z || !z2) {
                                    i3 = R.string.__res_0x7f112957;
                                }
                                textView.setText(i3);
                            }
                        };
                    }
                    SearchResultItemType searchResultItemType = SearchResultItemType.SEARCH_RESULT;
                    if (i2 == searchResultItemType.getTypeValue()) {
                        int i3 = C0NUA.c;
                        Fragment fragment2 = this.c;
                        LayoutTypes layoutType = this.d;
                        Intrinsics.checkNotNullParameter(fragment2, "fragment");
                        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
                        QUIManager qUIManager = new QUIManager();
                        if (C0NUC.LIZ[layoutType.ordinal()] == 1) {
                            ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
                            Context context2 = parent.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            view$default2 = IAsyncInflater.DefaultImpls.getView$default(companion.get(context2), R.layout.__res_0x7f0d34c5, parent, false, 4, null);
                        } else {
                            ShoppingAsyncInflater.Companion companion2 = ShoppingAsyncInflater.Companion;
                            Context context3 = parent.getContext();
                            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                            view$default2 = IAsyncInflater.DefaultImpls.getView$default(companion2.get(context3), R.layout.__res_0x7f0d34c2, parent, false, 4, null);
                        }
                        ShopSearchProductCardModule shopSearchProductCardModule = new ShopSearchProductCardModule(view$default2);
                        Context context4 = parent.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        C0NO8.LIZ(qUIManager, shopSearchProductCardModule, context4, fragment2);
                        return new C0NUA(qUIManager, qUIManager.rootView(), searchResultItemType);
                    }
                    SearchResultItemType searchResultItemType2 = SearchResultItemType.RECOMMENDED_RESULT;
                    if (i2 == searchResultItemType2.getTypeValue()) {
                        int i4 = C0NU9.c;
                        Fragment fragment3 = this.c;
                        LayoutTypes layoutType2 = this.d;
                        Intrinsics.checkNotNullParameter(fragment3, "fragment");
                        Intrinsics.checkNotNullParameter(layoutType2, "layoutType");
                        QUIManager qUIManager2 = new QUIManager();
                        if (C0NUB.LIZ[layoutType2.ordinal()] == 1) {
                            ShoppingAsyncInflater.Companion companion3 = ShoppingAsyncInflater.Companion;
                            Context context5 = parent.getContext();
                            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                            view$default = IAsyncInflater.DefaultImpls.getView$default(companion3.get(context5), R.layout.__res_0x7f0d34c5, parent, false, 4, null);
                        } else {
                            ShoppingAsyncInflater.Companion companion4 = ShoppingAsyncInflater.Companion;
                            Context context6 = parent.getContext();
                            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                            view$default = IAsyncInflater.DefaultImpls.getView$default(companion4.get(context6), R.layout.__res_0x7f0d34c2, parent, false, 4, null);
                        }
                        ShopSearchProductCardModule shopSearchProductCardModule2 = new ShopSearchProductCardModule(view$default);
                        Context context7 = parent.getContext();
                        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                        C0NO8.LIZ(qUIManager2, shopSearchProductCardModule2, context7, fragment3);
                        return new C0NU9(qUIManager2, qUIManager2.rootView(), searchResultItemType2);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unexpected viewType: ");
                    sb.append(i2);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            };
            if (true != r2.b) {
                r2.b = true;
            }
            r2.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0NTk
                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onItemRangeInserted(int i2, int i3) {
                    C598380NSf c598380NSf3 = null;
                    if (i2 == 0) {
                        C598380NSf c598380NSf4 = this.a;
                        if (c598380NSf4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            c598380NSf4 = null;
                        }
                        if (!c598380NSf4.u) {
                            recyclerView.scrollToPosition(0);
                        }
                    }
                    C598380NSf c598380NSf5 = this.a;
                    if (c598380NSf5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        c598380NSf3 = c598380NSf5;
                    }
                    c598380NSf3.u = false;
                }
            });
            this.b = r2;
            recyclerView.setAdapter(r2);
            C598380NSf c598380NSf3 = this.a;
            if (c598380NSf3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c598380NSf3 = null;
            }
            C23516093f.LIZIZ(recyclerView, i, c598380NSf3.s.getValue());
            recyclerView.addOnScrollListener(new RecyclerViewPerformanceMonitor(MonitorScenes.EC_SHOP_PRODUCTS));
            recyclerView.addOnScrollListener(new ASListenerS7S0100000_14(this, 18));
            C598380NSf c598380NSf4 = this.a;
            if (c598380NSf4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c598380NSf4 = null;
            }
            c598380NSf4.r.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 258), false);
            C598380NSf c598380NSf5 = this.a;
            if (c598380NSf5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c598380NSf5 = null;
            }
            LiveData<PagedList<AbstractC10715040w>> liveData = c598380NSf5.q;
            if (liveData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("products");
                liveData = null;
            }
            liveData.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 259));
            C598380NSf c598380NSf6 = this.a;
            if (c598380NSf6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c598380NSf6 = null;
            }
            c598380NSf6.c.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS71S0200000_14(recyclerView, this, 16));
            C598380NSf c598380NSf7 = this.a;
            if (c598380NSf7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c598380NSf7 = null;
            }
            c598380NSf7.f.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 260), false);
            C598380NSf c598380NSf8 = this.a;
            if (c598380NSf8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                c598380NSf = c598380NSf8;
            }
            c598380NSf.g.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 261), false);
        }
    }
}
