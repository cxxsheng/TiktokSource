package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS44S0110000_43;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.recharge.exchange.model.AutoExchangeStatus;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.17Nv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21062817Nv extends ViewModel {
    public final CompositeDisposable a = new CompositeDisposable();
    public final PropertyOwner<Integer> b;
    public final Observable<Integer> c;

    public C21062817Nv() {
        PropertyOwner<Integer> propertyOwner = new PropertyOwner<>(Integer.valueOf(AutoExchangeStatus.UnKnown.getValue()));
        this.b = propertyOwner;
        Observable<Integer> observableDoOnSubscribe = propertyOwner.doOnSubscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 361), 680));
        Intrinsics.checkNotNullExpressionValue(observableDoOnSubscribe, "doOnSubscribe(...)");
        this.c = observableDoOnSubscribe;
    }

    public final boolean Yk1() {
        if (this.b.c.intValue() != AutoExchangeStatus.Open.getValue() && this.b.c.intValue() != AutoExchangeStatus.Closed.getValue()) {
            return false;
        }
        return true;
    }

    public final void syncExchangeStatus(int i, boolean z) {
        AutoExchangeStatus autoExchangeStatus;
        if (!((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).isLogin()) {
            return;
        }
        C17HY c17hy = C17HY.LIZ;
        C1643170ski c1643170ski = new C1643170ski();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643170ski.LIZIZ);
        c1635670sYc.LIZ("req_from", Integer.valueOf(i).toString());
        if (z) {
            autoExchangeStatus = AutoExchangeStatus.Open;
        } else {
            autoExchangeStatus = AutoExchangeStatus.Closed;
        }
        c1635670sYc.LIZ("status", Integer.valueOf(autoExchangeStatus.getValue()).toString());
        C21068417Pz.LIZ(c1643170ski, false);
        Observable observableO1 = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).o1(INetworkService.Biz.Revenue, "/webcast/growth/income_exchange/set_auto_exchange_status/", TypesJVMKt.getJavaType(Reflection.typeOf(AbstractC19783912Ly.class)), Extra.class, c1643170ski.LIZLLL, c1643170ski.LIZ, c1643170ski.LIZIZ, c1643170ski.LIZJ, c1643170ski.LJ, c1643170ski.LJFF, c1643170ski.LJI);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableO1.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS44S0110000_43(this, z, 6), 683), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(176), 684)), this.a);
    }
}
