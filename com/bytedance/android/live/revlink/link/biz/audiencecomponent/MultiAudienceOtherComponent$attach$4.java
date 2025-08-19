package com.bytedance.android.live.revlink.link.biz.audiencecomponent;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiAudienceOtherComponent$attach$4 extends FunctionReferenceImpl implements Function0<Unit> {
    public MultiAudienceOtherComponent$attach$4(Object obj) {
        super(0, obj, MultiAudienceOtherComponent.class, "onResume", "onResume()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        MultiAudienceOtherComponent multiAudienceOtherComponent = (MultiAudienceOtherComponent) this.receiver;
        if (multiAudienceOtherComponent.n > 0) {
            multiAudienceOtherComponent.o += System.currentTimeMillis() - multiAudienceOtherComponent.n;
            multiAudienceOtherComponent.n = 0L;
        }
        multiAudienceOtherComponent.h.h.i.onResume();
    }
}
