package com.bytedance.android.live.revlink.link.biz.component;

import X.C20523015Cf;
import X.C20900316jm;
import X.C21223317um;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiLastResultComponent$attach$3 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public MultiLastResultComponent$attach$3(Object obj) {
        super(1, obj, MultiLastResultComponent.class, "onShowLastBattleResultChange", "onShowLastBattleResultChange(Ljava/lang/Boolean;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke2(bool);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Boolean bool) {
        MultiLastResultComponent multiLastResultComponent = (MultiLastResultComponent) this.receiver;
        multiLastResultComponent.getClass();
        if (bool != null) {
            bool.booleanValue();
            if (bool.booleanValue() && !C20900316jm.LJJI(multiLastResultComponent).LJI()) {
                C21223317um.LIZJ(4, C20523015Cf.LIZ(multiLastResultComponent), "show last result from showResultObserver", null);
                multiLastResultComponent.LIZ().v.setValue(Boolean.TRUE);
                ((ArrayList) multiLastResultComponent.f).clear();
                ((ArrayList) multiLastResultComponent.f).addAll(C20900316jm.LJJIIZ(multiLastResultComponent).LJ);
            }
        }
    }
}
