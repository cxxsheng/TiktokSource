package com.bytedance.android.live.revlink.link.biz.component;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class AutoStartPKComponent$attach$2 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    public AutoStartPKComponent$attach$2(Object obj) {
        super(1, obj, AutoStartPKComponent.class, "onRtcHasReceiveChange", "onRtcHasReceiveChange(Ljava/lang/Long;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
        invoke2(l);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Long l) {
        AutoStartPKComponent autoStartPKComponent = (AutoStartPKComponent) this.receiver;
        autoStartPKComponent.getClass();
        if (l != null) {
            l.longValue();
            autoStartPKComponent.h = l.longValue();
            autoStartPKComponent.LIZ();
        }
    }
}
