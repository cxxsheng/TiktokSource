package Y;

import X.AbstractC1184590gp4;
import X.C1184670gpC;
import X.InterfaceC1184650gpA;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class AContinuationS72S0400000_26 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS72S0400000_26 aContinuationS72S0400000_26, Task task) {
        Set<InterfaceC1184650gpA> set = (Set) aContinuationS72S0400000_26.l0;
        RequestType requestType = (RequestType) aContinuationS72S0400000_26.l1;
        AbstractC1184590gp4 abstractC1184590gp4 = (AbstractC1184590gp4) aContinuationS72S0400000_26.l2;
        Map map = (Map) aContinuationS72S0400000_26.l3;
        for (InterfaceC1184650gpA interfaceC1184650gpA : set) {
            ResponseType responseType = abstractC1184590gp4.LIZIZ;
            Object result = task.getResult();
            Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
            interfaceC1184650gpA.LIZIZ(requestType, responseType, result, map);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS72S0400000_26 aContinuationS72S0400000_26, Task task) {
        Set<InterfaceC1184650gpA> set = (Set) aContinuationS72S0400000_26.l0;
        RequestType requestType = (RequestType) aContinuationS72S0400000_26.l1;
        AbstractC1184590gp4 abstractC1184590gp4 = (AbstractC1184590gp4) aContinuationS72S0400000_26.l2;
        Map map = (Map) aContinuationS72S0400000_26.l3;
        for (InterfaceC1184650gpA interfaceC1184650gpA : set) {
            ResponseType responseType = abstractC1184590gp4.LIZIZ;
            Object result = task.getResult();
            Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
            interfaceC1184650gpA.LIZIZ(requestType, responseType, result, map);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$2(AContinuationS72S0400000_26 aContinuationS72S0400000_26, Task task) {
        CachalotALog.LJ(((AbstractC1184590gp4) aContinuationS72S0400000_26.l0).LJ, "BaseNetworkCore.doRequest.continueWith handlerInBackground.forEach");
        Set<InterfaceC1184650gpA> set = (Set) aContinuationS72S0400000_26.l1;
        AbstractC1184590gp4 abstractC1184590gp4 = (AbstractC1184590gp4) aContinuationS72S0400000_26.l0;
        RequestType requestType = (RequestType) aContinuationS72S0400000_26.l2;
        Map map = (Map) aContinuationS72S0400000_26.l3;
        for (InterfaceC1184650gpA interfaceC1184650gpA : set) {
            String str = abstractC1184590gp4.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("call background executor ");
            sb.append(interfaceC1184650gpA);
            sb.append(".then");
            CachalotALog.LJ(str, StringBuilderCache.release(sb));
            ResponseType responseType = abstractC1184590gp4.LIZIZ;
            Object result = task.getResult();
            Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
            interfaceC1184650gpA.LIZIZ(requestType, responseType, result, map);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$3(AContinuationS72S0400000_26 aContinuationS72S0400000_26, Task task) {
        CachalotALog.LJ(((AbstractC1184590gp4) aContinuationS72S0400000_26.l0).LJ, "BaseNetworkCore.doRequest.continueWith handlerInUIThread.forEach");
        Set<InterfaceC1184650gpA> set = (Set) aContinuationS72S0400000_26.l1;
        AbstractC1184590gp4 abstractC1184590gp4 = (AbstractC1184590gp4) aContinuationS72S0400000_26.l0;
        RequestType requestType = (RequestType) aContinuationS72S0400000_26.l2;
        Map map = (Map) aContinuationS72S0400000_26.l3;
        for (InterfaceC1184650gpA interfaceC1184650gpA : set) {
            String str = abstractC1184590gp4.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("call ui executor ");
            sb.append(interfaceC1184650gpA);
            sb.append(".then");
            CachalotALog.LJ(str, StringBuilderCache.release(sb));
            ResponseType responseType = abstractC1184590gp4.LIZIZ;
            Object result = task.getResult();
            Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
            interfaceC1184650gpA.LIZIZ(requestType, responseType, result, map);
        }
        return Unit.INSTANCE;
    }

    public AContinuationS72S0400000_26(Set set, RequestType requestType, C1184670gpC c1184670gpC, Map map, int i) {
        this.$t = i;
        this.l0 = set;
        this.l1 = requestType;
        this.l2 = c1184670gpC;
        this.l3 = map;
    }

    public AContinuationS72S0400000_26(AbstractC1184590gp4 abstractC1184590gp4, AbstractC1184590gp4<T> abstractC1184590gp42, Set<InterfaceC1184650gpA> set, RequestType requestType, Map<String, Object> map, boolean z) {
        this.$t = z ? 1 : 0;
        this.l0 = abstractC1184590gp4;
        this.l1 = abstractC1184590gp42;
        this.l2 = set;
        this.l3 = requestType;
    }
}
