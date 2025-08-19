package com.bytedance.android.livesdk.chatroom.log;

import X.AbstractC212611182c;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes52.dex */
public final /* synthetic */ class LiveFragmentTracer$pickLogFunction$4 extends FunctionReferenceImpl implements Function2<String, String, Unit> {
    public LiveFragmentTracer$pickLogFunction$4(Object obj) {
        super(2, obj, LiveTraceLogger.class, "w", "w(Ljava/lang/String;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
        invoke2(str, str2);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str, String str2) {
        this.receiver.getClass();
        AbstractC212611182c.LJIILL(str, str2);
    }
}
