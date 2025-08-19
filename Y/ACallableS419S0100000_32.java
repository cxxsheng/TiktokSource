package Y;

import X.C0QHP;
import X.C1486800ogV;
import X.C1635700sYf;
import X.C1637570sbg;
import X.C17R4;
import X.C945080aal;
import X.InterfaceC1634260sWL;
import X.InterfaceC21060117Mu;
import com.bytedance.android.goldboxentrance.impl.GoldBoxService$getTaskCenterCountDownData$1$2;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.autodispose.OutsideScopeException;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.functions.BiConsumer;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class ACallableS419S0100000_32 implements Callable {
    public final int $t;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS419S0100000_32 aCallableS419S0100000_32) {
        try {
            return ((InterfaceC1634260sWL) aCallableS419S0100000_32.l0).LIZ();
        } catch (OutsideScopeException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.rx.aut8.AutoDispose", "lambda$autoDisposable$0", "com/bytedance/android/live/core/utils/rxutils/autodispose/OutsideScopeException", ProfileManager.VERSION);
            return Completable.error(e);
        }
    }

    public static final Object call$2(ACallableS419S0100000_32 aCallableS419S0100000_32) {
        try {
            return ((InterfaceC1634260sWL) aCallableS419S0100000_32.l0).LIZ();
        } catch (OutsideScopeException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.rx.aut8.AutoDispose", "lambda$autoDisposable$1", "com/bytedance/android/live/core/utils/rxutils/autodispose/OutsideScopeException", ProfileManager.VERSION);
            return Completable.error(e);
        }
    }

    public static final Object call$3(ACallableS419S0100000_32 aCallableS419S0100000_32) {
        C0QHP linkRegionService = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getLinkRegionService();
        if (linkRegionService == null) {
            return Observable.empty();
        }
        return Observable.create(new AOSubscribeS372S0200000_32(linkRegionService, (InterfaceC21060117Mu) aCallableS419S0100000_32.l0, 0));
    }

    public static final Object call$0(ACallableS419S0100000_32 aCallableS419S0100000_32) {
        String ownerUserIdString = ((C17R4) aCallableS419S0100000_32.l0).c.k6().getOwnerUserIdString();
        Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
        Observable observableLIZ = C1635700sYf.LIZ(((C17R4) aCallableS419S0100000_32.l0).c.k6().getRoomId(), ownerUserIdString, "countdown");
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Single singleSingleOrError = observableLIZ.compose(new C945080aal()).map(new AFunctionS464S0100000_32((Function1) AFLambdaS357S0000000_5.get$arr$(1), 1)).singleOrError();
        final GoldBoxService$getTaskCenterCountDownData$1$2 goldBoxService$getTaskCenterCountDownData$1$2 = (GoldBoxService$getTaskCenterCountDownData$1$2) new Function2<Map<String, String>, Throwable, Unit>() { // from class: com.bytedance.android.goldboxentrance.impl.GoldBoxService$getTaskCenterCountDownData$1$2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, String> map, Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getTaskCenterCountDownData: ");
                sb.append(map);
                sb.append(' ');
                sb.append(th);
                ALogger.e("GoldBoxService", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        };
        return singleSingleOrError.doOnEvent(new BiConsumer(goldBoxService$getTaskCenterCountDownData$1$2) { // from class: X.0sZD
            public final /* synthetic */ Function2 a;

            {
                Intrinsics.checkNotNullParameter(goldBoxService$getTaskCenterCountDownData$1$2, "function");
                this.a = goldBoxService$getTaskCenterCountDownData$1$2;
            }

            @Override // io.reactivex.functions.BiConsumer
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                this.a.invoke(obj, obj2);
            }
        });
    }

    public ACallableS419S0100000_32(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
