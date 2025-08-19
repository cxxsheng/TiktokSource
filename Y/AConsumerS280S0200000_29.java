package Y;

import X.AbstractC2312141FVp;
import X.C1365150lWI;
import X.C1365160lWJ;
import X.C1368230lbG;
import X.InterfaceC546960LQl;
import X.InterfaceC568000M9j;
import android.os.SystemClock;
import com.bytedance.creativex.mediaimport.view.internal.main.MaterialSelectView;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.FilterState;
import com.ss.android.ugc.aweme.filter.view.internal.main.IFilterListViewSelectionViewModel;
import io.reactivex.functions.Consumer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class AConsumerS280S0200000_29 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS280S0200000_29 aConsumerS280S0200000_29, Object obj) {
        AbstractC2312141FVp<InterfaceC568000M9j> abstractC2312141FVp = (AbstractC2312141FVp) obj;
        MaterialSelectView materialSelectView = (MaterialSelectView) aConsumerS280S0200000_29.l0;
        Intrinsics.checkNotNull(abstractC2312141FVp);
        materialSelectView.onListItemClickEvent(abstractC2312141FVp, (InterfaceC546960LQl) aConsumerS280S0200000_29.l1);
    }

    public static final void accept$1(AConsumerS280S0200000_29 aConsumerS280S0200000_29, Object obj) {
        FilterBean filterBean;
        List filterInfoEvent = (List) obj;
        Intrinsics.checkNotNullParameter(filterInfoEvent, "filterInfoEvent");
        C1365160lWJ c1365160lWJ = (C1365160lWJ) aConsumerS280S0200000_29.l0;
        for (Object obj2 : filterInfoEvent) {
            C1368230lbG c1368230lbG = ((C1365150lWI) obj2).LIZIZ;
            if (c1368230lbG.LIZIZ == FilterState.FILTER_STATE_DOWNLOAD_SUCCESS && (filterBean = c1365160lWJ.d) != null && filterBean.getId() == c1368230lbG.LIZ) {
                if (obj2 != null) {
                    C1365160lWJ c1365160lWJ2 = (C1365160lWJ) aConsumerS280S0200000_29.l0;
                    IFilterListViewSelectionViewModel.FilterSelectReason filterSelectReason = (IFilterListViewSelectionViewModel.FilterSelectReason) aConsumerS280S0200000_29.l1;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    FilterBean filterBean2 = c1365160lWJ2.d;
                    if (filterBean2 != null) {
                        Long l = c1365160lWJ2.f.get(filterBean2.getId());
                        if (l != null) {
                            jElapsedRealtime = l.longValue();
                        }
                        c1365160lWJ2.f.remove(filterBean2.getId());
                    }
                    c1365160lWJ2.Yk1(jElapsedRealtime, c1365160lWJ2.d, false, filterSelectReason);
                    return;
                }
                return;
            }
        }
    }

    public AConsumerS280S0200000_29(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
