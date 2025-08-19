package com.bytedance.android.live.revlink.link.core.layoutstatus;

import X.C0AKV;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class AnchorPositionSnapShot$attach$2 extends FunctionReferenceImpl implements Function1<C0AKV, Unit> {
    public AnchorPositionSnapShot$attach$2(Object obj) {
        super(1, obj, AnchorPositionSnapShot.class, "onLayoutDetailsChange", "onLayoutDetailsChange(Lcom/bytedance/android/live/revlink/link/core/service/LayoutDetails;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C0AKV c0akv) {
        invoke2(c0akv);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C0AKV c0akv) {
        AnchorPositionSnapShot anchorPositionSnapShot = (AnchorPositionSnapShot) this.receiver;
        if (c0akv == null) {
            anchorPositionSnapShot.getClass();
        } else {
            if (!anchorPositionSnapShot.LIZLLL(c0akv)) {
                return;
            }
            anchorPositionSnapShot.b.requestLayout();
        }
    }
}
