package com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class DoubleAudienceOtherComponent$attach$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public DoubleAudienceOtherComponent$attach$1(Object obj) {
        super(0, obj, DoubleAudienceOtherComponent.class, "onUserClose", "onUserClose()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((DoubleAudienceOtherComponent) this.receiver).a.getCommonService().LIZ();
    }
}
