package Y;

import X.C0F81;
import X.C0F9S;
import X.C389570F9c;
import X.C808090VgC;
import X.InterfaceC389700F9p;
import X.InterfaceC389740F9t;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl.CommonSubscribeChangeObserverManager;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.BaseResponse;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.ServerTimeExtra;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeSetRequest;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public class AObjectS0S0300100_8 implements Function1 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static final Object invoke$1(AObjectS0S0300100_8 aObjectS0S0300100_8, Object obj) {
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aObjectS0S0300100_8.l0;
        SubscribeSetRequest subscribeSetRequest = (SubscribeSetRequest) aObjectS0S0300100_8.l1;
        long j = aObjectS0S0300100_8.j3;
        InterfaceC389700F9p interfaceC389700F9p = (InterfaceC389700F9p) aObjectS0S0300100_8.l2;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (booleanRef.element) {
            CoroutineScope coroutineScope = C0F81.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("subscribeSet: calledResponse, request: [");
            sb.append(subscribeSetRequest);
            sb.append("], throwable: [");
            sb.append(it.getMessage());
            sb.append(']');
            C0F81.LIZ("CommonSubscribeApi", StringBuilderCache.release(sb), false);
            return Unit.INSTANCE;
        }
        C389570F9c.LIZJ("/aweme/v1/common/subscribe/set/", j, it);
        CoroutineScope coroutineScope2 = C0F81.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("subscribeSet: request: [");
        sb2.append(subscribeSetRequest);
        sb2.append("], throwable: [");
        sb2.append(it.getMessage());
        sb2.append(']');
        C0F81.LIZ("CommonSubscribeApi", StringBuilderCache.release(sb2), false);
        if (interfaceC389700F9p != null) {
            interfaceC389700F9p.onFailure(it);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS0S0300100_8 aObjectS0S0300100_8, Object obj) {
        String str;
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aObjectS0S0300100_8.l0;
        long j = aObjectS0S0300100_8.j3;
        SubscribeSetRequest request = (SubscribeSetRequest) aObjectS0S0300100_8.l1;
        InterfaceC389700F9p interfaceC389700F9p = (InterfaceC389700F9p) aObjectS0S0300100_8.l2;
        BaseResponse it = (BaseResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        booleanRef.element = true;
        C389570F9c.LIZLLL(j, it, "/aweme/v1/common/subscribe/set/");
        CoroutineScope coroutineScope = C0F81.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subscribeSet: request: ");
        sb.append(request);
        sb.append(", response: [code: ");
        sb.append(it.LIZ);
        sb.append(", msg: ");
        sb.append(it.LIZIZ);
        sb.append(", logId: ");
        ServerTimeExtra serverTimeExtra = it.LIZJ;
        Unit unit = null;
        if (serverTimeExtra != null) {
            str = serverTimeExtra.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(']');
        C0F81.LIZ("CommonSubscribeApi", StringBuilderCache.release(sb), false);
        if (it.LIZ == 0) {
            CommonSubscribeChangeObserverManager.LIZ.getClass();
            Intrinsics.checkNotNullParameter(request, "request");
            C0F9S c0f9sLIZIZ = CommonSubscribeChangeObserverManager.LIZIZ(request);
            try {
                ICommonSubscribePlatformService iCommonSubscribePlatformService = (ICommonSubscribePlatformService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ICommonSubscribePlatformService.class));
                if (iCommonSubscribePlatformService != null) {
                    iCommonSubscribePlatformService.LJIILIIL(c0f9sLIZIZ);
                    unit = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.km.touch_infra.commonsubscibe.business_layer.im.com364", "dis2sub1cha", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            Iterator it2 = ((ArrayList) CommonSubscribeChangeObserverManager.LIZIZ.getValue()).iterator();
            while (it2.hasNext()) {
                InterfaceC389740F9t interfaceC389740F9t = (InterfaceC389740F9t) it2.next();
                if (interfaceC389740F9t != null) {
                    try {
                        interfaceC389740F9t.LIZ(c0f9sLIZIZ);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.km.touch_infra.commonsubscibe.business_layer.im.com364", "dis2sub1cha", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
            CoroutineScope coroutineScope2 = C0F81.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("dispatchSubscribeChange: ");
            sb2.append(c0f9sLIZIZ);
            C0F81.LIZ("CommonSubscribeChangeObserverManager", StringBuilderCache.release(sb2), false);
        }
        if (interfaceC389700F9p != null) {
            interfaceC389700F9p.onSuccess(it);
        }
        return Unit.INSTANCE;
    }

    public AObjectS0S0300100_8(long j, InterfaceC389700F9p interfaceC389700F9p, SubscribeSetRequest subscribeSetRequest, Ref.BooleanRef booleanRef, int i) {
        this.$t = i;
        if (i != 0) {
            this.l0 = booleanRef;
            this.l1 = subscribeSetRequest;
            this.j3 = j;
            this.l2 = interfaceC389700F9p;
            return;
        }
        this.l0 = booleanRef;
        this.j3 = j;
        this.l1 = subscribeSetRequest;
        this.l2 = interfaceC389700F9p;
    }
}
