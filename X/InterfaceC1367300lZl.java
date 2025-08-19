package X;

import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.FilterState;
import com.ss.android.ugc.aweme.filter.view.internal.main.IFilterListViewSelectionViewModel;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0lZl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public interface InterfaceC1367300lZl extends InterfaceC1367320lZn {
    void LIZ();

    void LIZIZ(FilterBean filterBean, IFilterListViewSelectionViewModel.FilterSelectReason filterSelectReason);

    Observable<FilterBean> LJII();

    void LJIIIIZZ(FilterBean filterBean);

    void LJIIIZ(FilterBean filterBean, FilterState filterState);

    void LJIIL(FilterBean filterBean);

    void LJIILL(Function2<? super FilterBean, ? super FilterState, Unit> function2);

    Observable<C0D8K<C1359830lNi>> LJJI();

    Observable<FilterBean> LJJIIJ();

    FilterBean getSelected();
}
