package com.bytedance.android.live.room.discovery.drawer.processor;

import X.C1E2R;
import X.C950490ajU;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$3", f = "MoreLiveEntranceMarqueeProcessorController.kt", i = {0, 1, 2, 2, 3, 3, 4, 5}, l = {135, 141, 142, 150, 152, 156, 158}, m = "invokeSuspend", n = {"$this$launch", "startTime", "result", "startTime", "result", "remainedTime", "result", "cancelDelayTime"}, s = {"L$0", "J$0", "L$0", "J$0", "L$0", "J$0", "L$0", "J$0"})
/* loaded from: classes17.dex */
public final class MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Map<String, Object> $extraQueryMap;
    public final /* synthetic */ Ref.LongRef $gapTime;
    public final /* synthetic */ long $marqueeDelayTime;
    public long J$0;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ MoreLiveEntranceMarqueeProcessorController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$3(long j, Ref.LongRef longRef, MoreLiveEntranceMarqueeProcessorController moreLiveEntranceMarqueeProcessorController, Map<String, Object> map, Continuation<? super MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$3> continuation) {
        super(2, continuation);
        this.$marqueeDelayTime = j;
        this.$gapTime = longRef;
        this.this$0 = moreLiveEntranceMarqueeProcessorController;
        this.$extraQueryMap = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$3 moreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$3 = new MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$3(this.$marqueeDelayTime, this.$gapTime, this.this$0, this.$extraQueryMap, continuation);
        moreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$3.L$0 = obj;
        return moreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$3$2", f = "MoreLiveEntranceMarqueeProcessorController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$3$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C950490ajU $result;
        public int label;
        public final /* synthetic */ MoreLiveEntranceMarqueeProcessorController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MoreLiveEntranceMarqueeProcessorController moreLiveEntranceMarqueeProcessorController, C950490ajU c950490ajU, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = moreLiveEntranceMarqueeProcessorController;
            this.$result = c950490ajU;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$result, continuation);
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
                this.this$0.LJIIIZ(this.$result);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$3$1", f = "MoreLiveEntranceMarqueeProcessorController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$3$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C950490ajU $result;
        public int label;
        public final /* synthetic */ MoreLiveEntranceMarqueeProcessorController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MoreLiveEntranceMarqueeProcessorController moreLiveEntranceMarqueeProcessorController, C950490ajU c950490ajU, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = moreLiveEntranceMarqueeProcessorController;
            this.$result = c950490ajU;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$result, continuation);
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
                C1E2R.LIZ("checkEntranceMarqueeOnLoad onGetLiveEntranceInfo");
                MoreLiveMarqueeProcessorContext moreLiveMarqueeProcessorContext = this.this$0.LIZ;
                C950490ajU c950490ajU = this.$result;
                if (c950490ajU != null) {
                    c950490ajU.b = moreLiveMarqueeProcessorContext.LJI;
                    String str = moreLiveMarqueeProcessorContext.LJII;
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    c950490ajU.c = str;
                } else {
                    c950490ajU = null;
                }
                moreLiveMarqueeProcessorContext.LJIILIIL = c950490ajU;
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$3$3", f = "MoreLiveEntranceMarqueeProcessorController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$3$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ MoreLiveEntranceMarqueeProcessorController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(MoreLiveEntranceMarqueeProcessorController moreLiveEntranceMarqueeProcessorController, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = moreLiveEntranceMarqueeProcessorController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, continuation);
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
                MoreLiveEntranceMarqueeProcessorController moreLiveEntranceMarqueeProcessorController = this.this$0;
                Function0<Unit> function0 = moreLiveEntranceMarqueeProcessorController.LIZ.LJIILLIIL;
                if (function0 != null) {
                    function0.invoke();
                }
                moreLiveEntranceMarqueeProcessorController.LJII(LiveEntranceStatus.DISPLAY_COMPLETED);
                C1E2R.LIZ("checkEntranceMarqueeOnLoad forwardToDefaultStyle");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0073 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0094 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00bf A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00f2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x013b A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
