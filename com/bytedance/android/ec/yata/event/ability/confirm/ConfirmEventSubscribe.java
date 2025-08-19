package com.bytedance.android.ec.yata.event.ability.confirm;

import X.AnonymousClass0562;
import X.AnonymousClass0563;
import X.C0E62;
import X.C0E66;
import X.C2301811Ewa;
import X.C363340E6f;
import X.C363640E7j;
import X.C363660E7l;
import X.C363730E7s;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuCheckPayNotificationResponse;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS583S0200000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS944S0100000_7;

/* loaded from: classes53.dex */
public final class ConfirmEventSubscribe extends AbsASyncHandleFunction {
    public final IYaTaInstance LIZ;

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction, X.InterfaceC20318814Vr
    public final C363730E7s LIZ() {
        return new C363730E7s(true, CollectionsKt__CollectionsKt.emptyList());
    }

    public ConfirmEventSubscribe(IYaTaInstance iYaTaInstance) {
        this.LIZ = iYaTaInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [com.bytedance.android.ec.yata.event.ability.confirm.ConfirmHandler$doHandleInternal$1] */
    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    public final void LIZJ(C0E62 c0e62, Function1<? super C0E66, Unit> function1) {
        IYaTaInstance iYaTaInstance = this.LIZ;
        C2301811Ewa c2301811Ewa = new C2301811Ewa(iYaTaInstance);
        ALambdaS891S0100000_7 aLambdaS891S0100000_7 = new ALambdaS891S0100000_7(function1, (Function1<? super SkuCheckPayNotificationResponse, Unit>) 40);
        ALambdaS944S0100000_7 aLambdaS944S0100000_7 = new ALambdaS944S0100000_7(function1, 2);
        final ALambdaS480S0200000_7 aLambdaS480S0200000_7 = new ALambdaS480S0200000_7(c0e62, aLambdaS891S0100000_7, 8);
        final ALambdaS583S0200000_7 aLambdaS583S0200000_7 = new ALambdaS583S0200000_7(c0e62, aLambdaS944S0100000_7, 3);
        Map<String, Object> mapLJJII = c0e62.LJJII();
        if (mapLJJII != null && !mapLJJII.isEmpty()) {
            AnonymousClass0563 anonymousClass0563LIZ = iYaTaInstance.LJ().LIZ();
            try {
                if (anonymousClass0563LIZ != 0) {
                    anonymousClass0563LIZ.LIZ(mapLJJII, new AnonymousClass0562() { // from class: com.bytedance.android.ec.yata.event.ability.confirm.ConfirmHandler$doHandleInternal$1
                        @Override // X.AnonymousClass0562
                        public final void LIZ(Object obj) {
                            YaTaLog yaTaLog = YaTaLog.INSTANCE;
                            AFLambdaS348S0000000_50 aFLambdaS348S0000000_50 = AFLambdaS348S0000000_50.get$arr$(213);
                            yaTaLog.getClass();
                            YaTaLog.LJI("ConfirmHandler", aFLambdaS348S0000000_50);
                            aLambdaS583S0200000_7.invoke(obj, "用户点击failed按钮");
                        }

                        @Override // X.AnonymousClass0562
                        public final void onSuccess(Object obj) {
                            YaTaLog yaTaLog = YaTaLog.INSTANCE;
                            AFLambdaS348S0000000_50 aFLambdaS348S0000000_50 = AFLambdaS348S0000000_50.get$arr$(214);
                            yaTaLog.getClass();
                            YaTaLog.LJI("ConfirmHandler", aFLambdaS348S0000000_50);
                            aLambdaS480S0200000_7.invoke(obj);
                        }
                    });
                    return;
                }
                YataErrorManager yataErrorManagerLIZLLL = iYaTaInstance.LIZLLL();
                C363660E7l c363660E7lLJ = C363640E7j.LJ();
                c363660E7lLJ.LIZ("confirm_ability_not_register");
                C363340E6f.LIZ(c363660E7lLJ, c0e62);
                c363660E7lLJ.LJIIIZ = true;
                c363660E7lLJ.LJIIJ = "业务没有注入ConfirmAbility";
                yataErrorManagerLIZLLL.LIZIZ(c363660E7lLJ);
                aLambdaS583S0200000_7.invoke(new ConfirmAbilityNotFoundException("yata didn't has confirm ability, please inject this ability to instance."), "业务没有注入ConfirmAbility");
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.y.ev.abi.con82.ConfirmHandler", "doHandleInternal", "java/lang/Exception", ProfileManager.VERSION);
                YataErrorManager yataErrorManagerLIZLLL2 = c2301811Ewa.LIZ.LIZLLL();
                C363660E7l c363660E7lLJ2 = C363640E7j.LJ();
                c363660E7lLJ2.LIZ("confirm_crash");
                C363340E6f.LIZ(c363660E7lLJ2, c0e62);
                c363660E7lLJ2.LJ(e);
                c363660E7lLJ2.LJIIIZ = true;
                c363660E7lLJ2.LJIIJ = "ConfirmAbility Crash";
                yataErrorManagerLIZLLL2.LIZIZ(c363660E7lLJ2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("crash=");
                sb.append(e.getMessage());
                aLambdaS583S0200000_7.invoke(e, StringBuilderCache.release(sb));
                return;
            }
        }
        aLambdaS583S0200000_7.invoke(new Exception("fields is empty"), "fields is empty");
    }
}
