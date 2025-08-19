package com.bytedance.android.live.room.discovery.drawer.processor;

import X.C1E2R;
import X.C950490ajU;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$5", f = "MoreLiveEntranceMarqueeProcessorController.kt", i = {0, 1, 2}, l = {173, 175, 179, 181}, m = "invokeSuspend", n = {"entranceInfo", "entranceInfo", "cancelDelayTime"}, s = {"L$0", "L$0", "J$0"})
/* loaded from: classes17.dex */
public final class MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.LongRef $gapTime;
    public long J$0;
    public Object L$0;
    public int label;
    public final /* synthetic */ MoreLiveEntranceMarqueeProcessorController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$5(MoreLiveEntranceMarqueeProcessorController moreLiveEntranceMarqueeProcessorController, Ref.LongRef longRef, Continuation<? super MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$5> continuation) {
        super(2, continuation);
        this.this$0 = moreLiveEntranceMarqueeProcessorController;
        this.$gapTime = longRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$5(this.this$0, this.$gapTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$5$1", f = "MoreLiveEntranceMarqueeProcessorController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$5$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C950490ajU $entranceInfo;
        public int label;
        public final /* synthetic */ MoreLiveEntranceMarqueeProcessorController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MoreLiveEntranceMarqueeProcessorController moreLiveEntranceMarqueeProcessorController, C950490ajU c950490ajU, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = moreLiveEntranceMarqueeProcessorController;
            this.$entranceInfo = c950490ajU;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$entranceInfo, continuation);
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
                this.this$0.LJIIIZ(this.$entranceInfo);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$5$2", f = "MoreLiveEntranceMarqueeProcessorController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$5$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ MoreLiveEntranceMarqueeProcessorController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MoreLiveEntranceMarqueeProcessorController moreLiveEntranceMarqueeProcessorController, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = moreLiveEntranceMarqueeProcessorController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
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
                C1E2R.LIZ("checkEntranceMarqueeOnLoad useLocalShowMarquee forwardToDefaultStyle");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b4 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            r6 = 4
            r7 = 3
            r8 = 2
            r2 = 1
            r4 = 0
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L3a
            if (r0 == r8) goto L6e
            if (r0 == r7) goto L89
            if (r0 != r6) goto Lb5
            kotlin.ResultKt.throwOnFailure(r10)
        L18:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L1b:
            kotlin.ResultKt.throwOnFailure(r10)
            com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveEntranceMarqueeProcessorController r0 = r9.this$0
            com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveMarqueeProcessorContext r1 = r0.LIZ
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            X.0ajU r3 = r1.LJIILIIL
            if (r3 == 0) goto L18
            kotlin.jvm.internal.Ref$LongRef r0 = r9.$gapTime
            long r0 = r0.element
            r9.L$0 = r3
            r9.label = r2
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r9)
            if (r0 != r5) goto L41
            return r5
        L3a:
            java.lang.Object r3 = r9.L$0
            X.0ajU r3 = (X.C950490ajU) r3
            kotlin.ResultKt.throwOnFailure(r10)
        L41:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "checkEntranceMarqueeOnLoad useLocalShowMarquee delay gapTime:"
            r2.append(r0)
            kotlin.jvm.internal.Ref$LongRef r0 = r9.$gapTime
            long r0 = r0.element
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            X.C1E2R.LIZ(r0)
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$5$1 r1 = new com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$5$1
            com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveEntranceMarqueeProcessorController r0 = r9.this$0
            r1.<init>(r0, r3, r4)
            r9.L$0 = r3
            r9.label = r8
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r9)
            if (r0 != r5) goto L75
            return r5
        L6e:
            java.lang.Object r3 = r9.L$0
            X.0ajU r3 = (X.C950490ajU) r3
            kotlin.ResultKt.throwOnFailure(r10)
        L75:
            if (r3 == 0) goto L86
            long r2 = r3.h
        L79:
            r9.L$0 = r4
            r9.J$0 = r2
            r9.label = r7
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r2, r9)
            if (r0 != r5) goto L8e
            return r5
        L86:
            r2 = 30000(0x7530, double:1.4822E-319)
            goto L79
        L89:
            long r2 = r9.J$0
            kotlin.ResultKt.throwOnFailure(r10)
        L8e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "checkEntranceMarqueeOnLoad useLocalShowMarquee delay cancelDelayTime:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1E2R.LIZ(r0)
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$5$2 r1 = new com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$5$2
            com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveEntranceMarqueeProcessorController r0 = r9.this$0
            r1.<init>(r0, r4)
            r9.label = r6
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r9)
            if (r0 != r5) goto L18
            return r5
        Lb5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveEntranceMarqueeProcessorController$startCheckEntranceMarqueeOnLoad$5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
