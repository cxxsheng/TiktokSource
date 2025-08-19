package com.bytedance.android.live.revlink.link.core.layoutstatus;

import X.C967820bBR;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class MinFramesSnapShot$attach$1 extends FunctionReferenceImpl implements Function1<C967820bBR, Unit> {
    public MinFramesSnapShot$attach$1(Object obj) {
        super(1, obj, MinFramesSnapShot.class, "onMinFramesInfoChange", "onMinFramesInfoChange(Lcom/bytedance/android/live/revlink/link/core/layoutstatus/MinFramesInfo;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C967820bBR c967820bBR) {
        invoke2(c967820bBR);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C967820bBR c967820bBR) {
        MinFramesSnapShot minFramesSnapShot = (MinFramesSnapShot) this.receiver;
        if (c967820bBR == null) {
            minFramesSnapShot.getClass();
        } else {
            if (MinFramesSnapShot.LIZ(minFramesSnapShot.c, c967820bBR)) {
                return;
            }
            minFramesSnapShot.b.requestLayout();
        }
    }
}
