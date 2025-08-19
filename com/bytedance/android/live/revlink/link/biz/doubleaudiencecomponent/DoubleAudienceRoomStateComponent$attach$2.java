package com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent;

import X.C20523015Cf;
import X.C21223317um;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class DoubleAudienceRoomStateComponent$attach$2 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public DoubleAudienceRoomStateComponent$attach$2(Object obj) {
        super(1, obj, DoubleAudienceRoomStateComponent.class, "onAudienceSelfJoinChange", "onAudienceSelfJoinChange(Ljava/lang/Boolean;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke2(bool);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Boolean bool) {
        DoubleAudienceRoomStateComponent doubleAudienceRoomStateComponent = (DoubleAudienceRoomStateComponent) this.receiver;
        doubleAudienceRoomStateComponent.getClass();
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            C21223317um.LIZJ(4, C20523015Cf.LIZ(doubleAudienceRoomStateComponent), "sei update for audience self leave", null);
            doubleAudienceRoomStateComponent.LIZ(doubleAudienceRoomStateComponent.a.W1().getValue());
        }
    }
}
