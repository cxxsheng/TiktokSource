package X;

import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.netapi.apt.miniappSe.service.AbsVideoMessageRequest;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IiB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC478080IiB<T> extends AbsVideoMessageRequest {
    public static final /* synthetic */ int LIZIZ = 0;

    public abstract T LIZJ(T t2, C479190Ijy c479190Ijy);

    public abstract C478070IiA LJ(T t2);

    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public final String getPlatformSessionParam() {
        String appId = this.LIZ.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        String platformSession = InnerHostProcessBridge.getPlatformSession(appId);
        if (platformSession == null) {
            return "";
        }
        return platformSession;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC478080IiB(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    public final Chain<NetResult<C479190Ijy>> LIZLLL(T t2) {
        Chain chainJoin = Chain.Companion.create().map(new ALambdaS587S0200000_11(LJ(t2), (C478070IiA) this, (AbstractC478080IiB<Object>) 82)).join(new ALambdaS948S0100000_11(this, (AbstractC478080IiB<Object>) 191));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(86);
        return chainJoin.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hom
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
