package com.bytedance.android.live.profit.privilege.service;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.android.live.profit.privilege.service.PrivilegePreloadService", f = "PrivilegePreloadService.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_11}, m = "onStartAsync", n = {"this"}, s = {"L$0"})
/* loaded from: classes27.dex */
public final class PrivilegePreloadService$onStartAsync$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PrivilegePreloadService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivilegePreloadService$onStartAsync$1(PrivilegePreloadService privilegePreloadService, Continuation<? super PrivilegePreloadService$onStartAsync$1> continuation) {
        super(continuation);
        this.this$0 = privilegePreloadService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(this);
    }
}
