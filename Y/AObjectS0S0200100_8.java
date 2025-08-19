package Y;

import X.C0F81;
import X.C0F9G;
import X.C389570F9c;
import X.InterfaceC389700F9p;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.ServerTimeExtra;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.ServiceAccount;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeManageResponse;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public class AObjectS0S0200100_8 implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS0S0200100_8 aObjectS0S0200100_8, Object obj) {
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aObjectS0S0200100_8.l0;
        long j = aObjectS0S0200100_8.j2;
        InterfaceC389700F9p interfaceC389700F9p = (InterfaceC389700F9p) aObjectS0S0200100_8.l1;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (booleanRef.element) {
            CoroutineScope coroutineScope = C0F81.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("subscribeManage: calledResponse, throwable: [");
            sb.append(it.getMessage());
            sb.append(']');
            C0F81.LIZ("CommonSubscribeApi", StringBuilderCache.release(sb), false);
            return Unit.INSTANCE;
        }
        C389570F9c.LIZJ("/aweme/v1/common/subscribe/manage/", j, it);
        CoroutineScope coroutineScope2 = C0F81.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("subscribeManage: throwable: [");
        sb2.append(it.getMessage());
        sb2.append(']');
        C0F81.LIZ("CommonSubscribeApi", StringBuilderCache.release(sb2), false);
        if (interfaceC389700F9p != null) {
            interfaceC389700F9p.onFailure(it);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS0S0200100_8 aObjectS0S0200100_8, Object obj) {
        String str;
        Integer numValueOf;
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aObjectS0S0200100_8.l0;
        long j = aObjectS0S0200100_8.j2;
        InterfaceC389700F9p interfaceC389700F9p = (InterfaceC389700F9p) aObjectS0S0200100_8.l1;
        SubscribeManageResponse it = (SubscribeManageResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        booleanRef.element = true;
        C389570F9c.LIZLLL(j, it, "/aweme/v1/common/subscribe/manage/");
        CoroutineScope coroutineScope = C0F81.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subscribeManage: response: [code: ");
        sb.append(Integer.valueOf(it.LIZ));
        sb.append(", msg: ");
        sb.append(it.LIZIZ);
        sb.append(", logId: ");
        ServerTimeExtra serverTimeExtra = it.LIZJ;
        Integer numValueOf2 = null;
        if (serverTimeExtra != null) {
            str = serverTimeExtra.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", size: ");
        List<ServiceAccount> list = it.LIZLLL;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", thirdPartySize: ");
        List<ServiceAccount> list2 = it.LJ;
        if (list2 != null) {
            numValueOf2 = Integer.valueOf(list2.size());
        }
        sb.append(numValueOf2);
        sb.append(']');
        C0F81.LIZ("CommonSubscribeApi", StringBuilderCache.release(sb), false);
        if (interfaceC389700F9p != null) {
            interfaceC389700F9p.onSuccess(it);
        }
        return Unit.INSTANCE;
    }

    public AObjectS0S0200100_8(Ref.BooleanRef booleanRef, long j, C0F9G c0f9g, int i) {
        this.$t = i;
        this.l0 = booleanRef;
        this.j2 = j;
        this.l1 = c0f9g;
    }
}
