package com.bytedance.alligator.tools.now.camera.notes;

import X.C1772500w7J;
import X.C1773020w89;
import X.C370590EYc;
import android.view.View;
import com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.social.closefriends.NowCameraRatio;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.bytedance.alligator.tools.now.camera.notes.NotesMomentPublishComponent$1", f = "NotesMomentPublishComponent.kt", i = {}, l = {NitaOptAB.OPEN_ALL}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class NotesMomentPublishComponent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C1772500w7J this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotesMomentPublishComponent$1(C1772500w7J c1772500w7J, Continuation<? super NotesMomentPublishComponent$1> continuation) {
        super(2, continuation);
        this.this$0 = c1772500w7J;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NotesMomentPublishComponent$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.alligator.tools.now.camera.notes.NotesMomentPublishComponent$1$1", f = "NotesMomentPublishComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.alligator.tools.now.camera.notes.NotesMomentPublishComponent$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C370590EYc, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ C1772500w7J this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C1772500w7J c1772500w7J, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = c1772500w7J;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C370590EYc c370590EYc, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(c370590EYc, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CameraLayoutCalculator cameraLayoutCalculator = C1773020w89.LIZ;
                View view = this.this$0.LJIILJJIL;
                NowCameraRatio nowCameraRatio = NowCameraRatio.One2One;
                C1773020w89.LJIIIZ(view, nowCameraRatio);
                C1773020w89.LJIIIZ(this.this$0.LJIILIIL, nowCameraRatio);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            MutableStateFlow mutableStateFlow = C1773020w89.LJ;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 1;
            if (FlowKt.collectLatest(mutableStateFlow, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
