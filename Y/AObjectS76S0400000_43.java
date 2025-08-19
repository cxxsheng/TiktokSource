package Y;

import X.AbstractC1633080sUR;
import X.AbstractC21034217Cv;
import X.AnonymousClass1702;
import X.C171K;
import X.C171R;
import X.C210060171z;
import X.C21028217An;
import X.C21028317Ao;
import X.C21067917Pu;
import X.C21169317m4;
import X.C21170717mI;
import X.C21173117mg;
import X.C21181317o0;
import X.C21215217tT;
import X.C21217217tn;
import X.C21223317um;
import X.InterfaceC21128017fP;
import androidx.lifecycle.MediatorLiveData;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.recharge.order.Order;
import com.bytedance.android.live.recharge.order.aio.OrderResultCode;
import com.bytedance.android.live.revenue.platform.network.impl.MiddlewareConverter;
import com.bytedance.android.live.revlink.impl.multianchor.dynamic.MultiDynamicManager;
import com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception.UnzipException;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.reflect.Type;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes39.dex */
public class AObjectS76S0400000_43 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static final Object invoke$0(AObjectS76S0400000_43 aObjectS76S0400000_43, Object obj) {
        C21067917Pu c21067917Pu = (C21067917Pu) aObjectS76S0400000_43.l0;
        Type type = (Type) aObjectS76S0400000_43.l1;
        Type type2 = (Type) aObjectS76S0400000_43.l2;
        MiddlewareConverter middlewareConverter = (MiddlewareConverter) aObjectS76S0400000_43.l3;
        ExtraResponse it = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return c21067917Pu.LIZLLL(it, type, (Class) type2, middlewareConverter);
    }

    public static final Object invoke$1(AObjectS76S0400000_43 aObjectS76S0400000_43, Object obj) {
        C21067917Pu c21067917Pu = (C21067917Pu) aObjectS76S0400000_43.l0;
        Type type = (Type) aObjectS76S0400000_43.l1;
        Type type2 = (Type) aObjectS76S0400000_43.l2;
        MiddlewareConverter middlewareConverter = (MiddlewareConverter) aObjectS76S0400000_43.l3;
        ExtraResponse it = (ExtraResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return c21067917Pu.LIZLLL(it, type, (Class) type2, middlewareConverter);
    }

    public static final Object invoke$5(AObjectS76S0400000_43 aObjectS76S0400000_43, Object obj) {
        MultiDynamicManager multiDynamicManager = (MultiDynamicManager) aObjectS76S0400000_43.l0;
        C171K c171k = (C171K) aObjectS76S0400000_43.l1;
        Function2 function2 = (Function2) aObjectS76S0400000_43.l2;
        C171R c171r = (C171R) aObjectS76S0400000_43.l3;
        multiDynamicManager.LJIJI(c171k, null);
        if (function2 != null) {
            function2.invoke(c171r.LIZ, Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$2(AObjectS76S0400000_43 aObjectS76S0400000_43, Object obj) {
        C21215217tT c21215217tT = (C21215217tT) aObjectS76S0400000_43.l0;
        C21217217tn c21217217tn = (C21217217tn) aObjectS76S0400000_43.l1;
        InterfaceC21128017fP interfaceC21128017fP = (InterfaceC21128017fP) aObjectS76S0400000_43.l2;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aObjectS76S0400000_43.l3;
        c21217217tn.LJI(c21215217tT, new UnzipException("unzip exception", (Throwable) obj, c21215217tT));
        interfaceC21128017fP.LLLLII((String) objectRef.element);
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS76S0400000_43 aObjectS76S0400000_43, Object obj) {
        Integer numValueOf;
        C21028217An c21028217An = (C21028217An) aObjectS76S0400000_43.l0;
        CompositeDisposable compositeDisposable = (CompositeDisposable) aObjectS76S0400000_43.l1;
        MediatorLiveData mediatorLiveData = (MediatorLiveData) aObjectS76S0400000_43.l2;
        C21028317Ao c21028317Ao = (C21028317Ao) aObjectS76S0400000_43.l3;
        AbstractC21034217Cv value = c21028217An.LJI.getValue();
        if (value != null) {
            numValueOf = Integer.valueOf(value.LIZIZ);
        } else {
            numValueOf = null;
        }
        if (AnonymousClass1702.LIZ.LIZLLL()) {
            if (numValueOf != null) {
                RxUtilKt.LIZIZ(Observable.just(numValueOf).map(new AFunctionS475S0100000_43((Object) new AObjectS204S0200000_43(c21028217An, c21028317Ao, 51), 88)).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(mediatorLiveData, 317), 584), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), 585)), compositeDisposable);
            }
        } else {
            mediatorLiveData.setValue(C210060171z.LIZIZ(c21028217An, c21028317Ao, numValueOf));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$3(AObjectS76S0400000_43 aObjectS76S0400000_43, Object obj) {
        C21181317o0 c21181317o0;
        int i = C21173117mg.LIZ[((Order.State) ((Order) aObjectS76S0400000_43.l1).getState().LIZIZ).ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    C21169317m4 c21169317m4 = (C21169317m4) aObjectS76S0400000_43.l2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unknown order state ");
                    sb.append(((Order) aObjectS76S0400000_43.l1).getState());
                    String strRelease = StringBuilderCache.release(sb);
                    c21169317m4.getClass();
                    c21181317o0 = C21169317m4.LJJLIIJ(-1, strRelease);
                } else {
                    ((C21169317m4) aObjectS76S0400000_43.l2).getClass();
                    c21181317o0 = new C21181317o0();
                    c21181317o0.LJ(OrderResultCode.Cancelled);
                }
            } else {
                C21169317m4 c21169317m42 = (C21169317m4) aObjectS76S0400000_43.l2;
                Object result = ((Order) aObjectS76S0400000_43.l1).getResult();
                c21169317m42.getClass();
                if (result == null) {
                    c21181317o0 = C21169317m4.LJJLIIJ(-1, "order failed with null result");
                } else if (result instanceof C21170717mI) {
                    C21170717mI c21170717mI = (C21170717mI) result;
                    c21181317o0 = C21169317m4.LJJLIIJ(c21170717mI.LIZ, c21170717mI.LIZIZ);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("order failed with result ");
                    sb2.append(result);
                    c21181317o0 = C21169317m4.LJJLIIJ(-1, StringBuilderCache.release(sb2));
                }
            }
        } else {
            ((C21169317m4) aObjectS76S0400000_43.l2).getClass();
            c21181317o0 = new C21181317o0();
            c21181317o0.LJ(OrderResultCode.Success);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("dispatch final result code ");
        sb3.append(c21181317o0.LIZ());
        C21223317um.LIZLLL("AioRechargeOrderService", StringBuilderCache.release(sb3));
        ((AbstractC1633080sUR) aObjectS76S0400000_43.l3).onNext(c21181317o0);
        ((AbstractC1633080sUR) aObjectS76S0400000_43.l3).onComplete();
        return Unit.INSTANCE;
    }

    public AObjectS76S0400000_43(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
