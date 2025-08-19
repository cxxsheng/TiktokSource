package com.bytedance.android.live.revlink.link.biz.service;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class RevLinkBizAnchorPKService$components$4 extends FunctionReferenceImpl implements Function2<Boolean, Boolean, Unit> {
    public RevLinkBizAnchorPKService$components$4(Object obj) {
        super(2, obj, RevLinkBizAnchorPKService.class, "setChorusMute", "setChorusMute(ZZ)V", 0);
    }

    public final void invoke(boolean z, boolean z2) {
        ((RevLinkBizAnchorPKService) this.receiver).o.LIZLLL(z, z2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2) {
        invoke(bool.booleanValue(), bool2.booleanValue());
        return Unit.INSTANCE;
    }
}
