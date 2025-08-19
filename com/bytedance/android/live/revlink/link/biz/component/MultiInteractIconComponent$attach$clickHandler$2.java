package com.bytedance.android.live.revlink.link.biz.component;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiInteractIconComponent$attach$clickHandler$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public MultiInteractIconComponent$attach$clickHandler$2(Object obj) {
        super(0, obj, MultiInteractIconComponent.class, "onInteractIconClick", "onInteractIconClick()V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((MultiInteractIconComponent) this.receiver).LIZ();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }
}
