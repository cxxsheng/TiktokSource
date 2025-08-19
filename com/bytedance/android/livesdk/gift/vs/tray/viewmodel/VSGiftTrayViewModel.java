package com.bytedance.android.livesdk.gift.vs.tray.viewmodel;

import X.AbstractC1638470sd8;
import X.AbstractC1639140seD;
import X.AbstractC1639150seE;
import X.C1638420sd3;
import X.C1638440sd5;
import X.C1638780sdd;
import X.C1639220seL;
import X.C909600ZfX;
import X.InterfaceC1637790sc2;
import X.InterfaceC1638510sdC;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.livesdk.gift.platform.business.tray2.VSGiftMessageManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class VSGiftTrayViewModel extends ViewModel {
    public final DataCenter a;
    public final InterfaceC1637790sc2 b = C1638780sdd.LIZ();
    public final StateMachine<AbstractC1639150seE, AbstractC1638470sd8, AbstractC1639140seD> c = C909600ZfX.LIZ(new ALambdaS916S0100000_32((Function1) new ALambdaS916S0100000_32(this, 462), 461));
    public final NextLiveData d;
    public final NextLiveData e;
    public final C1638420sd3 f;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Lazy<VSGiftMessageManager> lazy = VSGiftMessageManager.LJ;
        VSGiftMessageManager vSGiftMessageManagerLIZ = C1638440sd5.LIZ();
        vSGiftMessageManagerLIZ.LIZ = null;
        vSGiftMessageManagerLIZ.LIZIZ = null;
        vSGiftMessageManagerLIZ.LIZJ.clear();
    }

    public final void Yk1(AbstractC1638470sd8 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.c.transition(event, null);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0sd3, X.0sdC] */
    public VSGiftTrayViewModel(DataCenter dataCenter) {
        this.a = dataCenter;
        NextLiveData nextLiveData = new NextLiveData();
        this.d = nextLiveData;
        this.e = new NextLiveData();
        ?? r1 = new InterfaceC1638510sdC() { // from class: X.0sd3
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x0088  */
            /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
            @Override // X.InterfaceC1638510sdC
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean Ba(com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r7) {
                /*
                    r6 = this;
                    com.bytedance.android.livesdk.gift.vs.tray.viewmodel.VSGiftTrayViewModel r5 = r6.a
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
                    r5.getClass()
                    boolean r0 = r7 instanceof com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage
                    r4 = 0
                    if (r0 == 0) goto L18
                    boolean r0 = r7 instanceof X.C1638520sdD
                    r3 = 1
                    if (r0 == 0) goto L19
                    X.0sdA r0 = X.C1638490sdA.LIZ
                    r5.Yk1(r0)
                L17:
                    r4 = 1
                L18:
                    return r4
                L19:
                    com.bytedance.ies.sdk.widgets.DataCenter r2 = r5.a
                    if (r2 == 0) goto Lcf
                    java.lang.String r1 = "data_is_portrait"
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    java.lang.Object r0 = r2.get(r1, r0)
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    if (r0 == 0) goto Lcf
                    boolean r1 = r0.booleanValue()
                L2d:
                    boolean r0 = com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt.LJIIZILJ()
                    if (r0 != 0) goto L4e
                    if (r1 == 0) goto L4e
                    X.067i r0 = X.InterfaceC15980067j.LJJLIL
                    r0.getClass()
                    X.07bQ r1 = X.C15979067i.LIZ()
                    java.lang.Class<X.0sgd> r0 = X.InterfaceC1640640sgd.class
                    X.0frc r0 = X.C1486800ogV.LJ(r1, r0)
                    X.0sgd r0 = (X.InterfaceC1640640sgd) r0
                    if (r0 == 0) goto L7a
                    boolean r0 = r0.QR0()
                    if (r0 != r3) goto L7a
                L4e:
                    com.bytedance.android.live.base.model.user.IBaseUser r0 = r7.e
                    if (r0 == 0) goto Lcd
                    java.lang.String r1 = r0.getIdString()
                L56:
                    java.lang.Class<X.0ogW> r0 = X.InterfaceC1486810ogW.class
                    X.06Cg r0 = X.C1486800ogV.LIZ(r0)
                    X.0ogW r0 = (X.InterfaceC1486810ogW) r0
                    java.lang.String r0 = r0.getCurrentUserId()
                    boolean r2 = android.text.TextUtils.equals(r1, r0)
                    boolean r0 = r7 instanceof X.C1638530sdE
                    if (r0 != 0) goto L6e
                    boolean r0 = r7.p
                    if (r0 == 0) goto L7a
                L6e:
                    java.lang.String r1 = "strategy"
                    if (r2 == 0) goto Lc4
                    X.0sc2 r0 = r5.b
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                    X.C1638020scP.LIZJ(r7, r0)
                L7a:
                    com.bytedance.ies.sdk.widgets.NextLiveData r0 = r5.d
                    java.lang.Object r1 = r0.getValue()
                    X.0seJ r0 = X.C1639200seJ.LIZ
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L18
                    com.bytedance.ies.sdk.widgets.NextLiveData r0 = r5.d
                    java.lang.Object r1 = r0.getValue()
                    X.0seL r0 = X.C1639220seL.LIZ
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto Ld2
                    boolean r0 = r7.p
                    if (r0 != 0) goto Ld2
                    com.bytedance.ies.sdk.widgets.NextLiveData r0 = r5.e
                    java.lang.Object r0 = r0.getValue()
                    com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r0 = (com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage) r0
                    boolean r0 = X.C1638450sd6.LIZ(r0, r7)
                    if (r0 == 0) goto L18
                    com.bytedance.ies.sdk.widgets.NextLiveData r0 = r5.e
                    java.lang.Object r0 = r0.getValue()
                    com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r0 = (com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage) r0
                    if (r0 == 0) goto Lc1
                    long r3 = r0.f6519m
                Lb4:
                    long r1 = r7.f6519m
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 > 0) goto L17
                    com.bytedance.ies.sdk.widgets.NextLiveData r0 = r5.e
                    r0.postValue(r7)
                    goto L17
                Lc1:
                    r3 = 0
                    goto Lb4
                Lc4:
                    X.0sc2 r0 = r5.b
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                    X.C1638020scP.LIZIZ(r7, r0)
                    goto L7a
                Lcd:
                    r1 = 0
                    goto L56
                Lcf:
                    r1 = 1
                    goto L2d
                Ld2:
                    com.bytedance.ies.sdk.widgets.NextLiveData r0 = r5.e
                    r0.postValue(r7)
                    goto L17
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1638420sd3.Ba(com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage):boolean");
            }
        };
        this.f = r1;
        nextLiveData.setValue(C1639220seL.LIZ);
        Lazy<VSGiftMessageManager> lazy = VSGiftMessageManager.LJ;
        C1638440sd5.LIZ().LIZ = r1;
    }
}
