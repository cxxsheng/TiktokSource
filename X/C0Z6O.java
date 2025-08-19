package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.api.ICachalotCard;
import com.ss.ugc.android.cachalot.common.async.controller.AsyncVhManager;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedModelPatchOp;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.model.TreeEditApi;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import com.ss.ugc.android.cachalot.core.renderpipeline.RenderCombinedType;
import com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipelineManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z6O, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z6O implements C0Z65 {
    public final ViewGroup a;
    public C0Z51 b;
    public CachalotCard<?> c;
    public Function1<? super FeedModel, Unit> d;
    public Function1<? super FeedModel, Unit> e;
    public Function1<? super FeedModel, Unit> f;
    public final View g;
    public CachalotContext h;

    @Override // X.InterfaceC898280Z5r
    public final void A() {
    }

    @Override // X.InterfaceC898280Z5r
    public final int B() {
        return 0;
    }

    @Override // X.InterfaceC898280Z5r
    public final void C() {
    }

    @Override // X.InterfaceC898280Z5r
    public final void D(FeedModel feedModel) {
    }

    @Override // X.InterfaceC898280Z5r
    public final void E(View.OnLayoutChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC898280Z5r
    public final void F(Integer num, Integer num2, Integer num3, Integer num4) {
    }

    @Override // X.InterfaceC898280Z5r
    public final void G() {
    }

    @Override // X.InterfaceC898280Z5r
    public final int H() {
        return 0;
    }

    @Override // X.InterfaceC898280Z5r
    public final void I(C0Z6M rvPrefetchTraceRecorder) {
        Intrinsics.checkNotNullParameter(rvPrefetchTraceRecorder, "rvPrefetchTraceRecorder");
    }

    @Override // X.InterfaceC898280Z5r
    public final void J(C900590ZEo listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC898280Z5r
    public final void K(FeedModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC898280Z5r
    public final void L(C898290Z5s loadMoreFunction) {
        Intrinsics.checkNotNullParameter(loadMoreFunction, "loadMoreFunction");
    }

    @Override // X.InterfaceC898280Z5r
    public final void LIZ() {
    }

    @Override // X.InterfaceC898280Z5r
    public final int LIZIZ() {
        return 0;
    }

    @Override // X.InterfaceC898280Z5r
    public final CachalotCard<?> LIZJ(int i) {
        return null;
    }

    @Override // X.InterfaceC898280Z5r
    public final int LIZLLL() {
        return 0;
    }

    @Override // X.InterfaceC898280Z5r
    public final void LJ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
    }

    @Override // X.InterfaceC898280Z5r
    public final InterfaceC893430YuY LJFF() {
        return null;
    }

    @Override // X.InterfaceC898280Z5r
    public final int LJI() {
        return -1;
    }

    @Override // X.InterfaceC896970Z0q
    public final Integer LJII(RenderInfoItem renderInfoItem) {
        Intrinsics.checkNotNullParameter(renderInfoItem, "renderInfoItem");
        return null;
    }

    @Override // X.InterfaceC898280Z5r
    public final void LJIIIZ(a0.b runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
    }

    @Override // X.InterfaceC898280Z5r
    public final void LJIIJ(View.OnLayoutChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC898280Z5r
    public final int LJIIJJI() {
        return 0;
    }

    @Override // X.InterfaceC896970Z0q
    public final ICachalotCard LJIIL(Function1<? super FeedStructModel, Boolean> condition) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        return null;
    }

    @Override // com.ss.ugc.android.cachalot.core.container.ContainerCore
    public final void LJIILIIL(boolean z) {
    }

    @Override // X.InterfaceC896970Z0q
    public final void LJIILJJIL() {
    }

    @Override // com.ss.ugc.android.cachalot.core.container.ContainerCore
    public final FeedModel LJIJJLI() {
        return null;
    }

    @Override // X.InterfaceC898280Z5r
    public final void LJJIJIIJI(FeedStructModel node, int i) {
        Intrinsics.checkNotNullParameter(node, "node");
    }

    @Override // X.InterfaceC898280Z5r
    public final void LJJJJ(FeedStructModel node, C0ZF9 c0zf9) {
        Intrinsics.checkNotNullParameter(node, "node");
    }

    @Override // X.InterfaceC898280Z5r
    public final void LJJJJIZL() {
    }

    @Override // X.InterfaceC898280Z5r
    public final void LJJJJJL(boolean z) {
    }

    @Override // X.InterfaceC898280Z5r
    public final void LJJJJL() {
    }

    @Override // X.InterfaceC898280Z5r
    public final void LJJJJLI() {
    }

    @Override // X.C0Z63
    public final void LLJJIJIIJIL() {
    }

    @Override // X.C0Z63
    public final void LLJLL(int i, List<FeedStructModel> data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.C0Z63
    public final void LLLI(List<FeedStructModel> data, List<FeedModelPatchOp> ops) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(ops, "ops");
    }

    @Override // X.C0Z63
    public final void LLLIZZ() {
    }

    @Override // X.InterfaceC898280Z5r
    public final void LLZIL() {
    }

    @Override // X.InterfaceC898280Z5r
    public final void LLZILL(InterfaceC1334190kiM loadMoreStatusViewCreator) {
        Intrinsics.checkNotNullParameter(loadMoreStatusViewCreator, "loadMoreStatusViewCreator");
    }

    @Override // X.InterfaceC898280Z5r
    public final void LLZL(int i) {
    }

    @Override // X.InterfaceC898280Z5r
    public final void LLZLI(FeedStructModel node, int i) {
        Intrinsics.checkNotNullParameter(node, "node");
    }

    @Override // X.InterfaceC898280Z5r
    public final FeedStructModel LLZLL(int i) {
        return null;
    }

    @Override // X.InterfaceC898280Z5r
    public final CachalotCard<?> LLZLLIL(FeedStructModel node) {
        Intrinsics.checkNotNullParameter(node, "node");
        return null;
    }

    @Override // X.InterfaceC898280Z5r, X.InterfaceC896970Z0q
    public final TreeEditApi LLZZ() {
        return null;
    }

    @Override // X.InterfaceC898280Z5r
    public final void LLZZLLIL(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // X.InterfaceC898280Z5r
    public final AsyncVhManager<FeedStructModel> LLZZZIL() {
        return null;
    }

    @Override // X.InterfaceC898280Z5r
    public final void M() {
    }

    @Override // X.InterfaceC898280Z5r
    public final void O(FeedStructModel node, C0ZFX c0zfx) {
        Intrinsics.checkNotNullParameter(node, "node");
    }

    @Override // X.InterfaceC898280Z5r
    public final C0Z66 P() {
        return null;
    }

    @Override // X.InterfaceC898280Z5r
    public final void Q() {
    }

    @Override // X.InterfaceC898280Z5r
    public final void R(boolean z) {
    }

    @Override // X.InterfaceC898280Z5r
    public final void T(int i) {
    }

    @Override // X.InterfaceC898280Z5r
    public final void V(FeedModel feedModel) {
        Intrinsics.checkNotNullParameter(feedModel, "feedModel");
    }

    @Override // X.InterfaceC898280Z5r
    public final void W() {
    }

    @Override // X.InterfaceC898280Z5r
    public final void X(int i) {
    }

    @Override // X.InterfaceC898280Z5r
    public final void Y(float f, int i) {
    }

    @Override // X.InterfaceC898280Z5r
    public final void Z(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
    }

    @Override // X.InterfaceC898280Z5r
    public final int a(int i) {
        return -1;
    }

    @Override // X.InterfaceC898280Z5r
    public final boolean a0() {
        return false;
    }

    @Override // X.InterfaceC898280Z5r
    public final void addOnAttachStateChangeListener(View.OnAttachStateChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC898280Z5r
    public final void b(boolean z) {
    }

    @Override // X.InterfaceC898280Z5r
    public final C1EKV b0() {
        return null;
    }

    @Override // X.InterfaceC898280Z5r
    public final void c(FeedModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC898280Z5r
    public final int c0(int i, int i2) {
        return -1;
    }

    @Override // X.InterfaceC898280Z5r
    public final boolean canScrollVertically(int i) {
        return false;
    }

    @Override // X.InterfaceC898280Z5r
    public final void clearData() {
    }

    @Override // X.InterfaceC898280Z5r
    public final void d(C0Z98 loadMoreListener) {
        Intrinsics.checkNotNullParameter(loadMoreListener, "loadMoreListener");
    }

    @Override // X.InterfaceC898280Z5r
    public final void detach() {
    }

    @Override // X.InterfaceC898280Z5r
    public final C0Z8N e() {
        return null;
    }

    @Override // X.InterfaceC898280Z5r
    public final void e0() {
    }

    @Override // X.InterfaceC898280Z5r
    public final AbstractC1217050hfQ f() {
        return null;
    }

    @Override // X.InterfaceC898280Z5r
    public final void f0() {
    }

    @Override // X.InterfaceC898280Z5r
    public final int findLastVisibleItemPosition() {
        return 0;
    }

    @Override // X.InterfaceC898280Z5r
    public final View findViewByPosition(int i) {
        return null;
    }

    @Override // X.InterfaceC898280Z5r
    public final void g(boolean z) {
    }

    @Override // X.InterfaceC898280Z5r
    public final boolean g0() {
        return false;
    }

    @Override // X.InterfaceC898280Z5r
    public final int ge() {
        return 0;
    }

    @Override // X.InterfaceC898280Z5r
    public final FeedModel getData() {
        return null;
    }

    @Override // X.InterfaceC898280Z5r
    public final int getFirstVisibleItemPosition() {
        return 0;
    }

    @Override // X.InterfaceC898280Z5r
    public final int getItemCount() {
        return 1;
    }

    @Override // X.InterfaceC898280Z5r
    public final int getPaddingBottom() {
        return 0;
    }

    @Override // X.InterfaceC898280Z5r
    public final RecyclerView getRecyclerView() {
        return null;
    }

    @Override // X.InterfaceC898280Z5r
    public final void h(FeedStructModel node) {
        Intrinsics.checkNotNullParameter(node, "node");
    }

    @Override // X.InterfaceC898280Z5r
    public final int i(int i) {
        return 0;
    }

    @Override // X.InterfaceC898280Z5r
    public final C0Z75 j() {
        return null;
    }

    @Override // X.InterfaceC898280Z5r
    public final C1EKV k() {
        return null;
    }

    @Override // X.InterfaceC898280Z5r
    public final void l() {
    }

    @Override // X.InterfaceC898280Z5r
    public final void m(FeedStructModel node, int i) {
        Intrinsics.checkNotNullParameter(node, "node");
    }

    @Override // X.InterfaceC898280Z5r
    public final void n(FeedModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC898280Z5r
    public final void onRequest(boolean z) {
    }

    @Override // X.InterfaceC898280Z5r
    public final void p(C0Z7E observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // X.InterfaceC898280Z5r
    public final void q(C888820Yn7 recycledViewPool) {
        Intrinsics.checkNotNullParameter(recycledViewPool, "recycledViewPool");
    }

    @Override // X.InterfaceC898280Z5r
    public final void r(AbstractC1217050hfQ abstractC1217050hfQ) {
    }

    @Override // X.InterfaceC898280Z5r
    public final void s(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
    }

    @Override // X.InterfaceC898280Z5r
    public final void scrollBy(int i, int i2) {
    }

    @Override // X.InterfaceC898280Z5r
    public final void scrollToTop() {
    }

    @Override // X.InterfaceC898280Z5r
    public final void showLoadMoreError(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // X.InterfaceC898280Z5r
    public final void showLoadMoreLoading() {
    }

    @Override // X.InterfaceC898280Z5r
    public final void smoothScrollBy(int i, int i2) {
    }

    @Override // X.InterfaceC898280Z5r
    public final C0Z67 u() {
        return null;
    }

    @Override // X.InterfaceC898280Z5r
    public final void v(FeedStructModel node, int i) {
        Intrinsics.checkNotNullParameter(node, "node");
    }

    @Override // X.InterfaceC898280Z5r
    public final boolean w() {
        return false;
    }

    @Override // X.InterfaceC898280Z5r
    public final void x(int i) {
    }

    @Override // X.InterfaceC898280Z5r
    public final void z(C900590ZEo listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.ss.ugc.android.cachalot.core.container.ContainerCore
    public final CachalotContext LJIILL() {
        return this.h;
    }

    @Override // com.ss.ugc.android.cachalot.core.container.ContainerCore
    public final View getView() {
        return this.g;
    }

    @Override // com.ss.ugc.android.cachalot.core.container.ContainerCore
    public final CachalotContext LJIJJ() {
        CachalotContext cachalotContext = this.h;
        Intrinsics.checkNotNull(cachalotContext);
        return cachalotContext;
    }

    @Override // X.InterfaceC898280Z5r
    public final List<CachalotCard<?>> LLZZZZ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC898280Z5r
    public final void N(C0Z51 c0z51) {
        this.b = c0z51;
    }

    @Override // X.C0Z64
    public final void LJIIIIZZ(Function1<? super FeedModel, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.f = function1;
    }

    @Override // X.C0Z64
    public final void LJIIZILJ(Function1<? super FeedModel, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.d = function1;
    }

    @Override // X.C0Z64
    public final void LJIJI(Function1<? super FeedModel, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.e = function1;
    }

    @Override // X.InterfaceC898280Z5r
    public final Integer LLZZJLIL(FeedStructModel structModel) {
        Intrinsics.checkNotNullParameter(structModel, "structModel");
        return null;
    }

    @Override // X.InterfaceC898280Z5r
    public final void S(C0Z7E observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // X.InterfaceC898280Z5r
    public final void o(Function3<? super Integer, ? super Integer, ? super Integer, Unit> fetchCardInfo) {
        Intrinsics.checkNotNullParameter(fetchCardInfo, "fetchCardInfo");
    }

    @Override // X.InterfaceC898280Z5r
    public final void y(Function3<? super Integer, ? super Integer, ? super Integer, Unit> fetchCardInfo) {
        Intrinsics.checkNotNullParameter(fetchCardInfo, "fetchCardInfo");
    }

    @Override // X.InterfaceC898280Z5r
    public final <T> List<T> U(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return new ArrayList();
    }

    public C0Z6O(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        this.a = frameLayout;
        AFLambdaS379S0000000_21.get$arr$(126);
        AFLambdaS379S0000000_21.get$arr$(NitaOptAB.OPEN_ALL);
        AFLambdaS379S0000000_21.get$arr$(125);
        this.g = frameLayout;
    }

    @Override // X.InterfaceC898280Z5r
    public final void t(FeedModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.getFlatList().size() > 0) {
            if (this.c == null) {
                CachalotContext cachalotContext = this.h;
                Intrinsics.checkNotNull(cachalotContext);
                RenderPipelineManager.IContext iContext = cachalotContext.LJ;
                CachalotContext cachalotContext2 = this.h;
                Intrinsics.checkNotNull(cachalotContext2);
                RenderCombinedType combinedType = iContext.getCombinedType(cachalotContext2, data.getFlatList().get(0));
                CachalotContext cachalotContext3 = this.h;
                Intrinsics.checkNotNull(cachalotContext3);
                RenderPipelineManager.IContext iContext2 = cachalotContext3.LJ;
                CachalotContext cachalotContext4 = this.h;
                Intrinsics.checkNotNull(cachalotContext4);
                CachalotCard<?> cachalotCardCreateCard = iContext2.createCard(cachalotContext4, this.a, combinedType);
                this.c = cachalotCardCreateCard;
                this.a.addView(cachalotCardCreateCard.getView());
            }
            CachalotCard<?> cachalotCard = this.c;
            if (cachalotCard != null) {
                CachalotCard.bind$default(cachalotCard, data.getFlatList().get(0), 0, false, false, 8, null);
            }
        }
    }

    @Override // X.InterfaceC898280Z5r
    public final FeedStructModel LLZLLLL(Function2<Object, ? super Long, Boolean> condition, long j) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        return null;
    }

    @Override // X.InterfaceC896970Z0q
    public final Runnable LJIJ(String renderType, String cardType) {
        Intrinsics.checkNotNullParameter(renderType, "renderType");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        return new Runnable() { // from class: X.0Z6P
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
            }
        };
    }
}
