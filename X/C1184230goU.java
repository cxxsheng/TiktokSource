package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo;
import com.ss.android.ugc.aweme.discover.model.commodity.select.WordInfo;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchMobParam;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.filter.FilterSelectStatusViewModel;
import com.ss.android.ugc.aweme.search.components.filter.EcomSearchFilterPanel;
import com.ss.android.ugc.aweme.search.components.filter.mob.TrendingShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0goU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1184230goU extends AbstractC1184200goR<RecyclerView.ViewHolder> implements InterfaceC1182960gmR, ICommonSearchViewHolder {
    public final EcomSearchFilterPanel j;

    @Override // X.InterfaceC1182960gmR
    public final /* synthetic */ void A9(Integer num) {
    }

    @Override // X.InterfaceC1182960gmR
    public final /* synthetic */ void D() {
    }

    @Override // X.InterfaceC1182960gmR
    public final /* synthetic */ void LJJJJI() {
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final boolean LLLLLLZZ(String str) {
        return true;
    }

    @Override // X.InterfaceC891790Yru
    public final void onViewAttachedToWindow() {
    }

    @Override // X.InterfaceC891790Yru
    public final void onViewDetachedFromWindow() {
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder, X.InterfaceC890150YpG
    public final void setMobParam(ECSearchMobParam param, ECSearchParam eCSearchParam) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final void onAdapterViewRecycled() {
        ICommonSearchViewHolder.DefaultImpls.onAdapterViewRecycled(this);
    }

    @Override // X.InterfaceC1182960gmR
    public final void sb(int i) {
        ViewGroup viewGroupLIZLLL;
        WeakReference<RecyclerView> weakReference = this.e;
        if (weakReference != null && weakReference.get() != null && (viewGroupLIZLLL = C1192810h2K.LIZLLL(this.a)) != null) {
            viewGroupLIZLLL.setTranslationY(i);
        }
    }

    @Override // X.InterfaceC1184310goc
    public final void o0(final RecyclerView recyclerView) {
        WeakReference<InterfaceC1182950gmQ> weakReference;
        InterfaceC1182950gmQ interfaceC1182950gmQ;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.d = true;
        this.e = new WeakReference<>(recyclerView);
        FilterSelectStatusViewModel filterSelectStatusViewModel = this.f;
        if (filterSelectStatusViewModel != null && (weakReference = filterSelectStatusViewModel.c) != null && (interfaceC1182950gmQ = weakReference.get()) != null) {
            interfaceC1182950gmQ.l();
        }
        this.itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0goS
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                ViewGroup viewGroup;
                FilterSelectStatusViewModel filterSelectStatusViewModel2;
                WeakReference<InterfaceC1182950gmQ> weakReference2;
                InterfaceC1182950gmQ interfaceC1182950gmQ2;
                Intrinsics.checkNotNullParameter(v, "v");
                AbstractC1184200goR<RecyclerView.ViewHolder> abstractC1184200goR = this;
                View view = abstractC1184200goR.itemView;
                if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null && (filterSelectStatusViewModel2 = abstractC1184200goR.f) != null && (weakReference2 = filterSelectStatusViewModel2.c) != null && (interfaceC1182950gmQ2 = weakReference2.get()) != null) {
                    interfaceC1182950gmQ2.n(viewGroup);
                }
                AbstractC1184200goR<RecyclerView.ViewHolder> abstractC1184200goR2 = this;
                abstractC1184200goR2.h.z1 = true;
                abstractC1184200goR2.j2(recyclerView);
                recyclerView.addOnScrollListener(this.h);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                WeakReference<InterfaceC1182950gmQ> weakReference2;
                InterfaceC1182950gmQ interfaceC1182950gmQ2;
                Intrinsics.checkNotNullParameter(v, "v");
                RecyclerView recyclerView2 = recyclerView;
                AbstractC1184200goR<RecyclerView.ViewHolder> abstractC1184200goR = this;
                recyclerView2.removeOnScrollListener(abstractC1184200goR.h);
                ViewGroup viewGroupLIZLLL = C1192810h2K.LIZLLL(abstractC1184200goR.a);
                if (viewGroupLIZLLL != null) {
                    viewGroupLIZLLL.setTranslationY(0.0f);
                }
                FilterSelectStatusViewModel filterSelectStatusViewModel2 = this.f;
                if (filterSelectStatusViewModel2 != null && (weakReference2 = filterSelectStatusViewModel2.c) != null && (interfaceC1182950gmQ2 = weakReference2.get()) != null) {
                    interfaceC1182950gmQ2.p();
                }
            }
        });
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C0YN2.LJIIJ(itemView, 0, true, true, true, true);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:7:0x004a A[Catch: all -> 0x0060, TryCatch #0 {all -> 0x0060, blocks: (B:4:0x0031, B:6:0x0039, B:8:0x005a, B:7:0x004a), top: B:13:0x0031 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1184230goU(androidx.fragment.app.Fragment r8, java.lang.Integer r9) {
        /*
            r7 = this;
            java.lang.String r0 = "fragment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            android.content.Context r1 = r8.requireContext()
            java.lang.String r0 = "requireContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r7.<init>(r8, r1)
            com.ss.android.ugc.aweme.search.components.filter.EcomSearchFilterPanel r4 = new com.ss.android.ugc.aweme.search.components.filter.EcomSearchFilterPanel
            java.util.HashMap r3 = new java.util.HashMap
            java.util.Map<java.lang.String, X.0gtH> r0 = X.C1187270gtO.LIZ
            r3.<init>(r0)
            X.0gld r2 = new X.0gld
            android.view.View r0 = r7.itemView
            android.content.Context r1 = r0.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.<init>(r1, r8)
            r4.<init>(r8, r3, r2, r9)
            r7.j = r4
            if (r9 == 0) goto L4a
            int r1 = r9.intValue()     // Catch: java.lang.Throwable -> L60
            r0 = 16
            if (r1 != r0) goto L4a
            android.view.View r2 = r7.itemView     // Catch: java.lang.Throwable -> L60
            android.content.Context r1 = r2.getContext()     // Catch: java.lang.Throwable -> L60
            r0 = 2131105704(0x7f0617a8, float:1.7823938E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)     // Catch: java.lang.Throwable -> L60
            r2.setBackgroundColor(r0)     // Catch: java.lang.Throwable -> L60
            goto L5a
        L4a:
            android.view.View r2 = r7.itemView     // Catch: java.lang.Throwable -> L60
            android.content.Context r1 = r2.getContext()     // Catch: java.lang.Throwable -> L60
            r0 = 2131099720(0x7f060048, float:1.7811801E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)     // Catch: java.lang.Throwable -> L60
            r2.setBackgroundColor(r0)     // Catch: java.lang.Throwable -> L60
        L5a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L60
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L60
            goto L73
        L60:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sea.com.fi.ecf5"
            java.lang.String r2 = "<i"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L73:
            android.view.View r1 = r7.itemView
            java.lang.String r0 = "itemView"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2 = 20
            r3 = 1
            r4 = 1
            r5 = 0
            r6 = 0
            X.C0YN2.LJIIJ(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1184230goU.<init>(androidx.fragment.app.Fragment, java.lang.Integer):void");
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final void LJLZ(String layoutType, int i, SearchAggregateCommodity commodity) {
        SelectInfo selectInfo;
        Object obj;
        ItemMobParam itemMobParam;
        String str;
        String imprId;
        String queryId;
        String str2;
        String str3;
        String str4;
        WordInfo wordInfo;
        WordInfo wordInfo2;
        Function3<? super C890440Ypj, ? super SearchAggregateCommodity, ? super Integer, ItemMobParam> function3;
        ItemMobParam itemMobParamInvoke;
        Intrinsics.checkNotNullParameter(commodity, "commodity");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        C890440Ypj c890440YpjLIZ = C879680YWd.LIZ(this.a);
        if (c890440YpjLIZ != null && (function3 = c890440YpjLIZ.l) != null && (itemMobParamInvoke = function3.invoke(c890440YpjLIZ, commodity, Integer.valueOf(i))) != null) {
            C1187770guC.LIZIZ(this.a).o.put(ItemMobParam.class, itemMobParamInvoke);
        }
        if (!this.d) {
            FilterSelectStatusViewModel filterSelectStatusViewModel = this.f;
            if (filterSelectStatusViewModel != null) {
                filterSelectStatusViewModel.c = (WeakReference) this.i.getValue();
            }
            i2();
            Boolean boolIsPreBindData = commodity.isPreBindData();
            Boolean bool = Boolean.TRUE;
            Intrinsics.areEqual(boolIsPreBindData, bool);
            this.j.LJJIJIIJIL(commodity);
            if (!Intrinsics.areEqual(commodity.isPreBindData(), bool) && (selectInfo = commodity.getSelectInfo()) != null && selectInfo.getWordInfo() != null) {
                HashMap<Class<?>, Object> map = C1187770guC.LIZIZ(this.a).o;
                String str5 = null;
                if (map != null) {
                    obj = map.get(ItemMobParam.class);
                } else {
                    obj = null;
                }
                if (obj instanceof ItemMobParam) {
                    itemMobParam = (ItemMobParam) obj;
                } else {
                    itemMobParam = null;
                }
                TrendingShowMobEvent trendingShowMobEvent = new TrendingShowMobEvent();
                if (itemMobParam != null) {
                    str = itemMobParam.LJIIL;
                } else {
                    str = null;
                }
                trendingShowMobEvent.LJJIIZ(str);
                SelectInfo selectInfo2 = commodity.getSelectInfo();
                if (selectInfo2 != null && (wordInfo2 = selectInfo2.getWordInfo()) != null) {
                    imprId = wordInfo2.getImprId();
                } else {
                    imprId = null;
                }
                trendingShowMobEvent.LJJIII(imprId);
                SelectInfo selectInfo3 = commodity.getSelectInfo();
                if (selectInfo3 != null && (wordInfo = selectInfo3.getWordInfo()) != null) {
                    queryId = wordInfo.getQueryId();
                } else {
                    queryId = null;
                }
                trendingShowMobEvent.LJJIJL(queryId);
                trendingShowMobEvent.LJJJ("filter_search_words_bar");
                if (itemMobParam != null) {
                    str2 = itemMobParam.LJII;
                } else {
                    str2 = null;
                }
                trendingShowMobEvent.LJJ(str2);
                if (itemMobParam != null) {
                    str3 = itemMobParam.LJFF;
                } else {
                    str3 = null;
                }
                trendingShowMobEvent.LJJIIZI(str3);
                if (itemMobParam != null) {
                    str4 = itemMobParam.LJFF;
                } else {
                    str4 = null;
                }
                trendingShowMobEvent.LJJIJLIJ(str4);
                if (itemMobParam != null) {
                    str5 = itemMobParam.LJJLIIIJJI;
                }
                trendingShowMobEvent.LJJIJIIJI(str5);
                trendingShowMobEvent.post();
            }
        }
    }
}
