package com.bytedance.android.live.revlink.link.biz.doublecomponent;

import X.C20921616nD;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class DoublePKLaunchComponent$attach$2 extends FunctionReferenceImpl implements Function1<C20921616nD, Unit> {
    public DoublePKLaunchComponent$attach$2(Object obj) {
        super(1, obj, DoublePKLaunchComponent.class, "onBattleRejectMsg", "onBattleRejectMsg(Lcom/bytedance/android/live/revlink/impl/mergepk/pkbase/launcher/IPkAnchorLauncher$BattleReplyEvent;)V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C20921616nD c20921616nD) {
        ((DoublePKLaunchComponent) this.receiver).LJIILL(c20921616nD);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C20921616nD c20921616nD) {
        invoke2(c20921616nD);
        return Unit.INSTANCE;
    }
}
