package com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent;

import X.C20900316jm;
import X.InterfaceC20883616h5;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class DoubleAudienceJoinComponent$attach$5 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public DoubleAudienceJoinComponent$attach$5(Object obj) {
        super(1, obj, DoubleAudienceJoinComponent.class, "onPkAnchorLeave", "onPkAnchorLeave(Ljava/lang/Boolean;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke2(bool);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Boolean bool) {
        DoubleAudienceJoinComponent doubleAudienceJoinComponent = (DoubleAudienceJoinComponent) this.receiver;
        InterfaceC20883616h5 interfaceC20883616h5Ji = doubleAudienceJoinComponent.a.ji();
        String strLIZJ = C20900316jm.LJJLIIIIJ(doubleAudienceJoinComponent).LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        interfaceC20883616h5Ji.setStatus(strLIZJ, !Intrinsics.areEqual(bool, Boolean.FALSE));
    }
}
