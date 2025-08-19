package com.bytedance.android.live.ktv.common.tuningpanel.tuningeffect.ability;

import X.C0PD6;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class TuningEffectAbility$downLoadTuningEffect$3 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public TuningEffectAbility$downLoadTuningEffect$3(Object obj) {
        super(1, obj, C0PD6.class, "onTuningEffectDownloadSuccess", "onTuningEffectDownloadSuccess(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((C0PD6) this.receiver).LIZ(p0);
    }
}
