package com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.video;

import X.C1878740ysf;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Mutex;

@DebugMetadata(c = "com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.video.FormatLiveVideoContentPlayerUI$onViewCreated$2$1", f = "FormatLiveVideoContentPlayerUI.kt", i = {0, 1}, l = {317, BuildConfig.VERSION_CODE}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
/* loaded from: classes32.dex */
public final class FormatLiveVideoContentPlayerUI$onViewCreated$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1878740ysf $state;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ FormatLiveVideoContentPlayerUI this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveVideoContentPlayerUI$onViewCreated$2$1(FormatLiveVideoContentPlayerUI formatLiveVideoContentPlayerUI, C1878740ysf c1878740ysf, Continuation<? super FormatLiveVideoContentPlayerUI$onViewCreated$2$1> continuation) {
        super(2, continuation);
        this.this$0 = formatLiveVideoContentPlayerUI;
        this.$state = c1878740ysf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FormatLiveVideoContentPlayerUI$onViewCreated$2$1(this.this$0, this.$state, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        FormatLiveVideoContentPlayerUI formatLiveVideoContentPlayerUI;
        Mutex mutex;
        C1878740ysf c1878740ysf;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        mutex = (Mutex) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            mutex.unlock(null);
                            return Unit.INSTANCE;
                        } catch (Throwable th) {
                            th = th;
                            mutex.unlock(null);
                            throw th;
                        }
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c1878740ysf = (C1878740ysf) this.L$2;
                formatLiveVideoContentPlayerUI = (FormatLiveVideoContentPlayerUI) this.L$1;
                mutex = (Mutex) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                formatLiveVideoContentPlayerUI = this.this$0;
                mutex = formatLiveVideoContentPlayerUI.mutex;
                c1878740ysf = this.$state;
                this.L$0 = mutex;
                this.L$1 = formatLiveVideoContentPlayerUI;
                this.L$2 = c1878740ysf;
                this.label = 1;
                if (mutex.lock(null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            String str = c1878740ysf.b;
            int i2 = c1878740ysf.c;
            this.L$0 = mutex;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 2;
            if (formatLiveVideoContentPlayerUI.handleImageLoadAndAnimation(str, i2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            th = th2;
            mutex.unlock(null);
            throw th;
        }
    }
}
