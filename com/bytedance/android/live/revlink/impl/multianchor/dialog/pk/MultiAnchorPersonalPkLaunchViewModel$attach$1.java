package com.bytedance.android.live.revlink.impl.multianchor.dialog.pk;

import X.C210110173x;
import X.InterfaceC1638720sdX;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleMessageBridge;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final /* synthetic */ class MultiAnchorPersonalPkLaunchViewModel$attach$1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
    public MultiAnchorPersonalPkLaunchViewModel$attach$1(Object obj) {
        super(1, obj, C210110173x.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
        invoke2(interfaceC1638720sdX);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC1638720sdX p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        C210110173x c210110173x = (C210110173x) this.receiver;
        c210110173x.getClass();
        if (p0 instanceof ILinkMicBattleMessageBridge) {
            c210110173x.c.onComplete();
        }
    }
}
