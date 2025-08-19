package com.bytedance.android.live.messagewindow.business.condition;

import X.AbstractC1625090sHY;
import X.C03HJ;
import X.C903430ZPm;
import com.bytedance.android.live.room.api.messagewindow.strategy.showintercept.ConditionId;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import io.reactivex.Single;
import io.reactivex.subjects.SingleSubject;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PreLoadingResultCondition extends BaseCommonCardCondition {
    public final ConditionId LJFF;

    @Override // com.bytedance.android.live.messagewindow.business.condition.BaseCommonCardCondition, X.InterfaceC1625680sIV
    public final Object getIdentity() {
        return this.LJFF;
    }

    @Override // com.bytedance.android.live.messagewindow.business.condition.BaseCommonCardCondition, X.InterfaceC1625680sIV
    public final Single<Boolean> LIZ() {
        C903430ZPm c903430ZPmLJJII;
        NextLiveData<Boolean> nextLiveData;
        SingleSubject singleSubject = new SingleSubject();
        AbstractC1625090sHY abstractC1625090sHY = this.LIZLLL;
        if (abstractC1625090sHY != null && (c903430ZPmLJJII = abstractC1625090sHY.LJJII()) != null && (nextLiveData = c903430ZPmLJJII.LIZIZ) != null) {
            nextLiveData.observeForever(new C03HJ(new ALambdaS914S0100000_30(singleSubject, (SingleSubject<Boolean>) 854)), true);
        }
        return singleSubject;
    }

    @Override // X.InterfaceC1625680sIV
    public final boolean LIZIZ(AbstractC1625090sHY msgWindow) {
        C903430ZPm c903430ZPmLJJII;
        AbstractC1625090sHY abstractC1625090sHY;
        C903430ZPm c903430ZPmLJJII2;
        NextLiveData<Boolean> nextLiveData;
        Intrinsics.checkNotNullParameter(msgWindow, "msgWindow");
        AbstractC1625090sHY abstractC1625090sHY2 = this.LIZLLL;
        if (abstractC1625090sHY2 != null && (c903430ZPmLJJII = abstractC1625090sHY2.LJJII()) != null && c903430ZPmLJJII.LIZ && ((abstractC1625090sHY = this.LIZLLL) == null || (c903430ZPmLJJII2 = abstractC1625090sHY.LJJII()) == null || (nextLiveData = c903430ZPmLJJII2.LIZIZ) == null || !Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE))) {
            return true;
        }
        return false;
    }

    public PreLoadingResultCondition(DataCenter dataCenter, Long l, Integer num, AbstractC1625090sHY abstractC1625090sHY) {
        super(dataCenter, l, num, abstractC1625090sHY);
        this.LJFF = ConditionId.PRELOADING_RESULT_LIMIT;
    }
}
