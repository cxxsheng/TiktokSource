package X;

import Y.ARunnableS357S0100000_21;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.util.Pair;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.live.SearchAdLiveViewHolder;
import com.ss.android.ugc.aweme.discover.absettings.SearchLoadMoreRemainsAB;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchLiveStruct;
import com.ss.android.ugc.aweme.discover.ui.live.SearchLiveReplayViewHolder;
import com.ss.android.ugc.aweme.discover.ui.live.SearchLiveViewHolderV2;
import com.ss.android.ugc.aweme.discover.ui.live.user.SearchLiveUserViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.keyword.ISearchKeywordContract$IKeywordPresenter;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.delegates.SearchScrollStateManager;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.monitor.card.RenderType;
import com.ss.android.ugc.aweme.widget.span.SearchSpanTextView;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YdT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C882840YdT extends AbstractC882860YdV<SearchLiveStruct> implements C0Y11, C0Y8V {
    public AbstractC1023460cdB G;
    public C0Z22 H;
    public SearchScrollStateManager I;

    /* renamed from: J, reason: collision with root package name */
    public final RecyclerView f2617J;
    public final Object K;
    public final int[] L;
    public final SearchIntermediateViewModel M;

    @Override // X.C0Y11
    public final void jb() {
    }

    @Override // X.C0Y8V, X.C0YJ2
    public final void onDestroy() {
        LLLZIIL(new InterfaceC882970Ydg() { // from class: X.0Ydf
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC882970Ydg
            public final void LIZ(RecyclerView.ViewHolder viewHolder) {
                if (viewHolder instanceof C0YJ2) {
                    ((C0YJ2) viewHolder).onDestroy();
                }
            }
        });
    }

    @Override // X.C0Y8V, X.C0YJ2
    public final void onPause() {
        LLLZIIL(new InterfaceC882970Ydg() { // from class: X.0Yde
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC882970Ydg
            public final void LIZ(RecyclerView.ViewHolder viewHolder) {
                if (viewHolder instanceof C0YJ2) {
                    ((C0YJ2) viewHolder).onPause();
                }
            }
        });
    }

    @Override // X.C0YJ2
    public final void onStop() {
        LLLZIIL(new InterfaceC882970Ydg() { // from class: X.0Ydc
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC882970Ydg
            public final void LIZ(RecyclerView.ViewHolder viewHolder) {
                if (viewHolder instanceof C0YJ2) {
                    ((C0YJ2) viewHolder).onStop();
                }
            }
        });
    }

    @Override // X.C0Y8V, X.C0YJ2
    public final void onResume() {
        if (this.I != null) {
            ThreadUtils.runOnUiThread(new ARunnableS357S0100000_21(this, 5));
        }
        LLLZIIL(new InterfaceC882970Ydg() { // from class: X.0Ydd
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC882970Ydg
            public final void LIZ(RecyclerView.ViewHolder viewHolder) {
                if (viewHolder instanceof C0YJ2) {
                    ((C0YJ2) viewHolder).onResume();
                }
            }
        });
    }

    @Override // X.AbstractC882860YdV, X.AbstractC1334170kiK
    public final int LLLLIL(View view) {
        if (view == null) {
            return 0;
        }
        return (int) UIUtils.dip2Px(view.getContext(), 120.0f);
    }

    @Override // X.AbstractC1334170kiK
    public final void LLLLLLLLL(DmtStatusView dmtStatusView) {
        dmtStatusView.setPadding(0, 0, 0, (int) UIUtils.dip2Px(dmtStatusView.getContext(), 40.5f));
    }

    @Override // X.AbstractC882860YdV, com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<SearchLiveStruct> list) {
        this.D.LJFF = Integer.MIN_VALUE;
        super.setData(list);
        ThreadUtils.runOnUiThread(new ARunnableS357S0100000_21(this, 6));
    }

    public final void LLLZIIL(InterfaceC882970Ydg interfaceC882970Ydg) {
        if (this.f2617J.getLayoutManager() != null && (this.f2617J.getLayoutManager() instanceof StaggeredGridLayoutManager)) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) this.f2617J.getLayoutManager();
            int i = staggeredGridLayoutManager.findLastVisibleItemPositions(this.L)[staggeredGridLayoutManager.getSpanCount() - 1];
            for (int i2 = staggeredGridLayoutManager.findFirstVisibleItemPositions(this.L)[0]; i2 <= i; i2++) {
                interfaceC882970Ydg.LIZ(this.f2617J.findViewHolderForAdapterPosition(i2));
            }
        }
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        int basicItemViewType = super.getBasicItemViewType(i);
        if (basicItemViewType == 0) {
            SearchLiveStruct searchLiveStruct = (SearchLiveStruct) this.mItems.get(i);
            int type = searchLiveStruct.getType();
            if (type == 1) {
                if (searchLiveStruct.getDataSource() == 0) {
                    type = 5;
                }
            } else if (type == 7 && searchLiveStruct.getReplayAweme() != null) {
                type = 7;
            }
            if (searchLiveStruct.getLiveAweme() != null && searchLiveStruct.getLiveAweme().isAd()) {
                return 6;
            }
            return type;
        }
        return basicItemViewType;
    }

    @Override // X.AbstractC882860YdV, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewAttachedToWindow(viewHolder);
        if ((viewHolder instanceof C882920Ydb) || (viewHolder instanceof C882870YdW) || (viewHolder instanceof C882910Yda) || (viewHolder instanceof SearchLiveViewHolderV2) || (viewHolder instanceof SearchLiveReplayViewHolder)) {
            ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
            if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
                ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
            }
        }
    }

    @Override // X.C0Y11
    public final void IU(Aweme aweme) {
        Aweme liveAweme;
        List<T> list = this.mItems;
        if (aweme != null && !C410370FwG.LIZ(list)) {
            Pair<Integer, Integer> pairLIZIZ = C0MF9.LIZIZ(this.f2617J);
            C0YZY.LIZ.LIZ(aweme);
            Integer num = pairLIZIZ.first;
            if (num != null && pairLIZIZ.second != null) {
                for (int iIntValue = num.intValue(); iIntValue <= pairLIZIZ.second.intValue(); iIntValue++) {
                    if (iIntValue >= 0 && iIntValue < list.size() && (liveAweme = ((SearchLiveStruct) list.get(iIntValue)).getLiveAweme()) != null && liveAweme.getAid() != null && !liveAweme.getAid().equals(aweme.getAid())) {
                        Object objFindViewHolderForAdapterPosition = this.f2617J.findViewHolderForAdapterPosition(iIntValue);
                        if (objFindViewHolderForAdapterPosition instanceof InterfaceC872110Y3a) {
                            ((InterfaceC872110Y3a) objFindViewHolderForAdapterPosition).LJIIIZ();
                        }
                    }
                }
                SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
                SearchMediaCenter.LIZIZ = null;
            }
        }
    }

    @Override // X.AbstractC1331840keZ
    public final RecyclerView.ViewHolder LLLLZLLIL(int i, ViewGroup viewGroup) {
        try {
            C0Z8G.LJIIJJI(i, "live");
            return LLLZI(i, viewGroup);
        } finally {
            C0Z8G.LJIIL(i, "live");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.search.mob.ItemMobParam LLLZIL(com.ss.android.ugc.aweme.discover.model.SearchLiveStruct r13, int r14) {
        /*
            r12 = this;
            X.0gfN r0 = X.C1178580gfN.LIZ
            com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider r2 = r0.LIZ()
            java.lang.String r0 = "live"
            int r1 = X.C1165780gKj.LIZIZ(r0)
            java.lang.String r9 = ""
            if (r2 == 0) goto L9a
            com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam r0 = r2.LJII(r1)
            java.lang.String r8 = r0.LIZ
            com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam r0 = r2.LJII(r1)
            java.lang.String r7 = r0.LIZIZ
        L1c:
            com.ss.android.ugc.aweme.feed.model.LogPbBean r6 = r13.getLogPbBean()
            if (r6 != 0) goto L2a
            com.ss.android.ugc.aweme.feed.model.LogPbBean r6 = new com.ss.android.ugc.aweme.feed.model.LogPbBean
            r6.<init>()
            r6.setImprId(r9)
        L2a:
            java.lang.String r0 = r6.getImprId()
            if (r0 == 0) goto L31
            r9 = r0
        L31:
            X.0Ycn r0 = X.C1972707hK.LIZ
            java.lang.String r5 = r0.LJFF(r9)
            X.0YEU r0 = X.C0Y5X.LIZ
            r0.getClass()
            r4 = 9
            java.lang.String r3 = X.C0YEU.LIZ(r4)
            X.0YET r0 = com.ss.android.ugc.aweme.discover.mob.ISearchContext.LIZ
            r0.getClass()
            java.lang.String r2 = X.C0YET.LIZ(r4)
            com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r12.B
            r11 = 0
            if (r0 == 0) goto L97
            java.lang.String r0 = r0.getSearchEnterFromPage()
            java.lang.String r10 = "search_order_center_ecom_live_channel"
            boolean r0 = android.text.TextUtils.equals(r0, r10)
            if (r0 == 0) goto L97
            com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r12.B
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r0.getSearchEnterParam()
            if (r0 == 0) goto L6e
            com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r12.B
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r0.getSearchEnterParam()
            java.lang.String r11 = r0.getEcomSceneId()
        L6e:
            X.0YI8 r0 = com.ss.android.ugc.aweme.search.mob.ItemMobParam.LJLIL
            r0.getClass()
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r1 = new com.ss.android.ugc.aweme.search.mob.ItemMobParam
            r1.<init>()
            r1.LJII = r10
            r0 = 0
            r1.LIZ = r0
            r1.LJIIZILJ(r8)
            r1.LJIILJJIL = r9
            r1.LJIILL(r5)
            r1.LJIILL = r6
            r1.LJIIZILJ = r14
            r1.LJIJ(r7)
            r1.LIZIZ = r4
            r1.LJJ(r3)
            r1.LJJJZ = r11
            r1.LJIJI(r2)
            return r1
        L97:
            java.lang.String r10 = "search_result_live"
            goto L6e
        L9a:
            r7 = r9
            r8 = r9
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C882840YdT.LLLZIL(com.ss.android.ugc.aweme.discover.model.SearchLiveStruct, int):com.ss.android.ugc.aweme.search.mob.ItemMobParam");
    }

    @Override // X.AbstractC882860YdV, X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        try {
            C0Z8G.LJIIIZ(viewHolder.getItemViewType(), i, "live");
            super.onBindBasicViewHolder(viewHolder, i);
            SearchLiveStruct searchLiveStruct = (SearchLiveStruct) this.mItems.get(i);
            if (viewHolder instanceof C874440YBz) {
                ((C874440YBz) viewHolder).LJJII(LLLZIL(searchLiveStruct, i));
                ((C874440YBz) viewHolder).f1(searchLiveStruct, getKeyword());
                ((C874440YBz) viewHolder).q = new C0YBP() { // from class: X.0YdX
                    @Override // X.C0YBP
                    public final void LLLIIIIL() {
                        C562600LvD.LIZ = this.a.G;
                    }
                };
            } else if (viewHolder instanceof SearchLiveViewHolderV2) {
                SearchLiveViewHolderV2 searchLiveViewHolderV2 = (SearchLiveViewHolderV2) viewHolder;
                searchLiveViewHolderV2.LJJII(LLLZIL(searchLiveStruct, i));
                searchLiveViewHolderV2.z = new C0YBP() { // from class: X.0YdY
                    @Override // X.C0YBP
                    public final void LLLIIIIL() {
                        C562600LvD.LIZ = this.a.G;
                    }
                };
                searchLiveViewHolderV2.L = this.K;
                searchLiveViewHolderV2.f1(searchLiveStruct, getKeyword());
            } else if (viewHolder instanceof SearchLiveReplayViewHolder) {
                SearchLiveReplayViewHolder searchLiveReplayViewHolder = (SearchLiveReplayViewHolder) viewHolder;
                searchLiveReplayViewHolder.LJJII(LLLZIL(searchLiveStruct, i));
                searchLiveReplayViewHolder.H = new C0YBP() { // from class: X.0YdZ
                    @Override // X.C0YBP
                    public final void LLLIIIIL() {
                        C562600LvD.LIZ = this.a.G;
                    }
                };
                searchLiveReplayViewHolder.K = this.K;
                searchLiveReplayViewHolder.f1(searchLiveStruct, getKeyword());
            } else if (viewHolder instanceof SearchLiveUserViewHolder) {
                ((SearchLiveUserViewHolder) viewHolder).LJJII(LLLZIL(searchLiveStruct, i));
                ((SearchLiveUserViewHolder) viewHolder).f1(searchLiveStruct, getKeyword());
            }
            this.D.LIZ(i, getBasicItemCount());
        } finally {
            int itemViewType = viewHolder.getItemViewType();
            RenderType renderType = RenderType.NATIVE;
            boolean z = this.E;
            Map mapEmptyMap = Collections.emptyMap();
            C0Z8G.LJIIJ(new C0Z8H("live", itemViewType, i, renderType, viewHolder, z ? 1 : 0, 0L, mapEmptyMap));
        }
    }

    public final RecyclerView.ViewHolder LLLZI(int i, ViewGroup root) {
        TextView textView;
        if (i == 2) {
            int i2 = C882870YdW.a;
            Intrinsics.checkNotNullParameter(root, "root");
            FrameLayout frameLayout = new FrameLayout(root.getContext());
            StaggeredGridLayoutManager.LayoutParams layoutParams = new StaggeredGridLayoutManager.LayoutParams(-1, -2);
            layoutParams.setFullSpan(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
            TextView textView2 = new TextView(root.getContext());
            textView2.setTextSize(17.0f);
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView2.getContext().getResources(), R.color.TextPrimary));
            textView2.setTypeface(null, 1);
            textView2.setText(R.string.__res_0x7f11790a);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.setMargins((int) C938603ev.LIZ(16), (int) C938603ev.LIZ(8), 0, (int) C938603ev.LIZ(16));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams2);
            frameLayout.addView(textView2);
            return new C882870YdW(frameLayout, textView2);
        }
        if (i == 1) {
            return new C874440YBz(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(root.getContext()), R.layout.__res_0x7f0d304e, root, false));
        }
        if (i == 5) {
            C0Z22 c0z22 = this.H;
            SearchScrollStateManager searchScrollStateManager = this.I;
            SearchIntermediateViewModel searchIntermediateViewModel = this.M;
            int i3 = SearchLiveViewHolderV2.T;
            return C0YFT.LIZ(root, c0z22, this, searchScrollStateManager, searchIntermediateViewModel);
        }
        if (i == 3) {
            int i4 = C882920Ydb.a;
            Intrinsics.checkNotNullParameter(root, "root");
            FrameLayout frameLayout2 = new FrameLayout(root.getContext());
            StaggeredGridLayoutManager.LayoutParams layoutParams3 = new StaggeredGridLayoutManager.LayoutParams(-1, (int) C938603ev.LIZ(84));
            layoutParams3.setFullSpan(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams3);
            TextView textView3 = new TextView(root.getContext());
            textView3.setTextSize(14.0f);
            textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView3.getContext().getResources(), R.color.__res_0x7f060198));
            textView3.setText(R.string.__res_0x7f11790c);
            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams4.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, layoutParams4);
            frameLayout2.addView(textView3);
            return new C882920Ydb(frameLayout2);
        }
        if (i == 4) {
            boolean zViewedRangeSelect = this.B.getFilterOption().viewedRangeSelect();
            int i5 = C882910Yda.a;
            Intrinsics.checkNotNullParameter(root, "root");
            Context context = root.getContext();
            FrameLayout frameLayout3 = new FrameLayout(root.getContext());
            StaggeredGridLayoutManager.LayoutParams layoutParams5 = new StaggeredGridLayoutManager.LayoutParams(-1, (int) C938603ev.LIZ(77));
            layoutParams5.setFullSpan(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, layoutParams5);
            if (zViewedRangeSelect) {
                Intrinsics.checkNotNull(context);
                Intrinsics.checkNotNullParameter(context, "context");
                SearchSpanTextView searchSpanTextView = new SearchSpanTextView(context, null);
                String string = context.getText(R.string.__res_0x7f1179ed).toString();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(context.getText(R.string.__res_0x7f117906));
                sb.append("，");
                sb.append(string);
                String strRelease = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullExpressionValue(strRelease, "toString(...)");
                List<C2207708e8> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C2207708e8(string, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060180), null, 12));
                searchSpanTextView.a = -1;
                searchSpanTextView.b = strRelease;
                searchSpanTextView.c = listListOf;
                searchSpanTextView.LJIL();
                textView = searchSpanTextView;
            } else {
                Intrinsics.checkNotNull(context);
                Intrinsics.checkNotNullParameter(context, "context");
                TextView textView4 = new TextView(context);
                textView4.setTextSize(14.0f);
                textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView4.getContext().getResources(), R.color.__res_0x7f060198));
                textView4.setText(R.string.__res_0x7f117906);
                FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams6.gravity = 1;
                layoutParams6.setMargins(0, (int) C938603ev.LIZ(20), 0, (int) C938603ev.LIZ(28));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView4, layoutParams6);
                textView = textView4;
            }
            View view = new View(root.getContext());
            FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(-1, (int) C901003Xh.LIZ(0.5f));
            layoutParams7.leftMargin = (int) C938603ev.LIZ(16);
            layoutParams7.rightMargin = (int) C938603ev.LIZ(16);
            layoutParams7.topMargin = (int) C938603ev.LIZ(67);
            layoutParams7.bottomMargin = (int) C938603ev.LIZ(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams7);
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getContext().getResources(), R.color.__res_0x7f0600f2));
            frameLayout3.addView(textView);
            frameLayout3.addView(view);
            return new C882910Yda(frameLayout3);
        }
        if (i == 6) {
            C0Z22 c0z222 = this.H;
            SearchScrollStateManager searchScrollStateManager2 = this.I;
            SearchIntermediateViewModel searchIntermediateViewModel2 = this.M;
            int i6 = SearchAdLiveViewHolder.V;
            return C875260YFd.LIZ(root, c0z222, this, searchScrollStateManager2, searchIntermediateViewModel2);
        }
        if (i == 7) {
            C0Z22 c0z223 = this.H;
            SearchScrollStateManager searchScrollStateManager3 = this.I;
            SearchIntermediateViewModel searchIntermediateViewModel3 = this.M;
            int i7 = SearchLiveReplayViewHolder.P;
            return C0YAB.LIZ(root, c0z223, this, searchScrollStateManager3, searchIntermediateViewModel3);
        }
        if (i != 8) {
            return null;
        }
        int i8 = SearchLiveUserViewHolder.n;
        return C0YHX.LIZ(root);
    }

    public C882840YdT(FragmentActivity fragmentActivity, SearchResultParam searchResultParam, ISearchKeywordContract$IKeywordPresenter iSearchKeywordContract$IKeywordPresenter, C0YWK c0ywk, RecyclerView recyclerView) {
        super(searchResultParam, iSearchKeywordContract$IKeywordPresenter, c0ywk, SearchLoadMoreRemainsAB.LIZ("live"));
        this.H = null;
        this.I = null;
        this.K = new Object();
        this.L = new int[2];
        this.M = null;
        this.f2617J = recyclerView;
        if (fragmentActivity != null) {
            this.M = SearchIntermediateViewModel.Yk1(fragmentActivity);
        }
    }
}
