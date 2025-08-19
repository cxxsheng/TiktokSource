package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.ugc.android.cachalot.common.async.controller.AsyncVhManager;
import com.ss.ugc.android.cachalot.core.container.ContainerCore;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.TreeEditApi;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.0Z5r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public interface InterfaceC898280Z5r extends ContainerCore {
    void A();

    int B();

    void C();

    void D(FeedModel feedModel);

    void E(View.OnLayoutChangeListener onLayoutChangeListener);

    void F(Integer num, Integer num2, Integer num3, Integer num4);

    void G();

    int H();

    void I(C0Z6M c0z6m);

    void J(C900590ZEo c900590ZEo);

    void K(FeedModel feedModel);

    void L(C898290Z5s c898290Z5s);

    void LIZ();

    int LIZIZ();

    CachalotCard<?> LIZJ(int i);

    int LIZLLL();

    void LJ(Runnable runnable);

    InterfaceC893430YuY LJFF();

    int LJI();

    void LJIIIZ(a0.b bVar);

    void LJIIJ(View.OnLayoutChangeListener onLayoutChangeListener);

    int LJIIJJI();

    void LJJIJIIJI(FeedStructModel feedStructModel, int i);

    void LJJJJ(FeedStructModel feedStructModel, C0ZF9 c0zf9);

    void LJJJJIZL();

    void LJJJJJL(boolean z);

    void LJJJJL();

    void LJJJJLI();

    void LLZIL();

    void LLZILL(InterfaceC1334190kiM interfaceC1334190kiM);

    void LLZL(int i);

    void LLZLI(FeedStructModel feedStructModel, int i);

    FeedStructModel LLZLL(int i);

    CachalotCard<?> LLZLLIL(FeedStructModel feedStructModel);

    FeedStructModel LLZLLLL(Function2<Object, ? super Long, Boolean> function2, long j);

    TreeEditApi LLZZ();

    Integer LLZZJLIL(FeedStructModel feedStructModel);

    void LLZZLLIL(CharSequence charSequence);

    AsyncVhManager<FeedStructModel> LLZZZIL();

    List<CachalotCard<?>> LLZZZZ();

    void M();

    void N(C0Z51 c0z51);

    void O(FeedStructModel feedStructModel, C0ZFX c0zfx);

    C0Z66 P();

    void Q();

    void R(boolean z);

    void S(C0Z7E c0z7e);

    void T(int i);

    <T> List<T> U(Class<T> cls);

    void V(FeedModel feedModel);

    void W();

    void X(int i);

    void Y(float f, int i);

    void Z(Runnable runnable);

    int a(int i);

    boolean a0();

    void addOnAttachStateChangeListener(View.OnAttachStateChangeListener onAttachStateChangeListener);

    void b(boolean z);

    C1EKV b0();

    void c(FeedModel feedModel);

    int c0(int i, int i2);

    boolean canScrollVertically(int i);

    void clearData();

    void d(C0Z98 c0z98);

    void detach();

    C0Z8N e();

    void e0();

    AbstractC1217050hfQ f();

    void f0();

    int findLastVisibleItemPosition();

    View findViewByPosition(int i);

    void g(boolean z);

    boolean g0();

    int ge();

    FeedModel getData();

    int getFirstVisibleItemPosition();

    int getItemCount();

    int getPaddingBottom();

    RecyclerView getRecyclerView();

    void h(FeedStructModel feedStructModel);

    int i(int i);

    C0Z75 j();

    C1EKV k();

    void l();

    void m(FeedStructModel feedStructModel, int i);

    void n(FeedModel feedModel);

    void o(Function3<? super Integer, ? super Integer, ? super Integer, Unit> function3);

    void onRequest(boolean z);

    void p(C0Z7E c0z7e);

    void q(C888820Yn7 c888820Yn7);

    void r(AbstractC1217050hfQ abstractC1217050hfQ);

    void s(Runnable runnable);

    void scrollBy(int i, int i2);

    void scrollToTop();

    void showLoadMoreError(Exception exc);

    void showLoadMoreLoading();

    void smoothScrollBy(int i, int i2);

    void t(FeedModel feedModel);

    C0Z67 u();

    void v(FeedStructModel feedStructModel, int i);

    boolean w();

    void x(int i);

    void y(Function3<? super Integer, ? super Integer, ? super Integer, Unit> function3);

    void z(C900590ZEo c900590ZEo);
}
