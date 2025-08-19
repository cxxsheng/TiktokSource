package com.bytedance.android.live.revlink.link.biz.component;

import X.C20922116nI;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiPKLauncherComponent$attach$4 extends FunctionReferenceImpl implements Function1<C20922116nI, Unit> {
    public MultiPKLauncherComponent$attach$4(Object obj) {
        super(1, obj, MultiPKLauncherComponent.class, "onBizReplyEvent", "onBizReplyEvent(Lcom/bytedance/android/live/revlink/impl/mergepk/pkbase/launcher/IPkAnchorLauncher$BizReplyEvent;)V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C20922116nI c20922116nI) {
        ((MultiPKLauncherComponent) this.receiver).onBizReplyEvent(c20922116nI);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C20922116nI c20922116nI) {
        invoke2(c20922116nI);
        return Unit.INSTANCE;
    }
}
