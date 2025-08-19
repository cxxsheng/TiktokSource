package com.bytedance.android.live.messagewindow.business.condition;

import X.AbstractC1625090sHY;
import X.C1623960sFj;
import X.C1624220sG9;
import X.InterfaceC1623900sFd;
import X.InterfaceC1625680sIV;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.room.api.messagewindow.lifecycle.ICardLifecycle$State;
import com.bytedance.android.live.room.api.messagewindow.strategy.showintercept.ConditionId;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;

/* loaded from: classes27.dex */
public abstract class BaseCommonCardCondition implements InterfaceC1625680sIV {
    public final DataCenter LIZ;
    public final Long LIZIZ;
    public final Integer LIZJ;
    public final AbstractC1625090sHY LIZLLL;
    public final CompositeDisposable LJ = new CompositeDisposable();

    @Override // X.InterfaceC1625680sIV
    public Single<Boolean> LIZ() {
        return null;
    }

    @Override // X.InterfaceC1625680sIV
    public abstract Object getIdentity();

    @Override // X.InterfaceC1625680sIV
    public final void onIntercept() {
        ConditionId conditionId;
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_common_card_fail_show");
            c1624220sG9.LIZIZ(this.LIZJ, "type");
            c1624220sG9.LIZIZ(ProfileManager.VERSION, MiPushCommandMessage.KEY_REASON);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("interceptor: ");
            Object identity = getIdentity();
            String desc = null;
            if ((identity instanceof ConditionId) && (conditionId = (ConditionId) identity) != null) {
                desc = conditionId.getDesc();
            }
            sb.append(desc);
            sb.append(", value: ");
            sb.append(this.LIZIZ);
            c1624220sG9.LIZIZ(StringBuilderCache.release(sb), MiPushMessage.KEY_EXTRA);
            interfaceC1623900sFdLIZ.LJ(c1624220sG9.LIZ());
        }
    }

    public BaseCommonCardCondition(DataCenter dataCenter, Long l, Integer num, AbstractC1625090sHY abstractC1625090sHY) {
        Observable<ICardLifecycle$State> observableLJIIJ;
        this.LIZ = dataCenter;
        this.LIZIZ = l;
        this.LIZJ = num;
        this.LIZLLL = abstractC1625090sHY;
        if (abstractC1625090sHY != null && (observableLJIIJ = abstractC1625090sHY.LJIIJ()) != null) {
            observableLJIIJ.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 20), 19));
        }
    }
}
