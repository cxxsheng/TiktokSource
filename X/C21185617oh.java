package X;

import com.bytedance.android.live.recharge.order.Order;
import io.reactivex.functions.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17oh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final /* synthetic */ class C21185617oh implements Predicate {
    public final /* synthetic */ Function1 a;

    @Override // io.reactivex.functions.Predicate
    public final /* synthetic */ boolean test(Object obj) {
        return ((Boolean) this.a.invoke(obj)).booleanValue();
    }

    public C21185617oh() {
        C21185517og function = new Function1<Order.State, Boolean>() { // from class: X.17og
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(Order.State state) {
                Order.State it = state;
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(it.isClosed());
            }
        };
        Intrinsics.checkNotNullParameter(function, "function");
        this.a = function;
    }
}
