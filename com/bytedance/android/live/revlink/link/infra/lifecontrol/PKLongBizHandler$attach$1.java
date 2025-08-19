package com.bytedance.android.live.revlink.link.infra.lifecontrol;

import X.InterfaceC1638720sdX;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage;
import com.bytedance.android.livesdk.message.model.ILinkMicBattleFinishMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class PKLongBizHandler$attach$1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
    public PKLongBizHandler$attach$1(Object obj) {
        super(1, obj, PKLongBizHandler.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
        invoke2(interfaceC1638720sdX);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC1638720sdX interfaceC1638720sdX) {
        PKLongBizHandler pKLongBizHandler = (PKLongBizHandler) this.receiver;
        pKLongBizHandler.getClass();
        if (interfaceC1638720sdX != null && (interfaceC1638720sdX instanceof ILinkMicBattleFinishMessageBridge)) {
            ILinkMicBattleFinishMessage iLinkMicBattleFinishMessage = (ILinkMicBattleFinishMessage) ((FlexModel) interfaceC1638720sdX).castTo(ILinkMicBattleFinishMessage.class);
            int endReason = iLinkMicBattleFinishMessage.getEndReason();
            if (endReason != 1) {
                if (endReason != 6) {
                    if (endReason != 8 && endReason != 11) {
                        return;
                    }
                } else {
                    pKLongBizHandler.LIZIZ(iLinkMicBattleFinishMessage);
                    return;
                }
            }
            if (!pKLongBizHandler.LIZ) {
                return;
            }
            pKLongBizHandler.LIZIZ(iLinkMicBattleFinishMessage);
        }
    }
}
