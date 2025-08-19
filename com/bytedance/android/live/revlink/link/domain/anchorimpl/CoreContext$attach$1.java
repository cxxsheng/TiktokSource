package com.bytedance.android.live.revlink.link.domain.anchorimpl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class CoreContext$attach$1 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    public CoreContext$attach$1(Object obj) {
        super(1, obj, CoreContext.class, "onChannelIDChange", "onChannelIDChange(Ljava/lang/Long;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
        invoke2(l);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Long l) {
        CoreContext coreContext = (CoreContext) this.receiver;
        coreContext.getClass();
        if (l != null) {
            l.longValue();
            coreContext.LJII.getChannelId().setValue(l);
        }
    }
}
