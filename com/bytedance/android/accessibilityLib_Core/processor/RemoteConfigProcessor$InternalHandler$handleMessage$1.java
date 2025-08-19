package com.bytedance.android.accessibilityLib_Core.processor;

import X.C563070Lvy;
import X.C563100Lw1;
import X.InterfaceC563060Lvx;
import com.bytedance.android.accessibilityLib_Core.config.remote.repo.ConfigFileProviderMode;
import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.accessibilityLib_Core.processor.RemoteConfigProcessor$InternalHandler$handleMessage$1", f = "RemoteConfigProcessor.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class RemoteConfigProcessor$InternalHandler$handleMessage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public RemoteConfigProcessor$InternalHandler$handleMessage$1(Continuation<? super RemoteConfigProcessor$InternalHandler$handleMessage$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RemoteConfigProcessor$InternalHandler$handleMessage$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zBooleanValue;
        boolean z;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z2 = true;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C563070Lvy c563070Lvy = RemoteConfigProcessor.LIZIZ;
            Boolean boolBoxBoolean = Boxing.boxBoolean(true);
            this.label = 1;
            c563070Lvy.getClass();
            AccessibilityCommonToolExtKt.LJ("LoadStep excute");
            InterfaceC563060Lvx interfaceC563060Lvx = c563070Lvy.LIZ;
            if (boolBoxBoolean != null) {
                zBooleanValue = boolBoxBoolean.booleanValue();
            } else {
                zBooleanValue = true;
            }
            ConfigFileProviderMode configFileProviderMode = ConfigFileProviderMode.LOCAL;
            obj = interfaceC563060Lvx.LIZ(zBooleanValue, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C563100Lw1 c563100Lw1 = (C563100Lw1) obj;
        CoroutineScope coroutineScope = RemoteConfigProcessor.LIZ;
        if (c563100Lw1 != null) {
            z = c563100Lw1.LIZIZ;
        } else {
            z = false;
        }
        RemoteConfigProcessor.LJ = z;
        if (c563100Lw1 == null || !c563100Lw1.LIZIZ) {
            z2 = false;
        }
        RemoteConfigProcessor.LIZ(z2);
        return Unit.INSTANCE;
    }
}
