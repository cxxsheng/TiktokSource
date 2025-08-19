package androidx.compose.foundation.lazy.layout;

import X.InterfaceC371120Ea3;
import X.InterfaceC371550Eak;
import X.InterfaceC386780EzJ;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2", f = "LazyAnimateScroll.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1}, l = {182, 280}, m = "invokeSuspend", n = {"$this$scroll", "loop", "anim", "loops", "targetDistancePx", "boundDistancePx", "minDistancePx", "forward", "$this$scroll"}, s = {"L$0", "L$1", "L$2", "L$3", "F$0", "F$1", "F$2", "I$0", "L$0"})
/* loaded from: classes54.dex */
public final class LazyAnimateScrollKt$animateScrollToItem$2 extends SuspendLambda implements Function2<InterfaceC371550Eak, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC371120Ea3 $density;
    public final /* synthetic */ int $index;
    public final /* synthetic */ int $numOfItemsForTeleport;
    public final /* synthetic */ int $scrollOffset;
    public final /* synthetic */ InterfaceC386780EzJ $this_animateScrollToItem;
    public float F$0;
    public float F$1;
    public float F$2;
    public int I$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyAnimateScrollKt$animateScrollToItem$2(int i, InterfaceC371120Ea3 interfaceC371120Ea3, InterfaceC386780EzJ interfaceC386780EzJ, int i2, int i3, Continuation<? super LazyAnimateScrollKt$animateScrollToItem$2> continuation) {
        super(2, continuation);
        this.$index = i;
        this.$density = interfaceC371120Ea3;
        this.$this_animateScrollToItem = interfaceC386780EzJ;
        this.$scrollOffset = i2;
        this.$numOfItemsForTeleport = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LazyAnimateScrollKt$animateScrollToItem$2 lazyAnimateScrollKt$animateScrollToItem$2 = new LazyAnimateScrollKt$animateScrollToItem$2(this.$index, this.$density, this.$this_animateScrollToItem, this.$scrollOffset, this.$numOfItemsForTeleport, continuation);
        lazyAnimateScrollKt$animateScrollToItem$2.L$0 = obj;
        return lazyAnimateScrollKt$animateScrollToItem$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC371550Eak interfaceC371550Eak, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(interfaceC371550Eak, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a3 A[Catch: ItemFoundInScroll -> 0x0167, TryCatch #3 {ItemFoundInScroll -> 0x0167, blocks: (B:25:0x009f, B:27:0x00a3, B:29:0x00ab, B:37:0x00ce, B:45:0x0103, B:49:0x0112), top: B:91:0x009f }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bd A[Catch: ItemFoundInScroll -> 0x015f, TRY_ENTER, TryCatch #6 {ItemFoundInScroll -> 0x015f, blocks: (B:55:0x0154, B:31:0x00bd), top: B:97:0x0154 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0152  */
    /* JADX WARN: Type inference failed for: r0v41, types: [T, X.0Eyj] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, X.0Eyj] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0150 -> B:97:0x0154). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r35) {
        /*
            Method dump skipped, instructions count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public static final boolean invokeSuspend$isOvershot(boolean z, InterfaceC386780EzJ interfaceC386780EzJ, int i, int i2) {
        if (z) {
            if (interfaceC386780EzJ.LIZJ() <= i && (interfaceC386780EzJ.LIZJ() != i || interfaceC386780EzJ.LJ() <= i2)) {
                return false;
            }
        } else if (interfaceC386780EzJ.LIZJ() >= i && (interfaceC386780EzJ.LIZJ() != i || interfaceC386780EzJ.LJ() >= i2)) {
            return false;
        }
        return true;
    }
}
