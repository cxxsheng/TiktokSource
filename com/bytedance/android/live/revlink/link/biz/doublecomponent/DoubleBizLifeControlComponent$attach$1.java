package com.bytedance.android.live.revlink.link.biz.doublecomponent;

import com.bytedance.android.livesdk.link.model.ILinkMicMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class DoubleBizLifeControlComponent$attach$1 extends FunctionReferenceImpl implements Function1<ILinkMicMessage, Unit> {
    public DoubleBizLifeControlComponent$attach$1(Object obj) {
        super(1, obj, DoubleBizLifeControlComponent.class, "onLinkMicMsg", "onLinkMicMsg(Lcom/bytedance/android/livesdk/link/model/ILinkMicMessage;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ILinkMicMessage iLinkMicMessage) {
        invoke2(iLinkMicMessage);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ILinkMicMessage p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        DoubleBizLifeControlComponent doubleBizLifeControlComponent = (DoubleBizLifeControlComponent) this.receiver;
        doubleBizLifeControlComponent.getClass();
        if (((int) p0.getType()) == 105) {
            doubleBizLifeControlComponent.c.LIZJ("TYPE_CANCELED_BY_SERVER");
        }
    }
}
