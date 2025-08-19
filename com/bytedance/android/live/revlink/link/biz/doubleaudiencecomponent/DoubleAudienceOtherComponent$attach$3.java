package com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class DoubleAudienceOtherComponent$attach$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public DoubleAudienceOtherComponent$attach$3(Object obj) {
        super(0, obj, DoubleAudienceOtherComponent.class, "onResume", "onResume()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        DoubleAudienceOtherComponent doubleAudienceOtherComponent = (DoubleAudienceOtherComponent) this.receiver;
        if (doubleAudienceOtherComponent.f > 0) {
            doubleAudienceOtherComponent.g += System.currentTimeMillis() - doubleAudienceOtherComponent.f;
            doubleAudienceOtherComponent.f = 0L;
        }
    }
}
