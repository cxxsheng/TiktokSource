package com.bytedance.android.live.revlink.link.core.service;

import X.C21223317um;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final /* synthetic */ class AnchorDynamicLayoutImpl$requestLayout$4 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public AnchorDynamicLayoutImpl$requestLayout$4(Object obj) {
        super(1, obj, AnchorDynamicLayoutImpl.class, "onSnapShotRefreshFailed", "onSnapShotRefreshFailed(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestLayout fail for snapshot no change with reason: ");
        sb.append(p0);
        C21223317um.LIZJ(4, "RevenueDynamicLayoutClient", StringBuilderCache.release(sb), null);
    }
}
