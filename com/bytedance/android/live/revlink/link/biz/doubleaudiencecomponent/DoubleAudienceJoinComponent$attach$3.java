package com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent;

import X.C20976416w3;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class DoubleAudienceJoinComponent$attach$3 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public DoubleAudienceJoinComponent$attach$3(Object obj) {
        super(1, obj, DoubleAudienceJoinComponent.class, "onAudienceJoinSelfLink", "onAudienceJoinSelfLink(Ljava/lang/Boolean;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke2(bool);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Boolean bool) {
        boolean zBooleanValue;
        C20976416w3 c20976416w3 = ((DoubleAudienceJoinComponent) this.receiver).b.k;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        c20976416w3.f = zBooleanValue;
        c20976416w3.LIZJ();
    }
}
