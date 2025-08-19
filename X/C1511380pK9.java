package X;

import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pK9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1511380pK9 extends ViewOnAttachStateChangeListenerC2343011Ggq {

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f3398m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public Map<String, ? extends Object> q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1511380pK9(C2321541FnJ itemView, Function0 checkShowListener, LiveGoodsShelvesViewModel liveGoodsShelvesViewModel) {
        Set<C2321541FnJ> setBl1;
        super(itemView, checkShowListener, liveGoodsShelvesViewModel);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(checkShowListener, "checkShowListener");
        this.f3398m = LazyKt__LazyJVMKt.lazy(new ALambdaS556S0200000_31(liveGoodsShelvesViewModel, this, 46));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS556S0200000_31(liveGoodsShelvesViewModel, this, 45));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS556S0200000_31(liveGoodsShelvesViewModel, this, 48));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS556S0200000_31(liveGoodsShelvesViewModel, this, 47));
        if (liveGoodsShelvesViewModel != null && (setBl1 = liveGoodsShelvesViewModel.bl1()) != null) {
            setBl1.add(itemView);
        }
    }
}
