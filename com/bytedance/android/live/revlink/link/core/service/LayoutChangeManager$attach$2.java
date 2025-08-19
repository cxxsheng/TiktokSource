package com.bytedance.android.live.revlink.link.core.service;

import X.C20975416vt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public final /* synthetic */ class LayoutChangeManager$attach$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public LayoutChangeManager$attach$2(Object obj) {
        super(0, obj, C20975416vt.class, "onSwitchSceneEvent", "onSwitchSceneEvent()V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((C20975416vt) this.receiver).onSwitchSceneEvent();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }
}
