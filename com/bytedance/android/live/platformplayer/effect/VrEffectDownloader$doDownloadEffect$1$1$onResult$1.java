package com.bytedance.android.live.platformplayer.effect;

import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

@DebugMetadata(c = "com.bytedance.android.live.platformplayer.effect.VrEffectDownloader$doDownloadEffect$1$1$onResult$1", f = "VrEffectDownloader.kt", i = {0}, l = {192}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class VrEffectDownloader$doDownloadEffect$1$1$onResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Effect $effect;
    public final /* synthetic */ ILivePlayerClient $playerClient;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ VrEffectDownloader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VrEffectDownloader$doDownloadEffect$1$1$onResult$1(VrEffectDownloader vrEffectDownloader, ILivePlayerClient iLivePlayerClient, Effect effect, Continuation<? super VrEffectDownloader$doDownloadEffect$1$1$onResult$1> continuation) {
        super(2, continuation);
        this.this$0 = vrEffectDownloader;
        this.$playerClient = iLivePlayerClient;
        this.$effect = effect;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VrEffectDownloader$doDownloadEffect$1$1$onResult$1 vrEffectDownloader$doDownloadEffect$1$1$onResult$1 = new VrEffectDownloader$doDownloadEffect$1$1$onResult$1(this.this$0, this.$playerClient, this.$effect, continuation);
        vrEffectDownloader$doDownloadEffect$1$1$onResult$1.L$0 = obj;
        return vrEffectDownloader$doDownloadEffect$1$1$onResult$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.android.live.platformplayer.effect.VrEffectDownloader$doDownloadEffect$1$1$onResult$1$1", f = "VrEffectDownloader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.live.platformplayer.effect.VrEffectDownloader$doDownloadEffect$1$1$onResult$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Effect $effect;
        public final /* synthetic */ ILivePlayerClient $playerClient;
        public int label;
        public final /* synthetic */ VrEffectDownloader this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(VrEffectDownloader vrEffectDownloader, ILivePlayerClient iLivePlayerClient, Effect effect, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = vrEffectDownloader;
            this.$playerClient = iLivePlayerClient;
            this.$effect = effect;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$playerClient, this.$effect, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.LIZ(this.$playerClient, this.$effect.getUnzipPath(), this.$effect.getTags());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            this.L$0 = coroutineScope;
            this.label = 1;
            if (DelayKt.delay(500L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new AnonymousClass1(this.this$0, this.$playerClient, this.$effect, null), 2, null);
        return Unit.INSTANCE;
    }
}
