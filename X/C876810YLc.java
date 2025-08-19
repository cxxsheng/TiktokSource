package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0YLc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C876810YLc extends C0YKC {
    public static final /* synthetic */ int L = 0;
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> I;

    /* renamed from: J, reason: collision with root package name */
    public final Integer f2592J;
    public final InterfaceC877000YLv K;

    @Override // X.C0YKC
    public Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> L2() {
        return this.I;
    }

    @Override // X.C0YKC
    public final Integer M2() {
        return this.f2592J;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchVideoCommodityViewHolder
    public final void I2() {
        InterfaceC877000YLv interfaceC877000YLv = this.K;
        if (interfaceC877000YLv != null) {
            interfaceC877000YLv.LJ();
        }
    }

    @Override // X.C0YKC
    public final void K2() {
        InterfaceC877000YLv interfaceC877000YLv = this.K;
        if (interfaceC877000YLv != null) {
            interfaceC877000YLv.LIZIZ();
        }
    }

    @Override // X.C0YKC
    public final void N2(SearchAggregateCommodity searchAggregateCommodity, int i) throws JSONException {
        C0YWY c0ywy;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        super.N2(searchAggregateCommodity, i);
        SearchVideoDataProvider dataProvider = this.h.getDataProvider();
        if (dataProvider != null && (c0ywy = dataProvider.g) != null) {
            long jLIZLLL = c0ywy.LIZLLL();
            InterfaceC877000YLv interfaceC877000YLv = this.K;
            if (interfaceC877000YLv != null) {
                interfaceC877000YLv.LIZLLL(jLIZLLL);
            }
        }
        InterfaceC877000YLv interfaceC877000YLv2 = this.K;
        if (interfaceC877000YLv2 != null) {
            interfaceC877000YLv2.LIZJ();
        }
    }

    @Override // X.C0YKC, com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchVideoCommodityViewHolder, X.InterfaceC877010YLw
    public final void LJLZ(String type, int i, SearchAggregateCommodity searchAggregateCommodity) throws JSONException, NumberFormatException {
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        Intrinsics.checkNotNullParameter(type, "type");
        super.LJLZ(type, i, searchAggregateCommodity);
        AwemeService.LJIJI().LLIIIZ(searchAggregateCommodity.getAweme());
        InterfaceC877000YLv interfaceC877000YLv = this.K;
        if (interfaceC877000YLv != null) {
            interfaceC877000YLv.LJFF(searchAggregateCommodity.getVersion(), searchAggregateCommodity.getAweme(), false);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C876810YLc(int i, View itemView, Fragment fragment, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var, Integer num, String str, Function2 function2) {
        String str2 = str;
        Integer num2 = num;
        Fragment fragment2 = fragment;
        C0Y11 c0y112 = c0y11;
        a0 a0Var2 = a0Var;
        InterfaceC872300Y3t interfaceC872300Y3t2 = (i & 4) != 0 ? null : interfaceC872300Y3t;
        a0Var2 = (i & 8) != 0 ? null : a0Var2;
        c0y112 = (i & 16) != 0 ? null : c0y112;
        fragment2 = (i & 32) != 0 ? null : fragment2;
        num2 = (i & 64) != 0 ? null : num2;
        str2 = (i & 128) != 0 ? null : str2;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super(itemView, fragment2, interfaceC872300Y3t2, c0y112, a0Var2, num2, str2, function2);
        this.I = function2;
        this.f2592J = num2;
        itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0YLj
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                InterfaceC877000YLv interfaceC877000YLv = this.a.K;
                if (interfaceC877000YLv != null) {
                    interfaceC877000YLv.LIZ();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Long l;
                Intrinsics.checkNotNullParameter(v, "v");
                SearchVideoDataProvider dataProvider = this.a.h.getDataProvider();
                if (dataProvider != null && (l = dataProvider.e) != null) {
                    C876810YLc c876810YLc = this.a;
                    long jLongValue = l.longValue();
                    InterfaceC877000YLv interfaceC877000YLv = c876810YLc.K;
                    if (interfaceC877000YLv != null) {
                        interfaceC877000YLv.LJI(jLongValue);
                    }
                }
            }
        });
        SearchVideoDataProvider dataProvider = this.h.getDataProvider();
        if (dataProvider != null) {
            dataProvider.k = new C0Y11() { // from class: X.0YLy
                @Override // X.C0Y11
                public final void IU(Aweme aweme) {
                }

                @Override // X.C0Y11
                public final void jb() {
                }
            };
        }
        ICommercialFlowFeedService iCommercialFlowFeedServiceLIZ = CommercialFlowFeedService.LIZ();
        this.K = iCommercialFlowFeedServiceLIZ != null ? iCommercialFlowFeedServiceLIZ.LJIJJLI(getContext(), itemView) : null;
    }
}
