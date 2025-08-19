package com.bytedance.android.live.revlink.link.biz.component.switchscenecompact;

import X.C20908716l8;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes33.dex */
public /* synthetic */ class DoubleSceneCompactComponent$doubleEventTrackComponent$1 extends FunctionReferenceImpl implements Function3<Integer, Boolean, Long, Unit> {
    public DoubleSceneCompactComponent$doubleEventTrackComponent$1(Object obj) {
        super(3, obj, C20908716l8.class, "logChorusOver", "logChorusOver(IZJ)V", 0);
    }

    public final void invoke(int i, boolean z, long j) {
        ((C20908716l8) this.receiver).LJFF(i, j, z);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Boolean bool, Long l) {
        invoke(num.intValue(), bool.booleanValue(), l.longValue());
        return Unit.INSTANCE;
    }
}
