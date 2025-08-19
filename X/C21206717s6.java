package X;

import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.privilege.model.paygrade.PayGradeResponse;
import com.bytedance.android.live.profit.privilege.model.touch.GrowthTouchData$Position;
import com.bytedance.android.live.profit.privilege.model.touch.ListTouchPositionResponse;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.17s6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21206717s6 implements InterfaceC21207317sC, C07VH {
    public final InterfaceC1636450sZs a;
    public final CompositeDisposable b;
    public final BehaviorSubject<ListTouchPositionResponse> c;
    public final BehaviorSubject<PayGradeResponse> d;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21207317sC
    public final BehaviorSubject iT() {
        return this.c;
    }

    @Override // X.InterfaceC21207317sC
    public final Observable<PayGradeResponse> observePayGrade() {
        return this.d;
    }

    @Override // X.InterfaceC21207317sC
    public final void W31() {
        long jLongValue;
        String idString;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtWL0;
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(Long.valueOf(GrowthTouchData$Position.PositionGiftPanelTop.getValue()), Long.valueOf(GrowthTouchData$Position.PositionGiftPanelEntrance.getValue()));
        InterfaceC1635730sYi interfaceC1635730sYiLJIIIIZZ = C1635900sYz.LJIIIIZZ();
        if (interfaceC1635730sYiLJIIIIZZ != null && (interfaceC1162204ZtWL0 = interfaceC1635730sYiLJIIIIZZ.WL0()) != null) {
            jLongValue = interfaceC1162204ZtWL0.getValue().longValue();
        } else {
            jLongValue = 0;
        }
        IBaseUser owner = this.a.k6().getOwner();
        if (owner == null || (idString = owner.getIdString()) == null) {
            idString = "";
        }
        String roomId = this.a.k6().getIdStr();
        String positions = listMutableListOf.toString();
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(positions, "positions");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("anchor_id", idString);
        c1635670sYc.LIZ("room_id", roomId);
        c1635670sYc.LIZ("positions", positions);
        c1635670sYc.LIZ("ref_id", Long.valueOf(jLongValue).toString());
        Observable observableSubscribeOn = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/growth/touch_position/list/", TypesJVMKt.getJavaType(Reflection.typeOf(ListTouchPositionResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        RxUtilKt.LIZIZ(RxUtilKt.LJ(observableSubscribeOn).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 579), 1009), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 580), 1010)), this.b);
    }

    @Override // X.InterfaceC21207317sC
    public final void Z3() {
        String roomId = this.a.k6().getIdStr();
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("room_id", roomId);
        Integer num = 2;
        c1635670sYc.LIZ("request_from", num.toString());
        Observable observableSubscribeOn = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/privilege/paygrade/", TypesJVMKt.getJavaType(Reflection.typeOf(PayGradeResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        RxUtilKt.LIZIZ(RxUtilKt.LJ(observableSubscribeOn).map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(305), 125)).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 578), 1007), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(306), 1008)), this.b);
    }

    public C21206717s6(InterfaceC1636450sZs roomDataService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = roomDataService;
        this.b = new CompositeDisposable();
        BehaviorSubject<ListTouchPositionResponse> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(C21248617yr.LIZLLL(ListTouchPositionResponse.class));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(value)");
        this.c = behaviorSubjectCreateDefault;
        BehaviorSubject<PayGradeResponse> behaviorSubjectCreateDefault2 = BehaviorSubject.createDefault(C21248617yr.LIZLLL(PayGradeResponse.class));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault2, "createDefault(value)");
        this.d = behaviorSubjectCreateDefault2;
    }
}
