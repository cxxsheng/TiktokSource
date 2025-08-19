package com.bytedance.android.live.revlink.link.domain.streammix;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class NormalStreamMixStrategy$mixSeiInfoGenerator$2 extends FunctionReferenceImpl implements Function1<String, GridWindowType> {
    public NormalStreamMixStrategy$mixSeiInfoGenerator$2(Object obj) {
        super(1, obj, NormalStreamMixStrategy.class, "queryWindowType", "queryWindowType(Ljava/lang/String;)Lcom/bytedance/android/live/revlink/link/domain/streammix/GridWindowType;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final GridWindowType invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((NormalStreamMixStrategy) this.receiver).LJJJJI(p0);
    }
}
