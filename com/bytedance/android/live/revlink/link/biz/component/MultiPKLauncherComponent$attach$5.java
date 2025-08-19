package com.bytedance.android.live.revlink.link.biz.component;

import X.C471390ITu;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiPKLauncherComponent$attach$5 extends FunctionReferenceImpl implements Function1<C471390ITu, Unit> {
    public MultiPKLauncherComponent$attach$5(Object obj) {
        super(1, obj, MultiPKLauncherComponent.class, "onBizReplyResponse", "onBizReplyResponse(Lcom/bytedance/android/live/revlink/impl/mergepk/pkbase/launcher/IPkAnchorLauncher$BizReplyResponseEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C471390ITu c471390ITu) {
        invoke2(c471390ITu);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C471390ITu c471390ITu) {
        ((MultiPKLauncherComponent) this.receiver).b.l = null;
    }
}
