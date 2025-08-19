package com.bytedance.android.live.broadcast.widget;

import X.C0PM0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public /* synthetic */ class StreamWidget$getLiveStreamCallbackImpl$1 extends FunctionReferenceImpl implements Function0<C0PM0> {
    public StreamWidget$getLiveStreamCallbackImpl$1(Object obj) {
        super(0, obj, StreamWidget.class, "getResolutionMonitorWidget", "getResolutionMonitorWidget()Lcom/bytedance/android/live/broadcast/widget/AbsAnchorResolutionMonitorWidget;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final C0PM0 invoke() {
        return ((StreamWidget) this.receiver).Lg();
    }
}
