package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView;
import com.ss.android.ugc.aweme.discover.lynx.delegate.SearchBulletDelegate;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "will be remove, use AnnieX")
/* renamed from: X.0YnV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C889060YnV extends AbsSearchViewHolder implements InterfaceC892700YtN, InterfaceC888830Yn8 {
    public static final /* synthetic */ int o = 0;
    public final RecyclerView h;
    public final InterfaceC889500YoD i;
    public final AbstractC1023460cdB<?, ?> j;
    public InterfaceC861170Xjc k;
    public final SearchBackgroundConfig l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f2635m;
    public final Lazy n;

    public C889060YnV() {
        throw null;
    }

    @Override // X.InterfaceC888890YnE
    public final InterfaceC861170Xjc E0() {
        return this.k;
    }

    @Override // X.InterfaceC892700YtN
    public final AbstractC1023460cdB<?, ?> getModel() {
        return this.j;
    }

    @Override // X.InterfaceC892700YtN
    public final SearchBackgroundConfig getSearchBgConfig() {
        return this.l;
    }

    @Override // X.InterfaceC892700YtN
    public final ItemMobParam a() {
        return LJJJIL();
    }

    @Override // X.InterfaceC888830Yn8
    public final void P1() {
        SearchBulletDelegate searchBulletDelegateS2 = s2();
        if (searchBulletDelegateS2 != null) {
            searchBulletDelegateS2.onDestroy();
        }
    }

    @Override // X.InterfaceC887500Ykz
    public final void onViewRecycled() {
        SearchBulletDelegate searchBulletDelegateS2 = s2();
        if (searchBulletDelegateS2 != null) {
            searchBulletDelegateS2.onViewRecycled();
        }
    }

    public final SearchBulletDelegate s2() {
        return (SearchBulletDelegate) this.f2635m.getValue();
    }

    @Override // X.InterfaceC888890YnE
    public final void LLJILLL(InterfaceC861170Xjc interfaceC861170Xjc) {
        this.k = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C889060YnV(RecyclerView recyclerView, C885570Yhs c885570Yhs, BulletWrapperView itemView, AbstractC1023460cdB abstractC1023460cdB) {
        super(itemView);
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.h = recyclerView;
        this.i = c885570Yhs;
        this.j = abstractC1023460cdB;
        this.k = null;
        this.l = null;
        this.f2635m = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(itemView, this, 97));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21((View) itemView, 1063));
    }
}
