package Y;

import X.C1486800ogV;
import X.C21097817aX;
import X.C21098017aZ;
import X.C21098217ab;
import X.C21098517ae;
import X.C21099317am;
import X.InterfaceC21099417an;
import X.InterfaceC21128017fP;
import com.bytedance.android.livedress.impl.DressResourceManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class AObjectS82S1200000_43 implements Function2 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS82S1200000_43 aObjectS82S1200000_43, Object obj, Object obj2) {
        C21097817aX c21097817aX = (C21097817aX) aObjectS82S1200000_43.l1;
        BehaviorSubject behaviorSubject = (BehaviorSubject) aObjectS82S1200000_43.l2;
        String str = aObjectS82S1200000_43.s0;
        Result result = (Result) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Object objM1875unboximpl = result.m1875unboximpl();
        if (!Result.m1872isFailureimpl(objM1875unboximpl) && objM1875unboximpl != null) {
            c21097817aX.LJI(new C21098217ab(objM1875unboximpl, zBooleanValue));
            behaviorSubject.onNext(new C21098017aZ(str, c21097817aX));
            if (c21097817aX.LIZIZ()) {
                behaviorSubject.onComplete();
            }
            return Unit.INSTANCE;
        }
        Result.m1869exceptionOrNullimpl(result.m1875unboximpl());
        c21097817aX.LJI(new C21098517ae());
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS82S1200000_43 aObjectS82S1200000_43, Object obj, Object obj2) {
        C21097817aX c21097817aX = (C21097817aX) aObjectS82S1200000_43.l1;
        BehaviorSubject behaviorSubject = (BehaviorSubject) aObjectS82S1200000_43.l2;
        String str = aObjectS82S1200000_43.s0;
        Result result = (Result) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Object objM1875unboximpl = result.m1875unboximpl();
        if (Result.m1872isFailureimpl(objM1875unboximpl)) {
            objM1875unboximpl = null;
        }
        String str2 = (String) objM1875unboximpl;
        if (str2 == null) {
            InterfaceC21099417an interfaceC21099417anLIZ = C21099317am.LIZ();
            Result.m1869exceptionOrNullimpl(result.m1875unboximpl());
            C21099317am.LIZIZ(c21097817aX, "", interfaceC21099417anLIZ, zBooleanValue);
            return Unit.INSTANCE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append("/meta.json");
        String path = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(path, "path");
        Single<R> map = ((InterfaceC21128017fP) C1486800ogV.LIZ(InterfaceC21128017fP.class)).readFile(path).map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(104), 68));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        Scheduler schedulerIo = Schedulers.io();
        Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
        map.subscribeOn(schedulerIo).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS0S2210000_43(c21097817aX, str2, zBooleanValue, behaviorSubject, str, 0), 478), new AConsumerS130S0100000_43((Object) new AObjectS0S2210000_43(c21097817aX, str2, zBooleanValue, behaviorSubject, str, 1), 479));
        return Unit.INSTANCE;
    }

    public AObjectS82S1200000_43(DressResourceManager dressResourceManager, C21097817aX c21097817aX, BehaviorSubject behaviorSubject, String str, int i) {
        this.$t = i;
        this.l1 = c21097817aX;
        this.l2 = behaviorSubject;
        this.s0 = str;
    }
}
