package com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent;

import X.C20977616wF;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class DoubleAudienceSeiComponent$attach$7 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public DoubleAudienceSeiComponent$attach$7(Object obj) {
        super(1, obj, DoubleAudienceSeiComponent.class, "onAudienceJoinGuestLink", "onAudienceJoinGuestLink(Ljava/lang/Boolean;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke2(bool);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Boolean bool) {
        DoubleAudienceSeiComponent doubleAudienceSeiComponent = (DoubleAudienceSeiComponent) this.receiver;
        C20977616wF value = doubleAudienceSeiComponent.a.W1().getValue();
        if (value != null) {
            doubleAudienceSeiComponent.LIZ(value);
        }
    }
}
