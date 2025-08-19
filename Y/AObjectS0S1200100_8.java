package Y;

import X.C0F81;
import X.C0F9N;
import X.C0F9Z;
import X.C389570F9c;
import X.InterfaceC389700F9p;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.ServerTimeExtra;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.ServiceAccount;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeGetResponse;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeManageDetailResponse;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribePop;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribePopResponse;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public class AObjectS0S1200100_8 implements Function1 {
    public final int $t;
    public long j3;
    public Object l1;
    public Object l2;
    public String s0;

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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS0S1200100_8 aObjectS0S1200100_8, Object obj) {
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aObjectS0S1200100_8.l1;
        String str = aObjectS0S1200100_8.s0;
        long j = aObjectS0S1200100_8.j3;
        InterfaceC389700F9p interfaceC389700F9p = (InterfaceC389700F9p) aObjectS0S1200100_8.l2;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (booleanRef.element) {
            CoroutineScope coroutineScope = C0F81.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("subscribeManageDetail: calledResponse, request: [serviceAccountId: ");
            sb.append(str);
            sb.append("], throwable: [");
            sb.append(it.getMessage());
            sb.append(']');
            C0F81.LIZ("CommonSubscribeApi", StringBuilderCache.release(sb), false);
            return Unit.INSTANCE;
        }
        C389570F9c.LIZJ("/aweme/v1/common/subscribe/manage/detail/", j, it);
        CoroutineScope coroutineScope2 = C0F81.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("subscribeManageDetail: request: [serviceAccountId: ");
        sb2.append(str);
        sb2.append("], throwable: [");
        sb2.append(it.getMessage());
        sb2.append(']');
        C0F81.LIZ("CommonSubscribeApi", StringBuilderCache.release(sb2), false);
        if (interfaceC389700F9p != null) {
            interfaceC389700F9p.onFailure(it);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS0S1200100_8 aObjectS0S1200100_8, Object obj) {
        String str;
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aObjectS0S1200100_8.l1;
        long j = aObjectS0S1200100_8.j3;
        String str2 = aObjectS0S1200100_8.s0;
        InterfaceC389700F9p interfaceC389700F9p = (InterfaceC389700F9p) aObjectS0S1200100_8.l2;
        SubscribeGetResponse it = (SubscribeGetResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        booleanRef.element = true;
        C389570F9c.LIZLLL(j, it, "/aweme/v1/common/subscribe/get/");
        CoroutineScope coroutineScope = C0F81.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subscribeGet: request: [serviceAccountId: ");
        sb.append(str2);
        sb.append("], response: [code: ");
        sb.append(Integer.valueOf(it.LIZ));
        sb.append(", msg: ");
        sb.append(it.LIZIZ);
        sb.append(", logId: ");
        ServerTimeExtra serverTimeExtra = it.LIZJ;
        Integer numValueOf = null;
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
        }
        sb.append(numValueOf);
        sb.append(']');
        C0F81.LIZ("CommonSubscribeApi", StringBuilderCache.release(sb), false);
        if (interfaceC389700F9p != null) {
            interfaceC389700F9p.onSuccess(it);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS0S1200100_8 aObjectS0S1200100_8, Object obj) {
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aObjectS0S1200100_8.l1;
        String str = aObjectS0S1200100_8.s0;
        long j = aObjectS0S1200100_8.j3;
        InterfaceC389700F9p interfaceC389700F9p = (InterfaceC389700F9p) aObjectS0S1200100_8.l2;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (booleanRef.element) {
            CoroutineScope coroutineScope = C0F81.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("subscribeGet: calledResponse, request: [serviceAccountId: ");
            sb.append(str);
            sb.append("], throwable: [");
            sb.append(it.getMessage());
            sb.append(']');
            C0F81.LIZ("CommonSubscribeApi", StringBuilderCache.release(sb), false);
            return Unit.INSTANCE;
        }
        C389570F9c.LIZJ("/aweme/v1/common/subscribe/get/", j, it);
        CoroutineScope coroutineScope2 = C0F81.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("subscribeGet: request: [serviceAccountId: ");
        sb2.append(str);
        sb2.append("], throwable: [");
        sb2.append(it.getMessage());
        sb2.append(']');
        C0F81.LIZ("CommonSubscribeApi", StringBuilderCache.release(sb2), false);
        if (interfaceC389700F9p != null) {
            interfaceC389700F9p.onFailure(it);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS0S1200100_8 aObjectS0S1200100_8, Object obj) {
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aObjectS0S1200100_8.l1;
        String str = aObjectS0S1200100_8.s0;
        long j = aObjectS0S1200100_8.j3;
        InterfaceC389700F9p interfaceC389700F9p = (InterfaceC389700F9p) aObjectS0S1200100_8.l2;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (booleanRef.element) {
            CoroutineScope coroutineScope = C0F81.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("subscribePopGet: calledResponse, request: [popId: ");
            sb.append(str);
            sb.append("], throwable: [");
            sb.append(it.getMessage());
            sb.append(']');
            C0F81.LIZ("CommonSubscribeApi", StringBuilderCache.release(sb), false);
            return Unit.INSTANCE;
        }
        C389570F9c.LIZJ("/aweme/v1/common/subscribe/pop/get/", j, it);
        CoroutineScope coroutineScope2 = C0F81.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("subscribePopGet: request: [popId: ");
        sb2.append(str);
        sb2.append("], throwable: [");
        sb2.append(it.getMessage());
        sb2.append(']');
        C0F81.LIZ("CommonSubscribeApi", StringBuilderCache.release(sb2), false);
        if (interfaceC389700F9p != null) {
            interfaceC389700F9p.onFailure(it);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS0S1200100_8 aObjectS0S1200100_8, Object obj) {
        String str;
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aObjectS0S1200100_8.l1;
        long j = aObjectS0S1200100_8.j3;
        String str2 = aObjectS0S1200100_8.s0;
        InterfaceC389700F9p interfaceC389700F9p = (InterfaceC389700F9p) aObjectS0S1200100_8.l2;
        SubscribeManageDetailResponse it = (SubscribeManageDetailResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        booleanRef.element = true;
        C389570F9c.LIZLLL(j, it, "/aweme/v1/common/subscribe/manage/detail/");
        CoroutineScope coroutineScope = C0F81.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subscribeManageDetail: request: [serviceAccountId: ");
        sb.append(str2);
        sb.append("], response: [code: ");
        sb.append(Integer.valueOf(it.LIZ));
        sb.append(", msg: ");
        sb.append(it.LIZIZ);
        sb.append(", logId: ");
        ServerTimeExtra serverTimeExtra = it.LIZJ;
        String str3 = null;
        if (serverTimeExtra != null) {
            str = serverTimeExtra.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", serviceAccountId: ");
        ServiceAccount serviceAccount = it.LIZLLL;
        if (serviceAccount != null) {
            str3 = serviceAccount.LIZ;
        }
        sb.append(str3);
        sb.append(']');
        C0F81.LIZ("CommonSubscribeApi", StringBuilderCache.release(sb), false);
        if (interfaceC389700F9p != null) {
            interfaceC389700F9p.onSuccess(it);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS0S1200100_8 aObjectS0S1200100_8, Object obj) {
        String str;
        String str2;
        ServiceAccount serviceAccount;
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aObjectS0S1200100_8.l1;
        long j = aObjectS0S1200100_8.j3;
        String str3 = aObjectS0S1200100_8.s0;
        InterfaceC389700F9p interfaceC389700F9p = (InterfaceC389700F9p) aObjectS0S1200100_8.l2;
        SubscribePopResponse it = (SubscribePopResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        booleanRef.element = true;
        C389570F9c.LIZLLL(j, it, "/aweme/v1/common/subscribe/pop/get/");
        CoroutineScope coroutineScope = C0F81.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subscribePopGet sucess request: [popId: ");
        sb.append(str3);
        sb.append("], response: [code: ");
        sb.append(it.LIZ);
        sb.append(", msg: ");
        sb.append(it.LIZIZ);
        sb.append(", logId: ");
        ServerTimeExtra serverTimeExtra = it.LIZJ;
        Integer numValueOf = null;
        if (serverTimeExtra != null) {
            str = serverTimeExtra.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", serviceAccountId: ");
        SubscribePop subscribePop = it.LIZLLL;
        if (subscribePop != null && (serviceAccount = subscribePop.LIZ) != null) {
            str2 = serviceAccount.LIZ;
        } else {
            str2 = null;
        }
        sb.append(str2);
        sb.append(", popType: ");
        SubscribePop subscribePop2 = it.LIZLLL;
        if (subscribePop2 != null) {
            numValueOf = Integer.valueOf(subscribePop2.LIZJ);
        }
        sb.append(numValueOf);
        sb.append(']');
        C0F81.LIZ("CommonSubscribeApi", StringBuilderCache.release(sb), false);
        if (interfaceC389700F9p != null) {
            interfaceC389700F9p.onSuccess(it);
        }
        return Unit.INSTANCE;
    }

    public AObjectS0S1200100_8(long j, C0F9N c0f9n, String str, Ref.BooleanRef booleanRef, int i) {
        this.$t = i;
        if (i != 0) {
            this.l1 = booleanRef;
            this.j3 = j;
            this.s0 = str;
            this.l2 = c0f9n;
            return;
        }
        this.l1 = booleanRef;
        this.s0 = str;
        this.j3 = j;
        this.l2 = c0f9n;
    }

    public AObjectS0S1200100_8(long j, InterfaceC389700F9p interfaceC389700F9p, String str, Ref.BooleanRef booleanRef, int i) {
        this.$t = i;
        if (1 - i != 0) {
            this.l1 = booleanRef;
            this.s0 = str;
            this.j3 = j;
            this.l2 = interfaceC389700F9p;
            return;
        }
        this.l1 = booleanRef;
        this.j3 = j;
        this.s0 = str;
        this.l2 = interfaceC389700F9p;
    }

    public AObjectS0S1200100_8(long j, C0F9Z c0f9z, String str, Ref.BooleanRef booleanRef, int i) {
        this.$t = i;
        if (3 - i != 0) {
            this.l1 = booleanRef;
            this.s0 = str;
            this.j3 = j;
            this.l2 = c0f9z;
            return;
        }
        this.l1 = booleanRef;
        this.j3 = j;
        this.s0 = str;
        this.l2 = c0f9z;
    }
}
