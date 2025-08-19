package com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent;

import X.C20976416w3;
import com.bytedance.android.live.revlink.link.biz.component.BackgroundComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class DoubleAudienceJoinComponent$attach$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public DoubleAudienceJoinComponent$attach$1(Object obj) {
        super(1, obj, DoubleAudienceJoinComponent.class, "onAudienceSelfJoin", "onAudienceSelfJoin(Ljava/lang/Boolean;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke2(bool);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Boolean bool) {
        DoubleAudienceJoinComponent doubleAudienceJoinComponent = (DoubleAudienceJoinComponent) this.receiver;
        doubleAudienceJoinComponent.getClass();
        if (bool != null) {
            bool.booleanValue();
            C20976416w3 c20976416w3 = doubleAudienceJoinComponent.b.k;
            c20976416w3.e = bool.booleanValue();
            c20976416w3.LIZJ();
            BackgroundComponent backgroundComponent = doubleAudienceJoinComponent.c;
            backgroundComponent.e = bool.booleanValue();
            backgroundComponent.LIZLLL();
        }
    }
}
