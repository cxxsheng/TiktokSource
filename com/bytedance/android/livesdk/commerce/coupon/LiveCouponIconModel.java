package com.bytedance.android.livesdk.commerce.coupon;

import X.AbstractC1627240sL1;
import X.AbstractC1627740sLp;
import X.C0A43;
import X.C1627250sL2;
import X.C1627270sL4;
import X.C1627280sL5;
import X.C1627450sLM;
import X.C1689206ch;
import X.C1EQQ;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC1627490sLQ;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework.TiltedIconTemplate;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes27.dex */
public final class LiveCouponIconModel extends AbstractC1627740sLp<AbstractC1627240sL1> {
    public final DataCenter j;
    public C1EQQ k;
    public C1627250sL2 l;

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final void onClick() {
        C1EQQ c1eqq = this.k;
        if (c1eqq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            c1eqq = null;
        }
        c1eqq.LJJJJL();
    }

    @Override // X.AbstractC1627750sLq, com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final void onDestroy() {
        C1EQQ c1eqq = this.k;
        if (c1eqq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            c1eqq = null;
        }
        c1eqq.detachView();
    }

    @Override // X.AbstractC1627750sLq
    public final void LJJIIJ() {
        long id;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtYa;
        Observable<Boolean> observableOnValueChanged;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        IBaseUser owner;
        String idString;
        Long longOrNull;
        InterfaceC1162204Zt<IRoom> room2;
        IRoom value2;
        this.l = new C1627250sL2(this);
        C1EQQ c1eqq = new C1EQQ(getContext(), this.j);
        this.k = c1eqq;
        InterfaceC1591810rPs interfaceC1591810rPsLJI = C1689206ch.LJI(getDataContext());
        long jLongValue = 0;
        if (interfaceC1591810rPsLJI != null && (room2 = interfaceC1591810rPsLJI.getRoom()) != null && (value2 = room2.getValue()) != null) {
            id = value2.getId();
        } else {
            id = 0;
        }
        c1eqq.d = id;
        C1EQQ c1eqq2 = this.k;
        C1627250sL2 c1627250sL2 = null;
        if (c1eqq2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            c1eqq2 = null;
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJI2 = C1689206ch.LJI(getDataContext());
        if (interfaceC1591810rPsLJI2 != null && (room = interfaceC1591810rPsLJI2.getRoom()) != null && (value = room.getValue()) != null && (owner = value.getOwner()) != null && (idString = owner.getIdString()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(idString)) != null) {
            jLongValue = longOrNull.longValue();
        }
        c1eqq2.e = jLongValue;
        C1EQQ c1eqq3 = this.k;
        if (c1eqq3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            c1eqq3 = null;
        }
        C1627250sL2 c1627250sL22 = this.l;
        if (c1627250sL22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iView");
        } else {
            c1627250sL2 = c1627250sL22;
        }
        c1eqq3.attachView(c1627250sL2);
        InterfaceC1591810rPs interfaceC1591810rPsLJI3 = C1689206ch.LJI(getDataContext());
        if (interfaceC1591810rPsLJI3 != null && (interfaceC1162204ZtYa = interfaceC1591810rPsLJI3.Ya()) != null && (observableOnValueChanged = interfaceC1162204ZtYa.onValueChanged()) != null) {
            observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 250), 162));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveCouponIconModel(DataCenter dataCenter) {
        super(C1627280sL5.LIZ, ShortTermIndicatorConfig.ElementType.CommerceRaffleTicket.typeId);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.j = dataCenter;
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final InterfaceC1627490sLQ LJIIIIZZ(Object state) {
        boolean zAreEqual;
        int i;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC1591810rPs interfaceC1591810rPsLJI = C1689206ch.LJI(getDataContext());
        if (interfaceC1591810rPsLJI != null) {
            zAreEqual = Intrinsics.areEqual(interfaceC1591810rPsLJI.LJJJJZI(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        C1EQQ c1eqq = null;
        if (!zAreEqual || !(state instanceof C1627270sL4)) {
            return null;
        }
        TiltedIconTemplate tiltedIconTemplate = new TiltedIconTemplate(getContext());
        C1EQQ c1eqq2 = this.k;
        if (c1eqq2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        } else {
            c1eqq = c1eqq2;
        }
        C0A43 c0a43 = c1eqq.f;
        if (c0a43 != null && c0a43.LIZ == 1) {
            i = R.drawable.__res_0x7f0866a2;
        } else {
            i = R.drawable.__res_0x7f0866a5;
        }
        tiltedIconTemplate.setContentView(LJIILIIL(25.0f, 40.0f, i));
        tiltedIconTemplate.setContentRightMargin(UtilityKotlinExtentionsKt.LJIIJ(11));
        tiltedIconTemplate.setContentTopMargin(UtilityKotlinExtentionsKt.LJIIJ(6));
        return tiltedIconTemplate;
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final C1627450sLM LJIJJ(Object state, Object obj) {
        Intrinsics.checkNotNullParameter(state, "state");
        C1EQQ c1eqq = null;
        if (!(state instanceof C1627270sL4) || !(obj instanceof C1627280sL5)) {
            return null;
        }
        C1EQQ c1eqq2 = this.k;
        if (c1eqq2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        } else {
            c1eqq = c1eqq2;
        }
        C0A43 c0a43 = c1eqq.f;
        if (c0a43 != null && c0a43.LIZ == 1) {
            return LIZJ(R.layout.__res_0x7f0d38f9);
        }
        return LIZJ(R.layout.__res_0x7f0d38f8);
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final void LJJII(Object obj, Object curState, InterfaceC1627490sLQ interfaceC1627490sLQ) {
        Intrinsics.checkNotNullParameter(curState, "curState");
        if (curState instanceof C1627270sL4) {
            if (!(obj instanceof C1627270sL4)) {
                C1EQQ c1eqq = this.k;
                if (c1eqq == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("presenter");
                    c1eqq = null;
                }
                c1eqq.getClass();
                C1EQQ.LJJJLL("livesdk_coupon_show", new String[0]);
                return;
            }
            LJIL();
        }
    }
}
