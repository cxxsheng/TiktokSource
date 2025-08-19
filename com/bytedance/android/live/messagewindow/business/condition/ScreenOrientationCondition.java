package com.bytedance.android.live.messagewindow.business.condition;

import X.AbstractC1625090sHY;
import X.C1986407jX;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702306eo;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.api.messagewindow.strategy.showintercept.ConditionId;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.SingleSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ScreenOrientationCondition extends BaseCommonCardCondition {
    public final Boolean LJFF;
    public final ConditionId LJI;
    public Disposable LJII;

    @Override // com.bytedance.android.live.messagewindow.business.condition.BaseCommonCardCondition, X.InterfaceC1625680sIV
    public final Object getIdentity() {
        return this.LJI;
    }

    @Override // com.bytedance.android.live.messagewindow.business.condition.BaseCommonCardCondition, X.InterfaceC1625680sIV
    public final Single<Boolean> LIZ() {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1702306eo<CompositeDisposable> compositeDisposable;
        CompositeDisposable value;
        Disposable disposableSubscribe;
        SingleSubject singleSubject = new SingleSubject();
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(this.LIZ, 0L)) != null && (compositeDisposable = roomDataContext.getCompositeDisposable()) != null && (value = compositeDisposable.getValue()) != null) {
            Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C1986407jX.class);
            if (observableLIZIZ != null && (disposableSubscribe = observableLIZIZ.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS914S0100000_30(singleSubject, (SingleSubject<Boolean>) 855), 20))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, value);
            } else {
                disposableSubscribe = null;
            }
            this.LJII = disposableSubscribe;
        }
        return singleSubject;
    }

    @Override // X.InterfaceC1625680sIV
    public final boolean LIZIZ(AbstractC1625090sHY msgWindow) {
        InterfaceC1591810rPs roomDataContext;
        int iIntValue;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtGb;
        Intrinsics.checkNotNullParameter(msgWindow, "msgWindow");
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        Boolean boolLJJJJZI = null;
        if (iRoomContextService != null) {
            roomDataContext = iRoomContextService.getRoomDataContext(this.LIZ, 0L);
            if (roomDataContext != null) {
                boolLJJJJZI = roomDataContext.LJJJJZI();
            }
        } else {
            roomDataContext = null;
        }
        if (roomDataContext != null && (interfaceC1162204ZtGb = roomDataContext.gb()) != null) {
            iIntValue = interfaceC1162204ZtGb.getValue().intValue();
        } else {
            iIntValue = 1;
        }
        if (OrientationUtils.LJFF(iIntValue, boolLJJJJZI) && Intrinsics.areEqual(this.LJFF, Boolean.FALSE)) {
            return true;
        }
        Disposable disposable = this.LJII;
        if (disposable != null) {
            disposable.dispose();
            return false;
        }
        return false;
    }

    public ScreenOrientationCondition(DataCenter dataCenter, Long l, Integer num, AbstractC1625090sHY abstractC1625090sHY, Boolean bool) {
        super(dataCenter, l, num, abstractC1625090sHY);
        this.LJFF = bool;
        this.LJI = ConditionId.SCREEN_ORIENTATION_LIMIT;
    }
}
