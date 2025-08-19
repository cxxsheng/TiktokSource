package com.bytedance.android.live.revlink.link.biz.doublecomponent;

import X.C20921716nE;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class DoublePKLaunchComponent$attach$1 extends FunctionReferenceImpl implements Function1<C20921716nE, Unit> {
    public DoublePKLaunchComponent$attach$1(Object obj) {
        super(1, obj, DoublePKLaunchComponent.class, "onBattleInviteMsg", "onBattleInviteMsg(Lcom/bytedance/android/live/revlink/impl/mergepk/pkbase/launcher/IPkAnchorLauncher$BattleInviteEvent;)V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C20921716nE c20921716nE) {
        ((DoublePKLaunchComponent) this.receiver).LJIILJJIL(c20921716nE);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C20921716nE c20921716nE) {
        invoke2(c20921716nE);
        return Unit.INSTANCE;
    }
}
