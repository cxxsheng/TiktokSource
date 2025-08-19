package androidx.compose.foundation.gestures;

import X.C371510Eag;
import X.InterfaceC371540Eaj;
import X.InterfaceC371550Eak;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollingLogic;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.Ref;

@DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2", f = "Scrollable.kt", i = {}, l = {844}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ScrollingLogic$doFlingAnimation$2 extends SuspendLambda implements Function2<InterfaceC371550Eak, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $available;
    public final /* synthetic */ Ref.LongRef $result;
    public long J$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ ScrollingLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollingLogic$doFlingAnimation$2(ScrollingLogic scrollingLogic, Ref.LongRef longRef, long j, Continuation<? super ScrollingLogic$doFlingAnimation$2> continuation) {
        super(2, continuation);
        this.this$0 = scrollingLogic;
        this.$result = longRef;
        this.$available = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ScrollingLogic$doFlingAnimation$2 scrollingLogic$doFlingAnimation$2 = new ScrollingLogic$doFlingAnimation$2(this.this$0, this.$result, this.$available, continuation);
        scrollingLogic$doFlingAnimation$2.L$0 = obj;
        return scrollingLogic$doFlingAnimation$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC371550Eak interfaceC371550Eak, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(interfaceC371550Eak, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.0Eah] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ScrollingLogic scrollingLogic;
        Ref.LongRef longRef;
        long j;
        float fLIZJ;
        ScrollingLogic scrollingLogic2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        int i2 = 1;
        if (i != 0) {
            if (i == 1) {
                j = this.J$0;
                longRef = (Ref.LongRef) this.L$2;
                scrollingLogic = (ScrollingLogic) this.L$1;
                scrollingLogic2 = (ScrollingLogic) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            final ALambdaS481S0200000_8 aLambdaS481S0200000_8 = new ALambdaS481S0200000_8(this.this$0, (InterfaceC371550Eak) this.L$0, 14);
            scrollingLogic = this.this$0;
            ?? r12 = new InterfaceC371550Eak() { // from class: X.0Eah
                @Override // X.InterfaceC371550Eak
                public final float LIZ(float f) {
                    ScrollingLogic scrollingLogic3 = scrollingLogic;
                    long j2 = aLambdaS481S0200000_8.invoke(new C0EYM(scrollingLogic3.LIZLLL(f))).LIZ;
                    if (scrollingLogic3.LIZIZ == Orientation.Horizontal) {
                        return C0EYM.LIZLLL(j2);
                    }
                    return C0EYM.LJ(j2);
                }
            };
            longRef = this.$result;
            long j2 = this.$available;
            InterfaceC371540Eaj interfaceC371540Eaj = scrollingLogic.LJ;
            j = longRef.element;
            if (scrollingLogic.LIZIZ == Orientation.Horizontal) {
                fLIZJ = C371510Eag.LIZIZ(j2);
            } else {
                fLIZJ = C371510Eag.LIZJ(j2);
            }
            if (scrollingLogic.LIZLLL) {
                fLIZJ *= -1;
            }
            this.L$0 = scrollingLogic;
            this.L$1 = scrollingLogic;
            this.L$2 = longRef;
            this.J$0 = j;
            this.label = 1;
            obj = interfaceC371540Eaj.LIZ(r12, fLIZJ, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            scrollingLogic2 = scrollingLogic;
        }
        float fFloatValue = ((Number) obj).floatValue();
        if (scrollingLogic2.LIZLLL) {
            fFloatValue *= -1;
        }
        float f = 0.0f;
        if (scrollingLogic.LIZIZ == Orientation.Horizontal) {
            i2 = 2;
        } else {
            f = fFloatValue;
            fFloatValue = 0.0f;
        }
        longRef.element = C371510Eag.LIZ(j, fFloatValue, f, i2);
        return Unit.INSTANCE;
    }
}
