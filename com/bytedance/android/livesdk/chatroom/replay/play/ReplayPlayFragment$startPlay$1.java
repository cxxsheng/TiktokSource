package com.bytedance.android.livesdk.chatroom.replay.play;

import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public /* synthetic */ class ReplayPlayFragment$startPlay$1 extends FunctionReferenceImpl implements Function5<Integer, Integer, Integer, String, Object, Unit> {
    public ReplayPlayFragment$startPlay$1(Object obj) {
        super(5, obj, ReplayPlayFragment.class, "changeOrientationPlayEvent", "changeOrientationPlayEvent(IIILjava/lang/String;Ljava/lang/Object;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function5
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Integer num3, String str, Object obj) {
        invoke(num.intValue(), num2.intValue(), num3.intValue(), str, obj);
        return Unit.INSTANCE;
    }

    public final void invoke(int i, int i2, int i3, String p3, Object obj) {
        Intrinsics.checkNotNullParameter(p3, "p3");
        ((ReplayPlayFragment) this.receiver).K0(i, i2, i3, p3, obj);
    }
}
