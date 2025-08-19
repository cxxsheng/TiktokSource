package X;

import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IaY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C473350IaY<T, R> implements ICnCall {
    public final /* synthetic */ Function2<Flow, Throwable, R> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C473350IaY(Function2<? super Flow, Throwable, ? extends R> function2) {
        this.LIZ = function2;
    }

    @Override // com.bytedance.bdp.appbase.chain.ICnCall
    public final Object call(Object param, Flow flow) {
        Function2<Flow, Throwable, R> function2 = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(flow, "flow");
        Intrinsics.checkNotNullExpressionValue(param, "param");
        return function2.invoke(flow, param);
    }
}
