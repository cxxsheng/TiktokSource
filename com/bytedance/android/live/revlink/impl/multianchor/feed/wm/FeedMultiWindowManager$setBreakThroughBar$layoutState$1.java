package com.bytedance.android.live.revlink.impl.multianchor.feed.wm;

import X.C17DT;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class FeedMultiWindowManager$setBreakThroughBar$layoutState$1 extends FunctionReferenceImpl implements Function1<C17DT, Boolean> {
    public FeedMultiWindowManager$setBreakThroughBar$layoutState$1(Object obj) {
        super(1, obj, FeedMultiWindowManager.class, "localLoadCheck", "localLoadCheck(Lcom/bytedance/android/live/revlink/impl/multianchor/dynamic/MultiLocalComponent;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(C17DT p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(((FeedMultiWindowManager) this.receiver).LIZIZ(p0));
    }
}
