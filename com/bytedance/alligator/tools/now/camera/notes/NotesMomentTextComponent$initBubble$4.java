package com.bytedance.alligator.tools.now.camera.notes;

import X.C1771850w6G;
import X.C1771900w6L;
import X.C1772870w7u;
import X.C942780aX3;
import X.InterfaceC1773660w9B;
import com.bytedance.alligator.tools.now.camera.publish.NowPublishViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public final class NotesMomentTextComponent$initBubble$4 implements InterfaceC1773660w9B {
    public Job LIZ;
    public final /* synthetic */ NotesMomentTextComponent LIZIZ;

    public NotesMomentTextComponent$initBubble$4(NotesMomentTextComponent notesMomentTextComponent) {
        this.LIZIZ = notesMomentTextComponent;
    }

    @Override // X.InterfaceC1773660w9B
    public final void LIZ(boolean z) {
        if (z) {
            this.LIZIZ.v.requestLayout();
            final NotesMomentTextComponent notesMomentTextComponent = this.LIZIZ;
            TimonTransmit.android_view_View_post(notesMomentTextComponent.v, new Runnable() { // from class: com.bytedance.alligator.tools.now.camera.notes.NotesMomentTextComponent$initBubble$4$observeHasReachedThreshold$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1772870w7u.LJIIL(notesMomentTextComponent.u);
                    C1771900w6L.LIZ("moment_notes_notice_show", new C942780aX3().LIZ);
                    Job job = this.LIZ;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    this.LIZ = BuildersKt__Builders_commonKt.launch$default(notesMomentTextComponent.j, Dispatchers.getMain().getImmediate(), null, new AnonymousClass1(notesMomentTextComponent, this, null), 2, null);
                }

                @DebugMetadata(c = "com.bytedance.alligator.tools.now.camera.notes.NotesMomentTextComponent$initBubble$4$observeHasReachedThreshold$1$1", f = "NotesMomentTextComponent.kt", i = {}, l = {220}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.bytedance.alligator.tools.now.camera.notes.NotesMomentTextComponent$initBubble$4$observeHasReachedThreshold$1$1, reason: invalid class name */
                /* loaded from: classes54.dex */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public int label;
                    public final /* synthetic */ NotesMomentTextComponent this$0;
                    public final /* synthetic */ NotesMomentTextComponent$initBubble$4 this$1;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(NotesMomentTextComponent notesMomentTextComponent, NotesMomentTextComponent$initBubble$4 notesMomentTextComponent$initBubble$4, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.this$0 = notesMomentTextComponent;
                        this.this$1 = notesMomentTextComponent$initBubble$4;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(this.this$0, this.this$1, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                            this.label = 1;
                            if (DelayKt.delay(5000L, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        C1772870w7u.LIZLLL(this.this$0.u);
                        this.this$1.LIZ = null;
                        return Unit.INSTANCE;
                    }
                }
            });
            return;
        }
        C1772870w7u.LIZLLL(this.LIZIZ.u);
    }

    @Override // X.InterfaceC1773660w9B
    public final void LIZIZ(int i, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addTextChangedListener onChanged text -> ");
        sb.append(text);
        sb.append(", length -> ");
        sb.append(i);
        C1771850w6G.LIZ("NotesMoment", StringBuilderCache.release(sb));
        NowPublishViewModel nowPublishViewModel = this.LIZIZ.i;
        if (nowPublishViewModel != null) {
            nowPublishViewModel.u.setValue(text);
        }
    }
}
