package Y;

import X.C447950Hag;
import X.C458800HsB;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RoutesConfig;
import com.ss.aweme.paas.CallScope;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.process.helper.AsyncIpcHandler;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public class AObjectS301S0100000_10 implements Function1 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public AObjectS301S0100000_10(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$3(AObjectS301S0100000_10 aObjectS301S0100000_10, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new ARunnableS346S0100000_10((C458800HsB) aObjectS301S0100000_10.l0, 17));
        return callScope.onDefault(new ARunnableS171S0000000_50(10));
    }

    public static final Object invoke$0(AObjectS301S0100000_10 aObjectS301S0100000_10, Object obj) {
        Integer num = (Integer) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openGameLiveAuthH5: authorize return=");
        sb.append(num);
        AppBrandLogger.i("GLive.server.activity", StringBuilderCache.release(sb));
        if (((AsyncIpcHandler) aObjectS301S0100000_10.l0) != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("live_action_code", num.intValue());
            ((AsyncIpcHandler) aObjectS301S0100000_10.l0).callback(bundle, true);
            return null;
        }
        return null;
    }

    public static final Object invoke$1(AObjectS301S0100000_10 aObjectS301S0100000_10, Object obj) {
        RoutesConfig routesConfig = (RoutesConfig) aObjectS301S0100000_10.l0;
        CallScope callScope = (CallScope) obj;
        callScope.on(4, new AObjectS492S0100000_10(routesConfig, 0));
        callScope.on(5, new AObjectS492S0100000_10(routesConfig, 1));
        return callScope.onDefault(new AObjectS492S0100000_10(routesConfig, 2));
    }

    public static final Object invoke$2(AObjectS301S0100000_10 aObjectS301S0100000_10, Object obj) {
        CallScope callScope = (CallScope) obj;
        ARunnableS346S0100000_10 aRunnableS346S0100000_10 = new ARunnableS346S0100000_10((C447950Hag) aObjectS301S0100000_10.l0, 9);
        callScope.on(5, aRunnableS346S0100000_10);
        callScope.on(4, aRunnableS346S0100000_10);
        callScope.on(6, aRunnableS346S0100000_10);
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }
}
