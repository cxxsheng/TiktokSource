package X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.FeedViewSignal;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.search.model.card.ISearchData;
import com.ss.ugc.android.cachalot.api.ICachalotCard;
import com.ss.ugc.android.cachalot.common.async.controller.AsyncVhManager;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0Ys0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public interface InterfaceC891850Ys0<DATA> {
    void A(String str, Object obj);

    void I(AbstractC887460Ykv<?> abstractC887460Ykv, int i);

    int LIZIZ();

    AbstractC887460Ykv<?> LIZJ(int i);

    int LIZLLL();

    InterfaceC893430YuY LJFF();

    ICachalotCard LJIIL(Function1<? super FeedStructModel, Boolean> function1);

    String LJJ(FeedStructModel feedStructModel);

    ICachalotCard LJJIII(FeedStructModel feedStructModel);

    void LJJIIJ(DATA data);

    View LJJIJL();

    void LJJIL();

    String LJJJI();

    void LJJJJJL(boolean z);

    void LJJJJL();

    void LJJJJLI(InterfaceC893530Yui interfaceC893530Yui);

    InterfaceC884120YfX LJJLIIIJJIZ();

    void LJLI(C0ZFY c0zfy);

    void LJLLLLLL(InterfaceC893530Yui interfaceC893530Yui);

    void LLII(LifecycleOwner lifecycleOwner, Observer<FeedViewSignal> observer);

    C898340Z5x LLIIJI();

    void LLILL(AbstractC887460Ykv<?> abstractC887460Ykv, int i);

    void LLIZLLLIL(int i, Function1<? super FeedModel, Unit> function1);

    C0YR8 LLJJIJIIJIL();

    void LLJLIL(C0ZFY c0zfy);

    void LLLF(DATA data, C1184720gpH<DATA> c1184720gpH);

    long LLLFZ();

    ISearchData LLLII(int i);

    void LLLLLLL();

    C1183010gmW LLLLZLL(long j);

    void LLLLZLLLI(boolean z);

    void LLZIL();

    void LLZILL(InterfaceC1334190kiM interfaceC1334190kiM);

    void LLZL(int i);

    <T> T LLZLI(Class<T> cls);

    FeedStructModel LLZLL(int i);

    ICachalotCard LLZLLIL(FeedStructModel feedStructModel);

    FeedStructModel LLZLLLL(Function2<Object, ? super Long, Boolean> function2, long j);

    Integer LLZZJLIL(FeedStructModel feedStructModel);

    void LLZZLLIL(CharSequence charSequence);

    AsyncVhManager<FeedStructModel> LLZZZIL();

    List<CachalotCard<?>> LLZZZZ();

    int P();

    void Z();

    InterfaceC896970Z0q a0();

    void b(boolean z);

    void clearData();

    RecyclerViewAbstract e();

    <T> void f(Class<T> cls, Function0<? extends T> function0);

    View getFeedView();

    int getFirstVisibleItemPosition();

    int getItemCount();

    Integer getPaddingBottom();

    Object getParam(String str);

    Integer o(Context context);
}
