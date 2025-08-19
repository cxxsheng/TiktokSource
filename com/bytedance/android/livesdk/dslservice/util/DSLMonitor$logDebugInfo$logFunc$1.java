package com.bytedance.android.livesdk.dslservice.util;

import com.bytedance.android.live.core.log.ALogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes52.dex */
public /* synthetic */ class DSLMonitor$logDebugInfo$logFunc$1 extends FunctionReferenceImpl implements Function2<String, String, Unit> {
    public static final DSLMonitor$logDebugInfo$logFunc$1 INSTANCE = new DSLMonitor$logDebugInfo$logFunc$1();

    public DSLMonitor$logDebugInfo$logFunc$1() {
        super(2, ALogger.class, "i", "i(Ljava/lang/String;Ljava/lang/String;)V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str, String str2) {
        ALogger.i(str, str2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
        invoke2(str, str2);
        return Unit.INSTANCE;
    }
}
