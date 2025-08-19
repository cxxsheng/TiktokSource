package com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent;

import X.C20976416w3;
import com.bytedance.android.live.revlink.link.biz.component.BackgroundComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class DoubleAudienceJoinComponent$attach$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public DoubleAudienceJoinComponent$attach$2(Object obj) {
        super(0, obj, DoubleAudienceJoinComponent.class, "onAudienceSelfLeave", "onAudienceSelfLeave()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        DoubleAudienceJoinComponent doubleAudienceJoinComponent = (DoubleAudienceJoinComponent) this.receiver;
        C20976416w3 c20976416w3 = doubleAudienceJoinComponent.b.k;
        c20976416w3.e = false;
        c20976416w3.LIZJ();
        BackgroundComponent backgroundComponent = doubleAudienceJoinComponent.c;
        backgroundComponent.e = false;
        backgroundComponent.LIZLLL();
    }
}
