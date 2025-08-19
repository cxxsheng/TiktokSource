package X;

import android.view.View;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.feedback.IFeedbackEntrance;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YjF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886420YjF extends AbsSearchViewHolder implements InterfaceC886250Yiy, InterfaceC887450Yku, InterfaceC869960Xxn {
    public static final /* synthetic */ int u = 0;
    public SearchMixFeed h;
    public InterfaceC871420Y0j i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f2631m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public SearchResultParam r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f2632t;

    @Override // X.InterfaceC886250Yiy
    public final void LLLIIL() {
    }

    @Override // X.InterfaceC887450Yku
    public final IFeedbackEntrance g() {
        return null;
    }

    @Override // X.InterfaceC886250Yiy
    public final Aweme getAwemeInfo() {
        return null;
    }

    @Override // X.InterfaceC886250Yiy
    public final boolean isAttached() {
        return false;
    }

    @Override // X.InterfaceC886250Yiy
    public final SearchResultParam LJJ() {
        return this.r;
    }

    @Override // X.InterfaceC886250Yiy
    public final int LJIIZILJ() {
        return getLayoutPosition();
    }

    @Override // X.InterfaceC887450Yku
    public final InterfaceC887030YkE LJJJJZI() {
        return LJLJI();
    }

    @Override // X.InterfaceC887450Yku
    public final IFeedbackEntrance LJLJI() {
        return (IFeedbackEntrance) this.f2632t.getValue();
    }

    @Override // X.InterfaceC869960Xxn
    public final void LLZZZZ(InterfaceC871420Y0j interfaceC871420Y0j) {
        this.i = interfaceC871420Y0j;
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C886420YjF(View itemView) {
        super(C0YN4.LIZLLL(itemView));
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 1022));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 1021));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 1023));
        this.f2631m = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 1016));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 1015));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 1019));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 1018));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 1020));
        this.s = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(562));
        this.f2632t = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1017));
    }
}
