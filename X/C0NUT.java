package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.widget.LoadMoreStatusView;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.window.base.product.holder.WindowLayoutTypes;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.ec.window.base.search.recyclerview.vo.WindowSearchResultFooterNoticeVO;
import com.bytedance.android.ec.window.base.search.recyclerview.vo.WindowSearchResultItemType;
import com.bytedance.android.window.shop.search.module.WindowSearchProductCardModule;
import com.bytedance.android.window.shop.search.module.WindowSearchProductFooterModule;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NUT, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class C0NUT<T, VH extends RecyclerView.ViewHolder> extends C1AJ2<T, VH> {
    public boolean b;

    @Override // X.C1AJ2, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int itemCount = super.getItemCount();
        if (this.b) {
            return itemCount + 1;
        }
        return itemCount;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NUT(C0NUG diffCallback) {
        super(diffCallback);
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        final RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            ((GridLayoutManager) layoutManager).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup(this) { // from class: X.0NUX
                public final /* synthetic */ C0NUT<T, VH> LIZ;

                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    int itemViewType = this.LIZ.getItemViewType(i);
                    if (itemViewType != Integer.MIN_VALUE && itemViewType != Integer.MAX_VALUE && this.LIZ.getItemViewType(i) != WindowSearchResultItemType.RECOMMEND_NOTICE.getTypeValue()) {
                        return 1;
                    }
                    return ((GridLayoutManager) layoutManager).getSpanCount();
                }

                {
                    this.LIZ = this;
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.b && i >= getItemCount() - 1) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        T item = getItem(i);
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.bytedance.android.ec.window.base.search.recyclerview.vo.WindowBaseViewObject");
        return ((C04FM) item).LIZ.getTypeValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(VH holder) {
        StaggeredGridLayoutManager.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        int itemViewType = getItemViewType(holder.getLayoutPosition());
        boolean z = false;
        if (itemViewType == Integer.MIN_VALUE || itemViewType == Integer.MAX_VALUE || getItemViewType(holder.getLayoutPosition()) == WindowSearchResultItemType.RECOMMEND_NOTICE.getTypeValue()) {
            z = true;
        }
        ViewGroup.LayoutParams layoutParams2 = holder.itemView.getLayoutParams();
        if ((layoutParams2 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams2) != null) {
            layoutParams.setFullSpan(z);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(VH holder, int i) {
        C0NUM c0num;
        WindowV2ProductItemVO windowV2ProductItemVO;
        Intrinsics.checkNotNullParameter(holder, "holder");
        int itemViewType = getItemViewType(i);
        if (itemViewType != Integer.MIN_VALUE) {
            int i2 = 0;
            if (itemViewType != Integer.MAX_VALUE) {
                C0NUV c0nuv = (C0NUV) this;
                C04FM item = c0nuv.getItem(i);
                if (item != null) {
                    if ((item instanceof C0NUM) && (c0num = (C0NUM) item) != null && (windowV2ProductItemVO = c0num.LIZIZ) != null) {
                        if (windowV2ProductItemVO instanceof C608840Nnb) {
                            if (c0nuv.g == 0) {
                                c0nuv.g = i;
                            }
                            windowV2ProductItemVO.y = i - c0nuv.g;
                        } else {
                            windowV2ProductItemVO.y = i;
                        }
                    }
                    ((C04FK) holder).h2(item);
                    if (c0nuv.f) {
                        c0nuv.f = false;
                        C500480JdD.LIZ(System.currentTimeMillis(), "ec_perf_duration_shop_search_result", "render_end");
                        String str = (String) ((LinkedHashMap) C500480JdD.LIZ).get("ec_perf_duration_shop_search_result");
                        if (str != null) {
                            Map map = (Map) ((LinkedHashMap) C500480JdD.LIZIZ).get("ec_perf_duration_shop_search_result");
                            if (map != null) {
                                for (Map.Entry entry : map.entrySet()) {
                                    InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(str);
                                    if (interfaceC338530D8u != null) {
                                        interfaceC338530D8u.LIZJ(((Number) entry.getValue()).longValue(), (String) entry.getKey());
                                    }
                                }
                            }
                            InterfaceC338530D8u interfaceC338530D8u2 = C0E5M.LIZ.get(str);
                            if (interfaceC338530D8u2 != null) {
                                interfaceC338530D8u2.report();
                            }
                            C500480JdD.LIZ.remove("ec_perf_duration_shop_search_result");
                            C500480JdD.LIZIZ.remove("ec_perf_duration_shop_search_result");
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            View view = holder.itemView;
            if (super.getItemCount() <= 0) {
                i2 = 8;
            }
            view.setVisibility(i2);
            if (holder instanceof C0NUZ) {
                ((C0NUZ) holder).a.bind(WindowSearchProductFooterModule.class, null);
            } else {
                if (!(holder instanceof C0NUR)) {
                    return;
                }
                ((C04FK) holder).h2(new WindowSearchResultFooterNoticeVO());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final VH onCreateViewHolder(ViewGroup parent, int i) {
        VH c0nur;
        View view$default;
        View view$default2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != Integer.MIN_VALUE) {
            if (i != Integer.MAX_VALUE) {
                C0NUV c0nuv = (C0NUV) this;
                if (i == WindowSearchResultItemType.RECOMMEND_NOTICE.getTypeValue()) {
                    Context context = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    return new C04FJ(context);
                }
                WindowSearchResultItemType windowSearchResultItemType = WindowSearchResultItemType.SEARCH_RESULT;
                if (i == windowSearchResultItemType.getTypeValue()) {
                    int i2 = C0NUW.c;
                    Fragment fragment = c0nuv.c;
                    WindowLayoutTypes layoutType = c0nuv.d;
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    Intrinsics.checkNotNullParameter(layoutType, "layoutType");
                    QUIManager qUIManager = new QUIManager();
                    if (C0NU0.LIZ[layoutType.ordinal()] == 1) {
                        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
                        Context context2 = parent.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        view$default2 = IAsyncInflater.DefaultImpls.getView$default(companion.get(context2), R.layout.__res_0x7f0d0f14, parent, false, 4, null);
                    } else {
                        ShoppingAsyncInflater.Companion companion2 = ShoppingAsyncInflater.Companion;
                        Context context3 = parent.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        view$default2 = IAsyncInflater.DefaultImpls.getView$default(companion2.get(context3), R.layout.__res_0x7f0d0f0e, parent, false, 4, null);
                    }
                    layoutType.getType();
                    WindowSearchProductCardModule windowSearchProductCardModule = new WindowSearchProductCardModule(view$default2);
                    Context context4 = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    C0NMK.LIZ(qUIManager, windowSearchProductCardModule, context4, fragment);
                    return new C0NUW(qUIManager, qUIManager.rootView(), windowSearchResultItemType);
                }
                WindowSearchResultItemType windowSearchResultItemType2 = WindowSearchResultItemType.RECOMMENDED_RESULT;
                if (i == windowSearchResultItemType2.getTypeValue()) {
                    int i3 = C0NUS.c;
                    Fragment fragment2 = c0nuv.c;
                    WindowLayoutTypes layoutType2 = c0nuv.d;
                    Intrinsics.checkNotNullParameter(fragment2, "fragment");
                    Intrinsics.checkNotNullParameter(layoutType2, "layoutType");
                    QUIManager qUIManager2 = new QUIManager();
                    if (C598830NTy.LIZ[layoutType2.ordinal()] == 1) {
                        ShoppingAsyncInflater.Companion companion3 = ShoppingAsyncInflater.Companion;
                        Context context5 = parent.getContext();
                        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                        view$default = IAsyncInflater.DefaultImpls.getView$default(companion3.get(context5), R.layout.__res_0x7f0d0f14, parent, false, 4, null);
                    } else {
                        ShoppingAsyncInflater.Companion companion4 = ShoppingAsyncInflater.Companion;
                        Context context6 = parent.getContext();
                        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                        view$default = IAsyncInflater.DefaultImpls.getView$default(companion4.get(context6), R.layout.__res_0x7f0d0f0e, parent, false, 4, null);
                    }
                    layoutType2.getType();
                    WindowSearchProductCardModule windowSearchProductCardModule2 = new WindowSearchProductCardModule(view$default);
                    Context context7 = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                    C0NMK.LIZ(qUIManager2, windowSearchProductCardModule2, context7, fragment2);
                    return new C0NUS(qUIManager2, qUIManager2.rootView(), windowSearchResultItemType2);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unexpected viewType: ");
                sb.append(i);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            C0NUV c0nuv2 = (C0NUV) this;
            RecyclerView recyclerView = c0nuv2.e;
            if (recyclerView != null) {
                int i4 = C0NUZ.b;
                Fragment fragment3 = c0nuv2.c;
                Intrinsics.checkNotNull(recyclerView);
                Intrinsics.checkNotNullParameter(fragment3, "fragment");
                QUIManager qUIManager3 = new QUIManager();
                ShoppingAsyncInflater.Companion companion5 = ShoppingAsyncInflater.Companion;
                Context context8 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                View view = companion5.get(context8).getView(R.layout.__res_0x7f0d0f2d, parent, false);
                LoadMoreStatusView loadMoreStatusView = (LoadMoreStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zk5);
                loadMoreStatusView.setPadding(0, DimensUtilKt.getDp(12), 0, DimensUtilKt.getDp(12));
                if (ECAppInfoService.INSTANCE.isSaas()) {
                    Context context9 = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
                    loadMoreStatusView.setViews(IAsyncInflater.DefaultImpls.getView$default(companion5.get(context9), R.layout.__res_0x7f0d0f2e, null, false, 6, null), null, null);
                }
                WindowSearchProductFooterModule windowSearchProductFooterModule = new WindowSearchProductFooterModule(view, recyclerView);
                Context context10 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
                C0NMK.LIZ(qUIManager3, windowSearchProductFooterModule, context10, fragment3);
                c0nur = new C0NUZ(qUIManager3.rootView(), qUIManager3);
            } else {
                int i5 = C0NUR.d;
                Context context11 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context11, "getContext(...)");
                c0nur = new C0NUR(new TextView(context11));
            }
            Intrinsics.checkNotNull(c0nur);
            return c0nur;
        }
        Intrinsics.checkNotNull(null);
        return null;
    }
}
