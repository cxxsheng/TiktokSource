package com.bytedance.android.live.revlink.link.domain.streammix;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public /* synthetic */ class NormalStreamMixStrategy$mixSeiInfoGenerator$1 extends FunctionReferenceImpl implements Function1<String, Boolean> {
    public NormalStreamMixStrategy$mixSeiInfoGenerator$1(Object obj) {
        super(1, obj, NormalStreamMixStrategy.class, "queryIsLiveTypeAudio", "queryIsLiveTypeAudio(Ljava/lang/String;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(((NormalStreamMixStrategy) this.receiver).LJJJIL(p0));
    }
}
