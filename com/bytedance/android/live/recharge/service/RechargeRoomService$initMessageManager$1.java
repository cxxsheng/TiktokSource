package com.bytedance.android.live.recharge.service;

import X.C1486800ogV;
import X.C20878916gK;
import X.C21144517i4;
import X.InterfaceC1638720sdX;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.livesdk.message.model.IDiamondScoreMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final /* synthetic */ class RechargeRoomService$initMessageManager$1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
    public RechargeRoomService$initMessageManager$1(Object obj) {
        super(1, obj, C21144517i4.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
        invoke2(interfaceC1638720sdX);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC1638720sdX p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        try {
            if (p0 instanceof IDiamondScoreMessage) {
                ((IRechargeService) C1486800ogV.LIZ(IRechargeService.class)).rechargeCenter().syncWithExtra("wallet_msg", ((IDiamondScoreMessage) p0).getExtra());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rec5.se.rec71", "ome", "java/lang/Throwable", ProfileManager.VERSION);
            C20878916gK.LIZJ("RechargeRoomService", th);
        }
    }
}
