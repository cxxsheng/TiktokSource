package com.bytedance.android.live.broadcast.floatview;

import com.bytedance.android.live.broadcast.floatview.datacontext.BroadcastFloatContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes25.dex */
public /* synthetic */ class BroadcastFloatWindowWidget$floatContextRef$2$1 extends FunctionReferenceImpl implements Function0<BroadcastFloatContext> {
    public static final BroadcastFloatWindowWidget$floatContextRef$2$1 INSTANCE = new BroadcastFloatWindowWidget$floatContextRef$2$1();

    public BroadcastFloatWindowWidget$floatContextRef$2$1() {
        super(0, BroadcastFloatContext.class, "<init>", "<init>()V", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final BroadcastFloatContext invoke() {
        return new BroadcastFloatContext();
    }
}
