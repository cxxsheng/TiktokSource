package com.bytedance.android.live.revlink.impl.multianchor.widget;

import X.C20986016xb;
import X.InterfaceC20986116xc;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkPrecisionMatchDataContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public final /* synthetic */ class MultiLinkAnchorControlService$loadSceneMergeCompactComponent$2 extends FunctionReferenceImpl implements Function1<PkPrecisionMatchDataContext, Unit> {
    public MultiLinkAnchorControlService$loadSceneMergeCompactComponent$2(Object obj) {
        super(1, obj, C20986016xb.class, "showPrecisionMatchDialog", "showPrecisionMatchDialog(Lcom/bytedance/android/live/revlink/impl/pk/vm/linkout/PkPrecisionMatchDataContext;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PkPrecisionMatchDataContext pkPrecisionMatchDataContext) {
        invoke2(pkPrecisionMatchDataContext);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(PkPrecisionMatchDataContext pkPrecisionMatchDataContext) {
        InterfaceC20986116xc interfaceC20986116xc = ((C20986016xb) this.receiver).a;
        if (interfaceC20986116xc != null) {
            interfaceC20986116xc.LIZIZ(pkPrecisionMatchDataContext);
        }
    }
}
