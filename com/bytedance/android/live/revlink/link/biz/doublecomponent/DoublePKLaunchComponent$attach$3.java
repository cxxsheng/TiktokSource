package com.bytedance.android.live.revlink.link.biz.doublecomponent;

import X.C20922016nH;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class DoublePKLaunchComponent$attach$3 extends FunctionReferenceImpl implements Function1<C20922016nH, Unit> {
    public DoublePKLaunchComponent$attach$3(Object obj) {
        super(1, obj, DoublePKLaunchComponent.class, "onBizInviteMessage", "onBizInviteMessage(Lcom/bytedance/android/live/revlink/impl/mergepk/pkbase/launcher/IPkAnchorLauncher$BizInviteEvent;)V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C20922016nH c20922016nH) {
        ((DoublePKLaunchComponent) this.receiver).LJIILLIIL(c20922016nH);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C20922016nH c20922016nH) {
        invoke2(c20922016nH);
        return Unit.INSTANCE;
    }
}
