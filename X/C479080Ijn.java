package X;

import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.netapi.apt.miniappSe.service.AbsLiveMessageRequest;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS75S0200100_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ijn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C479080Ijn extends AbsLiveMessageRequest {
    public static final /* synthetic */ int LIZIZ = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C479080Ijn(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    public final Chain LIZIZ(C488380Iyn liveMountInfo) {
        Intrinsics.checkNotNullParameter(liveMountInfo, "liveMountInfo");
        Chain chainJoin = Chain.Companion.create().map(new ALambdaS75S0200100_11(this, liveMountInfo, 6000L, 4)).join(new ALambdaS948S0100000_11(this, 168));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(75);
        return chainJoin.catchJava(Throwable.class, new ICnCall() { // from class: X.0HoW
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }
}
