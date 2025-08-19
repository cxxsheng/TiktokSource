package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.huawei.multiwindow.multiwindowkit.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.adapter.sug.SearchSugCoinTipViewHolder;
import com.ss.android.ugc.aweme.discover.adapter.sug.SearchSugFeedbackViewHolder;
import com.ss.android.ugc.aweme.discover.adapter.sug.SearchSugMeasuredSizeOpt;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestViewModel;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchRecomFeedbackExperiment;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gJg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1165130gJg extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public String b;
    public InterfaceC1164900gJJ c;
    public final String d;
    public String e;
    public final SearchIntermediateViewModel f;
    public final Boolean i;
    public final Boolean l;
    public List<SearchSugEntity> a = new ArrayList();
    public int h = 0;
    public Boolean j = Boolean.FALSE;
    public String k = "0";

    /* renamed from: m, reason: collision with root package name */
    public String f2968m = "";
    public final C1163790gHW g = new InterfaceC1109604Fn() { // from class: X.0gHW
        @Override // X.InterfaceC1109604Fn
        public final void e1() {
            SearchIntermediateViewModel searchIntermediateViewModel = this.LIZ.f;
            if (searchIntermediateViewModel != null) {
                searchIntermediateViewModel.el1().setValue(Boolean.TRUE);
            }
        }

        @Override // X.InterfaceC1109604Fn
        public final void f1(boolean z) {
            SearchIntermediateViewModel searchIntermediateViewModel = this.LIZ.f;
            if (searchIntermediateViewModel != null) {
                searchIntermediateViewModel.fl1().setValue(Boolean.valueOf(z));
            }
        }
    };

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public void LLLLIL() {
        C1166630gM6 c1166630gM6 = C1166650gM8.d;
        if (this.i.booleanValue() && c1166630gM6 != null && c1166630gM6.LJIIIIZZ() > 0) {
            if (c1166630gM6.LJIILJJIL() != null && c1166630gM6.LJIILJJIL().LIZ() == 1) {
                return;
            }
            this.h++;
            ((ArrayList) this.a).add(0, new C1165150gJi(1000001));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewDetachedFromWindow(viewHolder);
        if (SearchSugMeasuredSizeOpt.LIZ() && (viewHolder instanceof C1165090gJc)) {
            C1165090gJc c1165090gJc = (C1165090gJc) viewHolder;
            c1165090gJc.getClass();
            if (SearchSugMeasuredSizeOpt.LIZ()) {
                c1165090gJc.itemView.removeOnLayoutChangeListener(c1165090gJc.r);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (CollectionUtils.isEmpty(this.a)) {
            return 0;
        }
        SearchSugEntity searchSugEntity = this.a.get(i);
        if (searchSugEntity instanceof C1165150gJi) {
            int i2 = ((C1165150gJi) searchSugEntity).LIZ;
            if (i2 == 1000000) {
                return 0;
            }
            if (i2 == 1000001) {
                return 1000001;
            }
            if (i2 == 1000002) {
                return BuildConfig.VERSION_CODE;
            }
            if (i2 == 1000003) {
                return 1000003;
            }
        }
        return LLLLJI(searchSugEntity);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0gJf] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewAttachedToWindow(viewHolder);
        if (SearchSugMeasuredSizeOpt.LIZ() && (viewHolder instanceof C1165090gJc)) {
            final C1165090gJc c1165090gJc = (C1165090gJc) viewHolder;
            c1165090gJc.getClass();
            if (SearchSugMeasuredSizeOpt.LIZ()) {
                if (c1165090gJc.r == null) {
                    c1165090gJc.r = new View.OnLayoutChangeListener() { // from class: X.0gJf
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                            if (i != i5 || i3 != i7) {
                                View view2 = c1165090gJc.e;
                                if (view2 != null) {
                                    view2.getLayoutParams().width = 0;
                                    c1165090gJc.e.requestLayout();
                                }
                                SuggestViewModel suggestViewModel = c1165090gJc.f2967m;
                                if (suggestViewModel != null) {
                                    suggestViewModel.al1().LIZ();
                                }
                            }
                        }
                    };
                }
                c1165090gJc.itemView.addOnLayoutChangeListener(c1165090gJc.r);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0gHW] */
    public C1165130gJg(FragmentActivity fragmentActivity) {
        boolean z = false;
        this.f = SearchIntermediateViewModel.Yk1(fragmentActivity);
        SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(fragmentActivity).a;
        this.d = searchEnterParam != null ? searchEnterParam.getEnterSearchFrom() : "";
        this.i = Boolean.valueOf(C1168140gOX.LJIIJJI(searchEnterParam));
        if (((C885060Yh3) SearchRecomFeedbackExperiment.LIZIZ.getValue()).LIZJ() && C1168140gOX.LJIIJJI(searchEnterParam)) {
            z = true;
        }
        this.l = Boolean.valueOf(z);
    }

    public static int LLLLJI(SearchSugEntity searchSugEntity) {
        int iLJIIIZ = searchSugEntity.LJIIIZ();
        if (iLJIIIZ == 1) {
            return 2;
        }
        if (iLJIIIZ == 2) {
            return 3;
        }
        if (iLJIIIZ == 3) {
            return 6;
        }
        if (iLJIIIZ == 4) {
            return 7;
        }
        if ("sug_phone_number_hint".equals(searchSugEntity.LJFF())) {
            return 8;
        }
        if (searchSugEntity.LJFF() != null && searchSugEntity.LJII()) {
            return 5;
        }
        SugExtraInfo sugExtraInfoLJ = searchSugEntity.LJ();
        if (sugExtraInfoLJ != null && "live".equals(sugExtraInfoLJ.getSpecialType())) {
            return 4;
        }
        return 0;
    }

    public final void LLLLL(String str, List list) {
        this.h = 0;
        if (this.a == null) {
            this.a = new ArrayList();
        }
        ((ArrayList) this.a).clear();
        if (!CollectionUtils.isEmpty(list)) {
            ((ArrayList) this.a).addAll(list);
        }
        this.k = str;
        LLLLIL();
        this.f2968m = "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof InterfaceC1165160gJj) {
            ((InterfaceC1165160gJj) viewHolder).LLFZ(i - this.h, (SearchSugEntity) ((ArrayList) this.a).get(i), this.b, this.e);
            if (viewHolder instanceof C1165090gJc) {
                ((C1165090gJc) viewHolder).q = this.k;
            } else {
                if (!(viewHolder instanceof SearchSugFeedbackViewHolder)) {
                    return;
                }
                SearchSugFeedbackViewHolder searchSugFeedbackViewHolder = (SearchSugFeedbackViewHolder) viewHolder;
                String logId = this.f2968m;
                searchSugFeedbackViewHolder.getClass();
                Intrinsics.checkNotNullParameter(logId, "logId");
                searchSugFeedbackViewHolder.e = logId;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        if (i == 1000001) {
            SearchIntermediateViewModel intermediateViewModel = this.f;
            int i3 = SearchSugCoinTipViewHolder.h;
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(intermediateViewModel, "intermediateViewModel");
            if (C1104540ejx.LIZ()) {
                i2 = R.layout.__res_0x7f0d3099;
            } else {
                i2 = R.layout.__res_0x7f0d3098;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i2, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new SearchSugCoinTipViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, intermediateViewModel);
        }
        if (i == 2) {
            final InterfaceC1164900gJJ interfaceC1164900gJJ = this.c;
            final C1163790gHW c1163790gHW = this.g;
            int i4 = C1165010gJU.f;
            Intrinsics.checkNotNullParameter(parent, "parent");
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d308e, parent, false);
            if (C1168140gOX.LIZJ(parent.getContext())) {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                return new C1165010gJU(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, interfaceC1164900gJJ, c1163790gHW) { // from class: X.0gJV
                    @Override // X.C1165010gJU
                    public final boolean h2() {
                        return true;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, interfaceC1164900gJJ, c1163790gHW);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
                    }
                };
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            return new C1165010gJU(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, interfaceC1164900gJJ, c1163790gHW);
        }
        if (i == 3) {
            String str = this.d;
            InterfaceC1164900gJJ interfaceC1164900gJJ2 = this.c;
            int i5 = C1165920gKx.l;
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3091, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            return new C1165920gKx(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, str, interfaceC1164900gJJ2);
        }
        if (i == 5) {
            final InterfaceC1164900gJJ interfaceC1164900gJJ3 = this.c;
            final C1163790gHW c1163790gHW2 = this.g;
            int i6 = C1164810gJA.u;
            Intrinsics.checkNotNullParameter(parent, "parent");
            final View viewLIZJ = SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d3094, parent);
            if (C1168140gOX.LIZJ(parent.getContext())) {
                return new C1164810gJA(viewLIZJ, this, interfaceC1164900gJJ3, c1163790gHW2) { // from class: X.0gJB
                    @Override // X.C1165090gJc
                    public final boolean q2() {
                        return true;
                    }

                    {
                        Intrinsics.checkNotNullParameter(this, "adapter");
                    }
                };
            }
            return new C1164810gJA(viewLIZJ, this, interfaceC1164900gJJ3, c1163790gHW2);
        }
        if (i == 6) {
            InterfaceC1164900gJJ interfaceC1164900gJJ4 = this.c;
            int i7 = C1165030gJW.i;
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d308f, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
            return new C1165030gJW(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, interfaceC1164900gJJ4);
        }
        if (i == 7) {
            InterfaceC1164900gJJ interfaceC1164900gJJ5 = this.c;
            int i8 = C1165050gJY.i;
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3090, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
            return new C1165050gJY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, interfaceC1164900gJJ5);
        }
        if (i == 8) {
            return C1165090gJc.h2(parent, this.c, this.g, true);
        }
        if (i == 1000002) {
            int i9 = C1165180gJl.b;
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3096, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6);
            return new C1165180gJl(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6);
        }
        if (i == 1000003) {
            SearchIntermediateViewModel intermediateViewModel2 = this.f;
            List<SearchSugEntity> sugList = this.a;
            int i10 = SearchSugFeedbackViewHolder.h;
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(intermediateViewModel2, "intermediateViewModel");
            Intrinsics.checkNotNullParameter(sugList, "sugList");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3097, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7);
            return new SearchSugFeedbackViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7, intermediateViewModel2, sugList);
        }
        if (i == 9) {
            int i11 = C1166860gMT.l;
            InterfaceC1164900gJJ interfaceC1164900gJJ6 = this.c;
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d318a, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8);
            return new C1166860gMT(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8, interfaceC1164900gJJ6);
        }
        return C1165090gJc.h2(parent, this.c, this.g, false);
    }
}
