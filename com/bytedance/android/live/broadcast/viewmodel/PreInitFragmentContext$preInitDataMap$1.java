package com.bytedance.android.live.broadcast.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes25.dex */
public /* synthetic */ class PreInitFragmentContext$preInitDataMap$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public PreInitFragmentContext$preInitDataMap$1(Object obj) {
        super(1, obj, PreInitFragmentContext.class, "fetchPreviewRoomCreateInfoInternal", "fetchPreviewRoomCreateInfoInternal(Z)V", 0);
    }

    public final void invoke(boolean z) {
        ((PreInitFragmentContext) this.receiver).hl1(z);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
