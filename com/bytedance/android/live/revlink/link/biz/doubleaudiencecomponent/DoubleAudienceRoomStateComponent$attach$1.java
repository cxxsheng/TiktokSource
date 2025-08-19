package com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent;

import X.C20977616wF;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class DoubleAudienceRoomStateComponent$attach$1 extends FunctionReferenceImpl implements Function1<C20977616wF, Unit> {
    public DoubleAudienceRoomStateComponent$attach$1(Object obj) {
        super(1, obj, DoubleAudienceRoomStateComponent.class, "onLayoutStatusChange", "onLayoutStatusChange(Lcom/bytedance/android/live/revlink/impl/multianchor/model/LayoutStatus;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C20977616wF c20977616wF) {
        invoke2(c20977616wF);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C20977616wF c20977616wF) {
        ((DoubleAudienceRoomStateComponent) this.receiver).LIZ(c20977616wF);
    }
}
