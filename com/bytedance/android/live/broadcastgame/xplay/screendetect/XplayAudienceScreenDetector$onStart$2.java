package com.bytedance.android.live.broadcastgame.xplay.screendetect;

import X.AbstractC1478190oSc;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public /* synthetic */ class XplayAudienceScreenDetector$onStart$2 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public XplayAudienceScreenDetector$onStart$2(Object obj) {
        super(1, obj, XplayAudienceScreenDetector.class, "log", "log(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((AbstractC1478190oSc) this.receiver).LIZIZ(p0);
    }
}
