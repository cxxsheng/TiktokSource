package androidx.compose.material.ripple;

import X.AbstractC370900EZh;
import X.C0EYV;
import androidx.compose.material.ripple.StateLayer$handleInteraction$1;
import androidx.compose.material.ripple.StateLayer$handleInteraction$2;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "androidx.compose.material.ripple.Ripple$rememberUpdatedInstance$1", f = "Ripple.kt", i = {}, l = {136}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class Ripple$rememberUpdatedInstance$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AbstractC370900EZh $instance;
    public final /* synthetic */ C0EYV $interactionSource;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ripple$rememberUpdatedInstance$1(C0EYV c0eyv, AbstractC370900EZh abstractC370900EZh, Continuation<? super Ripple$rememberUpdatedInstance$1> continuation) {
        super(2, continuation);
        this.$interactionSource = c0eyv;
        this.$instance = abstractC370900EZh;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Ripple$rememberUpdatedInstance$1 ripple$rememberUpdatedInstance$1 = new Ripple$rememberUpdatedInstance$1(this.$interactionSource, this.$instance, continuation);
        ripple$rememberUpdatedInstance$1.L$0 = obj;
        return ripple$rememberUpdatedInstance$1;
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
            final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            MutableSharedFlow mutableSharedFlowLIZIZ = this.$interactionSource.LIZIZ();
            final AbstractC370900EZh abstractC370900EZh = this.$instance;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0EZg
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    C386070EyA<Float> c386070EyA;
                    float f;
                    C386070EyA<Float> c386070EyA2;
                    C0EYY c0eyy = (C0EYY) obj2;
                    if (c0eyy instanceof C371010EZs) {
                        abstractC370900EZh.LJ((C371010EZs) c0eyy, coroutineScope);
                    } else if (c0eyy instanceof C370970EZo) {
                        abstractC370900EZh.LJI(((C370970EZo) c0eyy).LIZ);
                    } else if (c0eyy instanceof C370960EZn) {
                        abstractC370900EZh.LJI(((C370960EZn) c0eyy).LIZ);
                    } else {
                        AbstractC370900EZh abstractC370900EZh2 = abstractC370900EZh;
                        CoroutineScope coroutineScope2 = coroutineScope;
                        C370920EZj c370920EZj = abstractC370900EZh2.a;
                        c370920EZj.getClass();
                        boolean z = c0eyy instanceof C370580EYb;
                        if (z) {
                            ((ArrayList) c370920EZj.LIZLLL).add(c0eyy);
                        } else if (c0eyy instanceof C0EYX) {
                            ((ArrayList) c370920EZj.LIZLLL).remove(((C0EYX) c0eyy).LIZ);
                        } else if (c0eyy instanceof C370680EYl) {
                            ((ArrayList) c370920EZj.LIZLLL).add(c0eyy);
                        } else if (c0eyy instanceof C370570EYa) {
                            ((ArrayList) c370920EZj.LIZLLL).remove(((C370570EYa) c0eyy).LIZ);
                        } else if (c0eyy instanceof C370980EZp) {
                            ((ArrayList) c370920EZj.LIZLLL).add(c0eyy);
                        } else if (c0eyy instanceof C370950EZm) {
                            ((ArrayList) c370920EZj.LIZLLL).remove(((C370950EZm) c0eyy).LIZ);
                        } else if (c0eyy instanceof C370940EZl) {
                            ((ArrayList) c370920EZj.LIZLLL).remove(((C370940EZl) c0eyy).LIZ);
                        }
                        C0EYY c0eyy2 = (C0EYY) CollectionsKt___CollectionsKt.lastOrNull((List) c370920EZj.LIZLLL);
                        if (!Intrinsics.areEqual(c370920EZj.LJ, c0eyy2)) {
                            if (c0eyy2 != null) {
                                if (z) {
                                    f = c370920EZj.LIZIZ.getValue().LIZJ;
                                } else if (c0eyy instanceof C370680EYl) {
                                    f = c370920EZj.LIZIZ.getValue().LIZIZ;
                                } else if (c0eyy instanceof C370980EZp) {
                                    f = c370920EZj.LIZIZ.getValue().LIZ;
                                } else {
                                    f = 0.0f;
                                }
                                C386070EyA<Float> c386070EyA3 = C385110Ewc.LIZ;
                                if (c0eyy2 instanceof C370580EYb) {
                                    c386070EyA2 = C385110Ewc.LIZ;
                                } else if ((c0eyy2 instanceof C370680EYl) || (c0eyy2 instanceof C370980EZp)) {
                                    c386070EyA2 = new C386070EyA<>(45, C370850EZc.LIZIZ, 2);
                                } else {
                                    c386070EyA2 = C385110Ewc.LIZ;
                                }
                                BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new StateLayer$handleInteraction$1(c370920EZj, f, c386070EyA2, null), 3, null);
                            } else {
                                C0EYY c0eyy3 = c370920EZj.LJ;
                                C386070EyA<Float> c386070EyA4 = C385110Ewc.LIZ;
                                if (!(c0eyy3 instanceof C370580EYb) && !(c0eyy3 instanceof C370680EYl) && (c0eyy3 instanceof C370980EZp)) {
                                    c386070EyA = new C386070EyA<>(150, C370850EZc.LIZIZ, 2);
                                } else {
                                    c386070EyA = C385110Ewc.LIZ;
                                }
                                BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new StateLayer$handleInteraction$2(c370920EZj, c386070EyA, null), 3, null);
                            }
                            c370920EZj.LJ = c0eyy2;
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (mutableSharedFlowLIZIZ.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
